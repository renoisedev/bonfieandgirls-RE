package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.class_1921;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_326;

public final class Kv {
   private Kv() {
   }

   public static void init() {
      BlockRenderLayerMap.INSTANCE.putBlocks(class_1921.method_23581(), new class_2248[]{Ku.TEA_BUSH, Ku.MINT, Ku.ROSEHIP_BUSH, Ku.DRYING_RACK});
      ColorProviderRegistry.ITEM
         .register(
            (class_326)(stack, tint) -> tint == 0 && stack.method_7909() instanceof Kn var2 ? var2.color : 16777215, (class_1935[])Ku.DRINKS.toArray(Kn[]::new)
         );
   }
}
