package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.bonfiemod.obf.EN;
import ru.bonfiemod.obf.EP;

@Mixin(class_4603.class)
public abstract class ParadiseUnderwaterOverlayMixin {
   @Redirect(
      method = "renderUnderwaterOverlay",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderTexture(ILnet/minecraft/util/Identifier;)V")
   )
   private static void bonfie$neutralWaterOverlay(int slot, class_2960 texture) {
      class_4184 var2 = class_310.method_1551().field_1773.method_19418();
      RenderSystem.setShaderTexture(
         slot, EN.submergedFamily(var2) == null && !EN.submergedInMud(var2) ? texture : new class_2960("bonfie", "textures/misc/paradise_underwater.png")
      );
   }

   @Redirect(
      method = "renderUnderwaterOverlay",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderColor(FFFF)V", ordinal = 0)
   )
   private static void bonfie$waterOverlay(float red, float green, float blue, float alpha) {
      class_4184 var4 = class_310.method_1551().field_1773.method_19418();
      if (EN.submergedInMud(var4)) {
         int var7 = 4865328;
         RenderSystem.setShaderColor(
            red * (var7 >> 16 & 0xFF) / 255.0F, green * (var7 >> 8 & 0xFF) / 255.0F, blue * (var7 & 0xFF) / 255.0F, Math.max(alpha, 0.55F)
         );
      } else {
         EP var5 = EN.submergedFamily(var4);
         if (var5 != null) {
            int var6 = EN.underwaterColor(var5);
            red *= (var6 >> 16 & 0xFF) / 255.0F;
            green *= (var6 >> 8 & 0xFF) / 255.0F;
            blue *= (var6 & 0xFF) / 255.0F;
         }

         RenderSystem.setShaderColor(red, green, blue, alpha);
      }
   }
}
