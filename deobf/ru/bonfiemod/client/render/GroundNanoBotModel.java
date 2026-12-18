package ru.bonfiemod.client.render;

import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5603;
import net.minecraft.class_5605;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_583;
import net.minecraft.class_630;
import ru.bonfiemod.obf.tJ;

public final class GroundNanoBotModel extends class_583<tJ> {
   private final class_630 crawler;
   private final class_630 turret;
   private final class_630[] legs;

   public GroundNanoBotModel(class_630 root) {
      this.crawler = root.method_32086("crawler");
      this.turret = this.crawler.method_32086("turret");
      this.legs = new class_630[]{
         this.crawler.method_32086("leg_fl"),
         this.crawler.method_32086("leg_fr"),
         this.crawler.method_32086("leg_ml"),
         this.crawler.method_32086("leg_mr"),
         this.crawler.method_32086("leg_bl"),
         this.crawler.method_32086("leg_br")
      };
   }

   public static class_5607 getTexturedModelData() {
      class_5609 var0 = new class_5609();
      class_5610 var1 = var0.method_32111();
      class_5610 var2 = var1.method_32117(
         "crawler",
         class_5606.method_32108()
            .method_32101(0, 0)
            .method_32098(-3.5F, -2.1F, -3.2F, 7.0F, 3.2F, 6.4F, new class_5605(0.0F))
            .method_32101(0, 11)
            .method_32098(-2.8F, 1.1F, -2.5F, 5.6F, 0.9F, 5.0F, new class_5605(0.0F))
            .method_32101(28, 0)
            .method_32098(-1.4F, -0.9F, -3.85F, 2.8F, 1.6F, 0.8F, new class_5605(0.0F)),
         class_5603.method_32090(0.0F, 20.5F, 0.0F)
      );
      var2.method_32117(
         "turret",
         class_5606.method_32108()
            .method_32101(0, 18)
            .method_32098(-2.15F, -1.2F, -2.15F, 4.3F, 1.8F, 4.3F, new class_5605(0.0F))
            .method_32101(20, 18)
            .method_32098(-0.7F, -1.65F, -2.75F, 1.4F, 1.4F, 0.8F, new class_5605(0.0F))
            .method_32101(26, 18)
            .method_32098(-0.35F, -2.8F, -0.35F, 0.7F, 1.6F, 0.7F, new class_5605(0.0F)),
         class_5603.method_32090(0.0F, -2.1F, 0.0F)
      );
      addLeg(var2, "leg_fl", 3.0F, -2.0F, false, 0);
      addLeg(var2, "leg_fr", -3.0F, -2.0F, true, 8);
      addLeg(var2, "leg_ml", 3.2F, 0.0F, false, 16);
      addLeg(var2, "leg_mr", -3.2F, 0.0F, true, 24);
      addLeg(var2, "leg_bl", 3.0F, 2.0F, false, 32);
      addLeg(var2, "leg_br", -3.0F, 2.0F, true, 40);
      var2.method_32117(
         "scanner_plate",
         class_5606.method_32108().method_32101(0, 45).method_32098(-2.0F, 0.0F, -2.0F, 4.0F, 0.45F, 4.0F, new class_5605(0.0F)),
         class_5603.method_32090(0.0F, 2.0F, 0.0F)
      );
      return class_5607.method_32110(var0, 64, 64);
   }

   private static void addLeg(class_5610 body, String name, float x, float z, boolean mirror, int u) {
      float var6 = mirror ? -4.2F : 0.0F;
      body.method_32117(
         name,
         class_5606.method_32108()
            .method_32101(u, 28)
            .method_32106(mirror)
            .method_32098(var6, -0.45F, -0.6F, 4.2F, 0.9F, 1.2F, new class_5605(0.0F))
            .method_32101(u, 32)
            .method_32098(mirror ? -4.8F : 3.6F, 0.0F, -1.0F, 1.2F, 1.0F, 2.0F, new class_5605(0.0F)),
         class_5603.method_32090(x, 0.6F, z)
      );
   }

   public void setAngles(tJ entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
      float var7 = class_3532.method_15362(limbAngle * 1.7F) * 0.38F * limbDistance;

      for (int var8 = 0; var8 < this.legs.length; var8++) {
         this.legs[var8].field_3675 = ((var8 & 1) == 0 ? 1.0F : -1.0F) * (0.35F + var7 * (var8 < 2 ? 1 : -1));
         this.legs[var8].field_3674 = (var8 & 1) == 0 ? 0.28F : -0.28F;
      }

      this.turret.field_3675 = entity.working() ? animationProgress * 0.18F : headYaw * (float) (Math.PI / 180.0);
      this.turret.field_3654 = entity.working() ? class_3532.method_15374(animationProgress * 0.28F) * 0.08F : 0.0F;
   }

   public void method_2828(class_4587 matrices, class_4588 vertices, int light, int overlay, float red, float green, float blue, float alpha) {
      this.crawler.method_22699(matrices, vertices, light, overlay, red, green, blue, alpha);
   }
}
