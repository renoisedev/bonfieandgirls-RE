package ru.bonfiemod.virtual.fauna.client;

import net.minecraft.class_3532;
import ru.bonfiemod.obf.IM;
import ru.bonfiemod.obf.IY;
import ru.bonfiemod.obf.Ja;
import ru.bonfiemod.obf.Jg;
import ru.bonfiemod.obf.Ji;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.model.GeoModel;

final class CreatureAnimator {
   private CreatureAnimator() {
   }

   static void apply(GeoModel<?> model, IY entity, float partial) {
      float var3 = entity.field_6012 + partial;
      if (entity instanceof Ji var4) {
         CoreGeoBone var5 = model.getAnimationProcessor().getBone("peck_neck");
         if (var5 != null) {
            double var6 = var4.peckPhase(partial);
            float var8 = entity.motion() == 10 && var6 < 32.0 ? (float)((1.0 - Math.cos(var6 * Math.PI / 2.0)) * 0.5) : 0.0F;
            var5.setPosZ(-var8 * 1.8F);
            var5.setRotX(-var8 * 0.18F);
         }
      }

      if (entity.kind == Ja.ROSE_RABBIT) {
         CoreGeoBone var12 = model.getAnimationProcessor().getBone("head_turn");
         if (var12 != null) {
            float var14 = class_3532.method_17821(partial, entity.field_6259, entity.field_6241)
               - class_3532.method_17821(partial, entity.field_6220, entity.field_6283);
            var12.setRotY(-class_3532.method_15363(class_3532.method_15393(var14), -40.0F, 40.0F) * (float) (Math.PI / 180.0));
            var12.setRotX(
               -class_3532.method_15363(class_3532.method_16439(partial, entity.field_6004, entity.method_36455()), -20.0F, 25.0F) * (float) (Math.PI / 180.0)
            );
         }

         for (String var21 : new String[]{"l", "r"}) {
            CoreGeoBone var9 = model.getAnimationProcessor().getBone("eyelid_" + var21);
            if (var9 != null) {
               var9.setScaleY(1.0F + IM.blink(var3, entity.method_5628()) * 85.0F);
            }
         }
      }

      if (entity instanceof Jg var13) {
         float var16 = var13.hideBlend(partial);
         CoreGeoBone var18 = model.getAnimationProcessor().getBone("head");
         if (var18 != null) {
            var18.setPosZ(var16 * 5.6F);
            var18.setScaleX(1.0F - var16 * 0.8F);
            var18.setScaleY(1.0F - var16 * 0.8F);
            var18.setScaleZ(1.0F - var16 * 0.8F);
         }

         for (String var10 : new String[]{"l", "r"}) {
            CoreGeoBone var11 = model.getAnimationProcessor().getBone("stalk_" + var10);
            if (var11 != null) {
               var11.setScaleY(1.0F - var16 * 0.9F);
            }
         }

         for (int var20 = 0; var20 < 5; var20++) {
            CoreGeoBone var23 = model.getAnimationProcessor().getBone("sole_" + var20);
            if (var23 != null) {
               var23.setScaleX(1.0F + (entity.motion() == 1 ? class_3532.method_15374(var3 * 0.35F - var20 * 0.8F) * 0.06F : 0.0F));
            }
         }
      }
   }
}
