package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_744;
import net.minecraft.class_746;
import ru.bonfiemod.scene.ContactGesture;

public final class cK {
   private static final double ARRIVE_DROP = 0.1;
   private static Boolean savedHudHidden;
   private static int girlId;
   private static int sinceStart;
   private static boolean fadeToBlack;
   private static class_746 frozen;
   private static class_744 savedInput;
   private static final float TURN_STEP = 9.0F;
   private static float walkEndYaw = Float.NaN;
   private static final int FADE = 10;
   private static boolean fadeHold;
   private static int dodgeSide;
   private static int ticksLeft;
   private static int kissClipStart;
   private static boolean walkDone;
   private static int fadeTicks;
   private static class_243 walkTarget;
   private static int fadeTotal;
   private static float anchorYaw;
   private static boolean kissScene;
   private static int dodgeTicks;
   private static final int DODGE_TICKS = 16;
   private static class_5498 savedPerspective;
   private static final double ARRIVE_RADIUS = 0.5;
   private static final double DODGE_ANGLE = 55.0;

   private static float yawToward(class_746 player, class_1297 girl) {
      double var2 = girl.method_23317() - player.method_23317();
      double var4 = girl.method_23321() - player.method_23321();
      return var2 * var2 + var4 * var4 < 1.0E-6 ? anchorYaw : (float)(class_3532.method_15349(var4, var2) * (180.0 / Math.PI)) - 90.0F;
   }

   private static void pinBody(class_746 player, float yaw) {
      player.field_6283 = yaw;
      player.field_6220 = yaw;
      player.field_6241 = yaw;
      player.field_6259 = yaw;
   }

   private static void tick(class_310 client) {
      if (fadeTotal > 0 && !fadeHold && ++fadeTicks >= fadeTotal) {
         if (fadeToBlack) {
            fadeHold = true;
         } else {
            fadeTotal = 0;
         }
      }

      if (ticksLeft > 0) {
         class_746 var1 = client.field_1724;
         if (var1 != null && var1 == frozen && client.field_1687 != null && dV.canStart(client)) {
            class_1297 var2 = client.field_1687.method_8469(girlId);
            if (var2 == null) {
               end();
            } else {
               if (walkTarget != null) {
                  tickWalk(var1);
               } else {
                  anchorYaw = yawToward(var1, var2);
                  pinBody(var1, anchorYaw);
               }

               sinceStart++;
               if (--ticksLeft <= 0) {
                  end();
               }
            }
         } else {
            end();
         }
      }
   }

   public static boolean isKissScene(class_1297 girl) {
      return ticksLeft > 0 && kissScene && girl != null && girl.method_5628() == girlId;
   }

   public static void fade(int duration, boolean toBlack) {
      fadeTotal = Math.max(1, duration);
      fadeTicks = 0;
      fadeToBlack = toBlack;
      fadeHold = false;
   }

   public static void extend(int duration) {
      if (ticksLeft > 0 && duration > 0) {
         ticksLeft = duration;
         if (kissScene) {
            kissClipStart = sinceStart;
         }
      }
   }

   private static void tickWalk(class_746 player) {
      tickDodge(player);
      double var1 = walkTarget.field_1352 - player.method_23317();
      double var3 = walkTarget.field_1350 - player.method_23321();
      double var5 = var1 * var1 + var3 * var3;
      boolean var7 = Math.abs(player.method_23318() - walkTarget.field_1351) <= 0.1;
      if (!walkDone && var7 && var5 <= 0.25) {
         walkDone = true;
      }

      float var8 = anchorYaw;
      if (walkDone) {
         if (!Float.isNaN(walkEndYaw)) {
            var8 = walkEndYaw;
         }
      } else if (var5 > 1.0E-6) {
         var8 = (float)(class_3532.method_15349(var3, var1) * (180.0 / Math.PI)) - 90.0F;
      }

      float var9 = class_3532.method_15393(var8 - anchorYaw);
      anchorYaw = anchorYaw + class_3532.method_15363(var9, -9.0F, 9.0F);
      pinBody(player, anchorYaw);
   }

   private static boolean roomToward(class_746 player, double dx, double dz) {
      return player.method_37908().method_8587(player, player.method_5829().method_989(dx, 0.55, dz));
   }

   public static void begin(int girlId, int duration, class_243 target, float endYaw) {
      begin(girlIdx, duration, target, endYaw, false);
   }

   public static void walkTo(class_243 target, float endYaw) {
      if (ticksLeft > 0) {
         walkTarget = target;
         walkEndYaw = endYaw;
         walkDone = false;
         dodgeTicks = 0;
         dodgeSide = 0;
         if (frozen != null && !(frozen.field_3913 instanceof cJ)) {
            frozen.field_3913 = new cJ();
         }
      }
   }

   public static boolean kissMouthOpen() {
      ContactGesture var0 = ContactGesture.KISS;
      int var1 = kissClipTick();
      return var1 >= var0.faceDelayTicks() && var1 < var0.faceDelayTicks() + var0.faceTicks();
   }

   public static void begin(int girlId, int duration, class_243 target) {
      begin(girlIdx, duration, target, Float.NaN);
   }

