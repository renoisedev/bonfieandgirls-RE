package ru.bonfiemod.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.AfterEntities;
import net.minecraft.class_1007;
import net.minecraft.class_1304;
import net.minecraft.class_1664;
import net.minecraft.class_1738;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4057;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5603;
import net.minecraft.class_5605;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_898;
import net.minecraft.class_918;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.tL;

public final class HandHoldingPlayerArm {
   private static final HandHoldingPlayerArm.Rig STEVE = new HandHoldingPlayerArm.Rig(false);
   private static final HandHoldingPlayerArm.Rig ALEX = new HandHoldingPlayerArm.Rig(true);
   private static final HandHoldingPlayerArm.Rig ARMOR_STEVE = new HandHoldingPlayerArm.Rig(false, true);
   private static final HandHoldingPlayerArm.Rig ARMOR_ALEX = new HandHoldingPlayerArm.Rig(true, true);
   public static boolean hideHead;

   private HandHoldingPlayerArm() {
   }

   public static void init() {
      LivingEntityFeatureRendererRegistrationCallback.EVENT.register((LivingEntityFeatureRendererRegistrationCallback)(type, renderer, helper, context) -> {
         if (renderer instanceof class_1007 var4) {
            helper.register(new HandHoldingPlayerArm.Feature(var4));
         }
      });
      WorldRenderEvents.AFTER_ENTITIES
         .register(
            (AfterEntities)context -> {
               class_310 var1 = class_310.method_1551();
               if (var1.field_1724 != null && context.consumers() != null && ownBodyShown(var1.field_1724)) {
                  float var2 = context.tickDelta();
                  class_898 var3 = var1.method_1561();
                  class_243 var4 = var1.field_1724.method_30950(var2).method_1020(context.camera().method_19326());
                  hideHead = true;

                  try {
                     var3.method_3954(
                        var1.field_1724,
                        var4.field_1352,
                        var4.field_1351,
                        var4.field_1350,
                        class_3532.method_17821(var2, var1.field_1724.field_5982, var1.field_1724.method_36454()),
                        var2,
                        context.matrixStack(),
                        context.consumers(),
                        var3.method_23839(var1.field_1724, var2)
                     );
                  } finally {
                     hideHead = false;
                  }
               }
            }
         );
   }

   public static boolean ownBodyShown(class_742 player) {
      class_310 var1 = class_310.method_1551();
      if (player == var1.field_1724 && var1.field_1690.method_31044().method_31034()) {
         GirlEntity var2 = tL.partner(player);
         return var2 != null && HandHoldingVisual.drives(var2);
      } else {
         return false;
      }
   }

   public static boolean active(class_742 player) {
      GirlEntity var1 = tL.partner(player);
      return var1 != null && reach(var1, class_310.method_1551().method_1488()) > 0.0F;
   }

   public static float reach(GirlEntity girl, float delta) {
      if (girl.isHandInHand()) {
         return 1.0F;
      } else {
         int var2 = girl.getHandIntroTicks();
         if (var2 <= 0) {
            return 0.0F;
         } else {
            float var3 = 60 - var2 + delta;
            float var4 = class_3532.method_15363((var3 - 18.0F) / 42.0F, 0.0F, 1.0F);
            return var4 * var4 * (3.0F - 2.0F * var4);
         }
      }
   }

   private static void draw(class_742 player, GirlEntity girl, float delta, class_4587 poses, class_4597 buffers, int light) {
      HandHoldingPlayerArm.Rig var6 = "slim".equals(player.method_3121()) ? ALEX : STEVE;
      var6.pose(player, girl, delta);
      var6.sleeve.field_3665 = player.method_7348(class_1664.field_7570);
      var6.root.method_22698(poses, buffers.getBuffer(class_1921.method_23578(player.method_3117())), light, class_4608.field_21444);
      class_1799 var7 = player.method_6118(class_1304.field_6174);
      if (var7.method_7909() instanceof class_1738 var8) {
         HandHoldingPlayerArm.Rig var12 = "slim".equals(player.method_3121()) ? ARMOR_ALEX : ARMOR_STEVE;
         var12.pose(player, girl, delta);
         var12.sleeve.field_3665 = false;
         int var10 = var8 instanceof class_4057 var11 ? var11.method_7800(var7) : 16777215;
         class_4588 var13 = class_918.method_27952(buffers, class_1921.method_25448(armorTexture(var8, "")), false, var7.method_7958());
         var12.root
            .method_22699(
               poses, var13, light, class_4608.field_21444, (var10 >> 16 & 0xFF) / 255.0F, (var10 >> 8 & 0xFF) / 255.0F, (var10 & 0xFF) / 255.0F, 1.0F
            );
         if (var8 instanceof class_4057) {
            var12.root.method_22698(poses, buffers.getBuffer(class_1921.method_25448(armorTexture(var8, "_overlay"))), light, class_4608.field_21444);
         }
      }
   }

   private static class_2960 armorTexture(class_1738 item, String suffix) {
      String var2 = item.method_7686().method_7694();
      int var3 = var2.indexOf(58);
      String var4 = var3 < 0 ? "minecraft" : var2.substring(0, var3);
      String var5 = var3 < 0 ? var2 : var2.substring(var3 + 1);
      return new class_2960(var4, "textures/models/armor/" + var5 + "_layer_1" + suffix + ".png");
   }

   private static final class Feature extends class_3887<class_742, class_591<class_742>> {
      Feature(class_3883<class_742, class_591<class_742>> context) {
         super(context);
      }

