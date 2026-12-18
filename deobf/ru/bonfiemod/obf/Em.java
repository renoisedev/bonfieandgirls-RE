package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2960;

public final class Em {
   private static final String INSTRUCTION = "Своя музыка Bonfie\n\n1. Положите нужные файлы прямо в эту папку (можно и подпапкой с альбомом).\n2. Поддерживается только OGG Vorbis с расширением .ogg.\n   MP3, WAV, FLAC, MP4, OGG с кодеком Opus и переименованные файлы не подойдут.\n   Обложку альбома при конвертации надо убрать: с ней дорожка молчит.\n   Например: ffmpeg -i песня.mp3 -vn -c:a libvorbis -q:a 5 песня.ogg\n3. Полностью перезапустите Minecraft. Мод прочитает файлы при запуске.\n4. В поездке и во вкладке «Слушать музыку» они идут после встроенных песен Bonfie.\n   При входе в мир мод пишет в чат, сколько треков нашёл и какие файлы пропустил.\n\nВ сетевой игре музыка остаётся на компьютере каждого игрока. Чтобы другой игрок\nуслышал ваш трек в своей игре, ему нужен такой же OGG с тем же именем в этой папке.\n";
   private static volatile List<Ek> entries = List.of();
   public static final String FOLDER_NAME = "Bonfie_Music";
   private static final Path DIRECTORY = FabricLoader.getInstance().getGameDir().resolve("Bonfie_Music");
   private static final String INSTRUCTION_NAME = "README.txt";
   private static boolean initialized;
   private static volatile List<El> rejected = List.of();

   public static List<Ei> tracks() {
      initialize();
      ArrayList var0 = new ArrayList(entries.size());

      for (Ek var2 : entries) {
         var0.add(var2.track());
      }

      return List.copyOf(var0);
   }

   private static Ek entryFor(Path file) {
      String var1 = file.getFileName().toString();
      String var2 = DIRECTORY.relativize(file).toString().replace('\\', '/');
      String var3 = hash(var2.toLowerCase(Locale.ROOT));
      class_2960 var4 = new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","local_music/">(var3.substring(0, 24))
      );
      String var5 = var1.substring(0, var1.length() - 4);
      return new Ek(new Ei(var4, var5), file);
   }

   static List<Ek> entries() {
      initialize();
      return entries;
   }

   static String problemOf(Path file) {
      byte[] var1;
      try (InputStream var2 = Files.newInputStream(file)) {
         var1 = var2.readNBytes(65536);
      } catch (IOException var12) {
         return "bonfie.music.local.bad_read";
      }

      int var13 = 0;
      int var3 = 0;
      boolean var4 = false;
      boolean var5 = false;

      while (var13 + 27 <= var1.length && var1[var13] == 79 && var1[var13 + 1] == 103 && var1[var13 + 2] == 103 && var1[var13 + 3] == 83) {
         int var6 = var1[var13 + 5] & 255;
         int var7 = var1[var13 + 26] & 255;
         if (var13 + 27 + var7 > var1.length) {
            break;
         }

         int var8 = 0;

         for (int var9 = 0; var9 < var7; var9++) {
            var8 += var1[var13 + 27 + var9] & 255;
         }

         int var14 = var13 + 27 + var7;
         if ((var6 & 2) == 0) {
            break;
         }

         var3++;
         if (startsWith(var1, var14, "\u0001vorbis")) {
            var4 = true;
         } else if (startsWith(var1, var14, "OpusHead")) {
            var5 = true;
         }

         var13 = var14 + var8;
      }

      if (var3 == 0) {
         return "bonfie.music.local.not_ogg";
      } else if (var5 && !var4) {
         return "bonfie.music.local.opus";
      } else if (!var4) {
         return "bonfie.music.local.not_vorbis";
      } else {
         return var3 > 1 ? "bonfie.music.local.two_streams" : null;
      }
   }

   private static List<Ek> scan() throws IOException {
      List var0;
      try (Stream var1 = Files.walk(DIRECTORY, 3)) {
         var0 = var1.filter(x$0 -> Files.isRegularFile(x$0))
            .filter(path -> path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".ogg"))
            .sorted(Comparator.comparing(path -> DIRECTORY.relativize(path).toString(), String.CASE_INSENSITIVE_ORDER))
            .toList();
      }

      ArrayList var8 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for (Path var4 : var0) {
         Object var5 = problemOf(var4);
         if (var5 != null) {
            var2.add(new El(var4.getFileName().toString(), (String)var5));
            System.err.println(var4 + var5);
         } else if (var8.size() < 128) {
            var8.add(entryFor(var4));
         }
      }

      rejected = List.copyOf(var2);
      System.out.println("" + var8.size() + DIRECTORY);
      return List.copyOf(var8);
   }

   public static List<El> rejected() {
      initialize();
      return rejected;
   }

   private static boolean startsWith(byte[] bytes, int at, String prefix) {
      if (at + prefix.length() > bytes.length) {
         return false;
      } else {
         for (int var3 = 0; var3 < prefix.length(); var3++) {
            if (bytes[at + var3] != (byte)prefix.charAt(var3)) {
               return false;
            }
         }

         return true;
      }
   }

   static byte[] soundsJson() {
      initialize();
      StringBuilder var0 = new StringBuilder("{");

      for (Ek var2 : entries) {
         if (var0.length() > 1) {
            var0.append(',');
         }

         class_2960 var3 = var2.track().soundId();
         var0.append('"').append(var3.method_12832()).append("\":{\"sounds\":[{\"name\":\"").append(var3).append("\",\"stream\":true}]}");
      }

      return var0.append('}').toString().getBytes(StandardCharsets.UTF_8);
   }

   private Em() {
   }

   public static synchronized void initialize() {
      if (!initialized) {
         initialized = true;

         try {
            Files.createDirectories(DIRECTORY);
            writeInstruction();
            entries = scan();
         } catch (IOException var1) {
            entries = List.of();
            System.err
               .println(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie] Не удалось открыть папку своей музыки: ">(
                     var1.getMessage()
                  )
               );
         }
      }
   }

   private static String hash(String value) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
         return HexFormat.of().formatHex(var1);
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static void writeInstruction() throws IOException {
      Path var0 = DIRECTORY.resolve("README.txt");
      if (Files.exists(var0)) {
         String var1 = Files.readString(var0, StandardCharsets.UTF_8);
         if (var1.contains("Opus")) {
            return;
         }
      }

      Files.writeString(
         var0,
         "Своя музыка Bonfie\n\n1. Положите нужные файлы прямо в эту папку (можно и подпапкой с альбомом).\n2. Поддерживается только OGG Vorbis с расширением .ogg.\n   MP3, WAV, FLAC, MP4, OGG с кодеком Opus и переименованные файлы не подойдут.\n   Обложку альбома при конвертации надо убрать: с ней дорожка молчит.\n   Например: ffmpeg -i песня.mp3 -vn -c:a libvorbis -q:a 5 песня.ogg\n3. Полностью перезапустите Minecraft. Мод прочитает файлы при запуске.\n4. В поездке и во вкладке «Слушать музыку» они идут после встроенных песен Bonfie.\n   При входе в мир мод пишет в чат, сколько треков нашёл и какие файлы пропустил.\n\nВ сетевой игре музыка остаётся на компьютере каждого игрока. Чтобы другой игрок\nуслышал ваш трек в своей игре, ему нужен такой же OGG с тем же именем в этой папке.\n",
         StandardCharsets.UTF_8
      );
   }

   public static Path directory() {
      return DIRECTORY;
   }
}
