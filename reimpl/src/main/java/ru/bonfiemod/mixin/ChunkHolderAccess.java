package ru.bonfiemod.mixin;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.class_3193;
import net.minecraft.class_3898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_3898.class)
public interface ChunkHolderAccess {
   @Invoker("getCurrentChunkHolder")
   class_3193 bonfie$currentHolder(long var1);

   @Accessor("chunksToUnload")
   Long2ObjectLinkedOpenHashMap<class_3193> bonfie$chunksToUnload();
}
