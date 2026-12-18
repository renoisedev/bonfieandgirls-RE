package ru.bonfiemod.obf;

import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import net.minecraft.class_310;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class rs {
   private static volatile boolean unavailable;
   private static Thread pump;
   private static Path outputDir;
   private static final BlockingQueue<rr> QUEUE = new LinkedBlockingQueue<>();
   private static BufferedWriter toWorker;
   private static Process worker;
   private static rq install;

   private static synchronized void markDead(Process mine) {
      if (worker == mine) {
         unavailable = true;
         worker = null;
         toWorker = null;
      }
   }

   private static void pump(Process mine, BufferedWriter input) {
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(mine.getInputStream(), StandardCharsets.UTF_8))) {
         while (mine.isAlive()) {
            rr var3 = QUEUE.poll(30L, TimeUnit.SECONDS);
            if (var3 != null) {
               JsonObject var4 = new JsonObject();
               var4.addProperty("text", var3.text());
               input.write(var4.toString());
               input.newLine();
               input.flush();
               String var5 = var2.readLine();
               if (var5 == null) {
                  break;
               }

               rk.play(new File(var5.trim()), var3.speed(), QUEUE::isEmpty);
            }
         }
      } catch (InterruptedException var14) {
         Thread.currentThread().interrupt();
      } catch (Exception var15) {
         System.err.println(var15 + "");
      } finally {
         markDead(mine);
      }
   }

   public static boolean isConfigured() {
      return !cI.getPiperPath().isBlank();
   }

   public static String voiceName() {
      rq var0 = resolve();
      if (var0 == null) {
         return "";
      } else {
         String var1 = var0.model().getFileName().toString();
         return var1.endsWith(".onnx") ? var1.substring(0, var1.length() - 5) : var1;
      }
   }

   private static void start() throws Exception {
      rq var0 = resolve();
      if (var0 == null) {
         unavailable = true;
         System.err
            .println(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","[Bonfie] Piper не найден по пути «","»: нужен piper.exe и рядом с ним модель голоса (.onnx вместе с одноимённым .json). Озвучка идёт голосом системы.">(
                  cI.getPiperPath()
               )
            );
      } else {
         if (outputDir == null || !Files.isDirectory(outputDir)) {
            outputDir = Files.createTempDirectory("bonfie-piper");
            outputDir.toFile().deleteOnExit();
         }

         ProcessBuilder var1 = new ProcessBuilder(
            var0.exe().toAbsolutePath().toString(),
            "--model",
            var0.model().toAbsolutePath().toString(),
            "--output_dir",
            outputDir.toAbsolutePath().toString(),
            "--json-input",
            "--quiet"
         );
         var1.directory(var0.exe().toAbsolutePath().getParent().toFile());
         var1.redirectErrorStream(false);
         Process var2 = var1.start();
         worker = var2;
         BufferedWriter var3 = new BufferedWriter(new OutputStreamWriter(var2.getOutputStream(), StandardCharsets.UTF_8));
         toWorker = var3;
         pump = new Thread(() -> pump(var2, var3), "bonfie-piper-tts");
         pump.setDaemon(true);
         pump.start();
         System.out.println(var0.model().getFileName() + "");
      }
   }

   public static synchronized void forget() {
      install = null;
      unavailable = false;
      QUEUE.clear();
      if (worker != null) {
         worker.destroy();
         worker = null;
      }

      toWorker = null;
   }

   private static float speedFor(CompanionVariant variant) {
      if (variant == null) {
         return 1.08F;
      } else {
         return switch (variant) {
            case CHIKU -> 1.18F;
            case FEXA -> 0.85F;
            case FRENNI -> 0.95F;
            case MARIE -> 0.9F;
            case ELORA -> 1.07F;
            case RUBIE -> 1.18F;
            case GOLDIE -> 0.7F;
            case LUCIA -> 0.98F;
            case MALO -> 0.74F;
            case RENAMON -> 0.92F;
            case ROXY -> 1.08F;
            case MIKO -> 0.94F;
            case NILE -> 1.02F;
            case SAMMY -> 0.93F;
            case POPPI -> 1.09F;
            case CELESTIA -> 0.86F;
            case BALLORA -> 0.94F;
            case FFREDDY -> 1.0F;
            case FFOXY -> 1.14F;
            case LOLBIT -> 1.2F;
            case ANKHA -> 0.96F;
            case VILMA -> 0.88F;
            case ELIZA -> 1.02F;
            case ENNI -> 1.06F;
            case FLUTTERSHY -> 0.9F;
            case RORRE -> 1.0F;
            case ARI -> 0.96F;
            case SIERA -> 0.9F;
            case FEMMI -> 1.02F;
            case MAKIMA -> 0.94F;
            case TSIRA -> 0.84F;
            case TANGLE -> 1.16F;
            case NYX -> 0.84F;
            case SKELLIGA -> 0.88F;
            case KABOOM -> 1.17F;
         };
      }
   }

   public static boolean speak(String text, CompanionVariant variant) {
      if (text != null && !text.isBlank() && isConfigured()) {
         ensureWorker();
         if (unavailable) {
            return false;
         } else {
            QUEUE.offer(new rr(text, speedFor(variant)));
            return true;
         }
      } else {
         return false;
      }
   }

   static void dropQueued() {
      QUEUE.clear();
   }

   private static synchronized void ensureWorker() {
      if (!unavailable) {
         if (pump == null || !pump.isAlive() || worker == null || !worker.isAlive()) {
            try {
               start();
            } catch (Exception var1) {
               unavailable = true;
               System.err.println(var1 + "");
            }
         }
      }
   }

   private static Path findExe(Path dir) {
      for (String var4 : new String[]{"piper.exe", "piper"}) {
         Path var5 = dir.resolve(var4);
         if (Files.isRegularFile(var5)) {
            return var5;
         }
      }

      return null;
   }

   private static Path findModel(Path dir) {
      String var1 = language();

      try {
         Path var10;
         try (Stream var2 = Files.list(dir)) {
            List var3 = var2.filter(p -> p.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".onnx"))
               .filter(
                  p -> Files.isRegularFile(
                     p.resolveSibling(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".json">(p.getFileName().toString()))
                  )
               )
               .sorted(Comparator.comparing(p -> p.getFileName().toString()))
               .toList();
            if (var3.isEmpty()) {
               return null;
            }

            for (Path var5 : var3) {
               if (var5.getFileName()
                  .toString()
                  .toLowerCase(Locale.ROOT)
                  .startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var1))) {
                  return var5;
               }
            }

            var10 = (Path)var3.get(0);
         }

         return var10;
      } catch (Exception var9) {
         return null;
      }
   }

   private static String language() {
      String var0 = class_310.method_1551().field_1690.field_1883;
      if (var0 != null && !var0.isBlank()) {
         int var1 = var0.indexOf(95);
         return (var1 > 0 ? var0.substring(0, var1) : var0).toLowerCase(Locale.ROOT);
      } else {
         return "ru";
      }
   }

   private static synchronized rq resolve() {
      rq var0 = install;
      if (var0 != null) {
         return var0;
      } else {
         Object var1 = cI.getPiperPath();
         if (var1.isBlank()) {
            return null;
         } else {
            try {
               Path var2 = Path.of(var1.trim());
               Path var3 = Files.isDirectory(var2) ? var2 : var2.getParent();
               Path var4 = Files.isDirectory(var2) ? findExe(var2) : var2;
               if (var3 != null && var4 != null && Files.isRegularFile(var4)) {
                  Path var5 = findModel(var3);
                  if (var5 == null) {
                     return null;
                  } else {
                     install = new rq(var4, var5);
                     return install;
                  }
               } else {
                  return null;
               }
            } catch (Exception var6) {
               System.err.println(var1 + var6);
               return null;
            }
         }
      }
   }

   private rs() {
   }
}
