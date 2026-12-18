package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Set;
import java.util.TreeSet;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

public final class Db {
   public static final String reyrzjuyorzyopfk = "BONFIE-";
   public static final int rggnkvmxqjjplxmz = 2;
   public static final String rfenffkwwcjrbrpk = "*";
   public static final int rjilgyyeqzursukq = 1;
   public static final int rsujtjwwfaewjuge = 3;
   public static final Set<String> rjlpospwnnpacztm = Set.of(
      "scp", "furry", "security_breach", "lucia", "genshin", "in_heat", "mobs", "sister_location", "mythic"
   );
   public static final String rcfnbojywvbcphet = "*";

   static String rhcgpuiifhwwjlfc(String wrappedKey) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(wrappedKey.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static Da ryeehdqfjbwsnomn(String text) {
      if (text == null) {
         throw new IllegalArgumentException("пусто");
      } else {
         String var1 = text.replaceAll("\\s+", "");
         int var2 = var1.indexOf("BONFIE-");
         if (var2 < 0) {
            throw new IllegalArgumentException("нет префикса");
         } else {
            var1 = var1.substring(var2 + "BONFIE-".length());
            String[] var3 = var1.split("\\.", -1);
            if (var3.length >= 2 && var3.length <= 3 && !var3[0].isEmpty() && !var3[1].isEmpty()) {
               Decoder var4 = Base64.getUrlDecoder();
               byte[] var5 = var4.decode(var3[0]);
               byte[] var6 = var4.decode(var3[1]);
               String[] var7 = new String(var5, StandardCharsets.UTF_8).split("\\|", -1);
               boolean var8 = var7.length == 6 && String.valueOf(1).equals(var7[0]);
               boolean var9 = var7.length == 7 && String.valueOf(2).equals(var7[0]) && !var7[6].isEmpty();
               boolean var10 = var7.length == 8 && String.valueOf(3).equals(var7[0]) && !var7[6].isEmpty();
               if (!var8 && !var9 && !var10) {
                  throw new IllegalArgumentException("неизвестный формат");
               } else if (var3.length == 3 && !var10) {
                  throw new IllegalArgumentException("лишняя часть");
               } else {
                  String var11 = "";
                  if (var3.length == 3) {
                     var11 = new String(var4.decode(var3[2]), StandardCharsets.UTF_8);
                     if (var7[7].isEmpty() || !rhcgpuiifhwwjlfc(var11).equalsIgnoreCase(var7[7])) {
                        throw new IllegalArgumentException("ключи не сходятся с подписью");
                     }
                  }

                  ArrayList var12 = new ArrayList();

                  for (String var16 : var7[4].split(",")) {
                     if (!var16.isBlank()) {
                        var12.add(var16.trim());
                     }
                  }

                  CZ var18 = new CZ(
                     Long.parseLong(var7[1]), var7[2], var7[3], new TreeSet<>(var12), Long.parseLong(var7[5]), var9 ? var7[6] : var11, var10 ? var7[6] : ""
                  );
                  return new Da(var18, var5, var6, var3[0] + var3[1]);
               }
            } else {
               throw new IllegalArgumentException("нет подписи");
            }
         }
      }
   }

   public static String roaweamufxpraqru(CZ l, byte[] signature) {
      Encoder var2 = Base64.getUrlEncoder().withoutPadding();
      String var3 = var2.encodeToString(rogdrmshbuegfiuz(l)) + var2.encodeToString(signature);
      if (l.hasDevice() && l.hasKey()) {
         var3 = var3 + var2.encodeToString(l.wrappedKey().getBytes(StandardCharsets.UTF_8));
      }

      return var3;
   }

   public static byte[] rogdrmshbuegfiuz(CZ l) {
      String var1 = String.join(",", l.dlc());
      String var2 = l.buyer() + l.machine() + l.version() + var1 + l.issuedDay();
      String var3;
      if (l.hasDevice()) {
         var3 = var2 + l.device() + (l.hasKey() ? rhcgpuiifhwwjlfc(l.wrappedKey()) : "");
      } else {
         var3 = (l.hasKey() ? 2 : 1)
            + var2
            + (l.hasKey() ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","|">(l.wrappedKey()) : "");
      }

      return var3.getBytes(StandardCharsets.UTF_8);
   }

   private Db() {
   }
}
