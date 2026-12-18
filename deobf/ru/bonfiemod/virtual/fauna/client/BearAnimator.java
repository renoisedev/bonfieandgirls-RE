package ru.bonfiemod.virtual.fauna.client;

import net.minecraft.class_3532;
import ru.bonfiemod.obf.IK;
import ru.bonfiemod.obf.IL;
import ru.bonfiemod.obf.IM;
import ru.bonfiemod.obf.IS;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.model.GeoModel;

final class BearAnimator {
   private static final String[] LEGS = new String[]{"front_l", "front_r", "back_l", "back_r"};

   private BearAnimator() {
   }

   static void apply(GeoModel<?> model, IS bear, float partial) {
      float var3 = class_3532.method_15363(bear.field_42108.method_48570(partial) * 8.0F, 0.0F, 1.0F);
      float var4 = bear.restBlend(partial);
      IL var5 = IM.sample(bear.field_42108.method_48572(partial) * 1.7090265F, var3, var4);
      CoreGeoBone var6 = model.getAnimationProcessor().getBone("root");
      if (var6 != null) {
         var6.setPosY(var5.rootY());
      }

      CoreGeoBone var7 = model.getAnimationProcessor().getBone("body");
      if (var7 != null) {
         var7.setRotX(0.0F);
         var7.setRotY(0.0F);
         var7.setRotZ(0.0F);
      }

      for (int var8 = 0; var8 < LEGS.length; var8++) {
         IK var9 = var5.leg(var8);
         rotation(model, LEGS[var8], var9.upper());
         rotation(model, LEGS[var8].replace("_", "_lower_"), var9.lower());
         rotation(model, LEGS[var8].replace("_", "_paw_"), var9.paw());
      }

      CoreGeoBone var15 = model.getAnimationProcessor().getBone("head_turn");
      if (var15 != null) {
         float var16 = class_3532.method_17821(partial, bear.field_6259, bear.field_6241) - class_3532.method_17821(partial, bear.field_6220, bear.field_6283);
         float var10 = class_3532.method_16439(partial, bear.field_6004, bear.method_36455());
         var15.setRotX(-class_3532.method_15363(var10, -20.0F, 25.0F) * (float) (Math.PI / 180.0));
         var15.setRotY(-class_3532.method_15363(class_3532.method_15393(var16), -42.0F + var4 * 14.0F, 42.0F - var4 * 14.0F) * (float) (Math.PI / 180.0));
         var15.setRotZ(0.0F);
      }

      float var17 = Math.max(IM.blink(bear.field_6012 + partial, bear.method_5628()), var4 * 0.7F);

      for (String var13 : new String[]{"l", "r"}) {
         CoreGeoBone var14 = model.getAnimationProcessor().getBone("eyelid_" + var13);
         if (var14 != null) {
            var14.setScaleY(1.0F + var17 * 110.0F);
         }
      }
   }

   private static void rotation(GeoModel<?> model, String name, float angle) {
      CoreGeoBone var3 = model.getAnimationProcessor().getBone(name);
      if (var3 != null) {
         var3.setRotX(-angle);
         var3.setRotY(0.0F);
         var3.setRotZ(0.0F);
      }
   }
}
