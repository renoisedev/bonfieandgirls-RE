package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class cW {
   private static final class_2960[] ICONS = new class_2960[]{
      new class_2960("bonfie", "textures/gui/dim/inner.png"),
      new class_2960("bonfie", "textures/gui/dim/overworld.png"),
      new class_2960("bonfie", "textures/gui/dim/nether.png"),
      new class_2960("bonfie", "textures/gui/dim/end.png"),
      new class_2960("bonfie", "textures/gui/dim/body.png"),
      new class_2960("bonfie", "textures/gui/dim/virtual.png")
   };
   private static final int LENGTH = 70;
   private static class_2561 title = class_2561.method_43473();
   private static int icon;
   private static final int ICON = 48;
   private static int ticksLeft;

   private cW() {
   }

   private static float fade() {
      float var0 = ticksLeft / 70.0F;
      if (var0 > 0.75F) {
         return (1.0F - var0) * 4.0F;
      } else {
         return var0 < 0.25F ? var0 * 4.0F : 1.0F;
      }
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (ticksLeft > 0) {
            ticksLeft--;
         }
      });
      HudRenderCallback.EVENT.register((HudRenderCallback)(ctx, tickDelta) -> {
         if (ticksLeft > 0) {
            class_310 var2 = class_310.method_1551();
            if (var2.field_1724 != null && !var2.field_1690.field_1842) {
               draw(ctx, var2);
            }
         }
      });
   }

   private static void draw(class_332 ctx, class_310 client) {
      float var2 = fade();
      int var3 = client.method_22683().method_4486();
      int var4 = client.method_22683().method_4502();
      int var5 = client.field_1772.method_27525(title);
      int var6 = 58 + var5 + 24;
      int var7 = (var3 - var6) / 2;
      int var8 = var4 / 2 - 24 - 20;
      int var9 = (int)(var2 * 255.0F) << 24;
      ctx.method_25294(var7, var8, var7 + var6, var8 + 48 + 12, var9 & 0xFF000000 | 1053720);
      ctx.method_25294(var7, var8, var7 + var6, var8 + 1, var9 & 0xFF000000 | 11065599);
      RenderSystem.enableBlend();
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var2);
      ctx.method_25293(ICONS[icon], var7 + 12, var8 + 6, 48, 48, 0.0F, 0.0F, 64, 64, 64, 64);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.disableBlend();
      int var10 = (int)(var2 * 255.0F) << 24 | 15267071;
      ctx.method_27535(client.field_1772, title, var7 + 12 + 48 + 10, var8 + 6 + 20, var10);
   }

   public static void show(int kind, String titleKey, String nameKey) {
      icon = Math.max(0, Math.min(ICONS.length - 1, kind));
      title = nameKey.isEmpty() ? class_2561.method_43471(titleKey) : class_2561.method_43469(titleKey, new Object[]{class_2561.method_43471(nameKey)});
      ticksLeft = 70;
   }
}
