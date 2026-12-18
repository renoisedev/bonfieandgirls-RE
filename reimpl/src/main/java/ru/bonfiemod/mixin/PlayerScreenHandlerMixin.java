package ru.bonfiemod.mixin;

import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_3222;
import net.minecraft.class_3917;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.Ce;
import ru.bonfiemod.obf.Cv;
import ru.bonfiemod.obf.Hu;
import ru.bonfiemod.obf.Hv;

@Mixin(class_1723.class)
public abstract class PlayerScreenHandlerMixin extends class_1703 {
   protected PlayerScreenHandlerMixin(@Nullable class_3917<?> type, int syncId) {
      super(type, syncId);
   }

   @Redirect(
      method = "quickMove",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/mob/MobEntity;getPreferredEquipmentSlot(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/entity/EquipmentSlot;"
      )
   )
   class_1304 bonfie$headwearUsesHelmetSlot(class_1799 stack) {
      return !(stack.method_7909() instanceof Cv) && !(stack.method_7909() instanceof Ce) ? class_1308.method_32326(stack) : class_1304.field_6169;
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void bonfie$addAccessorySlots(class_1661 inventory, boolean onServer, class_1657 owner, CallbackInfo ci) {      Hv var5 = owner instanceof class_3222 var6 ? new Hv(var6) : Hv.clientSide();
      this.method_7621(new Hu(var5, 0, 182, 26, owner));
      this.method_7621(new Hu(var5, 1, 182, 46, owner));
   }

   @Inject(method = "quickMove", at = @At("HEAD"), cancellable = true)
   private void bonfie$moveAccessory(class_1657 player, int index, CallbackInfoReturnable<class_1799> cir) {      int var4 = this.accessoryStart();
      if (var4 >= 0 && index >= 0 && index < this.field_7761.size()) {
         class_1735 var5 = (class_1735)(Object)this.field_7761.get(index);
         if (var5 != null && var5.method_7681()) {
            class_1799 var6 = var5.method_7677();
            if (index >= var4) {
               class_1799 var10 = var6.method_7972();
               if (!this.method_7616(var6, 9, 45, true)) {
                  cir.setReturnValue(class_1799.field_8037);
               } else {
                  if (var6.method_7960()) {
                     var5.method_48931(class_1799.field_8037);
                  } else {
                     var5.method_7668();
                  }

                  cir.setReturnValue(var10);
               }
            } else {
               int var7 = Hv.slotFor(var6);
               if (var7 >= 0) {
                  class_1735 var8 = (class_1735)(Object)this.field_7761.get(var4 + var7);
                  if (!var8.method_7681() && var8.method_7680(var6)) {
                     class_1799 var9 = var6.method_7972();
                     if (!this.method_7616(var6, var4 + var7, var4 + var7 + 1, false)) {
                        cir.setReturnValue(class_1799.field_8037);
                     } else {
                        if (var6.method_7960()) {
                           var5.method_48931(class_1799.field_8037);
                        } else {
                           var5.method_7668();
                        }

                        cir.setReturnValue(var9);
                     }
                  }
               }
            }
         }
      }
   }

   private int accessoryStart() {
      int var1 = this.field_7761.size() - 2;
      if (var1 < 0) {
         return -1;
      } else {
         return this.field_7761.get(var1) instanceof Hu ? var1 : -1;
      }
   }
}
