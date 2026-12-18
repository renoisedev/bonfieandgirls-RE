package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_5250;

public final class nC {
   private static boolean registered;
   private static int kind = -1;
   private static final int[] COLORS = new int[]{-10887169, -1577487, -19126, -39286, -9247056, -45227, -5405953};
   private static int ticks;
   private static final class_2960 UNIFORM = new class_2960("minecraft", "uniform");
   private static final kL[] ICONS = new kL[]{kL.BOLT, kL.WATER, kL.SETTINGS, kL.HEART, kL.GRID, kL.ALERT, kL.ROCKET};
   private static final String[] KEYS = new String[]{
      "bonfie.body.event.arc",
      "bonfie.body.event.vent",
      "bonfie.body.event.reactor",
      "bonfie.body.event.heart",
      "bonfie.body.event.swarm",
      "bonfie.body.event.alarm",
      "bonfie.body.event.surge"
   };

   private nC() {
   }

   private static void render(class_332 context, float tickDelta) {
      class_310 var2 = class_310.method_1551();
      if (ticks > 0 && kind >= 0 && var2.field_1724 != null && !var2.field_1690.field_1842) {
         ticks--;
         float var3 = Math.min(1.0F, Math.min((121 - ticks) / 12.0F, ticks / 18.0F));
         int var4 = class_3532.method_15340(Math.round(235.0F * var3), 0, 235);
         class_5250 var5 = class_2561.method_43471(KEYS[kind]).method_10862(class_2583.field_24360.method_27704(UNIFORM).method_10982(true));
         int var6 = var2.field_1772.method_27525(var5);
         int var7 = Math.min(context.method_51421() - 24, Math.max(190, var6 + 54));
         int var8 = (context.method_51421() - var7) / 2;
         int var9 = Math.max(26, context.method_51443() / 4);
         int var10 = var9 - Math.round((1.0F - var3) * 12.0F);
         int var11 = COLORS[kind];
         context.method_25294(var8 + 4, var10 + 4, var8 + var7 + 4, var10 + 34, var4 / 3 << 24);
         context.method_25294(var8, var10, var8 + var7, var10 + 30, var4 << 24 | 528408);
         context.method_25294(var8, var10, var8 + 3, var10 + 30, var4 << 24 | var11 & 16777215);
         context.method_25294(var8 + 3, var10, var8 + var7, var10 + 1, var4 / 2 << 24 | var11 & 16777215);
         context.method_25294(var8 + 10, var10 + 6, var8 + 30, var10 + 25, var4 / 3 << 24 | var11 & 16777215);
         kN.glyph(context, ICONS[kind], var8 + 15, var10 + 11, 10, var4 << 24 | var11 & 16777215);
         context.method_51439(var2.field_1772, var5, var8 + 38, var10 + 11, var4 << 24 | var11 & 16777215, true);
      }
   }

   public static void show(int eventKind) {
      if (eventKind >= 0 && eventKind < KEYS.length) {
         kind = eventKind;
         ticks = 120;
      }
   }

   public static void register() {
      if (!registered) {
         registered = true;
         HudRenderCallback.EVENT.register(nC::render);
      }
   }
}
