package ru.bonfiemod.client.mixin;

import java.util.ArrayList;
import java.util.Comparator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.sS;

@Environment(EnvType.CLIENT)
@Mixin(class_329.class)
public abstract class MechanicalInterventionHudMixin {
   private static final class_2960 FRENNI_LEVEL_TWO_ICON = new class_2960("bonfie", "textures/mob_effect/mechanical_intervention_ii.png");
   @Shadow
   @Final
   private class_310 field_2035;

   @Inject(method = "renderStatusEffectOverlay", at = @At("TAIL"))
   private void bonfie$drawFrenniForSecondLevel(class_332 context, CallbackInfo ci) {      if (this.field_2035.field_1724 != null) {
         ArrayList<net.minecraft.class_1293> var3 = new ArrayList(this.field_2035.field_1724.method_6026());
         var3.sort(Comparator.reverseOrder());
         int var4 = 0;
         int var5 = 0;

         for (class_1293 var7 : var3) {
            if (var7.method_5592()) {
               int var8 = context.method_51421();
               int var9 = this.field_2035.method_1530() ? 16 : 1;
               if (var7.method_5579().method_5573()) {
                  var4++;
                  var8 -= 25 * var4;
               } else {
                  var5++;
                  var8 -= 25 * var5;
                  var9 += 26;
               }

               if (var7.method_5579() == sS.MECHANICAL_INTERVENTION && var7.method_5578() >= 1) {
                  context.method_25290(FRENNI_LEVEL_TWO_ICON, var8 + 3, var9 + 3, 0.0F, 0.0F, 18, 18, 18, 18);
               }
            }
         }
      }
   }
}
