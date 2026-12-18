package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_5250;
import net.minecraft.class_744;
import net.minecraft.class_746;

public final class cZ {
   private static boolean steered;
   private static boolean manualLook;
   private static byte lastPhase;
   private static boolean exitSent;
   private static int spotIndex;
   private static int holdRefresh;
   private static boolean chooseHeld;
   private static boolean squishHeld;
   private static int girlId = -1;
   private static float steerPitch;
   private static float steerYaw;
   private static byte squishSpot = -1;
   private static cY wrapper;
   private static float lieYaw;
   private static float liePitch;
   private static class_744 original;
   private static final double WALK_SPEED = 0.6;

   public static void refreshPreparedInput(class_310 client) {
      class_746 var1 = client.field_1724;
      if (var1 != null && client.field_1687 != null && var1.method_37908() == client.field_1687) {
         GV var2 = du.state();
         if (var2 != null
            && var2.playerId() == var1.method_5628()
            && client.field_1687.method_8469(var2.girlId()) instanceof GirlEntity var3
            && GW.preparedLap(var2, var3) != null) {
            installInput(var1, var3);
         }
      }
   }

   public static void init() {
      ClientTickEvents.START_CLIENT_TICK.register(cZ::refreshPreparedInput);
      ClientTickEvents.END_CLIENT_TICK.register(cZ::tick);
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)client -> {
         GirlEntity var1 = girl(client);
         if (var1 != null && var1.getLapPhase() == 4 && tP.playerStrokes(var1.getLapKind())) {
            byte[] var2 = tP.spots(var1);

            for (int var3 = 0; var3 < Math.min(var2.length, client.field_1690.field_1852.length); var3++) {
               while (client.field_1690.field_1852[var3].method_1436()) {
                  spotIndex = var3;
               }
            }

            if (tP.squish(var1) && var2.length > 1) {
               boolean var4 = client.field_1755 == null && client.method_1569() && class_3675.method_15987(client.method_22683().method_4490(), 65);
               if (var4 && !chooseHeld) {
                  spotIndex = (Math.min(spotIndex, var2.length - 1) + 1) % var2.length;
               }

               chooseHeld = var4;
            }
         }
      });
      HudRenderCallback.EVENT
         .register(
            (HudRenderCallback)(context, delta) -> {
               class_310 var2 = class_310.method_1551();
               GirlEntity var3 = girl(var2);
               if (var3 != null && var3.getLapPhase() == 4 && !var2.field_1690.field_1842) {
                  class_5250 var4 = class_2561.method_43469("bonfie.lap_rest.hint", new Object[]{var2.field_1690.field_1832.method_16007()});
                  int var5 = var2.field_1772.method_27525(var4);
                  context.method_27535(var2.field_1772, var4, (context.method_51421() - var5) / 2, context.method_51443() - 72, -726537);
                  byte[] var6 = tP.spots(var3);
                  if (tP.squish(var3)) {
                     class_5250 var7 = class_2561.method_43471(
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.squish.spot.">(
                           tP.spotName(var3.getLapKind(), var6[Math.min(spotIndex, var6.length - 1)])
                        )
                     );
                     class_5250 var8 = class_2561.method_43469("bonfie.squish.stroke_hint", new Object[]{var2.field_1690.field_1903.method_16007(), var7});
                     int var9 = var2.field_1772.method_27525(var8);
                     context.method_27535(
                        var2.field_1772, var8, (context.method_51421() - var9) / 2, context.method_51443() - 84, tP.hisStroke(var3, delta) ? -7438439 : -726537
                     );
                     class_5250 var10 = class_2561.method_43469("bonfie.squish.spot_hint", new Object[]{class_2561.method_43470("A")});
                     int var11 = var2.field_1772.method_27525(var10);
                     context.method_27535(var2.field_1772, var10, (context.method_51421() - var11) / 2, context.method_51443() - 96, -3557162);
                  } else if (tP.thighs(var3)) {
                     class_5250 var12 = class_2561.method_43469("bonfie.thighs.stroke_hint", new Object[]{var2.field_1690.field_1903.method_16007()});
                     int var14 = var2.field_1772.method_27525(var12);
                     boolean var16 = tP.hisStroke(var3, delta) || tP.moment(var3, delta) != 0;
                     context.method_27535(var2.field_1772, var12, (context.method_51421() - var14) / 2, context.method_51443() - 84, var16 ? -7438439 : -726537);
                  } else if (tP.playerStrokes(var3.getLapKind()) && var6.length > 0) {
                     class_5250 var13 = class_2561.method_43471(
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.sit_together.spot.">(
                           tP.spotName(var3.getLapKind(), var6[Math.min(spotIndex, var6.length - 1)])
                        )
                     );
                     class_5250 var15 = class_2561.method_43469(
                        "bonfie.sit_together.stroke_hint", new Object[]{var2.field_1690.field_1903.method_16007(), var13}
                     );
                     int var17 = var2.field_1772.method_27525(var15);
                     context.method_27535(
                        var2.field_1772,
                        var15,
                        (context.method_51421() - var17) / 2,
                        context.method_51443() - 84,
                        tP.hisStroke(var3, delta) ? -7438439 : -726537
                     );
                     if (var6.length > 1) {
                        class_5250 var18 = class_2561.method_43469("bonfie.sit_together.spot_hint", new Object[]{var6.length + ""});
                        int var19 = var2.field_1772.method_27525(var18);
                        context.method_27535(var2.field_1772, var18, (context.method_51421() - var19) / 2, context.method_51443() - 96, -3557162);
                     }
                  }
               }
            }
         );
   }

   private static void tick(class_310 client) {
      class_746 var1 = client.field_1724;
      GirlEntity var2 = girl(client);
      if (var1 != null && var2 != null && var2.getLapPhase() != 6 && du.acceptsLapInput()) {
         installInput(var1, var2);
         byte var3 = var2.getLapPhase();
         if (var3 != lastPhase) {
            if (var3 == 3 || var3 == 5) {
               lieYaw = var1.method_36454();
               liePitch = var1.method_36455();
            }

            manualLook = false;
            steered = var3 == 3 || var3 == 5;
            steerYaw = var1.method_36454();
            steerPitch = var1.method_36455();
            lastPhase = var3;
            exitSent = false;
         }

         if ((var3 == 1 || var3 == 2) && original.field_3903 && !exitSent) {
            ClientPlayNetworking.send(Ev.LAP_EXIT, new class_2540(Unpooled.buffer()));
            exitSent = true;
         }

         if (var3 == 2) {
            class_243 var4 = tP.spot(var2);
            double var5 = Math.hypot(var4.field_1352 - var1.method_23317(), var4.field_1350 - var1.method_23321());
            if (var5 < 1.2) {
               float var7 = tP.playerYaw(var2);
               var1.field_6283 = class_3532.method_15388(var1.field_6283, var7, 18.0F);
               if (var2.getLapKind() != 0 && !lookFree(var1)) {
                  steerTo(var1, class_3532.method_15388(var1.method_36454(), var7, 9.0F), var1.method_36455());
               }
            }
         }

         if (var3 == 3) {
            steerToFace(var1, var2);
         }

         if (var3 == 5) {
            steerToHer(var1, var2);
         }

         if (tP.squish(var2)) {
            byte[] var8 = tP.spots(var2);
            byte var10 = var8[Math.min(spotIndex, var8.length - 1)];
            boolean var6 = var3 == 4
               && !exitSent
               && client.field_1755 == null
               && client.method_1569()
               && !original.field_3903
               && client.field_1690.field_1903.method_1434();
            if (var6 != squishHeld || var6 && (var10 != squishSpot || --holdRefresh <= 0)) {
               sendSquish(var10, var6);
               squishHeld = var6;
               squishSpot = var10;
               holdRefresh = 10;
            }
         }

         while (client.field_1690.field_1903.method_1436()) {
            byte[] var9 = tP.spots(var2);
            if (!tP.squish(var2) && var3 == 4 && tP.playerStrokes(var2.getLapKind()) && !tP.hisStroke(var2, 0.0F) && var9.length > 0) {
               class_2540 var11 = new class_2540(Unpooled.buffer());
               var11.writeByte(var9[Math.min(spotIndex, var9.length - 1)]);
               ClientPlayNetworking.send(Ev.LAP_STROKE, var11);
            }
         }
      } else {
         release(var1);
      }
   }

   private static void steerToHer(class_746 player, GirlEntity girl) {
      if (!lookFree(player)) {
         float var2 = class_3532.method_15363((tP.elapsed(girl, 0.0F) - 6.0F) / (tP.upTicks(girl) - 12.0F), 0.0F, 1.0F);
         float var3 = var2 * var2 * (3.0F - 2.0F * var2);
         class_243 var4 = girl.method_19538().method_1031(0.0, 1.2, 0.0);
         class_243 var5 = var4.method_1020(player.method_33571());
         float var6 = (float)Math.toDegrees(Math.atan2(-var5.field_1352, var5.field_1350));
         float var7 = (float)(-Math.toDegrees(Math.atan2(var5.field_1351, Math.hypot(var5.field_1352, var5.field_1350))));
         steerTo(player, lieYaw + class_3532.method_15393(var6 - lieYaw) * var3, liePitch + (var7 - liePitch) * var3);
      }
   }

   private static void sendSquish(byte spot, boolean held) {
      class_2540 var2 = new class_2540(Unpooled.buffer());
      var2.writeByte(spot);
      var2.writeBoolean(held);
      ClientPlayNetworking.send(Ev.LAP_SQUISH_HOLD, var2);
   }

   private static boolean lookFree(class_746 player) {
      if (manualLook) {
         return true;
      } else if (!steered
         || !(Math.abs(class_3532.method_15393(player.method_36454() - steerYaw)) > 0.01F) && !(Math.abs(player.method_36455() - steerPitch) > 0.01F)) {
         return false;
      } else {
         manualLook = true;
         return true;
      }
   }

   public static void prepareSwitch() {
      release(class_310.method_1551().field_1724);
   }

   private static void steerToFace(class_746 player, GirlEntity girl) {
      if (!lookFree(player)) {
         float var2 = tP.blackout(girl)
            ? class_3532.method_15363(tP.elapsed(girl, 0.0F) / 16.0F, 0.0F, 1.0F)
            : class_3532.method_15363((tP.elapsed(girl, 0.0F) - 8.0F) / (tP.downTicks(girl) - 16.0F), 0.0F, 1.0F);
         float var3 = var2 * var2 * (3.0F - 2.0F * var2);
         float[] var4 = tP.faceLocal(girl);
         float[] var5 = tP.headLocal(girl);
         class_243 var10000;
         if (tP.ownSit(girl) && girl.getLapKind() != 1 && girl.getLapKind() != 0) {
            var10000 = tP.toWorld(girl, var4[0], var4[1], var4[2]);
         } else {
            switch (girl.getLapKind()) {
               case 0:
                  var10000 = tP.toWorld(girl, var4[0] - 4.0, var4[1] - 1.5, var4[2]);
                  break;
               case 1:
               default:
                  var10000 = tP.toWorld(girl, var5[0] - 8.0, var5[1] - 13.0, var5[2] - 8.0);
                  break;
               case 2:
                  var10000 = tP.toWorld(girl, var5[0], var5[1] - 14.0, var5[2] - 9.0);
                  break;
               case 3:
                  var10000 = tP.toWorld(girl, var4[0], var4[1], var4[2]);
            }
         }

         class_243 var6 = var10000;
         class_243 var7 = tP.toWorld(girl, var5[0], var5[1] + 3.3, var5[2]);
         if (tP.thighs(girl)) {
            float[] var8 = ug.of(girl.rigId()).eye();
            var7 = tP.toWorld(girl, var8[0], var8[1], var8[2]);
            var6 = tP.toWorld(girl, var4[0], var4[1], var4[2]);
         } else if (tP.squish(girl)) {
            float[] var11 = uc.of(girl.rigId()).eye();
            var7 = tP.toWorld(girl, var11[0], var11[1], var11[2]);
            var6 = tP.toWorld(girl, var4[0], var4[1], var4[2]);
         }

         class_243 var12 = var6.method_1020(var7);
         float var9 = (float)Math.toDegrees(Math.atan2(-var12.field_1352, var12.field_1350));
         float var10 = (float)(-Math.toDegrees(Math.atan2(var12.field_1351, Math.hypot(var12.field_1352, var12.field_1350))));
         steerTo(player, lieYaw + class_3532.method_15393(var9 - lieYaw) * var3, liePitch + (var10 - liePitch) * var3);
      }
   }

   private cZ() {
   }

   private static void installInput(class_746 player, GirlEntity girl) {
      if (girl.method_5628() != girlId) {
         girlId = girl.method_5628();
         lastPhase = 0;
         exitSent = false;
      }

      if (player.field_3913 instanceof cY var2) {
         wrapper = var2;
         original = var2.inner;
      } else {
         original = player.field_3913;
         wrapper = new cY(original);
         player.field_3913 = wrapper;
      }

      wrapper.girl = girl;
   }

   private static void steerTo(class_746 player, float yaw, float pitch) {
      float var3 = player.method_36454();
      float var4 = player.method_36455();
      player.method_36456(yaw);
      player.method_36457(pitch);
      player.field_5982 = var3;
      player.field_6004 = var4;
      steerYaw = player.method_36454();
      steerPitch = player.method_36455();
      steered = true;
   }

   private static GirlEntity girl(class_310 client) {
      return client.field_1724 == null ? null : tP.partner(client.field_1724);
   }

   private static void release(class_746 player) {
      if (squishHeld && player != null) {
         sendSquish(squishSpot, false);
      }

      chooseHeld = false;
      squishHeld = false;
      squishSpot = -1;
      holdRefresh = 0;
      girlId = -1;
      if (player != null && player.field_3913 instanceof cY var1) {
         player.field_3913 = var1.inner;
      }

      wrapper = null;
      original = null;
   }
}
