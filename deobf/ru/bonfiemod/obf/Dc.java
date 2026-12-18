package ru.bonfiemod.obf;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class Dc {
   private static volatile String rlleqefzefwztvfs;
   private static final String rdcpyyhenjzuoeei = "bonfie-machine-v1|";

   public static String rcthyqyddvtkkjde(String code) {
      return code.substring(0, 4) + code.substring(4, 8) + code.substring(8, 12) + code.substring(12, 16);
   }

   static String rxzgfppvifiideaf(String raw) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-256")
            .digest(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie-machine-v1|">(raw).getBytes(StandardCharsets.UTF_8)
            );
         StringBuilder var2 = new StringBuilder();

         for (int var3 = 0; var3 < 8; var3++) {
            var2.append(String.format("%02X", var1[var3]));
         }

         return var2.toString();
      } catch (Exception var4) {
         throw new IllegalStateException(var4);
      }
   }

   private static String rozzxxvttgtslmrw(String... cmd) throws Exception {
      Process var1 = new ProcessBuilder(cmd).redirectErrorStream(true).start();
      StringBuilder var2 = new StringBuilder();
      BufferedReader var3 = new BufferedReader(new InputStreamReader(var1.getInputStream(), StandardCharsets.UTF_8));

      String var4;
      try {
         while ((var4 = var3.readLine()) != null) {
            var2.append(var4).append('\n');
         }
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      if (!var1.waitFor(5L, TimeUnit.SECONDS)) {
         var1.destroyForcibly();
         return null;
      } else {
         return var2.toString();
      }
   }

   private static String ryadyrafwksiwlka() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String var1 = null;

      try {
         if (var0.contains("win")) {
            var1 = rozzxxvttgtslmrw("reg", "query", "HKLM\\SOFTWARE\\Microsoft\\Cryptography", "/v", "MachineGuid");
            if (var1 != null) {
               for (String var5 : var1.split("\\R")) {
                  if (var5.contains("MachineGuid")) {
                     String[] var6 = var5.trim().split("\\s+");
                     var1 = var6[var6.length - 1];
                     break;
                  }
               }
            }
         } else if (var0.contains("mac")) {
            String var8 = rozzxxvttgtslmrw("ioreg", "-rd1", "-c", "IOPlatformExpertDevice");
            if (var8 != null) {
               for (String var16 : var8.split("\\R")) {
                  if (var16.contains("IOPlatformUUID")) {
                     var1 = var16.replaceAll(".*=\\s*\"?([^\"]+)\"?.*", "$1");
                     break;
                  }
               }
            }
         } else {
            for (String var15 : new String[]{"/etc/machine-id", "/var/lib/dbus/machine-id"}) {
               Path var17 = Path.of(var15);
               if (Files.isReadable(var17)) {
                  var1 = Files.readString(var17).trim();
                  break;
               }
            }
         }
      } catch (Exception var7) {
         var1 = null;
      }

      if (var1 == null || var1.isBlank()) {
         var1 = System.getenv().getOrDefault("COMPUTERNAME", "")
            + System.getenv().getOrDefault("PROCESSOR_IDENTIFIER", "")
            + System.getProperty("os.arch", "")
            + System.getProperty("user.home", "");
      }

      return var1.trim().toLowerCase(Locale.ROOT);
   }

   public static String rjajgyuqqpqhyguq() {
      String var0 = rlleqefzefwztvfs;
      if (var0 == null) {
         var0 = rxzgfppvifiideaf(ryadyrafwksiwlka());
         rlleqefzefwztvfs = var0;
      }

      return var0;
   }

   private Dc() {
   }
}
