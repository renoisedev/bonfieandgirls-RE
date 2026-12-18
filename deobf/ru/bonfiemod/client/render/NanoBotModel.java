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
import ru.bonfiemod.obf.tW;

public final class NanoBotModel extends class_583<tW> {
   private final class_630 drone;
   private final class_630 leftRotor;
   private final class_630 rightRotor;
   private final class_630 scanner;
   private final class_630 antenna;

   public NanoBotModel(class_630 root) {
      this.drone = root.method_32086("drone");
      this.leftRotor = this.drone.method_32086("left_engine").method_32086("rotor");
      this.rightRotor = this.drone.method_32086("right_engine").method_32086("rotor");
      this.scanner = this.drone.method_32086("scanner");
      this.antenna = this.drone.method_32086("antenna");
   }

   public static class_5607 getTexturedModelData() {
      class_5609 var0 = new class_5609();
      class_5610 var1 = var0.method_32111();
      class_5610 var2 = var1.method_32117(
         "drone",
         class_5606.method_32108()
            .method_32101(0, 0)
            .method_32098(-3.5F, -2.0F, -3.5F, 7.0F, 4.0F, 7.0F, new class_5605(0.0F))
            .method_32101(0, 12)
            .method_32098(-2.75F, -3.0F, -2.75F, 5.5F, 1.0F, 5.5F, new class_5605(0.0F))
            .method_32101(0, 19)
            .method_32098(-2.5F, 2.0F, -2.5F, 5.0F, 1.0F, 5.0F, new class_5605(0.0F))
            .method_32101(26, 0)
            .method_32098(-1.5F, -1.1F, -4.25F, 3.0F, 2.2F, 0.9F, new class_5605(0.0F))
            .method_32101(26, 5)
            .method_32098(-0.75F, -0.65F, -4.75F, 1.5F, 1.3F, 0.55F, new class_5605(0.0F))
            .method_32101(34, 0)
            .method_32098(-3.8F, -0.8F, -1.8F, 0.5F, 1.6F, 3.6F, new class_5605(0.0F))
            .method_32101(34, 6)
            .method_32098(3.3F, -0.8F, -1.8F, 0.5F, 1.6F, 3.6F, new class_5605(0.0F)),
         class_5603.method_32090(0.0F, 18.0F, 0.0F)
      );
      class_5610 var3 = var2.method_32117(
         "left_engine",
         class_5606.method_32108()
            .method_32101(0, 27)
            .method_32098(0.0F, -0.65F, -0.8F, 4.0F, 1.3F, 1.6F, new class_5605(0.0F))
            .method_32101(12, 27)
            .method_32098(3.5F, -1.4F, -1.55F, 2.2F, 2.8F, 3.1F, new class_5605(0.0F)),
         class_5603.method_32090(3.3F, 0.0F, 0.0F)
      );
      class_5610 var4 = var2.method_32117(
         "right_engine",
         class_5606.method_32108()
            .method_32101(0, 32)
            .method_32098(-4.0F, -0.65F, -0.8F, 4.0F, 1.3F, 1.6F, new class_5605(0.0F))
            .method_32101(12, 33)
            .method_32098(-5.7F, -1.4F, -1.55F, 2.2F, 2.8F, 3.1F, new class_5605(0.0F)),
         class_5603.method_32090(-3.3F, 0.0F, 0.0F)
      );
      class_5606 var5 = class_5606.method_32108()
         .method_32101(28, 27)
         .method_32098(-4.0F, -0.18F, -0.45F, 8.0F, 0.36F, 0.9F, new class_5605(0.0F))
         .method_32101(28, 30)
         .method_32098(-0.45F, -0.22F, -4.0F, 0.9F, 0.44F, 8.0F, new class_5605(0.0F))
         .method_32101(48, 27)
         .method_32098(-0.8F, -0.45F, -0.8F, 1.6F, 0.9F, 1.6F, new class_5605(0.0F));
      var3.method_32117("rotor", var5, class_5603.method_32090(4.6F, -1.7F, 0.0F));
      var4.method_32117("rotor", var5, class_5603.method_32090(-4.6F, -1.7F, 0.0F));
      var2.method_32117(
         "scanner",
         class_5606.method_32108()
            .method_32101(0, 40)
            .method_32098(-1.4F, 0.0F, -1.4F, 2.8F, 0.8F, 2.8F, new class_5605(0.0F))
            .method_32101(12, 40)
            .method_32098(-0.55F, 0.8F, -0.55F, 1.1F, 0.8F, 1.1F, new class_5605(0.0F)),
         class_5603.method_32090(0.0F, 3.0F, 0.0F)
      );
      var2.method_32117(
         "antenna",
         class_5606.method_32108()
            .method_32101(18, 40)
            .method_32098(-0.25F, -3.0F, -0.25F, 0.5F, 3.0F, 0.5F, new class_5605(0.0F))
            .method_32101(22, 40)
            .method_32098(-0.65F, -3.65F, -0.65F, 1.3F, 1.3F, 1.3F, new class_5605(0.0F)),
         class_5603.method_32090(0.0F, -3.0F, 1.25F)
      );
      var2.method_32117(
         "rear_fins",
         class_5606.method_32108()
            .method_32101(30, 43)
            .method_32098(-3.0F, -2.2F, 3.1F, 1.0F, 2.2F, 2.1F, new class_5605(0.0F))
            .method_32101(38, 43)
            .method_32098(2.0F, -2.2F, 3.1F, 1.0F, 2.2F, 2.1F, new class_5605(0.0F)),
         class_5603.field_27701
      );
      return class_5607.method_32110(var0, 64, 64);
   }

   public void setAngles(tW entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
      float var7 = animationProgress * (entity.working() ? 1.35F : 3.4F);
      this.leftRotor.field_3675 = var7;
      this.rightRotor.field_3675 = -var7;
      this.scanner.field_3675 = entity.working() ? animationProgress * 0.22F : 0.0F;
      this.scanner.field_3654 = entity.working() ? 0.1F + class_3532.method_15374(animationProgress * 0.35F) * 0.12F : 0.0F;
      this.antenna.field_3674 = class_3532.method_15374(animationProgress * 0.18F) * 0.08F;
      this.drone.field_3674 = entity.working() ? 0.0F : class_3532.method_15363((float)(-entity.method_18798().field_1352) * 1.8F, -0.22F, 0.22F);
      this.drone.field_3654 = entity.working() ? 0.0F : class_3532.method_15363((float)entity.method_18798().field_1350 * 1.3F, -0.15F, 0.15F);
   }

   public void method_2828(class_4587 matrices, class_4588 vertices, int light, int overlay, float red, float green, float blue, float alpha) {
      this.drone.method_22699(matrices, vertices, light, overlay, red, green, blue, alpha);
   }
}
