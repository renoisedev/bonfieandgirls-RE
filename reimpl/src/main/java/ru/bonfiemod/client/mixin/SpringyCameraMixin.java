package ru.bonfiemod.client.mixin;

import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.sS;

@Mixin(class_4184.class)
public abstract class SpringyCameraMixin {
   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Inject(method = "update", at = @At("TAIL"))
   private void bonfie$stuporShake(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {      if (focusedEntity instanceof class_1657 var7) {
         class_1293 var8 = var7.method_6112(sS.STUPOR);
         if (var8 != null) {
            float var9 = class_3532.method_15363(var8.method_5584() / 40.0F, 0.0F, 1.0F);
            float var10 = var7.field_6012 + tickDelta;
            int var11 = (int)(var10 / 60.0F);
            int var12 = Math.floorMod(var11 * -1640531535, 3);
            float var13;
            float var14;
            switch (var12) {
               case 0:
                  var13 = 0.6F * (class_3532.method_15374(var10 * 1.9F) + 0.5F * class_3532.method_15374(var10 * 4.3F));
                  var14 = 0.5F * (class_3532.method_15362(var10 * 2.3F) + 0.5F * class_3532.method_15374(var10 * 5.1F));
                  break;
               case 1:
                  var13 = 2.5F * class_3532.method_15374(var10 * 0.55F) + 0.8F * class_3532.method_15374(var10 * 2.7F);
                  var14 = 1.8F * class_3532.method_15362(var10 * 0.71F) + 0.6F * class_3532.method_15374(var10 * 3.1F);
                  break;
               default:
                  int var15 = (int)(var10 / 7.0F);
                  float var16 = var10 / 7.0F - var15;
                  boolean var17 = Math.floorMod(var15 * 73244475, 3) == 0;
                  float var18 = var17 ? (1.0F - var16) * (1.0F - var16) * 4.0F : 0.0F;
                  float var19 = Math.floorMod(var15 * 668265261, 2) == 0 ? 1.0F : -1.0F;
                  var13 = var19 * var18 + 0.3F * class_3532.method_15374(var10 * 3.7F);
                  var14 = -var18 * 0.6F + 0.3F * class_3532.method_15362(var10 * 4.1F);
            }

            class_4184 var20 = (class_4184)(Object)this;
            this.method_19325(var20.method_19330() + var13 * var9, var20.method_19329() + var14 * var9);
         }
      }
   }
}
