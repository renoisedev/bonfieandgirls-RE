package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5603;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_630;
import net.minecraft.class_7833;
import net.minecraft.class_897;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.obf.Ac;

public final class HomingMissileRenderer extends class_897<Ac> {
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/block/reinforced_iron.png");
   private final class_630 body;
   private final class_630 nose;
   private final class_630 fins;
   private final class_630 nozzle;

   public HomingMissileRenderer(class_5618 context) {
      super(context);
      class_5609 var2 = new class_5609();
      class_5610 var3 = var2.method_32111();
      var3.method_32117("body", class_5606.method_32108().method_32101(0, 0).method_32097(-1.25F, -1.25F, -6.5F, 2.5F, 2.5F, 9.0F), class_5603.field_27701);
      var3.method_32117("nose", class_5606.method_32108().method_32101(0, 0).method_32097(-0.85F, -0.85F, -8.0F, 1.7F, 1.7F, 1.7F), class_5603.field_27701);
      var3.method_32117(
         "fins",
         class_5606.method_32108().method_32101(0, 0).method_32097(-3.0F, -0.3F, 0.4F, 6.0F, 0.6F, 2.4F).method_32097(-0.3F, -3.0F, 0.4F, 0.6F, 3.0F, 2.4F),
         class_5603.field_27701
      );
      var3.method_32117("nozzle", class_5606.method_32108().method_32101(0, 0).method_32097(-0.9F, -0.9F, 2.35F, 1.8F, 1.8F, 1.15F), class_5603.field_27701);
      class_630 var4 = class_5607.method_32110(var2, 16, 16).method_32109();
      this.body = var4.method_32086("body");
      this.nose = var4.method_32086("nose");
      this.fins = var4.method_32086("fins");
      this.nozzle = var4.method_32086("nozzle");
   }

   public void render(Ac missile, float entityYaw, float tickDelta, class_4587 matrices, class_4597 consumers, int light) {
      class_243 var7 = missile.method_18798();
      if (var7.method_1027() < 1.0E-6) {
         super.method_3936(missile, entityYaw, tickDelta, matrices, consumers, light);
      } else {
         double var8 = Math.sqrt(var7.field_1352 * var7.field_1352 + var7.field_1350 * var7.field_1350);
         float var10 = (float)Math.toDegrees(Math.atan2(var7.field_1352, var7.field_1350)) + 180.0F;
         float var11 = (float)Math.toDegrees(Math.atan2(var7.field_1351, var8));
         int var12 = missile.getRocketColor();
         float var13 = (var12 >> 16 & 0xFF) / 255.0F;
         float var14 = (var12 >> 8 & 0xFF) / 255.0F;
         float var15 = (var12 & 0xFF) / 255.0F;
         matrices.method_22903();
         matrices.method_22907(class_7833.field_40716.rotationDegrees(var10));
         matrices.method_22907(class_7833.field_40714.rotationDegrees(var11));
         matrices.method_22905(0.59F, 0.59F, 0.59F);
         class_4588 var16 = consumers.getBuffer(class_1921.method_23572(TEXTURE));
         int var17 = 15728880;
         this.body.method_22699(matrices, var16, var17, class_4608.field_21444, var13, var14, var15, 1.0F);
         this.nose.method_22699(matrices, var16, var17, class_4608.field_21444, 1.0F, 0.93F, 0.84F, 1.0F);
         this.fins.method_22699(matrices, var16, var17, class_4608.field_21444, var13 * 0.72F, var14 * 0.72F, var15 * 0.72F, 1.0F);
         this.nozzle.method_22699(matrices, var16, var17, class_4608.field_21444, 0.3F, 0.32F, 0.36F, 1.0F);
         matrices.method_22909();
         super.method_3936(missile, entityYaw, tickDelta, matrices, consumers, light);
      }
   }

   public class_2960 getTexture(Ac missile) {
      return TEXTURE;
   }
}
