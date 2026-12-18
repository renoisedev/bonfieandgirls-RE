package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1308;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_8111;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.server.MinecraftServer;

public final class yZ {
   public static final int INPUT_LEASE_TICKS = 10;
   public static final class_2960 INPUT = new class_2960("bonfie", "nyx_breath_held");
   public static final int COOLDOWN_TICKS = 200;
   private static final Map<UUID, yY> CHANNELS = new HashMap<>();
   private static final int WINDUP_TICKS = 12;
   private static final int PULSE_TICKS = 10;
   public static final int MAX_HELD_TICKS = 160;
   private static final double RANGE = 16.0;

   private static boolean owned(xY girl, class_3222 owner) {
      return FD.isNyx(girl)
         && yQ.owns(girl, owner)
         && !girl.isAwaitingBoot()
         && !girl.isHeldStill()
         && !girl.isCarryingInArms()
         && !Gn.active(girl)
         && !GW.active(girl)
         && !rV.playing(girl)
         && !Bn.playing(girl);
   }

   public static void held(xY girl, class_3222 owner, boolean pressed) {
      yY var3 = CHANNELS.get(girl.method_5667());
      if (!pressed) {
         if (var3 != null && var3.held && var3.owner.equals(owner.method_5667())) {
            finish(var3, ((class_3218)girl.method_37908()).method_8503().method_30002().method_8510());
         }
      } else if (owned(girl, owner) && owner.method_5854() == girl && girl.method_5642() == owner) {
         long var4 = ((class_3218)girl.method_37908()).method_8503().method_30002().method_8510();
         if (var3 == null) {
            begin(girl, owner, riderDirection(girl, owner), null, true);
         } else if (var3.held && var3.owner.equals(owner.method_5667())) {
            var3.lastInput = var4;
         }
      }
   }

   private static void face(yY channel) {
      xY var1 = channel.girl;
      if (var1.hasRider()) {
         var1.setNyxBreathAim(channel.direction);
      } else {
         float var2 = (float)Math.toDegrees(Math.atan2(-channel.direction.field_1352, channel.direction.field_1350));
         var1.method_36456(class_3532.method_15388(var1.method_36454(), var2, 24.0F));
         var1.method_5636(var1.method_36454());
         if (channel.target != null && ((class_3218)var1.method_37908()).method_14190(channel.target) instanceof class_1308 var3) {
            channel.direction = var3.method_5829().method_1005().method_1020(mouth(var1)).method_1029();
            var2 = (float)Math.toDegrees(Math.atan2(-channel.direction.field_1352, channel.direction.field_1350));
         }

         float var5 = (float)(-Math.toDegrees(Math.asin(class_3532.method_15350(channel.direction.field_1351, -1.0, 1.0))));
         var1.setNyxBreathAim(channel.direction);
         var1.method_5847(var2);
         var1.method_36457(var5);
         var1.method_5988().method_19615(var1.method_33571().method_1019(channel.direction.method_1021(16.0)));
      }
   }

   private yZ() {
   }

   private static class_243 riderDirection(xY girl, class_3222 owner) {
      class_243 var2 = owner.method_33571();
      class_243 var3 = owner.method_5828(1.0F).method_1029();
      class_243 var4 = var2.method_1019(var3.method_1021(32.0));
      class_3218 var5 = (class_3218)girl.method_37908();
      class_3965 var6 = var5.method_17742(new class_3959(var2, var4, class_3960.field_17558, class_242.field_1348, owner));
      double var7 = var6.method_17783() == class_240.field_1333 ? 32.0 : var2.method_1022(var6.method_17784());
      class_243 var9 = var2.method_1019(var3.method_1021(var7));

      for (class_1308 var11 : var5.method_8390(
         class_1308.class, owner.method_5829().method_18804(var3.method_1021(var7)).method_1014(2.0), mob -> enemy(mob, girl, owner)
      )) {
         Optional var12 = var11.method_5829().method_1014(0.1).method_992(var2, var9);
         if (var12.isPresent() && ((class_243)var12.get()).method_1025(var2) < var9.method_1025(var2)) {
            var9 = (class_243)var12.get();
         }
      }

      return var9.method_1020(mouth(girl)).method_1029();
   }

   private static boolean validDirection(class_243 direction) {
      return direction != null && Double.isFinite(direction.method_1027()) && direction.method_1027() >= 0.01;
   }

