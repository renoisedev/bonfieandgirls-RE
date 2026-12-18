package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.mood.MoodReason;
import ru.bonfiemod.novel.NovelPose;

public final class EE {
   private static final long MEMORY_MOMENT_DELAY = 12000L;
   private static final double PLAYER_DRIFT_SQ = 0.0016;
   private static final long INITIATIVE_HIGH_DELAY = 600L;
   public static final class_2960 SELECT_GIFT = new class_2960("bonfie", "novel_select_gift");
   private static final long INITIATIVE_FAILURE_DELAY = 4800L;
   private static final long INITIATIVE_MEDIUM_DELAY = 1000L;
   private static final Map<UUID, ED> ACTIVE = new HashMap<>();
   private static final double START_RANGE_SQ = 256.0;
   private static final long INITIATIVE_LOW_DELAY = 1600L;
   private static final int HISTORY_MAX_CHARS = 16384;

   private static th receiveGiftFromSlot(class_3222 player, GirlEntity girl, int inventorySlot) {
      if (!isGiftInventorySlot(inventorySlot)) {
         return null;
      } else {
         class_1661 var3 = player.method_31548();
         class_1799 var4 = var3.method_5438(inventorySlot);
         if (GirlEntity.getGiftTier(var4) == null) {
            return null;
         } else {
            int var5 = var3.field_7545;
            if (inventorySlot == var5) {
               return girl.receiveNovelGift(player);
            } else {
               class_1799 var6 = var3.method_5438(var5);
               var3.method_5447(var5, var4);
               var3.method_5447(inventorySlot, var6);

               th var7;
               try {
                  var7 = girl.receiveNovelGift(player);
               } finally {
                  class_1799 var10 = var3.method_5438(var5);
                  var3.method_5447(var5, var3.method_5438(inventorySlot));
                  var3.method_5447(inventorySlot, var10);
               }

               return var7;
            }
         }
      }
   }

   public static void touch(class_3222 player, GirlEntity girl, int part) {
      ED var3 = ACTIVE.get(player.method_5667());
      if (var3 != null && var3.girlId.equals(girl.method_5667())) {
         if (girl.requestNovelTouch(part)) {
            var3.nextInitiativeAt = player.method_37908().method_8510() + initiativeDelay(girl.getRelationship().getNovel());
         }
      }
   }

   private static boolean isGiftInventorySlot(int slot) {
      return slot >= 0 && slot < 36 || slot == 40;
   }

   private EE() {
   }

   private static boolean canStart(GirlEntity girl) {
      return !Gn.active(girl)
         && girl.method_5805()
         && !girl.method_31481()
         && !girl.isHeldStill()
         && !girl.method_6113()
         && !girl.isBrokenDown()
         && !girl.isLyingInBed()
         && !girl.method_5799()
         && !girl.method_24345()
         && !girl.method_6172()
         && !girl.hasRider()
         && !girl.inContactSequence()
         && girl.method_5968() == null;
   }

   public static boolean isActive(class_3222 player) {
      return ACTIVE.containsKey(player.method_5667());
   }

   private static void finish(class_3222 player, GirlEntity girl, ED session, long requestId, String raw, Throwable error) {
      if (ACTIVE.get(player.method_5667()) == session && session.requestId == requestId && !girl.method_31481() && girl.method_5805()) {
         EA var7 = error == null ? EA.parse(T.parse(raw).dialogue()) : EA.fallback();
         session.waiting = false;
         session.choices.clear();
         session.choices.addAll(var7.choices);
         girl.setNovelPose(var7.pose.id());
         String var8 = applyRelationshipChange(girl, var7);
         EG var9 = girl.getRelationship().getNovel();
         if (session.countCurrentPair && var7.compliment) {
            var9.countCompliment();
         }

         if (session.countCurrentPair && girl.getRelationship().getNovel().countPair()) {
            if (!var7.memory.isBlank()) {
               girl.getRelationship().getNovel().setSummary(var7.memory);
            }

            girl.getRelationship().getNovel().resetSummaryCounter();
            girl.getRelationship().addRoutine("talk", 0.5F, 12000);
         }

         if (var7.compliment || var7.moodDelta > 0 || var7.affectionDelta > 0.0F || var7.trustDelta > 0 || var7.loveDelta > 0.0F) {
            girl.triggerDynamicSmile();
         }

         if (!var7.milestone.isBlank()) {
            var9.addMilestone(var7.milestone);
         }

         session.remember(false, var7.line);
         girl.getRelationship().getNovel().countMessage();
         girl.startTalking(class_2561.method_43470(var7.line));
         send(player, girl, session, var7.line, var7.choices, false, var8);
         session.nextInitiativeAt = player.method_37908().method_8510() + (error == null ? initiativeDelay(girl.getRelationship().getNovel()) : 4800L);
      }
   }

