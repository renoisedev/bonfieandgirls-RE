package ru.bonfiemod.mixin;

import net.minecraft.class_1657;
import net.minecraft.class_2487;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.HN;
import ru.bonfiemod.obf.Hv;

@Mixin(class_1657.class)
public abstract class PlayerGearSaveMixin {
   @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
   private void bonfie$writeGear(class_2487 nbt, CallbackInfo ci) {      class_1657 var3 = (class_1657)(Object)this;
      if (!var3.method_37908().field_9236 && var3.method_5682() != null) {
         nbt.method_10566("BonfieGear", HN.get(var3.method_5682()).gearOf(var3.method_5667()).toNbt());
      }
   }

   @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
   private void bonfie$readGear(class_2487 nbt, CallbackInfo ci) {      class_1657 var3 = (class_1657)(Object)this;
      if (!var3.method_37908().field_9236 && var3.method_5682() != null) {
         if (nbt.method_10573("BonfieGear", 10)) {
            HN.get(var3.method_5682()).mergePlayerNbt(var3.method_5667(), nbt.method_10562("BonfieGear"));
            Hv var4 = Hv.of(var3);
            if (var4 != null) {
               var4.reloadFromState();
            }
         }
      }
   }
}
