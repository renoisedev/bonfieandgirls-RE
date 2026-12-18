package ru.bonfiemod.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_5294;
import net.minecraft.class_5294.class_5401;
import ru.bonfiemod.obf.Lu;
import ru.bonfiemod.obf.bs;

public final class InnerFog {
   static final float[][] COLORS = Lu.COLORS;

   InnerFog() {
   }

   public static void register() {
      for (int var0 = 0; var0 < bs.GIRLS.length; var0++) {
         String var1 = bs.GIRLS[var0];
         DimensionRenderingRegistry.registerDimensionEffects(new class_2960("bonfie", "inner_" + var1), new InnerFog.Effects(COLORS[var0]));
         DimensionRenderingRegistry.registerDimensionEffects(new class_2960("bonfie", "body_" + var1), new InnerFog.Effects(COLORS[var0]));
      }
   }

   static final class Effects extends class_5294 {
      final float[] color;

      Effects(float[] color) {
         super(Float.NaN, false, class_5401.field_25639, false, true);
         this.color = color;
      }

      public class_243 method_28112(class_243 fogColor, float sunHeight) {
         return new class_243(this.color[0], this.color[1], this.color[2]);
      }

      public boolean method_28110(int camX, int camY) {
         return true;
      }
   }
}
