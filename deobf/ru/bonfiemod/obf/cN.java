package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

public final class cN {
   private static final int PAD_Y = 4;
   private static final int FADE_OUT = 8;
   private static final int PAD_X = 5;
   private static final int BOTTOM_MARGIN = 6;
   private static final int HEART_SIZE = 9;
   private static final int MAX_LINES = 3;
   private static final int LIFE = 40;
   private static final int MAX_WIDTH = 168;
   private static final int FADE_IN = 4;
   private static final int HEART_GAP = 4;
   private static final int GAP = 3;
   private static final class_2960 HEART = new class_2960("bonfie", "textures/gui/menu/heart.png");
   private static final Deque<cM> BUBBLES = new ArrayDeque<>();

   public static void draw(class_332 ctx, class_310 client, int width, int bottom) {
      if (!BUBBLES.isEmpty() && !cv.transitionActive()) {
         class_327 var4 = client.field_1772;
         byte var5 = 10;
         int var6 = bottom - 6;
         ArrayList var7 = new ArrayList<>(BUBBLES);

         for (int var8 = var7.size() - 1; var8 >= 0; var8--) {
            cM var9 = (cM)var7.get(var8);
            int var10 = alphaOf(var9);
            if (var10 > 4) {
               int var11 = var9.lines.size() * var5 + 8;
               int var12 = Math.min(168, var9.width + 10 + 9 + 4);
               int var13 = (width - var12) / 2;
               var6 -= var11;
               int var14 = var10 * 150 / 255 << 24;
               ctx.method_25294(var13, var6, var13 + var12, var6 + var11, var14);
               int var15 = var10 << 24 | 15228314;
               ctx.method_25294(var13, var6, var13 + var12, var6 + 1, var15);
               ctx.method_25294(var13, var6 + var11 - 1, var13 + var12, var6 + var11, var15);
               ctx.method_25294(var13, var6, var13 + 1, var6 + var11, var15);
               ctx.method_25294(var13 + var12 - 1, var6, var13 + var12, var6 + var11, var15);
               drawHeart(ctx, var13 + 5, var6 + 4, var10);
               int var16 = var13 + 5 + 9 + 4;
               int var17 = var6 + 4;

               for (class_5481 var19 : var9.lines) {
                  ctx.method_35720(var4, var19, var16, var17, var10 << 24 | 16777215);
                  var17 += var5;
               }

               var6 -= 3;
            }
         }
      }
   }

   public static boolean visible() {
      return !BUBBLES.isEmpty() && !cv.transitionActive();
   }

   private static void drawHeart(class_332 ctx, int x, int y, int alpha) {
      RenderSystem.enableBlend();
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha / 255.0F);
      ctx.method_25290(HEART, x, y, 0.0F, 0.0F, 9, 9, 9, 9);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private cN() {
   }

   private static int alphaOf(cM b) {
      double var1 = Math.min(1.0, b.age / 4.0);
      double var3 = Math.min(1.0, (40 - b.age) / 8.0);
      return (int)(255.0 * Math.max(0.0, Math.min(var1, var3)));
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.CUTSCENE_LINE, (client, handler, buf, sender) -> {
         buf.readInt();
         class_2561 var4 = buf.method_10808();
         class_2561 var5 = buf.method_10808();
         client.execute(() -> add(client, var4, var5));
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> tick());
   }

   public static void clear() {
      BUBBLES.clear();
   }

   private static void add(class_310 client, class_2561 name, class_2561 line) {
      class_327 var3 = client.field_1772;
      short var4 = 145;
      class_5250 var5 = class_2561.method_43473().method_10852(name).method_10852(class_2561.method_43470(":"));
      ArrayList var6 = new ArrayList(var3.method_1728(var5, var4));
      var6.addAll(var3.method_1728(line, var4));
      int var7 = 0;

      for (class_5481 var9 : var6) {
         var7 = Math.max(var7, var3.method_30880(var9));
      }

      BUBBLES.addLast(new cM(var6, var7));

      while (BUBBLES.size() > 3) {
         BUBBLES.removeFirst();
      }
   }

   private static void tick() {
      BUBBLES.removeIf(b -> ++b.age > 40);
   }
}
