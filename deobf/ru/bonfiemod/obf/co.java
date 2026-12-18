package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1657;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.config.ChatVerbosity;

public final class co {
   private static final int SWEEP_INTERVAL = 6000;
   private static final Map<UUID, cm> GIRLS = new HashMap<>();
   private static final int MAX_QUEUE = 6;
   private static final int[] TTL = new int[]{100, 300, 300, 240};
   private static final int[] PLAYER_GAP = new int[]{400, 300, 160, 100};
   private static final int SWEEP_IDLE_TICKS = 12000;
   private static final int[] GIRL_GAP = new int[]{1200, 600, 100, 60};
   private static final Map<UUID, Long> PLAYER_LAST = new HashMap<>();
   private static final Map<UUID, List<cn>> QUEUES = new HashMap<>();

   public static boolean say(GirlEntity girl, class_1657 player, String messageKey, SpeechPriority priority, String tag) {
      return messageKey == null ? false : say(girl, player, class_2561.method_43471(messageKey), priority, tag);
   }

   private static long waitUntilWindow(UUID playerId, UUID girlId, SpeechPriority priority, long now) {
      int var5 = priority.ordinal();
      long var6 = PLAYER_LAST.getOrDefault(playerId, -2305843009213693952L);
      long var8 = scaled(PLAYER_GAP[var5]) - (now - var6);
      cm var10 = GIRLS.get(girlId);
      if (var10 != null) {
         var8 = Math.max(var8, scaled(GIRL_GAP[var5]) - (now - var10.lastSpokenTick));
      }

      return Math.max(0L, var8);
   }

   private static void sweep(long now) {
      GIRLS.entrySet().removeIf(e -> now - e.getValue().lastTouchTick > 12000L);
      PLAYER_LAST.entrySet().removeIf(e -> now - e.getValue() > 12000L);
   }

