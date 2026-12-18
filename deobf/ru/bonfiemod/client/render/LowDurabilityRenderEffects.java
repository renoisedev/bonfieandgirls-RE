package ru.bonfiemod.client.render;

import net.minecraft.class_3532;
import net.minecraft.class_4587;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.core.object.Color;

final class LowDurabilityRenderEffects {
   private LowDurabilityRenderEffects() {
   }

   static boolean active(GirlEntity girl) {
      return girl.getDurability() > 0 && girl.getDurability() <= 30 && !girl.isAwakening() && !girl.isAwaitingBoot();
   }

   static void translate(class_4587 matrices, GirlEntity girl, float partialTick) {
      if (active(girl)) {
         float var3 = girl.field_6012 + partialTick + girl.method_5628() % 31 * 3.7F;
         float var4 = (30 - girl.getDurability() + 1.0F) / 30.0F;
         float var5 = var3 % class_3532.method_16439(var4, 47.0F, 23.0F);
         if (!(var5 > 2.8F + var4 * 2.2F)) {
            int var6 = class_3532.method_15375(var3 * 2.4F);
            float var7 = ((var6 * 37 + girl.method_5628() * 11 & 7) - 3.5F) * (0.0018F + var4 * 0.0028F);
            float var8 = ((var6 * 19 + girl.method_5628() * 5 & 3) - 1.5F) * (0.0014F + var4 * 0.0018F);
            matrices.method_46416(var7, var8, -var7 * 0.45F);
         }
      }
   }

   static Color color(GirlEntity girl, float partialTick, Color normal) {
      if (!active(girl)) {
         return normal;
      } else {
         float var3 = girl.field_6012 + partialTick + girl.method_5628() % 31 * 3.7F;
         float var4 = (30 - girl.getDurability() + 1.0F) / 30.0F;
         float var5 = var3 % class_3532.method_16439(var4, 47.0F, 23.0F);
         if (var5 >= 1.15F + var4) {
            return normal;
         } else {
            return (class_3532.method_15375(var3 * 3.0F) + girl.method_5628() & 1) == 0
               ? Color.ofRGBA(0.52F, 0.96F, 1.0F, 1.0F)
               : Color.ofRGBA(1.0F, 0.5F, 0.78F, 1.0F);
         }
      }
   }
}
