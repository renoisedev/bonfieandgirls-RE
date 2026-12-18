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
import java.nio.file.LinkOption;
import java.nio.file.attribute.FileAttribute;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.rk;
import ru.bonfiemod.obf.rq;
import ru.bonfiemod.obf.rr;

public final class rs {
   static volatile boolean unavailable;
   static Thread pump;
   static Path outputDir;
   static final BlockingQueue<rr> QUEUE = new LinkedBlockingQueue<>();
   static BufferedWriter toWorker;
   static Process worker;
   static rq install;

   static synchronized void markDead(Process mine) {
      if (worker == mine) {
         unavailable = true;
         worker = null;
         toWorker = null;
      }
   }

   static void pump(Process process, BufferedWriter bufferedWriter) {
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));){
            while (process.isAlive()) {
                rr rr2 = QUEUE.poll(30L, TimeUnit.SECONDS);
                if (rr2 == null) continue;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("text", rr2.text());
                bufferedWriter.write(jsonObject.toString());
                bufferedWriter.newLine();
                bufferedWriter.flush();
                String string = bufferedReader.readLine();
                if (string == null) {
                    break;
                }
                rk.play(new File(string.trim()), rr2.speed(), QUEUE::isEmpty);
            }
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Piper оборвался: " + ((Exception)exception))));
        }
        finally {
            rs.markDead(process);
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

   static void start() throws Exception {
        BufferedWriter bufferedWriter;
        Process process;
        rq rq2 = rs.resolve();
        if (rq2 == null) {
            unavailable = true;
            System.err.println((String)((Object)("[Bonfie] Piper не найден по пути «" + ((String)cI.getPiperPath()) + "»: нужен piper.exe и рядом с ним модель голоса (.onnx вместе с одноимённым .json). Озвучка идёт голосом системы.")));
            return;
        }
        if (outputDir == null || !Files.isDirectory(outputDir, new LinkOption[0])) {
            outputDir = Files.createTempDirectory("bonfie-piper", new FileAttribute[0]);
            outputDir.toFile().deleteOnExit();
        }
        ProcessBuilder processBuilder = new ProcessBuilder(rq2.exe().toAbsolutePath().toString(), "--model", rq2.model().toAbsolutePath().toString(), "--output_dir", outputDir.toAbsolutePath().toString(), "--json-input", "--quiet");
        processBuilder.directory(rq2.exe().toAbsolutePath().getParent().toFile());
        processBuilder.redirectErrorStream(false);
        worker = process = processBuilder.start();
        toWorker = bufferedWriter = new BufferedWriter(new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8));
        pump = new Thread(() -> rs.pump(process, bufferedWriter), "bonfie-piper-tts");
        pump.setDaemon(true);
        pump.start();
        System.out.println((String)((Object)("[Bonfie] Местная озвучка: Piper, голос " + ((Path)rq2.model().getFileName()) + ".")));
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

   static float speedFor(CompanionVariant variant) {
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

   static synchronized void ensureWorker() {
        if (unavailable) {
            return;
        }
        if (pump != null && pump.isAlive() && worker != null && worker.isAlive()) {
            return;
        }
        try {
            rs.start();
        }
        catch (Exception exception) {
            unavailable = true;
            System.err.println((String)((Object)("[Bonfie] Piper не запустился: " + ((Exception)exception))));
        }
    }

   static Path findExe(Path dir) {
      for (String var4 : new String[]{"piper.exe", "piper"}) {
         Path var5 = dir.resolve(var4);
         if (Files.isRegularFile(var5)) {
            return var5;
         }
      }

      return null;
   }

   static Path findModel(Path dir) {
      String var1 = language();

      try {
         Path var10;
         try (Stream<Path> var2 = Files.list(dir)) {
            List<java.nio.file.Path> var3 = var2.filter(p -> p.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".onnx"))
               .filter(
                  p -> Files.isRegularFile(
                     p.resolveSibling((p.getFileName().toString()) + ".json")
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
                  .startsWith((var1) + "_")) {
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

   static String language() {
      String var0 = class_310.method_1551().field_1690.field_1883;
      if (var0 != null && !var0.isBlank()) {
         int var1 = var0.indexOf(95);
         return (var1 > 0 ? var0.substring(0, var1) : var0).toLowerCase(Locale.ROOT);
      } else {
         return "ru";
      }
   }

   static synchronized rq resolve() {
        rq rq2 = install;
        if (rq2 != null) {
            return rq2;
        }
        String string = cI.getPiperPath();
        if (string.isBlank()) {
            return null;
        }
        try {
            Path path;
            Path path2 = Path.of(string.trim(), new String[0]);
            Path path3 = Files.isDirectory(path2, new LinkOption[0]) ? path2 : path2.getParent();
            Path path4 = path = Files.isDirectory(path2, new LinkOption[0]) ? rs.findExe(path2) : path2;
            if (path3 == null || path == null || !Files.isRegularFile(path, new LinkOption[0])) {
                return null;
            }
            Path path5 = rs.findModel(path3);
            if (path5 == null) {
                return null;
            }
            install = new rq(path, path5);
            return install;
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не разобрать путь к Piper (" + ((String)string) + "): " + ((Exception)exception))));
            return null;
        }
    }

   rs() {
   }
}
