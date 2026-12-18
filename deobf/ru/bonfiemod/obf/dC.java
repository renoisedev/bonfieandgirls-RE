package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_5819;
import ru.bonfiemod.client.render.face.FaceAnimator;

public final class dC {
   private static byte lastMoment;
   private static int musicRetry;
   public static final double THIRD_PERSON_DISTANCE = 2.2;
   private static int lastGirl = -1;
   private static int heartTimer;
   private static dB music;

   private static void draw(class_332 context, int w, int h, float delta) {
      class_310 var4 = class_310.method_1551();
      GirlEntity var5 = partner(var4);
      if (var5 != null) {
         if (tP.rigShown(var5) && var4.field_1755 == null) {
            if (dD.vignette()) {
               int var6 = iX.paletteForGirl(var5).accentDim() & 16777215;
               context.method_25294(0, 0, w, 5, 603979776 | var6);
               context.method_25294(0, h - 5, w, h, 603979776 | var6);
               context.method_25294(0, 5, 5, h - 5, 402653184 | var6);
               context.method_25294(w - 5, 5, w, h - 5, 402653184 | var6);
            }

            float var8 = dD.pressure() ? pressure(var5, delta) : 0.0F;
            if (var8 > 0.01F) {
               drawPressure(context, w, h, var8);
            }
         }

         float var9 = darkness(var5, delta);
         int var7 = Math.round(class_3532.method_15363(var9, 0.0F, 1.0F) * 255.0F);
         if (var7 > 0) {
            context.method_25294(0, 0, w, h, var7 << 24 | 131077);
         }
      }
   }

   private static void spawnHearts(class_310 client, GirlEntity girl) {
      float[] var2 = ug.of(girl.rigId()).face();
      class_243 var3 = tP.toWorld(girl, var2[0], var2[1] * 0.6, var2[2]);
      class_5819 var4 = client.field_1687.field_9229;

      for (int var5 = 0; var5 < 2; var5++) {
         double var6 = var4.method_43058() * Math.PI * 2.0;
         double var8 = 0.5 + var4.method_43058() * 0.9;
         client.field_1687
            .method_8406(
               EW.CONTACT_HEART,
               var3.field_1352 + Math.cos(var6) * var8,
               var3.field_1351 + var4.method_43058() * 1.4,
               var3.field_1350 + Math.sin(var6) * var8,
               0.0,
               0.006,
               0.0
            );
      }
   }

   public static float fogStart() {
      return thirdPerson() ? 4.1F : 3.35F;
   }

   public static float fogEnd() {
      return thirdPerson() ? 5.8F : 5.0F;
   }

   private static GirlEntity partner(class_310 client) {
      if (client.field_1724 == null) {
         return null;
      } else {
         GirlEntity var1 = tP.partner(client.field_1724);
         return var1 != null && tP.thighs(var1) ? var1 : null;
      }
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(dC::tick);
      HudRenderCallback.EVENT.register((HudRenderCallback)(context, delta) -> {
         class_310 var2 = class_310.method_1551();
         if (!var2.field_1690.field_1842) {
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

   private static void tick(class_310 client) {
      GirlEntity var1 = partner(client);
      boolean var2 = var1 != null && tP.rigShown(var1);
      if (var2 && dD.music()) {
         keepMusic(client);
      } else {
         stopMusic(client);
      }

      if (var1 == null) {
         lastGirl = -1;
         lastMoment = 0;
      } else {
         if (var1.method_5628() != lastGirl) {
            lastGirl = var1.method_5628();
            lastMoment = 0;
            heartTimer = 0;
         }

         byte var3 = tP.moment(var1, 0.0F);
         if (var3 != lastMoment) {
            if (var3 == 1) {
               FaceAnimator.triggerSquint(var1);
            }

            if (lastMoment == 2 && var3 == 0) {
               FaceAnimator.triggerFlirtyBlink(var1);
            }

            lastMoment = var3;
         }

         if (var2 && var1.getLapPhase() == 4 && dD.hearts() && client.field_1687 != null && !client.method_1493() && ++heartTimer >= dD.heartInterval()) {
            heartTimer = 0;
            spawnHearts(client, var1);
         }
      }
   }

   public static boolean inScene(GirlEntity girl) {
      return tP.thighs(girl) && girl.getLapPhase() == 4;
   }

   private static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static void stopMusic(class_310 client) {
      if (music != null) {
         music.finish();
         client.method_1483().method_4870(music);
      }

      music = null;
      musicRetry = 0;
   }

   public static float darkness(GirlEntity girl, float delta) {
      float var2 = tP.elapsed(girl, delta);

      return switch (girl.getLapPhase()) {
         case 1 -> smooth(var2 / 20.0F);
         default -> 0.0F;
         case 3 -> var2 < 20.0F ? 1.0F : 1.0F - smooth((var2 - 20.0F) / 30.0F);
         case 5 -> smooth(var2 / 20.0F);
         case 6 -> var2 < 10.0F ? 1.0F : 1.0F - smooth((var2 - 10.0F) / 30.0F);
      };
   }

   private static void drawPressure(class_332 context, int w, int h, float p) {
      byte var4 = 10;
      int var5 = Math.round(Math.min(w, h) * 0.22F * p);

      for (int var6 = 0; var6 < var4; var6++) {
         int var7 = var5 * var6 / var4;
         int var8 = var5 * (var6 + 1) / var4;
         if (var8 > var7) {
            int var9 = Math.round(150.0F * p * (1.0F - (float)var6 / var4));
            int var10 = var9 << 24 | 2754068;
            context.method_25294(0, var7, w, var8, var10);
            context.method_25294(0, h - var8, w, h - var7, var10);
            context.method_25294(var7, var8, var8, h - var8, var10);
            context.method_25294(w - var8, var8, w - var7, h - var8, var10);
         }
      }
   }

   public static boolean fogActive() {
      return dD.fog() && active();
   }

   public static boolean active() {
      GirlEntity var0 = partner(class_310.method_1551());
      return var0 != null && tP.rigShown(var0);
   }

   static float pressure(GirlEntity girl, float delta) {
      byte var2 = tP.moment(girl, delta);
      if (var2 == 0) {
         return 0.0F;
      } else {
         float var3 = ((int)girl.method_37908().method_8510() - girl.getLapMomentStart() + delta) / tP.momentTicks((byte)4, var2);
         if (var2 == 2) {
            if (var3 < 0.48F) {
               return smooth(var3 / 0.48F);
            } else {
               return var3 < 0.74F ? 1.0F : 1.0F - smooth((var3 - 0.74F) / 0.26F);
            }
         } else {
            return 0.3F * (float)Math.sin(Math.PI * class_3532.method_15363(var3, 0.0F, 1.0F));
         }
      }
   }

   private dC() {
   }

   private static void keepMusic(class_310 client) {
      if (musicRetry > 0) {
         musicRetry--;
      } else if (music == null || !client.method_1483().method_4877(music)) {
         music = new dB();
         musicRetry = 10;
         client.method_1483().method_4873(music);
      }
   }

   public static class_243 thirdPersonCentre(class_1297 focused) {
      class_310 var1 = class_310.method_1551();
      if (focused != var1.field_1724) {
         return null;
      } else {
         GirlEntity var2 = partner(var1);
         return var2 != null && tP.rigShown(var2) ? tP.toWorld(var2, 0.0, ug.of(var2.rigId()).lift() + 9.0, -9.0) : null;
      }
   }

   private static boolean thirdPerson() {
      return !class_310.method_1551().field_1690.method_31044().method_31034();
   }

   public static void restartMusic(class_310 client) {
      stopMusic(client);
   }
}
