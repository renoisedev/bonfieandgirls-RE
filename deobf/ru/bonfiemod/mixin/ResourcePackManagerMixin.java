package ru.bonfiemod.mixin;

import java.util.LinkedHashSet;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_3264;
import net.minecraft.class_3283;
import net.minecraft.class_3285;
import net.minecraft.class_3286;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.Eo;
import ru.bonfiemod.obf.sG;

@Mixin(class_3283.class)
public class ResourcePackManagerMixin {
   @Mutable
   @Final
   @Shadow
   private Set<class_3285> field_14227;

   @Inject(method = "<init>", at = @At("RETURN"))
   private void bonfie$addDlcProvider(class_3285[] providers, CallbackInfo ci) {
      boolean var3 = false;

      for (class_3285 var7 : providers) {
         if (var7 instanceof class_3286) {
            var3 = true;
            break;
         }
      }

      boolean var8 = !var3 && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
      LinkedHashSet var9 = new LinkedHashSet<>(this.field_14227);
      var9.add(new sG(var8 ? class_3264.field_14188 : class_3264.field_14190));
      if (var8) {
         var9.add(new Eo());
      }

      this.field_14227 = var9;
   }
}
