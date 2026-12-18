package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1293;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;

public final class fY {
   private static final float PEAK = 0.16F;
   private static final int FADE_TICKS = 10;

   public static void register() {
      HudRenderCallback.EVENT.register((HudRenderCallback)(context, tickDelta) -> render(context));
   }

   private fY() {
   }

   private static void render(class_332 context) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && !var1.field_1690.field_1842) {
         class_1293 var2 = var1.field_1724.method_6112(CI.HAPPINESS);
         if (var2 != null) {
            int var3 = var2.method_5584();
            float var4 = Math.min(1.0F, var1.field_1724.field_6012 % 1000 / 10.0F);
            float var5 = Math.min(1.0F, var3 / 10.0F);
            float var6 = 0.16F * Math.min(var4, var5) * (1.0F + var2.method_5578() * 0.35F);
            if (!(var6 <= 0.005F)) {
               int var7 = context.method_51421();
               int var8 = context.method_51443();
               int var9 = class_3532.method_15340((int)(var6 * 255.0F), 0, 255) << 24 | 16763872;
               context.method_25294(0, 0, var7, var8, var9);
               int var10 = class_3532.method_15340((int)(var6 * 160.0F), 0, 255) << 24 | 0;
               int var11 = Math.max(8, var8 / 10);
               context.method_25296(0, 0, var7, var11, var10, 0);
               context.method_25296(0, var8 - var11, var7, var8, 0, var10);
            }
         }
      }
   }
}