   private static void begin(int girlId, int duration, class_243 target, float endYaw, boolean fixedKiss) {
      class_310 var5 = class_310.method_1551();
      if (duration > 0 && dV.canStart(var5)) {
         walkEndYaw = endYaw;
         if (ticksLeft > 0) {
            end();
         }

         girlId = girlIdx;
         ticksLeft = duration;
         sinceStart = 0;
         kissScene = fixedKiss;
         kissClipStart = 0;
         savedPerspective = var5.field_1690.method_31044();
         var5.field_1690.method_31043(fixedKiss ? class_5498.field_26664 : class_5498.field_26665);
         savedHudHidden = var5.field_1690.field_1842;
         var5.field_1690.field_1842 = true;
         walkTarget = target;
         walkDone = false;
         dodgeTicks = 0;
         dodgeSide = 0;
         frozen = var5.field_1724;
         savedInput = frozen.field_3913;
         frozen.field_3913 = (class_744)(target == null ? new class_744() : new cJ());
         if (target != null) {
            float var6 = (float)(
                  class_3532.method_15349(target.field_1350 - frozen.method_23321(), target.field_1352 - frozen.method_23317()) * (180.0 / Math.PI)
               )
               - 90.0F;
            frozen.method_36456(var6);
            frozen.field_5982 = var6;
         }

         anchorYaw = frozen.method_36454();
         pinBody(frozen, anchorYaw);
         if (fixedKiss) {
            var5.method_1507(null);
         }
      }
   }

   public static boolean active() {
      return ticksLeft > 0;
   }

   public static void begin(int girlId, int duration) {
      begin(girlIdx, duration, null, Float.NaN, false);
   }

   public static void stop() {
      if (ticksLeft > 10) {
         ticksLeft = 10;
      }
   }

   private static double barProgress() {
      double var0 = Math.min(1.0, sinceStart / 10.0);
      double var2 = Math.min(1.0, ticksLeft / 10.0);
      return Math.min(var0, var2);
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(cK::tick);
      WorldRenderEvents.END.register((End)ctx -> drawOverlay());
   }

   private static void tickDodge(class_746 player) {
      if (dodgeTicks > 0) {
         dodgeTicks--;
      } else if (player.field_5976) {
         double var1 = walkTarget.field_1352 - player.method_23317();
         double var3 = walkTarget.field_1350 - player.method_23321();
         double var5 = Math.sqrt(var1 * var1 + var3 * var3);
         if (!(var5 < 1.0E-4)) {
            double var7 = -var3 / var5;
            double var9 = var1 / var5;
            boolean var11 = roomToward(player, var7, var9);
            boolean var12 = roomToward(player, -var7, -var9);
            if (var11 != var12) {
               dodgeSide = var11 ? 1 : -1;
            } else if (dodgeSide == 0) {
               dodgeSide = 1;
            }

            dodgeTicks = 16;
         }
      }
   }

   private static void drawOverlay() {
      float var0 = darkness();
      if (ticksLeft > 0 || cN.visible() || !(var0 <= 0.0F) || dQ.visible()) {
         class_310 var1 = class_310.method_1551();
         class_1041 var2 = var1.method_22683();
         int var3 = var2.method_4502();
         int var4 = ticksLeft <= 0 ? 0 : dT.barHeight(var3, barProgress());
         if (var4 > 0 || cL.visible() || cN.visible() || !(var0 <= 0.0F) || dQ.visible()) {
            dT.draw(var1, (ctx, width, screenHeight) -> {
               dT.bars(ctx, width, screenHeight, var4);
               if (var0 > 0.0F) {
                  int var6 = (int)(class_3532.method_15363(var0, 0.0F, 1.0F) * 255.0F);
                  ctx.method_25294(0, 0, width, screenHeight, var6 << 24);
               }

               cL.draw(ctx, var1, width, screenHeight - var4);
               cN.draw(ctx, var1, width, screenHeight - var4);
               dQ.draw(ctx, var1, width, screenHeight);
            });
         }
      }
   }

   public static int kissClipTick() {
      return sinceStart - kissClipStart;
   }

   private static float darkness() {
      if (fadeHold) {
         return 1.0F;
      } else if (fadeTotal <= 0) {
         return 0.0F;
      } else {
         float var0 = class_3532.method_15363((float)fadeTicks / fadeTotal, 0.0F, 1.0F);
         return fadeToBlack ? var0 : 1.0F - var0;
      }
   }

   private static void end() {
      class_310 var0 = class_310.method_1551();
      kissScene = false;
      kissClipStart = 0;
      if (savedPerspective != null) {
         var0.field_1690.method_31043(savedPerspective);
         savedPerspective = null;
      }

      if (savedHudHidden != null) {
         var0.field_1690.field_1842 = savedHudHidden;
         savedHudHidden = null;
      }

      if (frozen != null && savedInput != null) {
         frozen.field_3913 = savedInput;
      }

      frozen = null;
      savedInput = null;
      walkTarget = null;
      walkDone = false;
      walkEndYaw = Float.NaN;
      ticksLeft = 0;
      sinceStart = 0;
      fadeTotal = 0;
      fadeTicks = 0;
      fadeHold = false;
      cL.hide();
   }

   private cK() {
   }

   public static void begin(int girlId, int duration, boolean fixedKiss) {
      begin(girlIdx, duration, null, Float.NaN, fixedKiss);
   }
}
