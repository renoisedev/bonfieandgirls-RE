package ru.bonfiemod.client.mixin;

import net.minecraft.class_1661;
import net.minecraft.class_1707;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_465;
import net.minecraft.class_476;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kN;

@Mixin(class_476.class)
public abstract class CompanionInventoryMixin extends class_465<class_1707> {
   @Unique
   private int bonfie$girlId = -1;
   protected CompanionInventoryMixin(class_1707 handler, class_1661 inventory, class_2561 title) {
      super(handler, inventory, title);
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void bonfie$rememberGirl(CallbackInfo ci) {      if (class_310.method_1551().field_1755 instanceof iX var2) {
         this.bonfie$girlId = var2.entityId();
      }
   }

   @Inject(method = "drawBackground", at = @At("HEAD"), cancellable = true)
   private void bonfie$inventoryBackground(class_332 context, float delta, int mouseX, int mouseY, CallbackInfo ci) {      if (kN.isGirlInventory(this.field_22785)) {
         kN.inventory(context, this.field_2776, this.field_2800, this.field_2792, this.field_2779, this.bonfie$girlId, ((class_1707)(Object)this.field_2797).field_7761);
         ci.cancel();
      }
   }

   protected void method_2388(class_332 context, int mouseX, int mouseY) {
      if (kN.isGirlInventory(this.field_22785)) {
         kN.inventoryTitles(
            context,
            this.field_22793,
            this.field_22785,
            this.field_29347,
            this.field_25267,
            this.field_25268,
            this.field_25269,
            this.field_25270,
            this.bonfie$girlId
         );
      } else {
         super.method_2388(context, mouseX, mouseY);
      }
   }
}
