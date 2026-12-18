package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_745;

@Environment(EnvType.CLIENT)
public final class eM {
   public static final int ENTITY_ID = -4242;
   private static class_745 entity;

   public static class_745 get() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 != null && var0.field_1724 != null) {
         if (entity == null || entity.method_37908() != var0.field_1687) {
            entity = new class_745(var0.field_1687, var0.field_1724.method_7334());
            entity.method_5838(-4242);
         }

         return entity;
      } else {
         return null;
      }
   }

   public static void clear() {
      entity = null;
   }

   public static class_745 place(eY ed) {
      int var1 = ed.playerIndex();
      if (var1 < 0) {
         return null;
      } else {
         double[] var2 = ed.anchor();
         class_745 var3 = get();
         if (var2 != null && var3 != null) {
            se var4 = ed.anim.actors.get(var1);
            float var5 = (float)var2[3];
            double[] var6 = var1 == 0 ? new double[]{var2[0], var2[2]} : sm.toWorld(var2[0], var2[2], var5, var4.offset[0], var4.offset[2]);
            double var7 = var2[1] + (var1 == 0 ? 0.0 : var4.offset[1]);
            float var9 = var5 + (var1 == 0 ? 0.0F : var4.yaw);
            var3.method_23327(var6[0], var7, var6[1]);
            var3.field_6014 = var3.field_6038 = var6[0];
            var3.field_6036 = var3.field_5971 = var7;
            var3.field_5969 = var3.field_5989 = var6[1];
            var3.method_36456(var9);
            var3.field_5982 = var9;
            var3.method_5636(var9);
            var3.field_6220 = var9;
            var3.method_5847(var9);
            var3.field_6259 = var9;
            var3.method_36457(0.0F);
            var3.field_6004 = 0.0F;
            return var3;
         } else {
            return null;
         }
      }
   }

   private eM() {
   }

   public static void render(WorldRenderContext ctx) {
      eY var1 = eY.current();
      if (var1 != null && var1.playerIndex() >= 0) {
         class_745 var2 = place(var1);
         if (var2 != null && ctx.consumers() != null) {
            class_310 var3 = class_310.method_1551();
            class_243 var4 = ctx.camera().method_19326();
            class_4587 var5 = ctx.matrixStack();
            float var6 = ctx.tickDelta();
            int var7 = var3.method_1561().method_23839(var2, var6);
            var3.method_1561()
               .method_3954(
                  var2,
                  var2.method_23317() - var4.field_1352,
                  var2.method_23318() - var4.field_1351,
                  var2.method_23321() - var4.field_1350,
                  var2.method_36454(),
                  var6,
                  var5,
                  ctx.consumers(),
                  var7
               );
         }
      }
   }
}
