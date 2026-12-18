package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3f;

public final class ou {
   private static long nextInstanceId;
   private static final float CAMERA_UP = 1.5F;
   private static final float ITEM_TILT = -20.0F;
   private static ot scene;
   private static final os RENDERER = new os();
   private static final float CAMERA_BACK = 7.0F;
   private static final float ITEM_SCALE = 0.385F;
   private static final float SCALE = 0.9375F;

   private ou() {
   }

   private static void render(WorldRenderContext context) {
      ot var1 = current();
      if (var1 != null && context.consumers() != null) {
         class_310 var2 = class_310.method_1551();
         class_243 var3 = var1.girl.method_30950(context.tickDelta()).method_1020(context.camera().method_19326());
         class_4587 var4 = context.matrixStack();
         var4.method_22903();
         var4.method_22904(var3.field_1352, var3.field_1351 + 0.01, var3.field_1350);
         var4.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var1.girl.getPattyYaw()));
         var4.method_22905(0.9375F, 0.9375F, 0.9375F);
         class_1921 var5 = class_1921.method_23578(var1.player.method_3117());
         var1.delta = context.tickDelta();
         int var6 = var2.method_1561().method_23839(var1.player, context.tickDelta());
         var1.fist = null;
         RENDERER.render(var4, var1, context.consumers(), var5, context.consumers().getBuffer(var5), var6);
         var4.method_22909();
         renderHeld(var1, context, var6);
      }
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(ou::render);
   }

   public static boolean hidesPlayer(class_742 player) {
      ot var1 = current();
      return var1 != null && var1.player == player;
   }

   public static class_243 firstPersonCamera(class_1297 focused, float delta) {
      class_310 var2 = class_310.method_1551();
      if (focused == var2.field_1724 && var2.field_1690.method_31044().method_31034()) {
         ot var3 = current();
         if (var3 == null) {
            return null;
         } else {
            float[] var4 = op.plain(op.of(var3.girl.rigId()), "eye");
            class_243 var5 = Fb.toWorld(var3.girl, var3.girl.method_30950(delta), var4[0], var4[1], var4[2]);
            class_243 var6 = Fb.toWorld(var3.girl, var3.girl.method_30950(delta), var4[0], var4[1] + 1.5F, var4[2] - 7.0F);
            class_3965 var7 = var2.field_1687.method_17742(new class_3959(var5, var6, class_3960.field_23142, class_242.field_1348, var2.field_1724));
            if (var7.method_17783() != class_240.field_1333) {
               var6 = var5.method_1019(
                  var7.method_17784().method_1020(var5).method_1021(Math.max(0.0, 1.0 - 0.15 / Math.max(0.15, var7.method_17784().method_1022(var5))))
               );
            }

            float var8 = Fb.elapsedMs(var3.girl, delta) / 50.0F;
            float var9 = Fb.phase(var3.girl) == 3 ? (70.0F - var8) / 10.0F : var8 / 10.0F;
            var9 = class_3532.method_15363(var9, 0.0F, 1.0F);
            var9 = var9 * var9 * (3.0F - 2.0F * var9);
            class_243 var10 = var2.field_1724.method_5836(delta);
            return var10.method_1019(var6.method_1020(var10).method_1021(var9));
         }
      } else {
         return null;
      }
   }

   private static void renderHeld(ot s, WorldRenderContext context, int light) {
      if (s.fist != null) {
         float var3 = ok.ms(s.girl, context.tickDelta());
         class_1799 var4 = nw.heldItem(var3);
         float var5 = nw.heldScale(var3);
         if (!var4.method_7960() && !(var5 <= 0.02F)) {
            Vector3f var6 = s.fist.getTranslation(new Vector3f());
            class_4587 var7 = new class_4587();
            var7.method_46416(var6.x, var6.y, var6.z);
            var7.method_22907(class_7833.field_40718.rotationDegrees(-20.0F));
            var7.method_22905(0.385F * var5, 0.385F * var5, 0.385F * var5);
            class_310.method_1551()
               .method_1480()
               .method_23178(var4, class_811.field_4319, light, class_4608.field_21444, var7, context.consumers(), s.player.method_37908(), 0);
         }
      }
   }

   private static ot current() {
      class_310 var0 = class_310.method_1551();
      GirlEntity var1 = ok.girl();
      if (var0.field_1724 != null && var1 != null && Fb.playing(var1) && ok.isMine(var1)) {
         if (scene == null || scene.girl != var1 || scene.player != var0.field_1724) {
            scene = new ot(var0.field_1724, var1);
         }

         return scene;
      } else {
         scene = null;
         return null;
      }
   }
}
