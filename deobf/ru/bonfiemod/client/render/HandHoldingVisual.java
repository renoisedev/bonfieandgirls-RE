package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cT;
import ru.bonfiemod.obf.tL;

public final class HandHoldingVisual {
   private static final float TURN_SPEED = 18.0F;
   private static final float MAX_LAG = 20.0F;
   private static final Map<GirlEntity, HandHoldingVisual.Turn> TURNS = new WeakHashMap<>();
   private static final float SWING = 12.0F;

   private HandHoldingVisual() {
   }

   private static class_1657 holder(GirlEntity girl) {
      return (girl.isHandInHand() || girl.getHandIntroTicks() > 0) && girl.method_37908().method_8469(girl.getHandHolderId()) instanceof class_1657 var1
         ? var1
         : null;
   }

   public static boolean drives(GirlEntity girl) {
      return holder(girl) != null;
   }

   public static float yaw(GirlEntity girl, float delta) {
      float var2 = cT.pairYaw(girl, delta);
      if (!Float.isNaN(var2)) {
         return var2;
      } else {
         class_1657 var3 = holder(girl);
         if (var3 == null) {
            TURNS.remove(girl);
            return class_3532.method_17821(delta, girl.field_6220, girl.field_6283);
         } else {
            float var4 = class_3532.method_17821(delta, var3.field_6220, var3.field_6283);
            HandHoldingVisual.Turn var5 = TURNS.computeIfAbsent(girl, unused -> new HandHoldingVisual.Turn());
            float var6 = girl.field_6012 + delta;
            if (Float.isNaN(var5.time)) {
               var5.yaw = var4;
            } else {
               float var7 = class_3532.method_15363(var6 - var5.time, 0.0F, 5.0F);
               var5.yaw = class_3532.method_15388(var5.yaw, var4, 18.0F * var7);
            }

            float var8 = class_3532.method_15393(var5.yaw - var4);
            if (Math.abs(var8) > 20.0F) {
               var5.yaw = var4 + Math.copySign(20.0F, var8);
            }

            var5.time = var6;
            return var5.yaw;
         }
      }
   }

   public static float settle(GirlEntity girl, float delta) {
      if (girl.isHandInHand()) {
         return 1.0F;
      } else {
         int var2 = girl.getHandIntroTicks();
         if (var2 <= 0) {
            return 0.0F;
         } else {
            float var3 = class_3532.method_15363((60 - var2 + delta) / 10.0F, 0.0F, 1.0F);
            return var3 * var3 * (3.0F - 2.0F * var3);
         }
      }
   }

   public static class_243 offset(GirlEntity girl, float delta) {
      class_1657 var2 = holder(girl);
      if (var2 == null) {
         return class_243.field_1353;
      } else {
         float var3 = settle(girl, delta);
         class_243 var4 = tL.beside(var2.method_30950(delta), yaw(girl, delta));
         class_243 var5 = var4.method_1020(girl.method_30950(delta)).method_18805(1.0, 0.0, 1.0);
         return var5.method_37268() < 9.0 ? var5.method_1021(var3) : class_243.field_1353;
      }
   }

   public static float swing(GirlEntity girl, float delta) {
      if (girl.isHandInHand() && girl.method_37908().method_8469(girl.getHandHolderId()) instanceof class_1657 var2) {
         float var4 = Math.min(1.0F, var2.field_42108.method_48570(delta));
         return 12.0F * var4 * class_3532.method_15362(var2.field_42108.method_48572(delta) * 0.6662F);
      } else {
         return 0.0F;
      }
   }

   public static class_243 palm(GirlEntity girl, float delta) {
      class_243 var2 = girl.method_30950(delta).method_1019(offset(girl, delta));
      double var3 = Math.toRadians(yaw(girl, delta));
      class_243 var5 = HandHoldingPose.palm(girl);
      double var6 = var5 != null ? var5.field_1352 : 0.43600000000000005;
      double var8 = var5 != null ? var5.field_1351 : 1.27;
      double var10 = var5 != null ? var5.field_1350 : 0.06;
      float[] var12 = HandHoldingPose.swingOffset(girl, swing(girl, delta));
      var10 += var12[0];
      var8 += var12[1];
      return var2.method_1031(Math.cos(var3) * var6 - Math.sin(var3) * var10, var8, Math.sin(var3) * var6 + Math.cos(var3) * var10);
   }

   private static final class Turn {
      float time = Float.NaN;
      float yaw;
   }
}