   public static boolean begin(xY girl, class_3222 owner, class_243 direction, class_1308 target, boolean held) {
      if (owned(girl, owner)
         && validDirection(direction)
         && !active(girl)
         && (!girl.method_5782() || girl.method_5626(owner))
         && (girl.hasRider() || girl.canPerformMobAbility("nyx_breath"))) {
         if (!held || owner.method_5854() == girl && girl.method_5642() == owner) {
            if (!held && girl.hasRider()) {
               return false;
            } else if (!held && !girl.prepareCombatPose()) {
               return false;
            } else {
               long var5 = ((class_3218)girl.method_37908()).method_8503().method_30002().method_8510();
               if (girl.mobGirlsState().readyAt("nyx_breath") > var5) {
                  return false;
               } else {
                  int var7 = held ? 160 : 60 + girl.method_6051().method_43048(101);
                  yY var8 = new yY(girl, owner, target, direction, held, var5, var7);
                  CHANNELS.put(girl.method_5667(), var8);
                  girl.mobGirlsState().cooldown("nyx_breath", var8.until, 10);
                  girl.setNyxBreathState(true, girl.method_37908().method_8510() + (held ? 0 : 12), var8.direction);
                  if (!girl.hasRider()) {
                     girl.requestActionForced("nyx_breath");
                  }

                  face(var8);
                  girl.method_37908().method_8396(null, girl.method_24515(), class_3417.field_14671, class_3419.field_15254, 1.2F, 0.85F);
                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void finish(yY channel, long now) {
      if (CHANNELS.remove(channel.girl.method_5667(), channel)) {
         channel.girl.mobGirlsState().cooldown("nyx_breath", now, 10);
         channel.girl.setNyxBreathState(false, 0L, class_243.field_1353);
      }
   }

   public static boolean active(xY girl) {
      return CHANNELS.containsKey(girl.method_5667());
   }

   private static boolean enemy(class_1308 target, xY girl, class_3222 owner) {
      return xx.canDamage(girl, target);
   }

   public static void forget(xY girl) {
      yY var1 = CHANNELS.get(girl.method_5667());
      if (var1 != null) {
         finish(var1, ((class_3218)girl.method_37908()).method_8503().method_30002().method_8510());
      }
   }

   static class_243 mouth(xY girl) {
      return !girl.hasRider() && girl.isNyxBreathing()
         ? za.mouth(girl.method_19538(), girl.field_6283, girl.nyxBreathAim(), girl.nyxBreathAnimationTick(0.0))
         : FD.mouthPosition(girl, girl.method_37908().method_8510());
   }

   public static void clear() {
      CHANNELS.clear();
   }

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(INPUT, (server, player, handler, buffer, response) -> {
         boolean var5 = buffer.readBoolean();
         server.execute(() -> {
            if (player.method_5854() instanceof xY var2 && FD.isNyx(var2)) {
               held(var2, player, var5);
            }
         });
      });
   }

   public static void tickAll(MinecraftServer server, long now) {
      for (yY var4 : List.copyOf(CHANNELS.values())) {
         xY var5 = var4.girl;
         class_3222 var6 = server.method_3760().method_14602(var4.owner);
         if (owned(var5, var6)
            && now < var4.until
            && (var5.hasRider() || var5.isCombatPoseReady())
            && (var4.held || !var5.hasRider())
            && (!var4.held || var6.method_5854() == var5 && var5.method_5642() == var6 && now - var4.lastInput <= 10L)) {
            class_3218 var7 = (class_3218)var5.method_37908();
            if (var4.held) {
               var4.direction = riderDirection(var5, var6);
            } else if (var4.target != null) {
               if (!(var7.method_14190(var4.target) instanceof class_1308 var9)
                  || !enemy(var9, var5, var6)
                  || var5.method_5858(var9) > 1024.0
                  || !var5.method_6057(var9)) {
                  finish(var4, now);
                  continue;
               }

               var4.direction = var9.method_5829().method_1005().method_1020(mouth(var5)).method_1029();
            }

            face(var4);
            if (now >= var4.emitAt) {
               class_243 var26 = mouth(var5);
               class_243 var27 = var26.method_1019(var4.direction.method_1021(16.0));
               class_3965 var10 = var7.method_17742(new class_3959(var26, var27, class_3960.field_17558, class_242.field_1348, var5));
               if (var10.method_17783() != class_240.field_1333) {
                  var27 = var10.method_17784();
               }

               double var11 = var26.method_1022(var27);
               if ((now & 1L) == 0L) {
                  yQ.breathRibbon(var7, var26, var4.direction, Math.min(var11, (now - var4.emitAt + 1L) * 2.0), now - var4.start);
               }

               if (now >= var4.nextPulse) {
                  var4.nextPulse = now + 10L;

                  for (class_1308 var14 : var7.method_8390(class_1308.class, new class_238(var26, var27).method_1014(3.5), mob -> enemy(mob, var5, var6))
                     .stream()
                     .limit(24L)
                     .toList()) {
                     class_238 var15 = var14.method_5829();
                     class_243 var16 = var15.method_1005();
                     double var17 = var16.method_1020(var26).method_1026(var4.direction);
                     double var19 = 0.5
                        * (
                           Math.abs(var4.direction.field_1352) * (var15.field_1320 - var15.field_1323)
                              + Math.abs(var4.direction.field_1351) * (var15.field_1325 - var15.field_1322)
                              + Math.abs(var4.direction.field_1350) * (var15.field_1324 - var15.field_1321)
                        );
                     if (!(var17 + var19 < 0.0) && !(var17 - var19 > var11)) {
                        double var21 = class_3532.method_15350(var17, 0.0, var11);
                        class_243 var23 = var26.method_1019(var4.direction.method_1021(var21));
                        class_243 var24 = new class_243(
                           class_3532.method_15350(var23.field_1352, var15.field_1323, var15.field_1320),
                           class_3532.method_15350(var23.field_1351, var15.field_1322, var15.field_1325),
                           class_3532.method_15350(var23.field_1350, var15.field_1321, var15.field_1324)
                        );
                        if (!(var24.method_1025(var23) > Math.pow(0.65 + var21 * 0.12, 2.0))) {
                           class_3965 var25 = var7.method_17742(new class_3959(var26, var24, class_3960.field_17558, class_242.field_1348, var5));
                           if (var25.method_17783() == class_240.field_1333 || !(var25.method_17784().method_1025(var26) + 0.02 < var24.method_1025(var26))) {
                              var14.method_5643(var7.method_48963().method_48797(class_8111.field_42351, var5, var6), 10.0F);
                           }
                        }
                     }
                  }
               }

               if (now >= var4.nextCloud) {
                  var4.nextCloud = now + 20L;
                  yQ.cloud(var7, var5, var27.method_1031(0.0, 0.1, 0.0), 2.4F, now);
               }
            }
         } else {
            finish(var4, now);
         }
      }
   }
}
