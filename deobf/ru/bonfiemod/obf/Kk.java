package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.class_1921;
import net.minecraft.class_2248;

public final class Kk {
   public static void register() {
      for (class_2248 var1 : Kj.cutoutBlocks()) {
         BlockRenderLayerMap.INSTANCE.putBlock(var1, class_1921.method_23581());
      }
   }

   private Kk() {
   }
}