   private static void send(class_3222 player, GirlEntity girl, ED session, String line, List<String> choices, boolean waiting) {
      send(player, girl, session, line, choices, waiting, "", class_2561.method_43473());
   }

   public static void end(class_3222 player) {
      ED var1 = ACTIVE.remove(player.method_5667());
      if (var1 != null) {
         GirlEntity var2 = player.method_5682() == null ? null : tE.findLoaded(player.method_5682(), var1.girlId);
         if (var2 != null) {
            var2.endNovelScene(var1.girlAnchor, var1.girlYaw);
         }

         Ev.sendNovelClosed(player);
      }
   }

   public static void gift(class_3222 player, GirlEntity girl, int inventorySlot) {
      ED var3 = ACTIVE.get(player.method_5667());
      if (var3 != null && var3.girlId.equals(girl.method_5667()) && !var3.waiting) {
         th var4 = receiveGiftFromSlot(player, girl, inventorySlot);
         if (var4 == null) {
            player.method_7353(class_2561.method_43471("bonfie.novel.gift_required"), true);
         } else {
            var3.nextInitiativeAt = player.method_37908().method_8510() + initiativeDelay(girl.getRelationship().getNovel());
            ask(
               player,
               girl,
               var3,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","I give you a "," as a gift.">(
                  var4.name().toLowerCase(Locale.ROOT)
               ),
               true
            );
         }
      }
   }

   private static void tick(MinecraftServer server) {
      for (class_3222 var2 : server.method_3760().method_14571()) {
         ED var3 = ACTIVE.get(var2.method_5667());
         if (var3 != null) {
            GirlEntity var4 = tE.findLoaded(server, var3.girlId);
            if (var4 != null && var4.method_37908() == var2.method_37908() && var4.method_5805() && !var4.method_31481() && var4.isInNovelScene()) {
               class_243 var5 = var2.method_19538().method_1020(var3.playerAnchor);
               if (var5.method_1027() > 0.0016) {
                  var2.method_18799(class_243.field_1353);
                  var2.field_6037 = true;
                  var2.field_13987
                     .method_14363(
                        var3.playerAnchor.field_1352, var3.playerAnchor.field_1351, var3.playerAnchor.field_1350, var2.method_36454(), var2.method_36455()
                     );
               }

               if (!var3.waiting && var2.method_37908().method_8510() >= var3.nextInitiativeAt) {
                  long var6 = var2.method_37908().method_8510();
                  Dk var8 = var6 < var3.nextMemoryMomentAt ? null : var4.getMemory().recall();
                  if (var8 != null && var4.method_6051().method_43048(3) == 0) {
                     var3.nextMemoryMomentAt = var6 + 12000L;
                     ask(
                        var2,
                        var4,
                        var3,
                        "The player has been quietly present for a while. Gently break the silence only if it feels natural.",
                        false,
                        var8.kind().getId(),
                        ci.compose(var4, var8, false)
                     );
                  } else {
                     ask(var2, var4, var3, "The player has been quietly present for a while. Gently break the silence only if it feels natural.", false);
                  }
               }
            } else {
               end(var2);
            }
         }
      }
   }

   private static void ask(class_3222 player, GirlEntity girl, ED session, String question, boolean rememberPlayerLine) {
      ask(player, girl, session, question, rememberPlayerLine, "", class_2561.method_43473());
   }

   private static void send(
      class_3222 player, GirlEntity girl, ED session, String line, List<String> choices, boolean waiting, String sceneId, class_2561 memoryCard
   ) {
      EG var8 = girl.getRelationship().getNovel();
      Ev.sendNovelState(
         player, girl, line, choices, waiting, girl.getMood(), girl.getAffection(), var8.getLove(girl.getAffection()), var8.getTrust(), sceneId, memoryCard
      );
   }

   public static void start(class_3222 player, GirlEntity girl) {
      if (!Gn.playerBusy(player)) {
         if (!ACTIVE.containsKey(player.method_5667())) {
            u var2 = u.get();
            if (var2.isEnabled() && var2.resolveFor(player.method_5667()).isUsable()) {
               if (Dw.of(player) == null && !(player.method_5858(girl) > 256.0) && canStart(girl)) {
                  class_243 var3 = player.method_19538();
                  double var4 = Math.toRadians(player.method_36454());
                  class_243 var6 = var3.method_1031(-Math.sin(var4) * 5.5, 0.0, Math.cos(var4) * 5.5);
                  EG var7 = girl.getRelationship().getNovel();
                  ED var8 = new ED(girl.method_5667(), var3, girl.method_19538(), girl.method_36454());
                  var8.nextInitiativeAt = player.method_37908().method_8510() + initiativeDelay(var7);
                  var8.nextMemoryMomentAt = player.method_37908().method_8510();
                  ACTIVE.put(player.method_5667(), var8);
                  girl.beginNovelScene(player, var6);
                  byte var9 = var7.takeDirectorPose();
                  if (var9 != NovelPose.NONE.id()) {
                     girl.setNovelPose(var9);
                  }

                  send(player, girl, var8, "", List.of(), true, var7.takeQueuedExclusiveScene());
                  ask(player, girl, var8, "Start the scene with a warm, in-character opening.", false);
               } else {
                  player.method_7353(class_2561.method_43471("bonfie.novel.unavailable"), true);
               }
            } else {
               player.method_7353(class_2561.method_43471("bonfie.novel.ai_required"), true);
            }
         }
      }
   }

   public static void reply(class_3222 player, GirlEntity girl, int choice, String custom) {
      ED var4 = ACTIVE.get(player.method_5667());
      if (var4 != null && var4.girlId.equals(girl.method_5667()) && !var4.waiting) {
         String var5;
         if (choice >= 0) {
            if (choice >= var4.choices.size()) {
               return;
            }

            var5 = var4.choices.get(choice);
         } else {
            var5 = p.sanitize(custom, 400);
         }

         if (var5 != null && !var5.isBlank()) {
            var4.nextInitiativeAt = player.method_37908().method_8510() + initiativeDelay(girl.getRelationship().getNovel());
            ask(player, girl, var4, var5, true);
         }
      }
   }

   public static void end(class_3222 player, GirlEntity expectedGirl) {
      ED var2 = ACTIVE.get(player.method_5667());
      if (var2 != null && var2.girlId.equals(expectedGirl.method_5667())) {
         end(player);
      }
   }

   private static void ask(
      class_3222 player, GirlEntity girl, ED session, String question, boolean rememberPlayerLine, String memoryFocus, class_2561 memoryCard
   ) {
      u var7 = u.get();
      MinecraftServer var8 = player.method_5682();
      if (var8 == null) {
         end(player);
      } else {
         List var9 = session.history();
         if (rememberPlayerLine) {
            session.remember(true, question);
            girl.getRelationship().getNovel().countMessage();
         }

         session.waiting = true;
         session.countCurrentPair = rememberPlayerLine;
         long var10 = ++session.requestId;
         send(player, girl, session, "", List.of(), true, "", memoryCard);
         EG var12 = girl.getRelationship().getNovel();
         String var13 = Ez.build(var7, player, girl, rememberPlayerLine && var12.willSummarizeAfterNextPair(), memoryFocus);
         s.askWithFailover(var7.chainFor(player.method_5667()), var7, var13, var9, question, m.NONE, C.CHAT)
            .whenComplete((raw, error) -> var8.execute(() -> finish(player, girl, session, var10, raw, error)));
      }
   }

   private static String applyRelationshipChange(GirlEntity girl, EA reply) {
      if (reply.moodDelta > 0) {
         Ed.onPositiveInteraction(girl, reply.moodDelta);
         girl.setMoodReason(MoodReason.TOGETHER);
      } else if (reply.moodDelta < 0) {
         Ed.decayMood(girl, -reply.moodDelta);
         girl.setMoodReason(MoodReason.REFUSED);
      }

      if (reply.affectionDelta > 0.0F) {
         girl.getRelationship().addRoutine("talk", reply.affectionDelta, 12000);
      } else if (reply.affectionDelta < 0.0F) {
         Ed.decayAffection(girl, -reply.affectionDelta);
      }

      EG var2 = girl.getRelationship().getNovel();
      var2.addTrust(reply.trustDelta);
      var2.addLove(reply.loveDelta, girl.getAffection());
      return var2.unlockExclusiveScene();
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(EE::tick);
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> end(handler.field_14140));
      ServerPlayNetworking.registerGlobalReceiver(SELECT_GIFT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         server.execute(() -> {
            if (player.method_37908().method_8469(var5) instanceof GirlEntity var3) {
               gift(player, var3, var6);
            }
         });
      });
   }

   private static void send(class_3222 player, GirlEntity girl, ED session, String line, List<String> choices, boolean waiting, String sceneId) {
      send(player, girl, session, line, choices, waiting, sceneId, class_2561.method_43473());
   }

   private static long initiativeDelay(EG novel) {
      return switch (novel.getInitiative()) {
         case 0 -> 1600L;
         case 2 -> 600L;
         default -> 1000L;
      };
   }

   public static void gift(class_3222 player, GirlEntity girl) {
      gift(player, girl, player.method_31548().field_7545);
   }
}
