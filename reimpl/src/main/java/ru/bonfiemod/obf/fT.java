package ru.bonfiemod.obf;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.Reader;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Collection;
import ru.bonfiemod.obf.fS;
import ru.bonfiemod.obf.sl;

@Environment(EnvType.CLIENT)
public final class fT {
   static final Logger LOG = LoggerFactory.getLogger("bonfie-director");

   static String uniqueName(Path path, String string) {
        if (!Files.exists(path.resolve(string), new LinkOption[0])) {
            return string;
        }
        String string2 = string.substring(0, string.length() - ".json".length());
        for (int i = 2; i < 1000; ++i) {
            String callSite = (((String)string2) + "_" + ((int)i) + ".json");
            if (Files.exists(path.resolve((String)((Object)callSite)), new LinkOption[0])) continue;
            return callSite;
        }
        return (((String)string2) + "_" + ((long)System.currentTimeMillis()) + ".json");
    }

   public static Path ensureFolder() throws IOException {
      Path var0 = folder();
      Files.createDirectories(var0);
      return var0;
   }

   fT() {
   }

   public static String save(sl anim, String file) throws IOException {
      Path var2 = ensureFolder();
      String var3 = file != null && !file.isBlank() ? file : uniqueName(var2, fileNameFor(anim.name));
      Path var4 = var2.resolve(var3);
      Path var5 = var2.resolve((var3) + ".tmp");

      try (BufferedWriter var6 = Files.newBufferedWriter(var5, StandardCharsets.UTF_8)) {
         var6.write(anim.toJson());
      }

      Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      return var3;
   }

   static String fileNameFor(String title) {
      String var1 = title == null ? "" : title.strip();
      var1 = var1.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_").replaceAll("\\s+", "_");
      if (var1.isEmpty() || var1.matches("[._]+")) {
         var1 = "animation";
      }

      if (var1.length() > 48) {
         var1 = var1.substring(0, 48);
      }

      return (var1) + ".json";
   }

   public static sl read(Path p) {
      try {
         sl var2;
         try (BufferedReader var1 = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
            var2 = sl.fromJson(var1);
         }

         return var2;
      } catch (RuntimeException | IOException var6) {
         LOG.warn("[Bonfie] Анимация {} не читается: {}", p.getFileName(), var6.getMessage());
         return null;
      }
   }

   public static boolean delete(String file) {
      try {
         return Files.deleteIfExists(folder().resolve(file));
      } catch (IOException var2) {
         return false;
      }
   }

   static long modified(Path p) {
      try {
         return Files.getLastModifiedTime(p).toMillis();
      } catch (IOException var2) {
         return 0L;
      }
   }

   public static List<fS> list() {
      ArrayList<fS> var0 = new ArrayList();
      Path var1 = folder();
      if (Files.isDirectory(var1)) {
         try (Stream<Path> var2 = Files.list(var1)) {
            var2.filter(p -> p.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".json"))
               .sorted(Comparator.comparingLong(fT::modified).reversed())
               .forEach(p -> {
                  sl var2x = read(p);
                  if (var2x != null) {
                     var0.add(new fS(p.getFileName().toString(), false, var2x));
                  }
               });
         } catch (IOException var7) {
            LOG.warn("[Bonfie] Папка анимаций не читается: {}", var7.getMessage());
         }
      }

      ArrayList var8 = new ArrayList();
      class_310 var3 = class_310.method_1551();
      if (var3.method_1478() != null) {
         Map<net.minecraft.class_2960, net.minecraft.class_3298> var4 = var3.method_1478().method_14488("director", id -> id.method_12836().equals("bonfie") && id.method_12832().endsWith(".json"));
         var4.entrySet().stream().sorted(Entry.comparingByKey()).forEach(e -> {
            try (BufferedReader var2x = ((class_3298)e.getValue()).method_43039()) {
               String var3x = ((class_2960)e.getKey()).method_12832().substring("director/".length());
               var8.add(new fS(var3x, true, sl.fromJson(var2x)));
            } catch (RuntimeException | IOException var7x) {
               LOG.warn("[Bonfie] Встроенная анимация {} не читается: {}", e.getKey(), var7x.getMessage());
            }
         });
      }

      var0.addAll(var8);
      return var0;
   }

   public static String fileFor(String serverKey, String id) {
      if (id != null && !id.isEmpty()) {
         for (fS var3 : listOwn()) {
            sl var4 = var3.anim();
            if (id.equals(var4.origin)) {
               return var3.file();
            }

            if (var4.shared != null && serverKey != null && id.equals(var4.shared.get(serverKey))) {
               return var3.file();
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("bonfie_animations");
   }

   public static List<fS> listOwn() {
      ArrayList<fS> var0 = new ArrayList();

      for (fS var2 : list()) {
         if (!var2.builtIn()) {
            var0.add(var2);
         }
      }

      return var0;
   }
}
