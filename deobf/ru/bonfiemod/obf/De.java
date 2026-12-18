package ru.bonfiemod.obf;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;

public final class De {
   public static final String ruhwjjbuecielref = "BF1-";
   public static final String rfrndxynfeoqvhdc = "BF2-";
   public static final String rbtbpsnmscjuliat = "BF3-";
   public static final int ruzyqootpdrynrji = 64;

   public static String rvutebsktgwynmvu(String machine, String device, String seal, String version) {
      String var4 = machine + device + seal + version;
      return var4 + ratlsnrvcjpppwiv(var4);
   }

   public static boolean rgrhklfvhuxqntqh(String text) {
      String var1 = rgixndonseekrmuc(text);
      return (var1.contains("BF1-") || var1.contains("BF2-")) && !var1.contains("BF3-");
   }

   private static String rgixndonseekrmuc(String text) {
      return text == null ? "" : text.replaceAll("[\\s\\p{Z}\\u200B\\u2060\\uFEFF]+", "").toUpperCase(Locale.ROOT);
   }

   private static String ratlsnrvcjpppwiv(String body) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-256").digest(body.toUpperCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
         return String.format("%02X", var1[0]);
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static Dd rdiszctwnjzuygva(String text) {
      if (text == null) {
         throw new IllegalArgumentException("пусто");
      } else {
         String var1 = rgixndonseekrmuc(text);
         int var2 = var1.indexOf("BF3-");
         if (var2 < 0) {
            throw new IllegalArgumentException("нет префикса");
         } else {
            var1 = var1.substring(var2);
            int var3 = var1.lastIndexOf(45);
            if (var3 <= "BF3-".length()) {
               throw new IllegalArgumentException("нет контроля");
            } else {
               String var4 = var1.substring(0, var3);
               if (!ratlsnrvcjpppwiv(var4).equals(var1.substring(var3 + 1))) {
                  throw new IllegalArgumentException("контроль не сошёлся");
               } else {
                  String var5 = var4.substring("BF3-".length());
                  if (var5.length() >= 35 && var5.charAt(16) == '-' && var5.charAt(33) == '-') {
                     String var6 = var5.substring(0, 16);
                     if (!var6.matches("[0-9A-F]{16}")) {
                        throw new IllegalArgumentException("код компьютера испорчен");
                     } else {
                        String var7 = var5.substring(17, 33);
                        if (!var7.matches("[0-9A-F]{16}")) {
                           throw new IllegalArgumentException("ключ устройства испорчен");
                        } else {
                           byte var8 = 34;
                           if (var5.length() >= var8 + 64 + 2 && var5.charAt(var8 + 64) == '-') {
                              String var9 = var5.substring(var8, var8 + 64);
                              if (!var9.matches("[0-9A-F]{64}")) {
                                 throw new IllegalArgumentException("ключ шифрования испорчен");
                              } else {
                                 String var10 = var5.substring(var8 + 64 + 1);
                                 if (var10.isEmpty()) {
                                    throw new IllegalArgumentException("нет версии");
                                 } else {
                                    return new Dd(var6, var7, var9, var10.toLowerCase(Locale.ROOT));
                                 }
                              }
                           } else {
                              throw new IllegalArgumentException("ключ шифрования не той длины");
                           }
                        }
                     }
                  } else {
                     throw new IllegalArgumentException("код компьютера или устройства не той длины");
                  }
               }
            }
         }
      }
   }

   public static boolean rbohnlbyzggrtphc(String text) {
      return rgixndonseekrmuc(text).contains("BF3-");
   }

   private De() {
   }
}
