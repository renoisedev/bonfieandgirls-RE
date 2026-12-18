package ru.bonfiemod.virtual.fauna.client;

import net.minecraft.class_3532;
import ru.bonfiemod.obf.II;
import ru.bonfiemod.obf.IJ;
import ru.bonfiemod.obf.IY;
import ru.bonfiemod.obf.Ja;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.model.GeoModel;

final class ArthropodAnimator {
   private ArthropodAnimator() {
   }

   static void apply(GeoModel<?> model, IY entity, float partial) {
      boolean var3 = entity.kind == Ja.PEARL_CRAB;
      float var4 = class_3532.method_15363(entity.field_42108.method_48570(partial) * 16.0F, 0.0F, 1.0F);
      double var5 = entity.field_42108.method_48572(partial) * IJ.phasePerLimbUnit(var3);
      CoreGeoBone var7 = model.getAnimationProcessor().getBone("root");
      if (var7 != null) {
         var7.setPosY(0.0F);
      }

      CoreGeoBone var8 = model.getAnimationProcessor().getBone("body");
      if (var8 != null) {
         var8.setRotX(0.0F);
         var8.setRotY(var3 ? (float) (-Math.PI / 2) : 0.0F);
         var8.setRotZ(0.0F);
      }

      for (int var12 : new int[]{1, -1}) {
         for (int var13 = 0; var13 < (var3 ? 4 : 3); var13++) {
            String var14 = (var12 > 0 ? "l" : "r") + var13;
            II var15 = IJ.sample(var3, var12, var13, var5, var4);
            CoreGeoBone var16 = model.getAnimationProcessor().getBone("leg_" + var14);
            if (var16 != null) {
               var16.setRotX(0.0F);
               var16.setRotY(-var15.yaw());
               var16.setRotZ(0.0F);
            }

            rotate(model, "upper_" + var14, var15.upper());
            rotate(model, "lower_" + var14, var15.lower());
            rotate(model, "foot_" + var14, var15.foot());
         }
      }
   }

   private static void rotate(GeoModel<?> model, String name, float angle) {
      CoreGeoBone var3 = model.getAnimationProcessor().getBone(name);
      if (var3 != null) {
         var3.setRotX(0.0F);
         var3.setRotY(0.0F);
         var3.setRotZ(angle);
      }
   }
}
