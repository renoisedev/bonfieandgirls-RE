package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public final class ez {
   private static final EnumMap<rW, class_2960> COVERS = new EnumMap<>(rW.class);
   public static final int WHITE = -788993;
   public static final int[] LANES = new int[]{-3899905, -10298881, -7214966, -32865};
   public static final int MUTED = -5458482;

   static {
      for (rW var3 : rW.values()) {
         COVERS.put(var3, new class_2960("bonfie", var3.coverPath()));
      }
   }

   public static void equalizer(class_332 ctx, int x, int y, int width, int height, rW song, double millis) {
      double var8 = animated() ? song.beatAt(millis) : 0.0;
      int var10 = Math.max(1, Math.min(32, width / 5));

      for (int var11 = 0; var11 < var10; var11++) {
         double var12 = 0.28 + 0.72 * Math.abs(Math.sin(var11 * 1.37 + var8 * Math.PI / 2.0) * Math.cos(var11 * 0.41 - var8 * Math.PI / 4.0));
         int var14 = Math.max(2, (int)(var12 * height));
         int var15 = x + var11 * width / var10;
         ctx.method_25294(var15, y + height - var14, var15 + Math.max(1, width / var10 - 2), y + height, alpha(accent(song), 0.3F + 0.4F * (float)var12));
      }
   }

   public static class_2561 genre(rW song) {
      return class_2561.method_43471(switch (song) {
         case BLUE -> "bonfie.ddr.design.genre_blue";
         case MONEY_ON_THE_DASH -> "bonfie.ddr.design.genre_money";
         case ON_THE_FLOOR -> "bonfie.ddr.design.genre_floor";
         case ROCK_MY_BODY -> "bonfie.ddr.design.genre_rock";
         case BAD_BOY -> "bonfie.ddr.design.genre_bad_boy";
         case ANGEL_OF_DARKNESS -> "bonfie.ddr.design.genre_angel";
         case TAKE_IT_OFF -> "bonfie.ddr.design.genre_take_it_off";
         case WITHOUT_STOPPING -> "bonfie.ddr.design.genre_without_stopping";
         case QUEEN_OF_THE_DANCE_FLOOR -> "bonfie.ddr.design.genre_queen_of_the_dance_floor";
         case TANGO -> "bonfie.ddr.design.genre_tango";
         case SCARLET_LOVE -> "bonfie.ddr.design.genre_scarlet_love";
         case QUEEN_OF_THE_NIGHT -> "bonfie.ddr.design.genre_queen_of_the_night";
         case DRUNK_BAR -> "bonfie.ddr.design.genre_drunk_bar";
      });
   }

   public static int accent(rW song) {
      return switch (song) {
         case BLUE -> -10040065;
         case MONEY_ON_THE_DASH -> -13450;
         case ON_THE_FLOOR -> -31316;
         case ROCK_MY_BODY -> -8851771;
         case BAD_BOY -> -42418;
         case ANGEL_OF_DARKNESS -> -5800961;
         case TAKE_IT_OFF -> -25640;
         case WITHOUT_STOPPING -> -10951214;
         case QUEEN_OF_THE_DANCE_FLOOR -> -11143;
         case TANGO -> -1543566;
         case SCARLET_LOVE -> -31837;
         case QUEEN_OF_THE_NIGHT -> -5595393;
         case DRUNK_BAR -> -935572;
      };
   }

   public static void centered(class_332 ctx, class_327 font, class_2561 text, float x, float y, float maxWidth, float scale, int color) {
      float var8 = Math.min(scale, maxWidth / Math.max(1, font.method_27525(text)));
      text(ctx, font, text, x - font.method_27525(text) * var8 / 2.0F, y, maxWidth, var8, color);
   }

   public static String duration(int millis) {
      int var1 = Math.max(0, millis / 1000);
      return String.format(Locale.ROOT, "%d:%02d", var1 / 60, var1 % 60);
   }

   public static boolean animated() {
      return dl.enabled(dk.UI_ANIMATIONS);
   }

   public static void text(class_332 ctx, class_327 font, class_2561 text, float x, float y, float maxWidth, float scale, int color) {
      if (color >>> 24 >= 4) {
         float var8 = Math.min(scale, maxWidth / Math.max(1, font.method_27525(text)));
         class_4587 var9 = ctx.method_51448();
         var9.method_22903();
         var9.method_46416(x, y, 0.0F);
         var9.method_22905(var8, var8, 1.0F);
         ctx.method_51439(font, text, 0, 0, color, false);
         var9.method_22909();
      }
   }

   public static void surface(class_332 ctx, int x, int y, int w, int h, int accent) {
      ctx.method_25294(x - 2, y + 4, x + w + 2, y + h + 3, 570425344);
      ctx.method_25296(x, y, x + w, y + h, -233432534, -234090725);
      outline(ctx, x, y, w, h, -13617075);
      ctx.method_25294(x + 1, y + 1, x + w - 1, y + 2, alpha(accent, 0.18F));
   }

   public static void arrow(class_332 ctx, int x, int y, int lane, int color, boolean filled, float scale) {
      class_4587 var7 = ctx.method_51448();
      var7.method_22903();
      var7.method_46416(x, y, 0.0F);
      var7.method_22905(scale, scale, 1.0F);

      var7.method_22907(class_7833.field_40718.rotationDegrees(switch (lane) {
         case 0 -> -90.0F;
         case 1 -> 180.0F;
         default -> 0.0F;
         case 3 -> 90.0F;
      }));
      upArrow(ctx, 15, 6, 13, alpha(color, 0.12F));
      upArrow(ctx, 12, 5, 11, -16118504);
      upArrow(ctx, 11, 4, 10, color);
      if (!filled) {
         upArrow(ctx, 8, 2, 8, -15394003);
      } else {
         for (int var8 = 0; var8 < 7; var8++) {
            ctx.method_25294(-var8, -9 + var8, var8 + 1, -8 + var8, alpha(-788993, 0.28F));
         }
      }

      var7.method_22909();
   }

   public static void pill(class_332 ctx, class_327 font, class_2561 label, int x, int y, int w, int color) {
      ctx.method_25294(x, y, x + w, y + 17, alpha(color, 0.1F));
      outline(ctx, x, y, w, 17, alpha(color, 0.27F));
      centered(ctx, font, label, x + w / 2.0F, y + 5, w - 10, 0.85F, color);
   }

   public static int alpha(int color, float opacity) {
      return Math.round(255.0F * class_3532.method_15363(opacity, 0.0F, 1.0F)) << 24 | color & 16777215;
   }

   public static void cover(class_332 ctx, rW song, int x, int y, int size) {
      ctx.method_25293(COVERS.get(song), x, y, size, size, 0.0F, 0.0F, 512, 512, 512, 512);
   }

   private ez() {
   }

   private static void upArrow(class_332 ctx, int radius, int stem, int tail, int color) {
      for (int var5 = 0; var5 <= radius; var5++) {
         int var6 = Math.max(1, var5);
         ctx.method_25294(-var6, -radius + var5, var6 + 1, -radius + var5 + 1, color);
      }

      ctx.method_25294(-stem, 0, stem + 1, tail, color);
   }

   public static void outline(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + 1, color);
      ctx.method_25294(x, y + h - 1, x + w, y + h, color);
      ctx.method_25294(x, y, x + 1, y + h, color);
      ctx.method_25294(x + w - 1, y, x + w, y + h, color);
   }
}
