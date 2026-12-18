package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.class_1921;
import net.minecraft.class_2248;

public final class KK {
   public static void register() {
      for (KH var1 : KI.ALL) {
         BlockRenderLayerMap.INSTANCE.putBlock(var1.leaves, class_1921.method_23579());
      }

      for (class_2248 var3 : KI.cutoutBlocks()) {
         BlockRenderLayerMap.INSTANCE.putBlock(var3, class_1921.method_23581());
      }
   }

   private KK() {
   }
}
