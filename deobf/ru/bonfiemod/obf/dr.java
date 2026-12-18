package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1297;
import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;

public final class dr {
   private static dq current;
   private static int restartDelay;

   public static boolean fogActive() {
      return active() && cI.isRomanticFog();
   }

   private static boolean musicWanted() {
      return active() && cI.isRomanticMusic() && !dH.isActive() && (!dC.active() || !dD.music());
   }

   private dr() {
   }

   public static float fogEnd() {
      return fogStart() + 9.0F - cI.getRomanticEffectStrength() * 0.065F;
   }

   public static float fogRed() {
      return cI.getRomanticAppearance() == 2 ? 0.46F : 0.72F;
   }

   public static float fogStart() {
      class_310 var0 = class_310.method_1551();
      GV var1 = du.state();
      if (var1 != null && var0.field_1687 != null) {
         class_1297 var2 = var0.field_1687.method_8469(var1.girlId());
         if (var2 == null) {
            return 4.0F;
         } else {
            double var3 = var0.field_1773.method_19418().method_19326().method_1022(var2.method_19538().method_1031(0.0, var2.method_17682() * 0.5, 0.0));
            return Math.max(3.35F, (float)var3 + 3.0F);
         }
      } else {
         return 4.0F;
      }
   }

   public static void musicChanged(class_310 client) {
      stop(client);
      tick(client);
   }

   public static boolean active() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null && var0.field_1687 != null && du.active() && !oM.active() && !oP.active();
   }

   public static float fogGreen() {
      return cI.getRomanticAppearance() == 2 ? 0.33F : 0.4F;
   }

   private static void tick(class_310 client) {
      if (!musicWanted()) {
         stop(client);
      } else {
         if (current != null && current.track != cI.getRomanticMusicTrack()) {
            stop(client);
         }

         if (restartDelay > 0) {
            restartDelay--;
         } else if (current == null || !client.method_1483().method_4877(current)) {
            current = new dq();
            restartDelay = 10;
            client.method_1483().method_4873(current);
         }
      }
   }

   private static void stop(class_310 client) {
      if (current != null) {
         current.finish();
         client.method_1483().method_4870(current);
      }

      current = null;
      restartDelay = 0;
   }

   public static float fogBlue() {
      return cI.getRomanticAppearance() == 2 ? 0.51F : 0.55F;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(dr::tick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> stop(client));
      HudRenderCallback.EVENT.register(dr::render);
   }

   private static void render(class_332 context, float delta) {
      class_310 var2 = class_310.method_1551();
      if (active() && var2.field_1755 == null && !(du.transitionDarkness(delta) > 0.0F)) {
         GV var3 = du.state();
         if (var3 == null || !(var2.field_1687.method_8469(var3.girlId()) instanceof GirlEntity var4 && cv.darkness(var4, delta) > 0.0F)) {
            int var16 = context.method_51421();
            int var17 = context.method_51443();
            float var6 = cI.getRomanticEffectStrength() / 100.0F;
            double var7 = class_156.method_658() / 1000.0;
            if (cI.isRomanticVignette()) {
               int var9 = Math.round(86.0F * var6 * (0.94F + 0.06F * (float)Math.sin(var7 * 1.6)));
               int var10 = var9 << 24 | 4529470;
               int var11 = Math.max(16, var17 / 6);
               context.method_25296(0, 0, var16, var11, var10, 4529470);
               context.method_25296(0, var17 - var11, var16, var17, 4529470, var10);
            }

            if (cI.isRomanticHearts() && var6 > 0.0F) {
               for (int var18 = 0; var18 < 8; var18++) {
                  double var19 = (var7 * 0.09 + var18 * 0.137) % 1.0;
                  int var12 = var18 % 2 == 0 ? 12 + var18 * 5 : var16 - 18 - var18 * 5;
                  int var13 = (int)(var17 * (1.0 - var19));
                  int var14 = (int)(135.0F * var6 * Math.sin(Math.PI * var19));
                  int var15 = class_3532.method_15340(var14, 0, 255) << 24 | 15829938;
                  context.method_25294(var12, var13, var12 + 2, var13 + 2, var15);
                  context.method_25294(var12 + 3, var13, var12 + 5, var13 + 2, var15);
                  context.method_25294(var12, var13 + 1, var12 + 5, var13 + 3, var15);
                  context.method_25294(var12 + 1, var13 + 3, var12 + 4, var13 + 4, var15);
                  context.method_25294(var12 + 2, var13 + 4, var12 + 3, var13 + 5, var15);
               }
            }

            if (cI.isRomanticBars() && !du.cameraActive()) {
               dT.bars(context, var16, var17, dT.barHeight(var17, 1.0));
            }
         }
      }
   }
}