      public void render(
         class_4587 poses,
         class_4597 buffers,
         int light,
         class_742 player,
         float limbAngle,
         float limbDistance,
         float delta,
         float animationProgress,
         float headYaw,
         float headPitch
      ) {
         GirlEntity var11 = tL.partner(player);
         if (var11 != null && HandHoldingPlayerArm.reach(var11, delta) > 0.0F && !player.method_5767()) {
            HandHoldingPlayerArm.draw(player, var11, delta, poses, buffers, light);
         }
      }
   }

   private static final class Rig {
      final class_630 root;
      final class_630 arm;
      final class_630 elbow;
      final class_630 sleeve;
      final class_630 sleeveElbow;
      static final float UPPER = 4.0F;
      static final float FOREARM = 5.0F;
      final float shoulderX;

      Rig(boolean slim) {
         this(slim, false);
      }

      Rig(boolean slim, boolean armor) {
         float var3 = slim && !armor ? 3.0F : 4.0F;
         float var4 = -var3 / 2.0F;
         this.shoulderX = slim ? -5.5F : -6.0F;
         class_5609 var5 = new class_5609();
         class_5610 var6 = var5.method_32111()
            .method_32117(
               "arm",
               class_5606.method_32108().method_32101(40, 16).method_32098(var4, -2.0F, -2.0F, var3, 6.0F, 4.0F, new class_5605(armor ? 1.0F : 0.0F)),
               class_5603.method_32090(this.shoulderX, 2.0F, 0.0F)
            );
         var6.method_32117(
            "elbow",
            class_5606.method_32108().method_32101(40, 22).method_32098(var4, 0.0F, -2.0F, var3, 6.0F, 4.0F, new class_5605(armor ? 1.13F : 0.0F)),
            class_5603.method_32090(0.0F, 4.0F, 0.0F)
         );
         class_5610 var7 = var5.method_32111()
            .method_32117(
               "sleeve",
               class_5606.method_32108().method_32101(40, 32).method_32098(var4, -2.0F, -2.0F, var3, 6.0F, 4.0F, new class_5605(0.25F)),
               class_5603.method_32090(this.shoulderX, 2.0F, 0.0F)
            );
         var7.method_32117(
            "elbow",
            class_5606.method_32108().method_32101(40, 38).method_32098(var4, 0.0F, -2.0F, var3, 6.0F, 4.0F, new class_5605(0.38F)),
            class_5603.method_32090(0.0F, 4.0F, 0.0F)
         );
         this.root = class_5607.method_32110(var5, 64, armor ? 32 : 64).method_32109();
         this.arm = this.root.method_32086("arm");
         this.elbow = this.arm.method_32086("elbow");
         this.sleeve = this.root.method_32086("sleeve");
         this.sleeveElbow = this.sleeve.method_32086("elbow");
      }

      void pose(class_742 player, GirlEntity girl, float delta) {
         class_243 var4 = HandHoldingVisual.palm(girl, delta).method_1020(player.method_30950(delta));
         double var5 = Math.toRadians(class_3532.method_17821(delta, player.field_6220, player.field_6283));
         Vector3f var7 = new Vector3f(this.shoulderX, 2.0F, 0.0F);
         Vector3f var8 = new Vector3f(
            (float)(var4.field_1352 * Math.cos(var5) + var4.field_1350 * Math.sin(var5)) * 16.0F,
            (float)(1.501 - var4.field_1351) * 16.0F,
            (float)(var4.field_1352 * Math.sin(var5) - var4.field_1350 * Math.cos(var5)) * 16.0F
         );
         Vector3f var9 = var8.sub(var7, new Vector3f());
         float var10 = class_3532.method_15363(var9.length(), -0.95F, 8.95F);
         Vector3f var11 = var9.lengthSquared() < 1.0E-4F ? new Vector3f(0.0F, 1.0F, 0.0F) : var9.normalize();
         Vector3f var12 = new Vector3f(-0.6F, 0.3F, 1.0F);
         Vector3f var13 = var12.sub(new Vector3f(var11).mul(var12.dot(var11)), new Vector3f());
         if (var13.lengthSquared() < 1.0E-4F) {
            var13.set(0.0F, 0.0F, 1.0F);
         }

         var13.normalize();
         float var14 = (16.0F + var10 * var10 - 25.0F) / (8.0F * var10);
         float var15 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var14 * var14));
         Vector3f var16 = new Vector3f(var11).mul(var14).add(new Vector3f(var13).mul(var15)).normalize();
         Vector3f var17 = new Vector3f(var11).mul(var10);
         Vector3f var18 = var17.sub(new Vector3f(var16).mul(4.0F)).normalize();
         Vector3f var19 = new Vector3f(var16).cross(var18);
         if (var19.lengthSquared() < 1.0E-6F) {
            var19 = new Vector3f(var16).cross(var13);
         }

         var19.normalize();
         Vector3f var20 = new Vector3f(var19).cross(var16);
         if (var18.dot(var20) > 0.0F) {
            var19.negate();
            var20.negate();
         }

         Quaternionf var21 = new Quaternionf().setFromNormalized(new Matrix3f(var19, var16, var20));
         Vector3f var22 = var21.getEulerAnglesZYX(new Vector3f());
         float var23 = HandHoldingPlayerArm.reach(girl, delta);
         this.arm.field_3654 = var22.x * var23;
         this.arm.field_3675 = var22.y * var23;
         this.arm.field_3674 = var22.z * var23;
         this.elbow.field_3654 = (float)Math.atan2(var18.dot(var20), var18.dot(var16)) * var23;
         this.elbow.field_3675 = 0.0F;
         this.elbow.field_3674 = 0.0F;
         this.sleeve.method_17138(this.arm);
         this.sleeveElbow.method_17138(this.elbow);
      }
   }
}
