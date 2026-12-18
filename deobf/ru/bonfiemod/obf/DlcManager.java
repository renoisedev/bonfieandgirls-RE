package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

public final class DlcManager {
   private static Map<Path, sz> scannedFiles = Map.of();
   private static List<sE> packs;
   private static final Map<String, String> resourceChecks = new HashMap<>();
   private static final Set<String> rejectedArchives = new HashSet<>();
   private static final String CONFIG_NAME = "bonfie_dlc.json";
   private static Set<String> disabled;
   private static final String README = String.join(
      "\n",
      "Bonfie and Girls — дополнения (DLC)",
      "===================================",
      "",
      "Положите сюда архив .zip / .jar, папку дополнения или общий ZIP-комплект Bonfie.",
      "Совместимые дополнения появятся во вкладке «Установленные DLC» в главном меню.",
      "Там же можно посмотреть состояние дополнения, включить или выключить его.",
      "",
      "Что внутри дополнения:",
      "",
      "  bonfie_dlc.json   — манифест (обязателен)",
      "  icon.png          — картинка для меню, лучше квадратная (например 256x256)",
      "  assets/...        — текстуры, модели, анимации, звуки, переводы",
      "  data/...          — рецепты, достижения и прочие данные",
      "",
      "Манифест:",
      "",
      "  {",
      "    \"id\": \"my_pack\",",
      "    \"name\": \"Название дополнения\",",
      "    \"name_en\": \"Pack name\",",
      "    \"description\": \"Короткое описание, две-три строки.\",",
      "    \"description_en\": \"Short description.\",",
      "    \"version\": \"1.0\",",
      "    \"author\": \"Dragodast\",",
      "    \"icon\": \"icon.png\"",
      "  }",
      "",
      "Дополнения продаются здесь: https://boosty.to/dragodast",
      "",
      "-----------------------------------------------------------------------",
      "",
      "Bonfie and Girls — add-ons (DLC)",
      "",
      "To install, drop the add-on FOLDER or its .zip / .jar file here.",
      "No unpacking needed. Restart the game: the add-on shows up in the main",
      "menu under \"Installed DLC\", where it can also be turned off.",
      ""
   );
   public static final String FOLDER_NAME = "Bonfie_DLC";

   public static synchronized boolean isInstalled(String id) {
      return id == null || state(id) == sA.ACTIVE;
   }

   public static synchronized String resourceCheck(String id) {
      String var1 = resourceChecks.get(id);
      if (var1 == null) {
         var1 = "";

         for (sE var3 : packs()) {
            if (var3.getId().equals(id)) {
               var1 = var3.source().resourceCheck();
               if (var1.isEmpty()) {
                  String var4 = var3.readText("bonfie_resenc.check");
                  if (var4 != null) {
                     var1 = var4.trim();
                  }
               }
               break;
            }
         }

         resourceChecks.put(id, var1);
      }

      return var1;
   }

   public static boolean isLicensed(String id) {
      if (!Db.rjlpospwnnpacztm.contains(id)) {
         return true;
      } else {
         return FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? true : LicenseManager.isDlcLicensed(id);
      }
   }

   public static synchronized void setEnabled(String id, boolean enabled) {
      loadConfig();
      boolean var2 = enabled ? disabled.remove(id) : disabled.add(id);
      if (var2) {
         saveConfig();
      }
   }

