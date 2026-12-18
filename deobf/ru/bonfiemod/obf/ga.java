package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.Last;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class ga {
   private static int cooldown;
   private static final double FADE = 15.0;
   private static final int RESCAN_TICKS = 40;
   private static final int RADIUS = 14;
   private static final List<fZ> FOUND = new ArrayList<>();

   private static void line(class_287 buffer, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, float r, float g, float b, float a) {
      buffer.method_22918(m, x1, y1, z1).method_22915(r, g, b, a).method_1344();
      buffer.method_22918(m, x2, y2, z2).method_22915(r, g, b, a).method_1344();
   }

   private ga() {
   }

   private static void tick(class_310 client) {
      if (client.field_1724 != null && client.field_1687 != null && client.field_1724.method_6059(sS.MECHANICAL_INTERVENTION)) {
         if (--cooldown <= 0) {
            cooldown = 40;
            scan(client.field_1687, client.field_1724.method_24515());
         }
      } else {
         FOUND.clear();
         cooldown = 0;
      }
   }

   private static void scan(class_638 world, class_2338 centre) {
      FOUND.clear();
      class_2339 var2 = new class_2339();
      short var3 = 196;

      for (int var4 = -14; var4 <= 14; var4++) {
         for (int var5 = -14; var5 <= 14; var5++) {
            for (int var6 = -14; var6 <= 14; var6++) {
               if (var4 * var4 + var5 * var5 + var6 * var6 <= var3) {
                  var2.method_10103(centre.method_10263() + var4, centre.method_10264() + var5, centre.method_10260() + var6);
                  class_2680 var7 = world.method_8320(var2);
                  if (!var7.method_26215()) {
                     int var8 = oreColor(var7);
                     if (var8 >= 0) {
                        FOUND.add(new fZ(var2.method_10062(), (var8 >> 16 & 0xFF) / 255.0F, (var8 >> 8 & 0xFF) / 255.0F, (var8 & 0xFF) / 255.0F));
                     }
                  }
               }
            }
         }
      }
   }

   private static int oreColor(class_2680 state) {
      String var1 = class_7923.field_41175.method_10221(state.method_26204()).method_12832();
      if (var1.equals("ancient_debris")) {
         return 10120015;
      } else if (!var1.endsWith("_ore")) {
         return -1;
      } else if (var1.contains("diamond")) {
         return 6088416;
      } else if (var1.contains("gold")) {
         return 16765514;
      } else if (var1.contains("iron")) {
         return 14729376;
      } else if (var1.contains("copper")) {
         return 14711609;
      } else if (var1.contains("redstone")) {
         return 16728128;
      } else if (var1.contains("lapis")) {
         return 3894240;
      } else if (var1.contains("emerald")) {
         return 3989611;
      } else if (var1.contains("coal")) {
         return 5921370;
      } else {
         return var1.contains("quartz") ? 15788768 : 12632319;
      }
   }

   private static void box(class_287 buffer, Matrix4f m, float x, float y, float z, float r, float g, float b, float a) {
      float var9 = x + 1.0F;
      float var10 = y + 1.0F;
      float var11 = z + 1.0F;
      line(buffer, m, x, y, z, var9, y, z, r, g, b, a);
      line(buffer, m, var9, y, z, var9, y, var11, r, g, b, a);
      line(buffer, m, var9, y, var11, x, y, var11, r, g, b, a);
      line(buffer, m, x, y, var11, x, y, z, r, g, b, a);
      line(buffer, m, x, var10, z, var9, var10, z, r, g, b, a);
      line(buffer, m, var9, var10, z, var9, var10, var11, r, g, b, a);
      line(buffer, m, var9, var10, var11, x, var10, var11, r, g, b, a);
      line(buffer, m, x, var10, var11, x, var10, z, r, g, b, a);
      line(buffer, m, x, y, z, x, var10, z, r, g, b, a);
      line(buffer, m, var9, y, z, var9, var10, z, r, g, b, a);
      line(buffer, m, var9, y, var11, var9, var10, var11, r, g, b, a);
      line(buffer, m, x, y, var11, x, var10, var11, r, g, b, a);
   }

   private static void render(class_4587 matrices, class_243 camera) {
      if (!FOUND.isEmpty()) {
         RenderSystem.setShader(class_757::method_34540);
         RenderSystem.enableBlend();
         RenderSystem.defaultBlendFunc();
         RenderSystem.disableDepthTest();
         RenderSystem.disableCull();
         RenderSystem.lineWidth(2.0F);
         Matrix4f var2 = matrices.method_23760().method_23761();
         class_289 var3 = class_289.method_1348();
         class_287 var4 = var3.method_1349();
         var4.method_1328(class_5596.field_29344, class_290.field_1576);

         for (fZ var6 : FOUND) {
            double var7 = var6.pos().method_10263() - camera.field_1352;
            double var9 = var6.pos().method_10264() - camera.field_1351;
            double var11 = var6.pos().method_10260() - camera.field_1350;
            double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
            float var15 = (float)Math.max(0.0, Math.min(0.85, (15.0 - var13) / 15.0));
            if (!(var15 <= 0.02F)) {
               box(var4, var2, (float)var7, (float)var9, (float)var11, var6.red(), var6.green(), var6.blue(), var15);
            }
         }

         var3.method_1350();
         RenderSystem.lineWidth(1.0F);
         RenderSystem.enableCull();
         RenderSystem.enableDepthTest();
         RenderSystem.disableBlend();
      }
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(ga::tick);
      WorldRenderEvents.LAST.register((Last)context -> render(context.matrixStack(), context.camera().method_19326()));
   }
}
