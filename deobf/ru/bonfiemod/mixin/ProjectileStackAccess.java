package ru.bonfiemod.mixin;

import net.minecraft.class_1665;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_1665.class)
public interface ProjectileStackAccess {
   @Invoker("asItemStack")
   class_1799 bonfie$projectileStack();
}
