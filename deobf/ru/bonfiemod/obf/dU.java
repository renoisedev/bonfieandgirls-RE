package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_898;

@Environment(EnvType.CLIENT)
public final class dU {
   private static void draw(WorldRenderContext context) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_1560() instanceof dR) {
         if (!ni.isActive()) {
            if (!ei.isActive()) {
               if (!oP.active()) {
                  class_746 var2 = var1.field_1724;
                  if (var2 != null && context.consumers() != null && context.camera() != null) {
                     float var3 = context.tickDelta();
                     class_243 var4 = context.camera().method_19326();
                     double var5 = class_3532.method_16436(var3, var2.field_6038, var2.method_23317()) - var4.field_1352;
                     double var7 = class_3532.method_16436(var3, var2.field_5971, var2.method_23318()) - var4.field_1351;
                     double var9 = class_3532.method_16436(var3, var2.field_5989, var2.method_23321()) - var4.field_1350;
                     float var11 = class_3532.method_16439(var3, var2.field_5982, var2.method_36454());
                     class_898 var12 = var1.method_1561();
                     var12.method_3954(var2, var5, var7, var9, var11, var3, context.matrixStack(), context.consumers(), var12.method_23839(var2, var3));
                  }
               }
            }
         }
      }
   }

   public static void register() {
      WorldRenderEvents.AFTER_ENTITIES.register(dU::draw);
   }

   private dU() {
   }
}
