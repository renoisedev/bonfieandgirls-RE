package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_156;
import net.minecraft.class_1761;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_7923;
import ru.bonfiemod.client.render.BonfieHeadIcon;

public final class kQ {
   private static final class_2960 FOOD_ICON = new class_2960("bonfie", "textures/gui/creative/food.png");
   private static final class_2960 MIND_ICON = new class_2960("bonfie", "textures/gui/creative/mind_blocks.png");
   private static final class_2960 VIRTUAL_ICON = new class_2960("bonfie", "textures/gui/creative/virtual_space.png");

   private static int tint(int base, int accent, float amount) {
      int var3 = (int)((base >>> 16 & 0xFF) * (1.0F - amount) + (accent >>> 16 & 0xFF) * amount);
      int var4 = (int)((base >>> 8 & 0xFF) * (1.0F - amount) + (accent >>> 8 & 0xFF) * amount);
      int var5 = (int)((base & 0xFF) * (1.0F - amount) + (accent & 0xFF) * amount);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private kQ() {
   }

   public static kP palette(class_1761 group) {
      class_2960 var1 = class_7923.field_44687.method_10221(group);
      if (var1 != null && var1.method_12836().equals("bonfie")) {
         String var2 = var1.method_12832();

         return switch (var2) {
            case "parts" -> new kP(-4814092, -862209, -13622721, -14870742);
            case "food" -> new kP(-938089, -7493, -12440778, -14083031);
            case "mind_blocks" -> new kP(-9908537, -3407888, -14665410, -15260370);
            case "virtual_space" -> new kP(-6560918, -1638448, -14270422, -15193827);
            default -> null;
         };
      } else {
         return null;
      }
   }

   public static void icon(class_332 context, class_1761 group, int x, int y, int size) {
      class_2960 var5 = class_7923.field_44687.method_10221(group);
      if (var5 != null) {
         if (var5.method_12832().equals("parts")) {
            BonfieHeadIcon.draw(context, x - 3, y - 3, size + 6);
         } else {
            String var7 = var5.method_12832();

            class_2960 var6 = switch (var7) {
               case "food" -> FOOD_ICON;
               case "mind_blocks" -> MIND_ICON;
               case "virtual_space" -> VIRTUAL_ICON;
               default -> null;
            };
            if (var6 != null) {
               RenderSystem.enableBlend();
               context.method_25293(var6, x, y, size, size, 0.0F, 0.0F, 128, 128, 128, 128);
               RenderSystem.disableBlend();
            } else {
               context.method_51427(group.method_7747(), x + (size - 16) / 2, y + (size - 16) / 2);
            }
         }
      }
   }

   public static void frame(class_332 c, int x, int y, int width, int height, int color) {
      c.method_25294(x + 1, y, x + width - 1, y + 1, color);
      c.method_25294(x + 1, y + height - 1, x + width - 1, y + height, color);
      c.method_25294(x, y + 1, x + 1, y + height - 1, color);
      c.method_25294(x + width - 1, y + 1, x + width, y + height - 1, color);
   }

   private static void slot(class_332 c, int x, int y, kP p) {
      c.method_25294(x, y, x + 18, y + 18, tint(5984360, p.accent(), 0.22F));
      c.method_25296(x + 1, y + 1, x + 17, y + 17, tint(11708093, p.accent(), 0.15F), tint(13419220, p.light(), 0.18F));
      c.method_25294(x + 1, y + 1, x + 17, y + 2, tint(8747151, p.accent(), 0.18F));
   }

   public static void panel(class_332 c, int x, int y, int width, int height, kP p) {
      c.method_25296(x, y, x + width, y + height, p.top(), p.bottom());
      frame(c, x, y, width, height, p.accent());
      c.method_25294(x + 3, y + 3, x + width - 3, y + 15, -2146366180);
      c.method_25294(x + 5, y + 15, x + width - 5, y + 16, 1615545177);

      for (int var6 = 0; var6 < 5; var6++) {
         for (int var7 = 0; var7 < 9; var7++) {
            slot(c, x + 8 + var7 * 18, y + 17 + var6 * 18, p);
         }
      }

      c.method_25294(x + 7, y + 108, x + 171, y + 109, -2140775823);

      for (int var8 = 0; var8 < 9; var8++) {
         slot(c, x + 8 + var8 * 18, y + 111, p);
      }

      c.method_25294(x + 175, y + 18, x + 187, y + 128, -15527652);
      frame(c, x + 175, y + 18, 12, 110, -11516322);
      int var9 = 100 + (int)(35.0 * (1.0 + Math.sin(time() * 2.3)));
      c.method_25294(x + 3, y + height - 3, x + width - 3, y + height - 2, var9 << 24 | p.accent() & 16777215);
      if (time() > 0.0) {
         int var10 = (int)(time() * 28.0) % (width - 12);
         c.method_25294(x + 6 + var10, y + 1, Math.min(x + width - 2, x + 18 + var10), y + 2, p.light());
      }
   }

   public static double time() {
      return dl.enabled(dk.UI_ANIMATIONS) ? class_156.method_658() / 1000.0 : 0.0;
   }
}
