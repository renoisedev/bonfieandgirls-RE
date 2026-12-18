package ru.bonfiemod.obf;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.class_310;

public final class qi {
   private static final String TRASH = ".bonfie_trash";

   public static boolean moveToTrash(qh entry) {
      if (entry != null && !entry.trash && inside(entry.path, screenshotsDir())) {
         try {
            Files.createDirectories(trashDir());
            Path var1 = unique(trashDir(), entry.path.getFileName().toString());
            Files.move(entry.path, var1, StandardCopyOption.REPLACE_EXISTING);
            return true;
         } catch (Exception var2) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean inside(Path path, Path directory) {
      Path var2 = directory.toAbsolutePath().normalize();
      Path var3 = path.toAbsolutePath().normalize();
      return var3.getParent() != null && var3.getParent().equals(var2);
   }

   private static Path trashDir() {
      return screenshotsDir().resolve(".bonfie_trash").toAbsolutePath().normalize();
   }

   public static boolean restore(qh entry) {
      if (entry != null && entry.trash && inside(entry.path, trashDir())) {
         try {
            Files.createDirectories(screenshotsDir());
            Path var1 = unique(screenshotsDir(), entry.path.getFileName().toString());
            Files.move(entry.path, var1, StandardCopyOption.REPLACE_EXISTING);
            return true;
         } catch (Exception var2) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static Path screenshotsDir() {
      return class_310.method_1551().field_1697.toPath().resolve("screenshots").toAbsolutePath().normalize();
   }

   private qi() {
   }

   private static qh entry(Path path, boolean trash) {
      try {
         return new qh(path, path.getFileName().toString(), Files.size(path), Files.getLastModifiedTime(path).toMillis(), trash);
      } catch (Exception var3) {
         return new qh(path, path.getFileName().toString(), 0L, 0L, trash);
      }
   }

   public static List<qh> list(boolean trash) {
      Path var1 = trash ? trashDir() : screenshotsDir();
      if (!Files.isDirectory(var1)) {
         return List.of();
      } else {
         try {
            List var3;
            try (Stream var2 = Files.list(var1)) {
               var3 = var2.filter(x$0 -> Files.isRegularFile(x$0))
                  .filter(path -> path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".png"))
                  .map(path -> entry(path, trash))
                  .sorted(Comparator.comparingLong(qh::modified).reversed())
                  .toList();
            }

            return var3;
         } catch (Exception var7) {
            return List.of();
         }
      }
   }

   private static Path unique(Path directory, String name) {
      Path var2 = directory.resolve(name);
      if (!Files.exists(var2)) {
         return var2;
      } else {
         int var3 = name.lastIndexOf(46);
         String var4 = var3 < 0 ? name : name.substring(0, var3);
         String var5 = var3 < 0 ? "" : name.substring(var3);
         return directory.resolve(var4 + System.currentTimeMillis() + var5);
      }
   }
}
