package ru.bonfiemod.obf;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HexFormat;

public final class CX {
   public static final int rciquipswcewbzfs = 16;
   public static final String rbzksllknhpcvsgb = "*";

   public static KeyPair rirriihywsycbuyr(Path file) {
      String[] var1 = new String[0];

      try {
         if (Files.exists(file)) {
            var1 = Files.readString(file, StandardCharsets.US_ASCII).trim().split("\\R");
         }
      } catch (Exception var5) {
      }

      if (var1.length >= 4) {
         try {
            PrivateKey var7 = Df.rfpdjiiuhyottoky(var1[2]);
            PublicKey var8 = KeyFactory.getInstance("X25519").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(var1[3].trim())));
            return new KeyPair(var8, var7);
         } catch (Exception var6) {
         }
      }

      KeyPair var2 = Df.riwrhqwcryxchdtj();

      try {
         StringBuilder var3 = new StringBuilder();
         if (var1.length >= 2) {
            var3.append(var1[0].trim()).append('\n').append(var1[1].trim()).append('\n');
         }

         var3.append(Base64.getEncoder().encodeToString(var2.getPrivate().getEncoded()))
            .append('\n')
            .append(Base64.getEncoder().encodeToString(var2.getPublic().getEncoded()))
            .append('\n');
         if (var1.length >= 2) {
            Files.writeString(file, var3.toString(), StandardCharsets.US_ASCII);
         }
      } catch (Exception var4) {
      }

      return var2;
   }

   public static String rktrkepmaxmhuacs(PublicKey key) {
      return rxrhqjedmmupvimm(key.getEncoded());
   }

   public static String rxrhqjedmmupvimm(byte[] encodedPublic) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("SHA-256");
         var1.update("bonfie-device|".getBytes(StandardCharsets.UTF_8));
         byte[] var2 = var1.digest(encodedPublic);
         return HexFormat.of().withUpperCase().formatHex(var2, 0, 8);
      } catch (Exception var3) {
         throw new IllegalStateException(var3);
      }
   }

   public static byte[] rwmjfhpukmevfckg(PrivateKey key, byte[] nonce) throws GeneralSecurityException {
      Signature var2 = Signature.getInstance("Ed25519");
      var2.initSign(key);
      var2.update(rcgrixnemotkxwro(nonce));
      return var2.sign();
   }

   private static byte[] rcgrixnemotkxwro(byte[] nonce) {
      byte[] var1 = "bonfie-proof|".getBytes(StandardCharsets.UTF_8);
      byte[] var2 = new byte[var1.length + nonce.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      System.arraycopy(nonce, 0, var2, var1.length, nonce.length);
      return var2;
   }

   private CX() {
   }

   public static KeyPair rrhxgtlmcpopiefr(Path file) throws GeneralSecurityException {
      try {
         if (Files.exists(file)) {
            String[] var1 = Files.readString(file, StandardCharsets.US_ASCII).trim().split("\\R");
            if (var1.length >= 2) {
               return new KeyPair(CY.rdybrnsncwxhxorj(var1[1]), CY.ravjkxwkszjbgzxi(var1[0]));
            }
         }
      } catch (Exception var4) {
      }

      KeyPair var5 = CY.rrnhazfoqdmbucst();

      try {
         Files.createDirectories(file.toAbsolutePath().getParent());
         Files.writeString(file, CY.rcppoosjstjzvxyy(var5.getPrivate()) + CY.rxkyfciuzgwqveuh(var5.getPublic()), StandardCharsets.US_ASCII);
      } catch (Exception var3) {
      }

      return var5;
   }

   public static boolean rfbghxmbtaidxfwq(String expectedHash, String publicB64, byte[] nonce, byte[] signature) {
      try {
         byte[] var4 = Base64.getDecoder().decode(publicB64.trim());
         if (!"*".equals(expectedHash) && !rxrhqjedmmupvimm(var4).equalsIgnoreCase(expectedHash)) {
            return false;
         } else {
            PublicKey var5 = CY.rdybrnsncwxhxorj(publicB64);
            Signature var6 = Signature.getInstance("Ed25519");
            var6.initVerify(var5);
            var6.update(rcgrixnemotkxwro(nonce));
            return var6.verify(signature);
         }
      } catch (RuntimeException | GeneralSecurityException var7) {
         return false;
      }
   }
}