   public static boolean readyFor(GirlEntity girl, class_1657 player, SpeechPriority priority) {
      if (girl == null || priority == null) {
         return false;
      } else if (girl.method_37908().field_9236 || !girl.isChatEnabled() || isSilent(girl)) {
         return false;
      } else if (player instanceof class_3222 var3) {
         if (hushed(girl, var3)) {
            return false;
         } else {
            if (priority.isUnsolicited()) {
               if (!rD.get().getChatVerbosity().allowsAmbient()) {
                  return false;
               }

               if (cd.isQuietPeriod(var3)) {
                  return false;
               }
            }

            if (priority.isImmediate()) {
               return true;
            } else {
               MinecraftServer var4 = girl.method_37908().method_8503();
               if (var4 == null) {
                  return false;
               } else {
                  long var5 = var4.method_3780();
                  int var7 = priority.ordinal();
                  cm var8 = GIRLS.get(girl.method_5667());
                  if (var8 != null && var5 - var8.lastSpokenTick < scaled(GIRL_GAP[var7])) {
                     return false;
                  } else {
                     long var9 = PLAYER_LAST.getOrDefault(var3.method_5667(), -2305843009213693952L);
                     return var5 - var9 >= scaled(PLAYER_GAP[var7]);
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private co() {
   }

   private static boolean isSilent(GirlEntity girl) {
      return girl == null || girl.isPoweredOff() || girl.isAwakening() || girl.isDlcDormant();
   }

   private static cm voice(UUID girlId, long now) {
      cm var3 = GIRLS.computeIfAbsent(girlId, k -> new cm());
      var3.lastTouchTick = now;
      return var3;
   }

   private static long scaled(int baseTicks) {
      ChatVerbosity var1 = rD.get().getChatVerbosity();
      return Math.max(1L, (long)(baseTicks * var1.getGapFactor()));
   }

   public static boolean say(GirlEntity girl, class_1657 player, String messageKey, SpeechPriority priority, String tag, H event) {
      return messageKey == null ? false : say(girl, player, class_2561.method_43471(messageKey), priority, tag, false, false, event);
   }

   private static cn pickDeliverable(List<cn> queue, UUID playerId, long now) {
      long var4 = PLAYER_LAST.getOrDefault(playerId, -2305843009213693952L);
      cn var6 = null;

      for (cn var8 : queue) {
         int var9 = var8.priority.ordinal();
         if (now - var4 >= scaled(PLAYER_GAP[var9])) {
            cm var10 = GIRLS.get(var8.girl.method_5667());
            if ((var10 == null || now - var10.lastSpokenTick >= scaled(GIRL_GAP[var9])) && (var6 == null || var8.priority.ordinal() > var6.priority.ordinal())) {
               var6 = var8;
            }
         }
      }

      return var6;
   }

   private static void deliver(class_3222 player, GirlEntity girl, class_2561 text, SpeechPriority priority, long now, boolean forceVoice, boolean directReply) {
      if (!isSilent(girl) && !hushed(girl, player)) {
         u var8 = u.get();
         boolean var9 = var8.wantsTypewriter(directReply);
         boolean var10 = false;
         boolean var11 = false;
         if (var8.isEnabled() && var8.isVoiceReply() && ac.canBeHeard(player, girl)) {
            if (var8.isLocalVoice()) {
               var10 = true;
            } else if (var8.wantsVoice(forceVoice)) {
               var11 = ac.maybeSpeak(player, girl, text.getString(), forceVoice || directReply);
            }
         }

         if (!var11) {
            girl.startTalking(text);
         }

         if (var9 || var10) {
            class_2540 var12 = PacketByteBufs.create();
            var12.writeInt(girl.method_5628());
            var12.method_10805(girl.chatPrefixText());
            var12.method_10805(girl.chatBody(text));
            var12.writeBoolean(var9);
            var12.writeBoolean(var10);
            var12.writeBoolean(var9 && !var8.isLocalVoice() && var8.isVoiceReply());
            ServerPlayNetworking.send(player, Ev.AI_REPLY_TEXT, var12);
         }

         Ev.sendCutsceneLine(player, girl, text);
         if (!var9) {
            player.method_7353(girl.chatLine(text), false);
         }

         PLAYER_LAST.put(player.method_5667(), now);
         cm var13 = voice(girl.method_5667(), now);
         var13.lastSpokenTick = now;
         y.rememberGirlLine(player.method_5667(), girl.method_5667(), text.getString(), priority.isUnsolicited(), now);
      }
   }

   public static boolean say(GirlEntity girl, class_1657 player, class_2561 text, SpeechPriority priority, String tag, H event) {
      return say(girl, player, text, priority, tag, false, false, event);
   }

   private static G defaultTypeFor(SpeechPriority priority) {
      return switch (priority) {
         case WORK -> G.WORK_REPORT;
         case OBSERVE -> G.SURROUNDINGS;
         default -> G.IDLE_TALK;
      };
   }

   public static void enqueueDeferred(GirlEntity girl, class_3222 player, class_2561 text, SpeechPriority priority, String tag, boolean forceVoice) {
      if (girl != null && text != null && player != null) {
         if (girl.isChatEnabled() && !isSilent(girl) && !hushed(girl, player)) {
            MinecraftServer var6 = girl.method_37908().method_8503();
            if (var6 != null) {
               long var7 = var6.method_3780();
               if (priority.isImmediate()) {
                  deliver(player, girl, text, priority, var7, forceVoice, false);
               } else {
                  enqueue(player.method_5667(), new cn(girl, text, priority, tag, var7 + scaled(TTL[priority.ordinal()]), forceVoice));
               }
            }
         }
      }
   }

   public static boolean say(GirlEntity girl, class_1657 player, class_2561 text, SpeechPriority priority, String tag) {
      return say(girl, player, text, priority, tag, false, false, null);
   }

   public static String pick(GirlEntity girl, String poolId, String[] pool) {
      if (pool != null && pool.length != 0) {
         if (pool.length == 1) {
            return pool[0];
         } else {
            MinecraftServer var3 = girl.method_37908().method_8503();
            ArrayDeque var4 = voice(girl.method_5667(), var3 == null ? 0L : var3.method_3780()).recent.computeIfAbsent(poolId, k -> new ArrayDeque<>());
            int var5 = Math.min(6, Math.max(1, pool.length / 3));

            while (var4.size() > var5) {
               var4.pollFirst();
            }

            int var7 = 0;

            int var6;
            do {
               var6 = girl.method_6051().method_43048(pool.length);
            } while (var4.contains(var6) && ++var7 < 40);

            var4.addLast(var6);
            if (var4.size() > var5) {
               var4.pollFirst();
            }

            return pool[var6];
         }
      } else {
         return null;
      }
   }

   public static boolean sayVoiced(GirlEntity girl, class_1657 player, class_2561 text, SpeechPriority priority, String tag) {
      return say(girl, player, text, priority, tag, true, false, null);
   }

   private static void tick(MinecraftServer server) {
      long var1 = server.method_3780();
      if (!QUEUES.isEmpty()) {
         Iterator var3 = QUEUES.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            List var5 = (List)var4.getValue();
            var5.removeIf(p -> var1 >= p.expiresAt || p.girl.method_31481() || !p.girl.method_5805() || isSilent(p.girl));
            if (var5.isEmpty()) {
               var3.remove();
            } else {
               class_3222 var6 = server.method_3760().method_14602((UUID)var4.getKey());
               if (var6 == null) {
                  var3.remove();
               } else {
                  var5.removeIf(p -> hushed(p.girl, var6));
                  if (var5.isEmpty()) {
                     var3.remove();
                  } else {
                     cn var7 = pickDeliverable(var5, (UUID)var4.getKey(), var1);
                     if (var7 != null) {
                        var5.remove(var7);
                        if (var7.girl.isChatEnabled()) {
                           deliver(var6, var7.girl, var7.text, var7.priority, var1, var7.forceVoice, false);
                        }
                     }
                  }
               }
            }
         }
      }

      if (server.method_3780() % 6000 == 0) {
         sweep(var1);
      }
   }

   private static boolean hushed(GirlEntity girl, class_3222 player) {
      return girl != null && (girl.getPrelude() != null || girl.sceneHushed()) || player != null && GK.active(player);
   }

   private static boolean say(
      GirlEntity girl, class_1657 player, class_2561 text, SpeechPriority priority, String tag, boolean forceVoice, boolean directReply, H event
   ) {
      if (girl == null || text == null || priority == null) {
         return false;
      } else if (girl.method_37908().field_9236) {
         return false;
      } else if (player instanceof class_3222 var8) {
         if (!girl.isChatEnabled()) {
            return false;
         } else if (isSilent(girl)) {
            return false;
         } else if (hushed(girl, var8)) {
            return false;
         } else {
            if (priority.isUnsolicited()) {
               if (!rD.get().getChatVerbosity().allowsAmbient()) {
                  return false;
               }

               if (cd.isQuietPeriod(var8)) {
                  return false;
               }

               if (girl.isSettlingIn()) {
                  return false;
               }
            }

            MinecraftServer var9 = girl.method_37908().method_8503();
            if (var9 == null) {
               return false;
            } else {
               long var10 = var9.method_3780();
               if (priority.isImmediate()) {
                  deliver(var8, girl, text, priority, var10, forceVoice, directReply);
                  return true;
               } else if (waitUntilWindow(var8.method_5667(), girl.method_5667(), priority, var10) > scaled(TTL[priority.ordinal()])) {
                  return false;
               } else {
                  boolean var12 = tag != null && tag.startsWith("scene.");
                  if (!var12 && I.canOverride(girl, var8, priority)) {
                     I.override(girl, var8, text, event == null ? H.of(defaultTypeFor(priority)) : event, priority, tag);
                     return true;
                  } else {
                     enqueue(var8.method_5667(), new cn(girl, text, priority, tag, var10 + scaled(TTL[priority.ordinal()]), forceVoice));
                     return true;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private static void enqueue(UUID playerId, cn entry) {
      List var2 = QUEUES.computeIfAbsent(playerId, k -> new ArrayList<>(4));
      if (entry.tag != null) {
         for (int var3 = 0; var3 < var2.size(); var3++) {
            cn var4 = (cn)var2.get(var3);
            if (var4.girl == entry.girl && entry.tag.equals(var4.tag)) {
               var2.set(var3, entry);
               return;
            }
         }
      }

      if (var2.size() >= 6) {
         int var5 = 0;

         for (int var6 = 1; var6 < var2.size(); var6++) {
            if (((cn)var2.get(var6)).priority.ordinal() < ((cn)var2.get(var5)).priority.ordinal()) {
               var5 = var6;
            }
         }

         if (((cn)var2.get(var5)).priority.ordinal() > entry.priority.ordinal()) {
            return;
         }

         var2.remove(var5);
      }

      var2.add(entry);
   }

   public static void forget(UUID girlId) {
      GIRLS.remove(girlId);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(co::tick);
   }

   public static boolean sayTyped(GirlEntity girl, class_1657 player, class_2561 text) {
      return say(girl, player, text, SpeechPriority.RESPONSE, null, true, true, null);
   }
}
