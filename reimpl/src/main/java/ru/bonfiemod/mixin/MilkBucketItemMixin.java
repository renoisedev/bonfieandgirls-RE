package ru.bonfiemod.mixin;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1805;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.sS;

@Mixin(class_1805.class)
public abstract class MilkBucketItemMixin {
   @Unique
   private static final ThreadLocal<List<class_1293>> BONFIE_KEPT = new ThreadLocal<>();

   @Inject(method = "finishUsing", at = @At("HEAD"))
   private void bonfie$rememberKept(class_1799 stack, class_1937 world, class_1309 user, CallbackInfoReturnable<class_1799> cir) {      if (!world.field_9236) {
         ArrayList<net.minecraft.class_1293> var5 = new ArrayList(2);

         for (class_1291 var9 : new class_1291[]{sS.HACKED, sS.WORLD_FAME, sS.AMULET_POWER, sS.RING_KNOWLEDGE}) {
            class_1293 var10 = user.method_6112(var9);
            if (var10 != null) {
               var5.add(new class_1293(var10));
            }
         }

         if (!var5.isEmpty()) {
            BONFIE_KEPT.set(var5);
         }
      }
   }

   @Inject(method = "finishUsing", at = @At("TAIL"))
   private void bonfie$restoreKept(class_1799 stack, class_1937 world, class_1309 user, CallbackInfoReturnable<class_1799> cir) {      List<net.minecraft.class_1293> var5 = BONFIE_KEPT.get();
      BONFIE_KEPT.remove();
      if (!world.field_9236 && var5 != null) {
         for (class_1293 var7 : var5) {
            user.method_6092(var7);
         }
      }
   }
}
