package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5250;

public final class nE {
   private static int target = -1;
   private static final String[] KEYS = new String[]{
      "bonfie.inner.task.dust",
      "bonfie.inner.task.web",
      "bonfie.inner.task.tangle",
      "bonfie.inner.task.chip",
      "bonfie.inner.task.overheat",
      "bonfie.inner.task.battery",
      "bonfie.inner.task.plants",
      "bonfie.inner.task.tuner",
      "bonfie.inner.task.patch",
      "bonfie.inner.task.fuses",
      "bonfie.inner.task.load"
   };
   private static float shown = -1.0F;
   private static int[] counts = new int[11];
   private static boolean visible;

   private static boolean insideNow() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null && LD.isInside(var0.field_1724);
   }

   public static void set(int[] values, int durability) {
      counts = values;
      if (durability < 0) {
         target = -1;
         shown = -1.0F;
      } else {
         if (target < 0) {
            shown = durability;
         }

         target = durability;
      }

      visible = false;

      for (int var5 : values) {
         if (var5 > 0) {
            visible = true;
         }
      }

      if (!visible) {
         visible = insideNow();
      }
   }

   public static void register() {
      HudRenderCallback.EVENT.register((HudRenderCallback)(ctx, tickDelta) -> {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1724 != null && !var2.field_1690.field_1842) {
            if (visible && insideNow()) {
               draw(ctx, var2.field_1772, var2.method_22683().method_4486());
               drawDurability(ctx, var2.field_1772);
            }
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (target >= 0 && !(shown < 0.0F)) {
            float var1 = target - shown;
            if (Math.abs(var1) < 0.05F) {
               shown = target;
            } else {
               shown = shown + Math.copySign(Math.max(0.08F, Math.abs(var1) * 0.12F), var1);
            }
         }
      });
   }

   private nE() {
   }

   private static void drawDurability(class_332 ctx, class_327 font) {
      if (target >= 0 && !(shown < 0.0F)) {
         int var2 = Math.round(shown);
         class_5250 var3 = class_2561.method_43471("bonfie.inner.hud.durability");
         class_5250 var4 = class_2561.method_43469("bonfie.inner.hud.percent", new Object[]{var2});
         int var5 = Math.max(font.method_27525(var3), 96) + 12;
         byte var6 = 6;
         byte var7 = 6;
         byte var8 = 32;
         ctx.method_25294(var6, var7, var6 + var5, var7 + var8, -1341123560);
         ctx.method_25294(var6, var7, var6 + var5, var7 + 1, 1621678335);
         ctx.method_27535(font, var3, var6 + 6, var7 + 4, 10479871);
         int var9 = var6 + 6;
         int var10 = var7 + 17;
         int var11 = var5 - 12;
         byte var12 = 7;
         ctx.method_25294(var9, var10, var9 + var11, var10 + var12, -15657444);
         int var13 = Math.round(var11 * Math.min(1.0F, shown / 100.0F));
         int var14 = var2 >= 70 ? -10426224 : (var2 >= 35 ? -1522604 : -1548192);
         if (var13 > 0) {
            ctx.method_25294(var9, var10, var9 + var13, var10 + var12, var14);
         }

         ctx.method_27535(font, var4, var9 + var11 - font.method_27525(var4), var7 + 5, 14212838);
      }
   }

   private static void draw(class_332 ctx, class_327 font, int screenWidth) {
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < 11; var4++) {
         if (counts[var4] > 0) {
            var3.add(class_2561.method_43469(KEYS[var4], new Object[]{counts[var4]}));
         }
      }

      boolean var14 = var3.isEmpty();
      if (var14) {
         var3.add(class_2561.method_43471("bonfie.inner.task.none"));
      }

      class_5250 var5 = class_2561.method_43471("bonfie.inner.task.title");
      int var6 = font.method_27525(var5);

      for (class_2561 var8 : var3) {
         var6 = Math.max(var6, font.method_27525(var8));
      }

      int var15 = var6 + 12;
      int var16 = 14 + var3.size() * 10 + 4;
      int var9 = screenWidth - var15 - 6;
      byte var10 = 6;
      ctx.method_25294(var9, var10, var9 + var15, var10 + var16, -1341123560);
      ctx.method_25294(var9, var10, var9 + var15, var10 + 1, 1621678335);
      ctx.method_27535(font, var5, var9 + 6, var10 + 4, 10479871);
      int var11 = var10 + 16;

      for (class_2561 var13 : var3) {
         ctx.method_27535(font, var13, var9 + 6, var11, var14 ? 9234592 : 14212838);
         var11 += 10;
      }
   }
}