   private static void saveConfig() {
      JsonObject var0 = new JsonObject();
      JsonArray var1 = new JsonArray();

      for (String var3 : disabled) {
         var1.add(var3);
      }

      var0.add("disabled", var1);

      try {
         Path var5 = configPath();
         Files.createDirectories(var5.getParent());
         Files.writeString(var5, new GsonBuilder().setPrettyPrinting().create().toJson(var0), StandardCharsets.UTF_8);
      } catch (IOException var4) {
         System.out
            .println(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie][DLC] не записать bonfie_dlc.json: ">(
                  var4.getMessage()
               )
            );
      }
   }

   public static synchronized boolean filesChanged() {
      try {
         return !scannedFiles.equals(listFiles(folder()));
      } catch (UncheckedIOException | IOException var1) {
         return false;
      }
   }

   private static String orEmpty(String s) {
      return s == null ? "" : s;
   }

   public static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("Bonfie_DLC");
   }

   public static void register() {
      List var0 = packs();
      System.out.println("" + folder() + var0.size());
   }

   private static Map<Path, sz> listFiles(Path dir) throws IOException {
      LinkedHashMap var1 = new LinkedHashMap();
      if (!Files.isDirectory(dir)) {
         return var1;
      } else {
         try (Stream var2 = Files.list(dir)) {
            for (Path var4 : var2.sorted().toList()) {
               if (!var4.getFileName().toString().equalsIgnoreCase("README.txt")) {
                  try {
                     BasicFileAttributes var5 = Files.readAttributes(var4, BasicFileAttributes.class);
                     var1.put(var4, new sz(var5.lastModifiedTime(), var5.size(), var5.fileKey()));
                  } catch (NoSuchFileException var7) {
                  } catch (IOException var8) {
                     var1.put(var4, new sz(null, -1L, null));
                  }
               }
            }
         }

         return var1;
      }
   }

   private static boolean isArchive(Path entry) {
      String var1 = entry.getFileName().toString().toLowerCase(Locale.ROOT);
      return var1.endsWith(".zip") || var1.endsWith(".jar");
   }

   public static synchronized Set<String> disabledIds() {
      loadConfig();
      return Collections.unmodifiableSet(disabled);
   }

   static sE readPack(Path entry, Set<String> takenIds, Set<String> rejected) {
      String var3 = entry.getFileName().toString();
      sC var4;
      if (Files.isDirectory(entry)) {
         var4 = sC.FOLDER;
      } else {
         if (!isArchive(entry)) {
            System.out
               .println(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie][DLC] пропущено (не папка и не zip/jar): ">(
                     var3
                  )
               );
            return null;
         }

         var4 = sC.ARCHIVE;
      }

      sE var5 = new sE("", entry, var4, "", "", "", "", "", "", null);
      String var6 = var5.readText("bonfie_dlc.json");
      String var7 = null;
      String var8 = null;
      String var9 = null;
      String var10 = null;
      String var11 = null;
      String var12 = "";
      String var13 = "";
      String var14 = "icon.png";
      if (var6 != null) {
         try {
            JsonObject var15 = JsonParser.parseString(var6).getAsJsonObject();
            var7 = str(var15, "id");
            var8 = str(var15, "name");
            var9 = str(var15, "name_en");
            var10 = str(var15, "description");
            var11 = str(var15, "description_en");
            var12 = orEmpty(str(var15, "version"));
            var13 = orEmpty(str(var15, "author"));
            String var16 = str(var15, "icon");
            if (var16 != null && !var16.isBlank()) {
               var14 = var16;
            }
         } catch (Exception var19) {
            System.out.println(var3 + var19.getMessage());
         }
      } else if (!var5.hasResources()) {
         if (true) {
            String var23 = stripExtension(var3).toLowerCase(Locale.ROOT).replaceFirst("-\\d.*", "");
            if (Db.rjlpospwnnpacztm.contains(var23)) {
               rejected.add(var23);
            }
         }

         System.out
            .println(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie][DLC] пропущено (нет bonfie_dlc.json и нет assets/data): ">(
                  var3
               )
            );
         return null;
      }

      String var22 = stripExtension(var3);
      if (var7 == null || var7.isBlank()) {
         var7 = var22;
      }

      var7 = sanitizeId(var7);

      sD var24;
      try {
         BasicFileAttributes var17 = Files.readAttributes(entry, BasicFileAttributes.class);
         CV var18 = JarIntegrityVerifier.verifyDlcArchive(entry, var7);
         var24 = new sD(entry, var17.lastModifiedTime(), var17.size(), var18 == null ? "" : var18.signature(), var18 == null ? "" : var18.resourceCheck());
      } catch (Exception var20) {
         if (Db.rjlpospwnnpacztm.contains(var7)) {
            rejected.add(var7);
         }

         System.out.println(var3 + var20.getMessage());
         return null;
      }

      if (!Db.rjlpospwnnpacztm.contains(var7)) {
         while (takenIds.contains(var7)) {
            var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var7);
         }
      }

      if (var8 == null || var8.isBlank()) {
         var8 = var22;
      }

      return new sE(var7, entry, var4, var8, var9, orEmpty(var10), var11, var12, var13, var14, var24);
   }

   private DlcManager() {
   }

   public static synchronized void rescan() {
      resourceChecks.clear();
      packs = null;
      packs();
   }

   public static synchronized boolean isEnabled(String id) {
      loadConfig();
      return !disabled.contains(id);
   }

   public static synchronized List<sE> packs() {
      if (packs == null) {
         scan();
      }

      return packs;
   }

   private static String stripExtension(String fileName) {
      int var1 = fileName.lastIndexOf(46);
      return var1 > 0 ? fileName.substring(0, var1) : fileName;
   }

   private static void scan() {
      packs = List.of();
      scannedFiles = Map.of();
      rejectedArchives.clear();
      Path var0 = folder();

      try {
         ensureFolder(var0);
      } catch (IOException var9) {
         System.out.println(var0 + var9.getMessage());
         if (!Files.isDirectory(var0)) {
            return;
         }
      }

      LinkedHashMap var1 = new LinkedHashMap();

      try {
         scannedFiles = listFiles(var0);

         for (Path var3 : scannedFiles.keySet()) {
            sE var4 = readPack(var3, var1.keySet(), rejectedArchives);
            if (var4 != null) {
               addPack(var1, var4);
            } else if (isArchive(var3) && Files.isRegularFile(var3)) {
               for (Path var6 : sy.packs(var3)) {
                  sE var7 = readPack(var6, var1.keySet(), rejectedArchives);
                  if (var7 != null) {
                     addPack(var1, var7);
                  }
               }
            }
         }
      } catch (UncheckedIOException | IOException var8) {
         System.out.println(var0 + var8.getMessage());
      }

      packs = List.copyOf(var1.values());
      if (packs.isEmpty()) {
         System.out.println(var0 + "");
      } else {
         for (sE var11 : packs) {
            System.out.println("" + var11 + isEnabled(var11.getId()));
         }
      }
   }

   private static String sanitizeId(String raw) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : raw.strip().toLowerCase(Locale.ROOT).toCharArray()) {
         if ((var5 < 'a' || var5 > 'z') && (var5 < '0' || var5 > '9') && var5 != '_' && var5 != '-') {
            var1.append('_');
         } else {
            var1.append(var5);
         }
      }

      String var6 = var1.toString();
      return var6.isBlank() ? "dlc" : var6;
   }

   public static synchronized Map<String, sD> activeSources() {
      HashMap var0 = new HashMap();

      for (sE var2 : enabledPacks()) {
         var0.put(var2.getId(), var2.source());
      }

      return var0;
   }

   private static void loadConfig() {
      if (disabled == null) {
         disabled = new LinkedHashSet<>();
         Path var0 = configPath();
         if (Files.exists(var0)) {
            try {
               JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
               JsonElement var2 = var1.get("disabled");
               if (var2 != null && var2.isJsonArray()) {
                  for (JsonElement var4 : var2.getAsJsonArray()) {
                     if (var4.isJsonPrimitive()) {
                        disabled.add(var4.getAsString());
                     }
                  }
               }
            } catch (Exception var5) {
               System.out
                  .println(
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie][DLC] конфиг bonfie_dlc.json не разобрать: ">(
                        var5.getMessage()
                     )
                  );
            }
         }
      }
   }

   private static void ensureFolder(Path dir) throws IOException {
      boolean var1 = !Files.isDirectory(dir);
      Files.createDirectories(dir);
      Path var2 = dir.resolve("README.txt");
      if (var1 || !Files.exists(var2)) {
         Files.write(var2, README.getBytes(StandardCharsets.UTF_8));
      }
   }

   private static String str(JsonObject json, String key) {
      JsonElement var2 = json.get(key);
      return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : null;
   }

   public static synchronized List<sE> enabledPacks() {
      ArrayList var0 = new ArrayList();

      for (sE var2 : packs()) {
         if (state(var2) == sA.ACTIVE) {
            var0.add(var2);
         }
      }

      return var0;
   }

   public static synchronized sA state(String id) {
      for (sE var2 : packs()) {
         if (var2.getId().equals(id)) {
            return state(var2);
         }
      }

      return rejectedArchives.contains(id) ? sA.REJECTED : sA.MISSING;
   }

   private static void addPack(Map<String, sE> found, sE pack) {
      found.merge(pack.getId(), pack, (previous, copy) -> {
         sE var2 = copy.source().modified().compareTo(previous.source().modified()) > 0 ? copy : previous;
         System.out.println("" + copy + var2.getPath().getFileName());
         return var2;
      });
   }

   private static sA state(sE pack) {
      String var1 = pack.getId();
      if (!isLicensed(var1)) {
         return sA.UNLICENSED;
      } else {
         String var2 = pack.source().resourceCheck();
         if (!var2.isEmpty() && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT && LicenseManager.getDlcResourceKey(var1, var2) == null) {
            return sA.KEY_MISMATCH;
         } else {
            return isEnabled(var1) ? sA.ACTIVE : sA.DISABLED;
         }
      }
   }

   private static Path configPath() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_dlc.json");
   }
}
