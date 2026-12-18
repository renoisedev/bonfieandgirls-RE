package ru.bonfiemod.client.mixin;

import net.minecraft.class_1661;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_465;
import net.minecraft.class_490;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.CH;
import ru.bonfiemod.obf.Hu;

@Mixin(class_490.class)
public abstract class InventoryAccessoryMixin extends class_465<class_1723> {
   private static final class_1799[] GHOSTS = new class_1799[]{new class_1799(CH.ETERNAL_AMULET), new class_1799(CH.MEMORY_RING)};

   InventoryAccessoryMixin(class_1723 handler, class_1661 inventory, class_2561 title) {
      super(handler, inventory, title);
   }

   @Inject(method = "drawBackground", at = @At("TAIL"))
   private void bonfie$drawAccessorySlots(class_332 context, float delta, int mouseX, int mouseY, CallbackInfo ci) {      int var6 = Integer.MAX_VALUE;
      int var7 = Integer.MAX_VALUE;
      int var8 = Integer.MIN_VALUE;
      int var9 = Integer.MIN_VALUE;

      for (class_1735 var11 : ((class_1723)(Object)this.field_2797).field_7761) {
         if (var11 instanceof Hu) {
            var6 = Math.min(var6, this.field_2776 + var11.field_7873);
            var7 = Math.min(var7, this.field_2800 + var11.field_7872);
            var8 = Math.max(var8, this.field_2776 + var11.field_7873 + 16);
            var9 = Math.max(var9, this.field_2800 + var11.field_7872 + 16);
         }
      }

      if (var6 != Integer.MAX_VALUE) {
         context.method_25294(var6 - 4, var7 - 4, var8 + 4, var9 + 4, -871100391);
         context.method_25294(var6 - 4, var7 - 4, var8 + 4, var7 - 3, -1998011316);
         context.method_25294(var6 - 4, var9 + 3, var8 + 4, var9 + 4, -1998011316);
         context.method_25294(var6 - 4, var7 - 4, var6 - 3, var9 + 4, -1998011316);
         context.method_25294(var8 + 3, var7 - 4, var8 + 4, var9 + 4, -1998011316);

         for (class_1735 var17 : ((class_1723)(Object)this.field_2797).field_7761) {
            if (var17 instanceof Hu var12) {
               int var13 = this.field_2776 + var17.field_7873 - 1;
               int var14 = this.field_2800 + var17.field_7872 - 1;
               context.method_25294(var13, var14, var13 + 18, var14 + 18, -871363050);
               context.method_25294(var13, var14, var13 + 18, var14 + 1, -1427585972);
               context.method_25294(var13, var14 + 17, var13 + 18, var14 + 18, -1427585972);
               context.method_25294(var13, var14, var13 + 1, var14 + 18, -1427585972);
               context.method_25294(var13 + 17, var14, var13 + 18, var14 + 18, -1427585972);
               if (!var17.method_7681()) {
                  int var15 = var12.method_34266();
                  if (var15 >= 0 && var15 < GHOSTS.length) {
                     context.method_51422(1.0F, 1.0F, 1.0F, 0.3F);
                     context.method_51427(GHOSTS[var15], this.field_2776 + var17.field_7873, this.field_2800 + var17.field_7872);
                     context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
                  }
               }
            }
         }
      }
   }
}
