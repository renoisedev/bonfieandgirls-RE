package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7833;

@Environment(EnvType.CLIENT)
public final class ex {
   private static long nextInstanceId;
   private static final double FINAL_BEATS = 1.5;
   private static final ev RENDERER = new ev();
   private static ew scene;
   private static final float LIMB = 6.0F;
   private static final float SCALE = 0.9375F;

   public static boolean hidesPlayer(class_742 player) {
      ew var1 = current();
      return var1 != null && var1.player == player;
   }

   private static ew current() {
      class_310 var0 = class_310.method_1551();
      if (ei.isActive() && var0.field_1724 != null) {
         if (scene == null || scene.player != var0.field_1724) {
            scene = new ew(var0.field_1724);
         }

         return scene;
      } else {
         scene = null;
         return null;
      }
   }

   private static void render(WorldRenderContext context) {
      ew var1 = current();
      if (var1 != null && context.consumers() != null) {
         class_310 var2 = class_310.method_1551();
         float var3 = context.tickDelta();
         class_243 var4 = ei.playerAnchor(var1.player.method_30950(var3)).method_1020(context.camera().method_19326());
         int var5 = var2.method_1561().method_23839(var1.player, var3);
         class_4587 var6 = context.matrixStack();
         var6.method_22903();
         var6.method_22904(var4.field_1352, var4.field_1351, var4.field_1350);
         var6.method_22907(class_7833.field_40716.rotationDegrees(180.0F - ei.facing()));
         var6.method_22905(0.9375F, 0.9375F, 0.9375F);
         var1.delta = var3;
         class_1921 var7 = class_1921.method_23578(var1.player.method_3117());
         RENDERER.render(var6, var1, context.consumers(), var7, context.consumers().getBuffer(var7), var5);
         var6.method_22909();
      }
   }

   private static float arrive(float u) {
      u = class_3532.method_15363(u, 0.0F, 1.0F);
      return smooth(1.0F - (float)Math.pow(1.0F - u, 1.35));
   }

   static float envelope(double sinceMs) {
      if (!(sinceMs < 0.0) && !(sinceMs > 420.0)) {
         float var2 = smooth((float)(sinceMs / 60.0));
         float var3 = 1.0F - smooth((float)((sinceMs - 120.0) / 300.0));
         return var2 * var3;
      } else {
         return 0.0F;
      }
   }

   private static float legHeight(float thigh, float knee, float out) {
      double var3 = Math.toRadians(thigh);
      double var5 = Math.toRadians(thigh + knee);
      return (float)((6.0 * Math.cos(var3) + 6.0 * Math.cos(var5)) * Math.cos(Math.toRadians(out)));
   }

   private ex() {
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(ex::render);
   }

   private static float smooth(float u) {
      u = class_3532.method_15363(u, 0.0F, 1.0F);
      return u * u * (3.0F - 2.0F * u);
   }
}
