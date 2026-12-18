package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_11;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1541;
import net.minecraft.class_1665;
import net.minecraft.class_1667;
import net.minecraft.class_1679;
import net.minecraft.class_1769;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2400;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_7923;
import net.minecraft.class_1665.class_1666;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.mixin.ProjectileStackAccess;

public final class xU {
   public static final int TAG_HINT_TICKS = 300;
   private static final Map<String, Long> READY = new HashMap<>();
   public static final int TAG_SEEK_TICKS = 1200;
   private static final Map<UUID, xT> ACTIVE = new HashMap<>();
   public static final double TAG_FOUND = 3.5;
   public static final class_2960 STATE = new class_2960("bonfie", "circus_state");
   public static final int TAG_HIDE_TICKS = 160;

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(xU::tick);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         ACTIVE.clear();
         READY.clear();
      });
      zg.register();
   }

   private static void say(xY girl, class_3222 player, String suffix) {
      girl.sayTo(player, key(girl, suffix));
   }

   public static boolean isPlayingTag(xY girl) {
      xT var1 = ACTIVE.get(girl.method_5667());
      return var1 != null && var1.kind == xS.TAG;
   }

   public static boolean holdsMovement(xY girl) {
      xT var1 = ACTIVE.get(girl.method_5667());
      return var1 != null && var1.kind != xS.CATCH;
   }

   public static class_2338 findHideSpot(xY girl, class_3222 player) {
      class_3218 var2 = (class_3218)girl.method_37908();
      class_243 var3 = player.method_33571();
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < 48 && var4.size() < 5; var5++) {
         double var6 = girl.method_6051().method_43058() * Math.PI * 2.0;
         double var8 = 6.0 + girl.method_6051().method_43058() * 8.0;
         int var10 = class_3532.method_15357(player.method_23317() + Math.cos(var6) * var8);
         int var11 = class_3532.method_15357(player.method_23321() + Math.sin(var6) * var8);
         if (var2.method_8393(var10 >> 4, var11 >> 4)) {
            class_2338 var12 = null;

            for (int var16 : new int[]{0, 1, -1, 2, -2, 3, -3}) {
               class_2338 var17 = new class_2338(var10, class_3532.method_15357(player.method_23318()) + var16, var11);
               if (var2.method_8316(var17).method_15769()
                  && xq.canStandAt(girl, var17)
                  && var2.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(class_243.method_24955(var17)))) {
                  var12 = var17;
                  break;
               }
            }

            if (var12 != null) {
               class_243 var20 = class_243.method_24955(var12);
               if (!visible(var2, player, var3, var20.method_1031(0.0, girl.method_17682() * 0.9, 0.0))
                  && !visible(var2, player, var3, var20.method_1031(0.0, girl.method_17682() * 0.5, 0.0))) {
                  var4.add(var12);
               }
            }
         }
      }

      for (class_2338 var19 : var4) {
         class_11 var7 = girl.method_5942().method_6348(var19, 0);
         if (var7 != null && var7.method_21655() && var7.method_38() <= 48) {
            return var19;
         }
      }

      return null;
   }

   private static void finish(xT s, class_3222 player, String outcome, boolean won, long now) {
      if (ACTIVE.remove(s.girl.method_5667()) == s) {
         if (s.kind == xS.TAG) {
            s.girl.method_5942().method_6340();
         }

         say(s.girl, player, outcome);
         if (won) {
            Ed.onPositiveInteraction(s.girl, 5.0F);
            s.girl.triggerPetFace(65);
         }

         send(player, s.girl, null, now);
      }
   }

   private static void mirror(xT s, class_3222 player, long now) {
      if (now >= s.next) {
         boolean var4 = s.cue == 0
            ? player.method_5715() && !s.sneaking
            : (
               s.cue == 1
                  ? player.method_23318() - s.origin.field_1351 > 0.35 && !player.method_24828()
                  : Math.abs(class_3532.method_15393(player.method_36454() - s.yaw)) >= 90.0F
            );
         s.sneaking = player.method_5715();
         if (var4) {
            if (++s.successes == 3) {
               finish(s, player, "mirror.win", true, now);
            } else {
               s.cue = (s.cue + 1 + s.girl.method_6051().method_43048(2)) % 3;
               s.yaw = player.method_36454();
               s.next = now + 30L;
               say(s.girl, player, s.cue + "");
               s.girl.requestActionForced(s.cue == 0 ? "nod_smile" : (s.cue == 1 ? "wave" : "head_tilt_left"));
               send(player, s.girl, s, now);
            }
         }
      }
   }

   public static class_2338 hideRunSpot(xY girl) {
      xT var1 = ACTIVE.get(girl.method_5667());
      return var1 != null && var1.kind == xS.TAG && var1.phase == 0 ? var1.spot : null;
   }

   private xU() {
   }

   private static String key(xY girl, String suffix) {
      return girl.girlAssetId() + suffix;
   }

   private static void ready(xY girl, String action, long now, int seconds) {
      READY.put(girl.method_5667() + action, now + seconds * 20L);
   }

   private static void tickHide(xT s, class_3222 player, long now) {
      xY var4 = s.girl;
      if (s.phase == 0) {
         if (now >= s.next) {
            s.phase = 1;
            s.next = now + 300L;
            s.hintDistance = Math.sqrt(var4.method_5858(player));
            var4.method_5942().method_6340();
            say(var4, player, "tag.go");
         }
      } else {
         double var5 = Math.sqrt(var4.method_5858(player));
         s.cue = var5 < 5.0 ? 3 : (var5 < 9.0 ? 2 : (var5 < 15.0 ? 1 : 0));
         if (!(var5 <= 1.8) && (!(var5 <= 3.5) || !player.method_6057(var4))) {
            if (now >= s.next) {
               var4.method_37908().method_8396(null, var4.method_24515(), class_3417.field_14693, class_3419.field_15254, 1.2F, 1.5F);
               ((class_3218)var4.method_37908())
                  .method_14199(
                     class_2398.field_11224, var4.method_23317(), var4.method_23318() + var4.method_17682() + 0.3, var4.method_23321(), 3, 0.3, 0.1, 0.3, 1.0
                  );
               boolean var7 = var5 < s.hintDistance - 1.0 || var5 < 6.0;
               String[] var8 = var7 ? new String[]{"tag.warm.1", "tag.warm.2", "tag.warm.3"} : new String[]{"tag.cold.1", "tag.cold.2", "tag.cold.3"};
               say(var4, player, var8[var4.method_6051().method_43048(3)]);
               s.hintDistance = var5;
               s.next = now + 300L;
            }
         } else {
            var4.method_6092(new class_1293(class_1294.field_5912, 40, 0, false, false));
            var4.requestActionForced("laugh");
            finish(s, player, "tag.win", true, now);
         }
      }
   }

   static void sendRaw(class_3222 player, xY girl, String kind, int elapsed, int remaining, int phase, int successes, int cue, int next) {
      class_2540 var9 = PacketByteBufs.create();
      var9.writeInt(girl.method_5628());
      var9.method_10814(kind);
      var9.writeInt(elapsed);
      var9.writeInt(remaining);
      var9.writeInt(phase);
      var9.writeInt(-1);
      var9.writeInt(-1);
      var9.writeInt(-1);
      var9.writeInt(successes);
      var9.writeInt(cue);
      var9.writeInt(next);
      ServerPlayNetworking.send(player, STATE, var9);
   }

   private static void send(class_3222 player, xY girl, xT s, long now) {
      class_2540 var5 = PacketByteBufs.create();
      var5.writeInt(girl.method_5628());
      var5.method_10814(s == null ? "none" : s.kind.name().toLowerCase(Locale.ROOT));
      var5.writeInt(s == null ? 0 : (int)(now - s.start));
      var5.writeInt(s == null ? 0 : (int)Math.max(0L, s.end - now));
      var5.writeInt(s == null ? 0 : s.phase);
      var5.writeInt(s != null && s.kind == xS.CUPS && s.phase == 0 ? s.secret : -1);
      int[] var6 = s != null && s.kind == xS.CUPS && s.phase >= 1 && s.phase <= 4 ? s.swaps[s.phase - 1] : new int[]{-1, -1};
      var5.writeInt(var6[0]);
      var5.writeInt(var6[1]);
      var5.writeInt(s == null ? 0 : s.successes);
      var5.writeInt(s == null ? 0 : s.cue);
      var5.writeInt(s == null ? 0 : (int)(s.next - now));
      ServerPlayNetworking.send(player, STATE, var5);
      if (s != null) {
         s.lastSent = now;
      }
   }

   public static void cancel(GirlEntity girl) {
      if (!girl.method_37908().field_9236) {
         xT var1 = ACTIVE.remove(girl.method_5667());
         if (var1 != null) {
            if (var1.kind == xS.TAG) {
               girl.method_5942().method_6340();
            }

            if (girl.method_5682() != null) {
               class_3222 var2 = girl.method_5682().method_3760().method_14602(var1.owner);
               if (var2 != null) {
                  send(var2, var1.girl, null, girl.method_5682().method_30002().method_8510());
               }
            }
         }
      }
   }

   private static boolean visible(class_3218 world, class_3222 player, class_243 from, class_243 to) {
      return world.method_17742(new class_3959(from, to, class_3960.field_23142, class_242.field_1348, player)).method_17783() != class_240.field_1332;
   }

   private static void sound(xY girl, class_3414 sound, float pitch) {
      girl.method_37908().method_8396(null, girl.method_24515(), sound, class_3419.field_15254, 0.6F, pitch);
   }

   private static void updateCups(xT s, long now) {
      for (int var3 = now - s.start < 60L ? 0 : Math.min(5, 1 + (int)(now - s.start - 60L) / 20); s.phase < var3; s.phase++) {
         if (s.phase >= 1 && s.phase <= 4) {
            int[] var4 = s.swaps[s.phase - 1];
            if (s.secret == var4[0]) {
               s.secret = var4[1];
            } else if (s.secret == var4[1]) {
               s.secret = var4[0];
            }
         }
      }
   }

   private static void tick(MinecraftServer server) {
      long var1 = server.method_30002().method_8510();

      for (xT var4 : new ArrayList<>(ACTIVE.values())) {
         class_3222 var5 = server.method_3760().method_14602(var4.owner);
         xY var6 = var4.girl;
         if (var5 == null
            || !var5.method_5805()
            || !var6.method_5805()
            || var6.method_31481()
            || !var6.method_6171(var5)
            || !var6.getVariant().isAvailable()
            || var6.isPoweredOff()
            || var6.method_6113()
            || var6.isHeldStill()
            || var6.method_5765()
            || var6.method_5968() != null
            || var6.method_37908() != var5.method_37908()) {
            cancel(var6);
         } else if (var6.method_5858(var5) > (var4.kind == xS.TAG ? 2304 : 400)) {
            if (var4.kind == xS.TAG) {
               finish(var4, var5, "tag.far", false, var1);
            } else {
               cancel(var6);
            }
         } else if (var1 >= var4.end) {
            if (var4.kind == xS.TAG) {
               var6.method_6092(new class_1293(class_1294.field_5912, 120, 0, false, false));
            }

            finish(
               var4,
               var5,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".timeout">(var4.kind.name().toLowerCase(Locale.ROOT)),
               false,
               var1
            );
         } else {
            switch (var4.kind) {
               case CUPS:
                  updateCups(var4, var1);
                  break;
               case CATCH:
                  if (var1 % 2L == 0L) {
                     catchArrow(var4, var5, var1);
                  }
                  break;
               case REST:
                  if (var5.method_5707(var4.origin) > 0.09 || var5.method_6032() < var4.health || var6.method_5968() != null) {
                     finish(var4, var5, "rest.interrupted", false, var1);
                  } else if (var1 - var4.start >= 600L) {
                     var5.method_14248().method_15023(var5, class_3468.field_15419.method_14956(class_3468.field_15429), 0);
                     finish(var4, var5, "rest.done", true, var1);
                  }
                  break;
               case MIRROR:
                  mirror(var4, var5, var1);
                  break;
               case TAG:
                  tickHide(var4, var5, var1);
                  break;
               case METER:
                  if (var1 > var4.next + 5L) {
                     finish(var4, var5, "meter.miss", false, var1);
                  } else if (var1 >= var4.start + 40L && var1 <= var4.start + 140L && (var1 - var4.start - 40L) % 20L == 0L) {
                     sound(var6, (class_3414)class_3417.field_15204.comp_349(), 1.3F);
                  }
            }

            if (ACTIVE.containsKey(var6.method_5667()) && var1 - var4.lastSent >= 5L) {
               send(var5, var6, var4, var1);
            }
         }
      }

      if (var1 % 200L == 0L) {
         READY.entrySet().removeIf(entry -> entry.getValue() < var1);
      }
   }

   private static void cloth(xY girl, class_3222 player, long now) {
      class_1799 var4 = class_1799.field_8037;
      class_1799 var5 = class_1799.field_8037;

      for (int var6 = 0; var6 < player.method_31548().method_5439(); var6++) {
         class_1799 var7 = player.method_31548().method_5438(var6);
         if (var4.method_7960() && var7.method_31574(class_1802.field_19044)) {
            var4 = var7;
         }

         if (var5.method_7960() && var7.method_7909() instanceof class_1769) {
            var5 = var7;
         }
      }

      if (!var4.method_7960() && !var5.method_7960()) {
         String var8 = ((class_1769)var5.method_7909()).method_7802().method_7792();
         class_1799 var9 = new class_1799(
            (class_1935)class_7923.field_41178
               .method_10223(new class_2960("minecraft", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wool">(var8)))
         );
         if (!player.method_7337()) {
            var4.method_7934(1);
            var5.method_7934(1);
         }

         if (!player.method_31548().method_7394(var9)) {
            player.method_7328(var9, false);
         }

         ready(girl, "cloth", now, 45);
         particles(girl, class_2398.field_29642, 16);
         girl.requestActionForced("gift_soft");
         say(girl, player, "cloth.done");
      } else {
         say(girl, player, "cloth.need");
      }
   }

   private static void fuse(xY girl, class_3222 player, long now) {
      class_3218 var4 = (class_3218)girl.method_37908();
      int var5 = 0;

      for (class_1541 var7 : var4.method_8390(class_1541.class, girl.method_5829().method_1014(5.0), t -> t.method_5805())) {
         if (!(var7.method_6970() instanceof class_3222 var8 && !var8.method_5667().equals(player.method_5667())) && var7.method_6969() <= 100 && var5 != 3) {
            var7.method_6967(var7.method_6969() + 80);
            var5++;
            var4.method_14199(class_2398.field_29643, var7.method_23317(), var7.method_23318() + 0.5, var7.method_23321(), 12, 0.3, 0.3, 0.3, 0.01);
         }
      }

      if (var5 == 0) {
         say(girl, player, "fuse.none");
      } else {
         ready(girl, "fuse", now, 90);
         girl.sayTo(player, class_2561.method_43469(key(girl, "fuse.done"), new Object[]{var5}));
         sound(girl, class_3417.field_15102, 1.2F);
      }
   }

   public static boolean isPerformer(GirlEntity girl) {
      return girl instanceof xY var1 && (var1.getVariant() == CompanionVariant.SAMMY || var1.getVariant() == CompanionVariant.POPPI);
   }

   private static void spring(xY girl, class_3222 player, long now) {
      class_3218 var4 = (class_3218)girl.method_37908();
      if (player.method_24828()
         && !player.method_5765()
         && !player.method_5799()
         && !player.method_5771()
         && var4.method_8587(player, player.method_5829().method_1012(0.0, 2.5, 0.0))) {
         class_243 var5 = player.method_18798();
         player.method_18800(var5.field_1352, 0.82, var5.field_1350);
         player.field_6037 = true;
         player.method_6092(new class_1293(class_1294.field_5906, 100, 0, false, true, true));
         ready(girl, "spring", now, 45);
         sound(girl, class_3417.field_14919, 1.4F);
         particles(girl, class_2398.field_11204, 14);
         say(girl, player, "spring.done");
      } else {
         say(girl, player, "spring.space");
      }
   }

   private static void particles(xY girl, class_2400 particle, int count) {
      ((class_3218)girl.method_37908())
         .method_14199(particle, girl.method_23317(), girl.method_23318() + 1.5, girl.method_23321(), count, 0.35, 0.4, 0.35, 0.02);
   }

   public static void request(xY girl, class_3222 player, String action) {
      String var3 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(girl.girlAssetId());
      if (isPerformer(girl)
         && girl.method_6171(player)
         && girl.getVariant().isAvailable()
         && action.startsWith(var3)
         && girl.method_37908() == player.method_37908()) {
         Object var4 = action.substring(var3.length());
         long var5 = player.method_5682().method_30002().method_8510();
         if (var4.equals("state")) {
            send(player, girl, ACTIVE.get(girl.method_5667()), var5);
         } else if (var4.equals("cancel")) {
            cancel(girl);
            say(girl, player, "cancel");
         } else if (var4.startsWith("remote")) {
            zg.handle(girl, player, var4.substring(6), var5);
         } else if (!girl.isPoweredOff()
            && !girl.method_6113()
            && !girl.isHeldStill()
            && !girl.method_5765()
            && girl.method_5968() == null
            && !(girl.method_5858(player) > 144.0)) {
            xT var7 = ACTIVE.get(girl.method_5667());
            if (var4.startsWith("pick_")) {
               if (var7 != null && var7.kind == xS.CUPS && var7.owner.equals(player.method_5667())) {
                  int var15;
                  try {
                     var15 = Integer.parseInt(var4.substring(5));
                  } catch (NumberFormatException var13) {
                     return;
                  }

                  updateCups(var7, var5);
                  if (var15 >= 0 && var15 <= 2) {
                     if (var7.phase != 5) {
                        say(girl, player, "cups.early");
                     } else {
                        finish(var7, player, var15 == var7.secret ? "cups.win" : "cups.lose", var15 == var7.secret, var5);
                     }
                  }
               }
            } else if (var4.equals("tap")) {
               if (var7 != null && var7.kind == xS.METER && var7.owner.equals(player.method_5667())) {
                  if (Math.abs(var5 - var7.next) > 5L) {
                     finish(var7, player, "meter.miss", false, var5);
                  } else {
                     var7.successes++;
                     var7.next += 20L;
                     sound(girl, (class_3414)class_3417.field_15204.comp_349(), 1.0F + 0.1F * var7.successes);
                     if (var7.successes == 6) {
                        finish(var7, player, "meter.win", true, var5);
                     } else {
                        send(player, girl, var7, var5);
                     }
                  }
               }
            } else if (var7 != null) {
               say(girl, player, "active");
               send(player, girl, var7, var5);
            } else {
               Set var8 = girl.getVariant() == CompanionVariant.SAMMY
                  ? Set.of("cups", "catch", "cloth", "rest", "mirror")
                  : Set.of("spring", "fuse", "tag", "meter");
               if (var8.contains(var4)) {
                  long var9 = READY.getOrDefault(girl.method_5667() + var4, 0L) - var5;
                  if (var9 > 0L) {
                     girl.sayTo(player, class_2561.method_43469(key(girl, "wait"), new Object[]{(var9 + 19L) / 20L}));
                  } else if (var4.equals("cloth")) {
                     cloth(girl, player, var5);
                  } else if (var4.equals("spring")) {
                     spring(girl, player, var5);
                  } else if (var4.equals("fuse")) {
                     fuse(girl, player, var5);
                  } else {
                     class_2338 var11 = null;
                     if (var4.equals("tag")) {
                        var11 = findHideSpot(girl, player);
                        if (var11 == null) {
                           say(girl, player, "tag.space");
                           return;
                        }
                     }

                     girl.cancelAllTasks();
                     xS var12 = xS.valueOf(var4.toUpperCase(Locale.ROOT));
                     var7 = new xT(girl, player, var12, var5, var12 == xS.REST ? 601 : (var12 == xS.CATCH ? 300 : (var12 == xS.TAG ? 1360 : 400)));
                     ACTIVE.put(girl.method_5667(), var7);
                     ready(girl, (String)var4, var5, 60);
                     say(girl, player, var4 + "");
                     if (var12 == xS.TAG) {
                        var7.spot = var11;
                        var7.next = var5 + 160L;
                        girl.clearMenuFocus(player);
                        player.method_6092(new class_1293(class_1294.field_5919, 170, 0, false, false, true));
                        sound(girl, class_3417.field_15091, 1.2F);
                     } else {
                        girl.requestActionForced(var12 == xS.REST ? "stretch" : "wave");
                     }

                     send(player, girl, var7, var5);
                  }
               }
            }
         } else {
            say(girl, player, "busy");
         }
      }
   }

   private static void catchArrow(xT s, class_3222 player, long now) {
      class_3218 var4 = (class_3218)s.girl.method_37908();

      for (class_1665 var6 : var4.method_8390(
         class_1665.class, player.method_5829().method_1014(4.0), a -> a.method_5805() && a.method_18798().method_1027() > 0.04
      )) {
         if (var6 instanceof class_1667 || var6 instanceof class_1679) {
            class_243 var7 = player.method_33571().method_1020(var6.method_19538());
            if (!(var6.method_18798().method_1026(var7) <= 0.0) && !(var7.method_1027() > 16.0)) {
               if (var6.field_7572 == class_1666.field_7593) {
                  class_1799 var8 = ((ProjectileStackAccess)var6).bonfie$projectileStack().method_7972();
                  if (!player.method_31548().method_7394(var8)) {
                     player.method_7328(var8, false);
                  }
               }

               var6.method_31472();
               particles(s.girl, class_2398.field_11205, 18);
               finish(s, player, "catch.done", true, now);
               return;
            }
         }
      }
   }
}
