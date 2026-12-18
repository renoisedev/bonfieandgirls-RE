package ru.bonfiemod.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2428;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.xL;

@Mixin(class_2428.class)
public abstract class NoteBlockSisterMixin {
   @Inject(method = "onSyncedBlockEvent", at = @At("HEAD"))
   private void bonfie$balloraHears(class_2680 state, class_1937 world, class_2338 pos, int type, int data, CallbackInfoReturnable<Boolean> cir) {
      if (world instanceof class_3218 var7) {
         xL.onNoteBlock(var7, pos);
      }
   }
}
