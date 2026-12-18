package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.fabricmc.loader.api.metadata.ModOrigin.Kind;

public final class JarIntegrityVerifier {
   private static final String MAPPED_JAR_SUFFIX = "_mapped_srg_1.20.1.jar";
   private static volatile CV integrityInfo;

   public static String getResourceCheck() {
      ensureVerified();
      return integrityInfo == null ? "" : integrityInfo.resourceCheck();
   }

   public static void ensureVerified() {
      if (true && integrityInfo == null) {
         synchronized (JarIntegrityVerifier.class) {
            if (integrityInfo == null) {
               try {
                  FabricLoader var1 = FabricLoader.getInstance();
                  ModContainer var2 = (ModContainer)var1.getModContainer("bonfie").orElseThrow();
                  ModOrigin var3 = var2.getOrigin();
                  if (var3.getKind() != Kind.PATH || var3.getPaths().size() != 1) {
                     throw new IllegalStateException("у защищённого мода отсутствует единственный исходный архив");
                  }

                  Path var4 = ((Path)var3.getPaths().get(0)).toAbsolutePath().normalize();
                  Path var5 = var1.getGameDir().toAbsolutePath().normalize().resolve("mods");
                  boolean var6 = var1.isModLoaded("connectormod") && var5.resolve(".connector").equals(var4.getParent());
                  Path var7 = var6 ? resolveOriginalJar(var5, var4) : var4;
                  if (!Files.isRegularFile(var7)) {
                     throw new IllegalStateException("вместо защищённого JAR найдена папка");
                  }

                  CV var8 = ArchiveIntegrityVerifier.verifyArchive(
                     var7,
                     CY.rdybrnsncwxhxorj("MCowBQYDK2VwAyEATiHZ1uqa3tJ+hv1JUc/cmnT9WVQWIZY95As82ELcuVI="),
                     "mod:bonfie",
                     var2.getMetadata().getVersion().getFriendlyString()
                  );
                  if (var6) {
                     verifyConnectorCache(var4, var7, var8.signature());
                  }

                  integrityInfo = var8;
               } catch (Exception var10) {
                  throw new IllegalStateException(
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Bonfie: защищённый файл повреждён или изменён. Установите официальный JAR заново. Причина: ">(
                        var10.getMessage()
                     ),
                     var10
                  );
               }
            }
         }
      }
   }

   private static void verifyConnectorCache(Path loaded, Path source, String signature) throws GeneralSecurityException, IOException {
      ZipFile var3 = new ZipFile(loaded.toFile());

      try {
         ZipEntry var4 = var3.getEntry("META-INF/bonfie/integrity.sig");
         if (var4 == null || var4.getSize() != 64L) {
            throw new IOException("нет подписи Bonfie в кеше Sinytra Connector");
         }

         try (InputStream var5 = var3.getInputStream(var4)) {
            if (!HexFormat.of().formatHex(var5.readNBytes(65)).equals(signature)) {
               throw new IOException("подпись в кеше Sinytra Connector не совпадает с исходным JAR");
            }
         }
      } catch (Throwable var16) {
         try {
            var3.close();
         } catch (Throwable var11) {
            var16.addSuppressed(var11);
         }

         throw var16;
      }

      var3.close();
      if ("true".equals(System.getProperty("connector.cache.enabled", "true"))) {
         Path var17 = loaded.resolveSibling(loaded.getFileName() + "");

         String var18;
         try (InputStream var19 = Files.newInputStream(var17)) {
            var18 = new String(var19.readNBytes(257), StandardCharsets.US_ASCII);
         }

         MessageDigest var20 = MessageDigest.getInstance("SHA-256");
         DigestInputStream var6 = new DigestInputStream(Files.newInputStream(source), var20);

         try {
            var6.transferTo(OutputStream.nullOutputStream());
         } catch (Throwable var13) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var13.addSuppressed(var9);
            }

            throw var13;
         }

         var6.close();
         if (var18.length() > 256
            || !var18.endsWith(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001",",">(HexFormat.of().formatHex(var20.digest()))
            )) {
            throw new IOException("кеш Sinytra Connector создан из другого JAR Bonfie");
         }
      }
   }

   private static Path resolveOriginalJar(Path mods, Path loaded) throws IOException {
      String var2 = loaded.getFileName().toString();
      if (!var2.endsWith("_mapped_srg_1.20.1.jar")) {
         throw new IOException("неизвестное имя файла в кеше Sinytra Connector");
      } else {
         Path var3 = mods.resolve(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".jar">(
               var2.substring(0, var2.length() - "_mapped_srg_1.20.1.jar".length())
            )
         );
         if (!Files.isRegularFile(var3)) {
            throw new IOException("положите исходный JAR Bonfie в папку mods");
         } else {
            return var3;
         }
      }
   }

   public static CV verifyDlcArchive(Path archive, String id) throws Exception {
      if (false || !Db.rjlpospwnnpacztm.contains(id)) {
         return null;
      } else if (!Files.isRegularFile(archive)) {
         throw new IllegalStateException("платное дополнение должно быть официальным архивом");
      } else {
         return ArchiveIntegrityVerifier.verifyArchive(
            archive,
            CY.rdybrnsncwxhxorj("MCowBQYDK2VwAyEATiHZ1uqa3tJ+hv1JUc/cmnT9WVQWIZY95As82ELcuVI="),
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","dlc:">(id),
            LicenseManager.getModVersion()
         );
      }
   }

   private JarIntegrityVerifier() {
   }
}
