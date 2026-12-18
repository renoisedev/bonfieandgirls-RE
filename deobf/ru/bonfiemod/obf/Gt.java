package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3532;

public final class Gt {
   public static final double TAIL_FACE_Y = 1.9;
   public static final double STANDING_FACE_Y = 2.42;
   public static final double BENT_FACE_Y = 2.2;
   public static final double KNEELING_FACE_Y = 1.78;
   private static final double SNAP_EPSILON = 0.08;

   private static void send(GirlEntity girl, class_3222 player, int duration, boolean extend) {
      send(girl.method_5628(), player, duration, extend, null, Float.NaN);
   }

   public static void beginAuthored(GirlEntity girl, class_3222 player, FV scene, int duration) {
      alignGirl(girl, player);
      class_243 var4 = girl.method_19538().method_1019(scene.offset(girl.method_43078()));
      float var5 = class_3532.method_15393(girl.method_43078() + 180.0F);
      float var6 = 0.0F;
      player.field_13987.method_14363(var4.field_1352, var4.field_1351, var4.field_1350, var5, var6);
      send(girl.method_5628(), player, duration, false, null, Float.NaN, scene == FV.KISS);
   }

   private static void alignGirl(GirlEntity girl, class_3222 player) {
      double var2 = player.method_23317() - girl.method_23317();
      double var4 = player.method_23321() - girl.method_23321();
      double var6 = Math.hypot(var2, var4);
      if (!(var6 < 1.0E-4)) {
         float var8 = (float)Math.toDegrees(class_3532.method_15349(-var2, var4));
         girl.method_36456(var8);
         girl.method_5636(var8);
         girl.method_5847(var8);
         girl.field_5982 = var8;
         girl.field_6220 = var8;
         girl.field_6259 = var8;
      }
   }

   public static void begin(GirlEntity girl, class_3222 player, double distance, double faceY, int duration, double side, double aimAt) {
      double var11 = player.method_23317() - girl.method_23317();
      double var13 = player.method_23321() - girl.method_23321();
      double var15 = Math.sqrt(var11 * var11 + var13 * var13);
      if (var15 < 1.0E-4) {
         double var17 = Math.toRadians(girl.method_43078());
         var11 = -Math.sin(var17);
         var13 = Math.cos(var17);
         var15 = 1.0;
      }

      double var48 = var11 / var15;
      double var19 = var13 / var15;
      double var21 = -var19;
      double var25 = girl.method_23317() + var48 * distance + var21 * side;
      double var27 = girl.method_23321() + var19 * distance + var48 * side;
      double var29 = girl.method_23317() + var48 * aimAt;
      double var31 = girl.method_23321() + var19 * aimAt;
      double var33 = var29 - var25;
      double var35 = var31 - var27;
      double var37 = Math.sqrt(var33 * var33 + var35 * var35);
      if (var37 < 1.0E-4) {
         var33 = -var48;
         var35 = -var19;
         var37 = 1.0;
      }

      float var39 = (float)(class_3532.method_15349(var35, var33) * (180.0 / Math.PI)) - 90.0F;
      double var40 = girl.method_23318() + faceY;
      float var42 = (float)(-Math.toDegrees(class_3532.method_15349(var40 - player.method_23320(), var37)));
      double var43 = var25 - player.method_23317();
      double var45 = var27 - player.method_23321();
      boolean var47 = var43 * var43 + var45 * var45 > 0.0064;
      player.field_13987.method_14363(var47 ? var25 : player.method_23317(), player.method_23318(), var47 ? var27 : player.method_23321(), var39, var42);
      send(girl, player, duration, false);
   }

   public static void send(int girlId, class_3222 player, int duration, boolean extend, class_243 walkTo, float endYaw) {
      send(girlId, player, duration, extend, walkTo, endYaw, false);
   }

   private Gt() {
   }

   private static void send(int girlId, class_3222 player, int duration, boolean extend, class_243 walkTo, float endYaw, boolean fixedKiss) {
      if (duration <= 0) {
         Gu.end(player);
      } else {
         Gu.begin(player, duration);
      }

      class_2540 var7 = PacketByteBufs.create();
      var7.writeInt(girlId);
      var7.writeInt(duration);
      var7.writeBoolean(extend);
      var7.writeBoolean(walkTo != null);
      if (walkTo != null) {
         var7.writeDouble(walkTo.field_1352);
         var7.writeDouble(walkTo.field_1351);
         var7.writeDouble(walkTo.field_1350);
         var7.writeFloat(endYaw);
      }

      var7.writeBoolean(fixedKiss);
      ServerPlayNetworking.send(player, Ev.CONTACT_CUTSCENE, var7);
   }

   public static void extend(GirlEntity girl, class_3222 player, int duration) {
      send(girl, player, duration, true);
   }

   public static void begin(GirlEntity girl, class_3222 player, double distance, double faceY, int duration) {
      begin(girl, player, distance, faceY, duration, 0.0, 0.0);
   }

   public static void send(int girlId, class_3222 player, int duration, boolean extend, class_243 walkTo) {
      send(girlId, player, duration, extend, walkTo, Float.NaN);
   }
}
