package ru.bonfiemod.obf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class ArchiveIntegrityVerifier {
   private static final long MAX_ARCHIVE_BYTES = 2147483648L;
   public static final String MANIFEST_PATH = "META-INF/bonfie/integrity.bin";
   public static final String SIGNATURE_PATH = "META-INF/bonfie/integrity.sig";
   private static final byte[] SIGNATURE_DOMAIN = "bonfie-archive-integrity|1\n".getBytes(StandardCharsets.US_ASCII);
   private static final long MAX_ENTRY_BYTES = 268435456L;
   private static final int MANIFEST_MAGIC = 1111902513;
   private static final int MAX_MANIFEST_ENTRIES = 16384;
   private static final int MAX_MANIFEST_BYTES = 2097152;

   private static byte[] readEntryLimited(ZipFile zip, String name, int limit) throws IOException {
      ZipEntry var3 = zip.getEntry(name);
      if (var3 != null && !var3.isDirectory()) {
         if (var3.getSize() > limit) {
            throw new IOException("слишком большая служебная запись");
         } else {
            byte[] var6;
            try (InputStream var4 = zip.getInputStream(var3)) {
               byte[] var5 = var4.readNBytes(limit + 1);
               if (var5.length > limit) {
                  throw new IOException("служебная запись вне лимита");
               }

               var6 = var5;
            }

            return var6;
         }
      } else {
         throw new IOException(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","отсутствует обязательная запись ">(name));
      }
   }

   public static byte[] buildManifest(Path archive, String scope, String version) throws IOException {
      byte[] var17;
      try (ZipFile var3 = new ZipFile(archive.toFile())) {
         TreeMap var4 = collectEntries(var3);
         ByteArrayOutputStream var5 = new ByteArrayOutputStream();

         try (DataOutputStream var6 = new DataOutputStream(var5)) {
            var6.writeInt(1111902513);
            var6.writeUTF(scope);
            var6.writeUTF(version);
            var6.writeInt(var4.size());
            long var7 = 0L;

            for (Entry var10 : var4.entrySet()) {
               long var11 = ((ZipEntry)var10.getValue()).getSize();
               var7 += var11;
               if (var7 > 2147483648L) {
                  throw new IOException("архив вне лимита общего размера");
               }

               var6.writeUTF((String)var10.getKey());
               var6.writeLong(var11);
               var6.write(hashEntry(var3, (ZipEntry)var10.getValue(), var11));
               if (var5.size() > 2097152) {
                  throw new IOException("манифест вне лимита");
               }
            }
         }

         var17 = var5.toByteArray();
      }

      return var17;
   }

   public static CV verifyArchive(Path archive, PublicKey publicKey, String scope, String version) throws IOException {
      CV var27;
      try (ZipFile var4 = new ZipFile(archive.toFile())) {
         byte[] var5 = readEntryLimited(var4, "META-INF/bonfie/integrity.bin", 2097152);
         byte[] var6 = readEntryLimited(var4, "META-INF/bonfie/integrity.sig", 64);
         if (var6.length != 64) {
            throw new IOException("неверная длина подписи архива");
         }

         try {
            Signature var7 = Signature.getInstance("Ed25519");
            var7.initVerify(publicKey);
            updateSignatureDomain(var7);
            var7.update(var5);
            if (!var7.verify(var6)) {
               throw new IOException("подпись архива не подтверждена");
            }
         } catch (IllegalArgumentException | GeneralSecurityException var19) {
            throw new IOException("проверка подписи архива недоступна", var19);
         }

         TreeMap var22 = new TreeMap();
         DataInputStream var8 = new DataInputStream(new ByteArrayInputStream(var5));

         try {
            if (var8.readInt() != 1111902513 || !var8.readUTF().equals(scope) || !var8.readUTF().equals(version)) {
               throw new IOException("манифест другого назначения или версии");
            }

            int var9 = var8.readInt();
            if (var9 <= 0 || var9 > 16384) {
               throw new IOException("неверное число записей манифеста");
            }

            long var10 = 0L;

            for (int var12 = 0; var12 < var9; var12++) {
               String var13 = var8.readUTF();
               validatePath(var13);
               long var14 = var8.readLong();
               if (var14 < 0L || var14 > 268435456L || isInternalManifestEntry(var13) || var13.endsWith("/")) {
                  throw new IOException("неверная запись манифеста");
               }

               var10 += var14;
               if (var10 > 2147483648L) {
                  throw new IOException("манифест вне лимита общего размера");
               }

               byte[] var16 = var8.readNBytes(32);
               if (var16.length != 32 || var22.put(var13, new CU(var14, var16)) != null) {
                  throw new IOException("повреждённая или повторная запись манифеста");
               }
            }

            if (var8.read() != -1) {
               throw new IOException("лишние данные манифеста");
            }
         } catch (Throwable var20) {
            try {
               var8.close();
            } catch (Throwable var18) {
               var20.addSuppressed(var18);
            }

            throw var20;
         }

         var8.close();
         TreeMap var23 = collectEntries(var4);
         if (!var23.keySet().equals(var22.keySet())) {
            throw new IOException("состав архива изменён");
         }

         for (Entry var26 : var22.entrySet()) {
            ZipEntry var11 = (ZipEntry)var23.get(var26.getKey());
            CU var28 = (CU)var26.getValue();
            if (var11.getSize() != var28.size || !MessageDigest.isEqual(var28.hash, hashEntry(var4, var11, var28.size))) {
               throw new IOException(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","запись архива изменена: ">((String)var26.getKey())
               );
            }
         }

         String var25 = new String(readEntryLimited(var4, "bonfie_resenc.check", 64), StandardCharsets.US_ASCII).trim();
         if (!var25.matches("[0-9a-fA-F]{16}")) {
            throw new IOException("неверное проверочное значение ресурсов");
         }

         var27 = new CV(scope, version, var25, var22.size(), HexFormat.of().formatHex(var6));
      }

      return var27;
   }

   private static void validatePath(String name) throws IOException {
      if (!name.isEmpty() && !name.startsWith("/") && !name.contains("\\") && !name.contains("\u0000")) {
         for (String var4 : name.split("/")) {
            if (var4.equals("..") || var4.equals(".")) {
               throw new IOException("путь вне архива");
            }
         }
      } else {
         throw new IOException("неверный путь записи архива");
      }
   }

   private static byte[] hashEntry(ZipFile zip, ZipEntry entry, long expected) throws IOException {
      try {
         MessageDigest var4 = MessageDigest.getInstance("SHA-256");
         long var5 = 0L;
         byte[] var7 = new byte[65536];

         int var9;
         try (InputStream var8 = zip.getInputStream(entry)) {
            while ((var9 = var8.read(var7)) != -1) {
               var5 += var9;
               if (var5 > expected || var5 > 268435456L) {
                  throw new IOException("размер содержимого не совпадает");
               }

               var4.update(var7, 0, var9);
            }
         }

         if (var5 != expected) {
            throw new IOException("неполная запись архива");
         } else {
            return var4.digest();
         }
      } catch (GeneralSecurityException var13) {
         throw new IOException("SHA-256 недоступен", var13);
      }
   }

   private ArchiveIntegrityVerifier() {
   }

   private static TreeMap<String, ZipEntry> collectEntries(ZipFile zip) throws IOException {
      TreeMap var1 = new TreeMap();
      HashSet var2 = new HashSet();
      Enumeration var3 = zip.entries();

      while (var3.hasMoreElements()) {
         ZipEntry var4 = (ZipEntry)var3.nextElement();
         validatePath(var4.getName());
         if (!var2.add(var4.getName())) {
            throw new IOException("дубли записей архива");
         }

         if (!var4.isDirectory() && !isInternalManifestEntry(var4.getName())) {
            if (var4.getSize() < 0L || var4.getSize() > 268435456L) {
               throw new IOException("размер записи вне лимита");
            }

            var1.put(var4.getName(), var4);
            if (var1.size() > 16384) {
               throw new IOException("слишком много записей архива");
            }
         }
      }

      return var1;
   }

   public static void updateSignatureDomain(Signature signature) throws GeneralSecurityException {
      signature.update(SIGNATURE_DOMAIN);
   }

   private static boolean isInternalManifestEntry(String name) {
      return name.equals("META-INF/bonfie/integrity.bin") || name.equals("META-INF/bonfie/integrity.sig");
   }
}
