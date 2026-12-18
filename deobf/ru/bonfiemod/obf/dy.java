package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_5819;
import ru.bonfiemod.client.render.face.FaceAnimator;

public final class dy {
   private static int lastGirl = -1;
   private static boolean wasEar;
   private static int lastStroke = -1;

   private dy() {
   }

   private static void hearts(class_310 client, GirlEntity girl, int count) {
      if (client.field_1687 != null) {
         float[] var3 = uc.of(girl.rigId()).face();
         class_243 var4 = tP.toWorld(girl, var3[0], var3[1], var3[2]);
         class_5819 var5 = client.field_1687.field_9229;

         for (int var6 = 0; var6 < count; var6++) {
            double var7 = var5.method_43058() * Math.PI * 2.0;
            double var9 = 0.25 + var5.method_43058() * 0.35;
            client.field_1687
               .method_8406(
                  EW.CONTACT_HEART,
                  var4.field_1352 + Math.cos(var7) * var9,
                  var4.field_1351 + 0.1 + var5.method_43058() * 0.4,
                  var4.field_1350 + Math.sin(var7) * var9,
                  0.0,
                  0.008,
                  0.0
               );
         }
      }
   }

   private static void tick(class_310 client) {
      GirlEntity var1 = partner(client);
      if (var1 == null) {
         lastGirl = -1;
         lastStroke = -1;
         wasEar = false;
      } else {
         if (var1.method_5628() != lastGirl) {
            lastGirl = var1.method_5628();
            lastStroke = -1;
            wasEar = false;
         }

         boolean var2 = tP.hisStroke(var1, 0.0F);
         int var3 = var2 ? var1.getLapStroke() : -1;
         if (var3 != lastStroke) {
            if (var3 >= 0) {
               boolean var4 = var1.getLapStrokeSpot() == 1;
               if (!var4) {
                  FaceAnimator.triggerSquint(var1);
               }

               wasEar = var4;
               hearts(client, var1, var4 ? 3 : 2);
            } else if (wasEar) {
               FaceAnimator.triggerFlirtyBlink(var1);
               wasEar = false;
            }

            lastStroke = var3;
         }
      }
   }

   private static GirlEntity partner(class_310 client) {
      if (client.field_1724 == null) {
         return null;
      } else {
         GirlEntity var1 = tP.partner(client.field_1724);
         return var1 != null && tP.squish(var1) ? var1 : null;
      }
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(dy::tick);
      HudRenderCallback.EVENT.register((HudRenderCallback)(context, delta) -> {
         if (!class_310.method_1551().field_1690.field_1842) {
            draw(context, context.method_51421(), context.method_51443(), delta);
         }
      });
      WorldRenderEvents.END.register((End)world -> {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1690.field_1842 && partner(var1) != null) {
            dT.draw(var1, (context, width, height) -> draw(context, width, height, var1.method_1488()));
         }
      });
   }

   private static void draw(class_332 context, int w, int h, float delta) {
      GirlEntity var4 = partner(class_310.method_1551());
      if (var4 != null) {
         float var5 = dC.darkness(var4, delta);
         int var6 = Math.round(class_3532.method_15363(var5, 0.0F, 1.0F) * 255.0F);
         if (var6 > 0) {
            context.method_25294(0, 0, w, h, var6 << 24 | 131077);
         }
      }
   }
}
