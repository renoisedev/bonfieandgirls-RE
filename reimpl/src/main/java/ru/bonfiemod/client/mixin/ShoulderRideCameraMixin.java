package ru.bonfiemod.client.mixin;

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
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.xY;

@Mixin(class_4184.class)
public abstract class ShoulderRideCameraMixin {
   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19324(double var1, double var3, double var5);

   @Inject(method = "update", at = @At("TAIL"))
   private void bonfie$shakeShoulderRide(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {      if (focusedEntity instanceof class_1657 var7 && var7.method_5854() instanceof GirlEntity var8) {
         if (!(var8 instanceof xY var15 && FD.isNyx(var15) && var15.nyxFlight().active())) {
            float var16 = Math.min(var8.field_42108.method_48566(), 1.0F);
            if (!(var16 < 0.025F)) {
               class_4184 var10 = (class_4184)(Object)this;
               float var11 = var8.field_42108.method_48569() * 0.6662F;
               float var12 = var16 * (var8.isRideRunning() ? 1.0F : 0.48F);
               float var13 = class_3532.method_15374(var11 * 2.0F);
               float var14 = class_3532.method_15362(var11);
               this.method_19325(var10.method_19330() + var14 * var12 * 0.2F, var10.method_19329() + var13 * var12 * 0.52F);
               this.method_19324(0.0, var13 * var12 * 0.012, 0.0);
            }
         }
      }
   }
}
