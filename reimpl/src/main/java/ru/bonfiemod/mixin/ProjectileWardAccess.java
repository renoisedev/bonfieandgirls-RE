package ru.bonfiemod.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1676;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_1676.class)
public interface ProjectileWardAccess {
   @Invoker("canHit")
   boolean bonfie$canHit(class_1297 var1);
}
