package ru.bonfiemod.obf;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class lE {
   private static int imageWidth;
   private static final class_2960 TEXTURE_ID = new class_2960("bonfie", "dynamic/novel_portrait_background");
   private static Path selected;
   private static class_2960 texture;
   private static int imageHeight;

   private static List<Path> images(class_310 client) {
      Path var1 = client.field_1697.toPath().resolve("screenshots");
      if (!Files.isDirectory(var1)) {
         return List.of();
      } else {
         try {
            List var3;
            try (Stream var2 = Files.list(var1)) {
               var3 = var2.filter(lE::isImage).sorted(Comparator.comparing(path -> path.getFileName().toString(), String.CASE_INSENSITIVE_ORDER)).toList();
            }

            return var3;
         } catch (Exception var7) {
            return List.of();
         }
      }
   }

   private lE() {
   }

   public static void next(class_310 client) {
      select(client, 1);
   }

   public static boolean clear(class_310 client) {
      boolean var1 = texture != null;
      client.method_1531().method_4615(TEXTURE_ID);
      texture = null;
      selected = null;
      imageWidth = 0;
      imageHeight = 0;
      if (var1) {
         message(client, class_2561.method_43471("bonfie.novel.portrait_background_reset_done"));
      }

      return var1;
   }

   public static String selectedName() {
      return selected == null ? "" : selected.getFileName().toString();
   }

   private static boolean load(class_310 client, Path file) {
      class_1011 var2 = null;

      try {
         boolean var6;
         try (InputStream var3 = Files.newInputStream(file)) {
            var2 = class_1011.method_4309(var3);
            int var4 = var2.method_4307();
            int var5 = var2.method_4323();
            client.method_1531().method_4615(TEXTURE_ID);
            client.method_1531().method_4616(TEXTURE_ID, new class_1043(var2));
            texture = TEXTURE_ID;
            imageWidth = var4;
            imageHeight = var5;
            var6 = true;
         }

         return var6;
      } catch (Exception var9) {
         if (var2 != null) {
            var2.close();
         }

         System.err.println(var9 + "");
         return false;
      }
   }

   public static void draw(class_332 context, int x, int y, int width, int height) {
      if (texture != null && imageWidth > 0 && imageHeight > 0 && width > 0 && height > 0) {
         float var5 = Math.max((float)width / imageWidth, (float)height / imageHeight);
         int var6 = Math.max(1, Math.round(imageWidth * var5));
         int var7 = Math.max(1, Math.round(imageHeight * var5));
         int var8 = x + (width - var6) / 2;
         int var9 = y + (height - var7) / 2;
         context.method_44379(x, y, x + width, y + height);
         context.method_25291(texture, var8, var9, 0, 0.0F, 0.0F, var6, var7, imageWidth, imageHeight);
         context.method_44380();
      }
   }

   public static boolean hasImage() {
      return texture != null;
   }

   private static boolean isImage(Path path) {
      if (!Files.isRegularFile(path)) {
         return false;
      } else {
         String var1 = path.getFileName().toString().toLowerCase(Locale.ROOT);
         return var1.endsWith(".png") || var1.endsWith(".jpg") || var1.endsWith(".jpeg");
      }
   }

   public static void previous(class_310 client) {
      select(client, -1);
   }

   private static void message(class_310 client, class_2561 text) {
      if (client.field_1724 != null) {
         client.field_1724.method_7353(text, true);
      }
   }

   private static void select(class_310 client, int direction) {
      List var2 = images(client);
      if (var2.isEmpty()) {
         message(client, class_2561.method_43471("bonfie.novel.portrait_background_missing"));
      } else {
         int var3 = var2.indexOf(selected);
         if (var3 < 0) {
            var3 = direction > 0 ? -1 : 0;
         }

         for (int var4 = 1; var4 <= var2.size(); var4++) {
            Path var5 = (Path)var2.get(Math.floorMod(var3 + direction * var4, var2.size()));
            if (load(client, var5)) {
               selected = var5;
               message(client, class_2561.method_43469("bonfie.novel.portrait_background_changed", new Object[]{var5.getFileName().toString()}));
               return;
            }
         }

         message(client, class_2561.method_43471("bonfie.novel.portrait_background_missing"));
      }
   }
}
