package ru.bonfiemod.mixin;

import net.minecraft.class_1311;
import net.minecraft.class_1948;
import net.minecraft.class_2794;
import net.minecraft.class_3218;
import net.minecraft.class_5138;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_5483.class_1964;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.In;

@Mixin(class_1948.class)
public abstract class VirtualSpawnMixin {
   @Inject(
      method = "canSpawn(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/SpawnGroup;Lnet/minecraft/world/gen/StructureAccessor;Lnet/minecraft/world/gen/chunk/ChunkGenerator;Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;Lnet/minecraft/util/math/BlockPos$Mutable;D)Z",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void bonfie$virtualSpawn(
      class_3218 world,
      class_1311 group,
      class_5138 structures,
      class_2794 generator,
      class_1964 entry,
      class_2339 pos,
      double distance,
      CallbackInfoReturnable<Boolean> cir
   ) {
      if (In.isVirtual(world)) {
         if ((group != class_1311.field_6302 || HY.allows(world, Ib.ALLOW_HOSTILES)) && (group != class_1311.field_6294 || HY.allows(world, Ib.ALLOW_ANIMALS))) {
            double var9 = HY.mobScale(world);
            if (var9 < 1.0 && world.method_8409().method_43058() > var9) {
               cir.setReturnValue(false);
            }
         } else {
            cir.setReturnValue(false);
         }
      }
   }
}
