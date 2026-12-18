package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import net.fabricmc.loader.api.FabricLoader;

final class sy {
   static final Pattern PACK_NAME = Pattern.compile("([a-z_]+)(?:-\\d+(?:\\.\\d+)*)?\\.zip");
   static final long MAX_PACK_BYTES = 134217728L;

   sy() {
   }

   static List<Path> packs(Path bundle) {
      ArrayList<java.nio.file.Path> var1 = new ArrayList();
      Path var2 = FabricLoader.getInstance().getConfigDir().resolve("bonfie_dlc_cache");

      try (ZipFile var3 = new ZipFile(bundle.toFile())) {
         HashSet<java.lang.String> var4 = new HashSet();

         for (ZipEntry var6 : var3.stream().toList()) {
            Matcher var7 = PACK_NAME.matcher(var6.getName());
            if (!var6.isDirectory()
               && var7.matches()
               && Db.rjlpospwnnpacztm.contains(var7.group(1))
               && var6.getSize() > 0L
               && var6.getSize() <= 134217728L
               && var4.add(var7.group(1))) {
               try {
                  var1.add(cachePack(var3, var6, var2));
               } catch (IOException var10) {
                  System.out.println("[Bonfie][DLC] не прочитать " + var6.getName() + " из " + bundle.getFileName() + ": " + var10.getMessage());
               }
            }
         }
      } catch (ZipException var12) {
      } catch (IOException var13) {
         System.out.println("[Bonfie][DLC] не прочитать " + bundle.getFileName() + ": " + var13.getMessage());
      }

      return var1;
   }

   static Path cachePack(ZipFile zip, ZipEntry entry, Path cache) throws IOException {
      Path var3 = cache.resolve(Long.toHexString(entry.getCrc()) + "-" + entry.getSize());
      Path var4 = var3.resolve(entry.getName());
      if (Files.isRegularFile(var4) && Files.size(var4) == entry.getSize()) {
         return var4;
      } else {
         Files.createDirectories(var3);
         Path var5 = Files.createTempFile(var3, "bonfie-", ".part");

         Path var25;
         try {
            long var6 = entry.getSize();

            try (
               InputStream var8 = zip.getInputStream(entry);
               OutputStream var9 = Files.newOutputStream(var5);
            ) {
               byte[] var10 = new byte[8192];

               int var11;
               while ((var11 = var8.read(var10)) != -1) {
                  var6 -= var11;
                  if (var6 < 0L) {
                     throw new ZipException("размер вложенного архива превышает заявленный");
                  }

                  var9.write(var10, 0, var11);
               }
            }

            if (var6 != 0L) {
               throw new ZipException("вложенный архив записан не полностью");
            }

            if (entry.getLastModifiedTime() != null) {
               Files.setLastModifiedTime(var5, entry.getLastModifiedTime());
            }

            try {
               Files.move(var5, var4, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var21) {
               Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING);
            }

            var25 = var4;
         } finally {
            Files.deleteIfExists(var5);
         }

         return var25;
      }
   }
}
