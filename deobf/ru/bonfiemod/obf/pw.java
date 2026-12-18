package ru.bonfiemod.obf;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;

public final class pw {
   private static final Map<class_2960, File> FILES = new HashMap<>();
   private static boolean swept;
   private static final String[] LEGACY = new String[]{"bonfie-menu-music", "bonfie-novel-music", "bonfie-runner-", "bonfie-virtual-music"};

   private pw() {
   }

   private static synchronized File fileOf(class_310 client, class_2960 track) throws IOException {
      File var2 = FILES.get(track);
      if (var2 != null && var2.isFile() && var2.length() > 0L) {
         return var2;
      } else {
         Path var3 = directory();
         if (!swept) {
            swept = true;
            sweep(var3);
         }

         String var4 = hash(track.toString());
         Path var5 = Files.createTempFile(var3, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","-">(var4), ".part");

         try (InputStream var6 = ((class_3298)client.method_1478().method_14486(track).orElseThrow()).method_14482()) {
            Files.copy(var6, var5, StandardCopyOption.REPLACE_EXISTING);
         } catch (RuntimeException | IOException var12) {
            Files.deleteIfExists(var5);
            throw var12;
         }

         Path var14 = var3.resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".ogg">(var4));

         try {
            Files.move(var5, var14, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            var2 = var14.toFile();
         } catch (IOException var10) {
            var2 = var5.toFile();
         }

         var2.deleteOnExit();
         FILES.put(track, var2);
         return var2;
      }
   }

   private static Path directory() throws IOException {
      Path var0 = Paths.get(System.getProperty("java.io.tmpdir"), "bonfie-music-cache");
      Files.createDirectories(var0);
      return var0;
   }

   private static void deleteQuietly(Path file) {
      try {
         if (Files.isRegularFile(file)) {
            Files.deleteIfExists(file);
         }
      } catch (IOException var2) {
      }
   }

   private static void sweep(Path dir) {
      try (DirectoryStream var1 = Files.newDirectoryStream(dir)) {
         for (Path var3 : var1) {
            deleteQuietly(var3);
         }
      } catch (IOException var14) {
      }

      try (DirectoryStream var15 = Files.newDirectoryStream(dir.getParent(), "bonfie-*.ogg")) {
         for (Path var17 : var15) {
            String var4 = var17.getFileName().toString();

            for (String var8 : LEGACY) {
               if (var4.startsWith(var8)) {
                  deleteQuietly(var17);
                  break;
               }
            }
         }
      } catch (IOException var12) {
      }
   }

   private static String hash(String id) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-1").digest(id.getBytes(StandardCharsets.UTF_8));
         StringBuilder var2 = new StringBuilder();

         for (int var3 = 0; var3 < 10; var3++) {
            var2.append(String.format("%02x", var1[var3]));
         }

         return var2.toString();
      } catch (NoSuchAlgorithmException var4) {
         throw new IllegalStateException(var4);
      }
   }

   public static InputStream open(class_310 client, class_2960 track) throws IOException {
      return new BufferedInputStream(new FileInputStream(fileOf(client, track)));
   }
}
