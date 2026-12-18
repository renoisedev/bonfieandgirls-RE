package ru.bonfiemod.obf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HexFormat;
import java.util.List;
import java.util.TreeSet;
import java.util.zip.Deflater;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class Df {
   public static final byte[] rvlzyzmwfjcesrqw = new byte[]{66, 70, 69, 49};
   private static final String rlofhwapfwbyvtvg = reyijmfwkvuhvngs();
   public static final byte[] rvjgvimbxgvqqswx = HexFormat.of()
      .parseHex("89504e470d0a1a0a0000000d49484452000000010000000108060000001f15c4890000000b49444154785e636000020000050001061475a30000000049454e44ae426082");
   public static final List<String> rvkrqiwgszqztrot = List.of("geo/", "animations/", "textures/entity/");
   public static final byte[] rvvxttgqexknqmhs = new byte[]{66, 70, 69, 50};
   public static final String rmgemrseikvvzxtj = "bonfie_resenc.check";
   public static final int rocllrcmyendmsnt = 96;
   private static final byte[] rqykjoohwibnhqsy = HexFormat.of().parseHex("302a300506032b656e032100");
   public static final String rixgwnzplixhjsmf = "{\"format_version\":\"1.8.0\",\"animations\":{}}";
   public static final String rqtsjvirtznkuvfq = "{\"format_version\":\"1.12.0\",\"minecraft:geometry\":[{\"description\":{\"identifier\":\"geometry.bonfie_locked\",\"texture_width\":16,\"texture_height\":16},\"bones\":[]}]}";

   public static byte[] rbdmppxrzxpwdbef(String wrappedHex, String machine, String version) {
      if (wrappedHex != null && wrappedHex.length() == 32) {
         try {
            return rqgglbqbvxhngwal(HexFormat.of().parseHex(wrappedHex), rkkmmslstxykyvgx(machine, version));
         } catch (IllegalArgumentException var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] rvlwplmagshvhsku(String sealed, PrivateKey devicePrivate, String devicePublicHex, String scope) {
      if (sealed != null && sealed.length() == 96 && devicePrivate != null) {
         try {
            String var4 = sealed.substring(0, 64);
            byte[] var5 = HexFormat.of().parseHex(sealed.substring(64));
            byte[] var6 = rtkxgayfzxtlgzqd(devicePrivate, revrgylmlbkmhqse(var4), scope, var4.toUpperCase(), devicePublicHex.toUpperCase());
            return rqgglbqbvxhngwal(var5, var6);
         } catch (IllegalArgumentException | GeneralSecurityException var7) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean rqzuyiqcmpbrpscz(byte[] data) {
      if (data.length < rvlzyzmwfjcesrqw.length) {
         return false;
      } else {
         byte[] var1 = Arrays.copyOf(data, rvlzyzmwfjcesrqw.length);
         return Arrays.equals(var1, rvlzyzmwfjcesrqw) || Arrays.equals(var1, rvvxttgqexknqmhs);
      }
   }

   private static byte[] rtxrrmjlynsirejg(byte[] b) {
      try {
         return MessageDigest.getInstance("SHA-256").digest(b);
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static String reyijmfwkvuhvngs() {
      return new String(Base64.getDecoder().decode("QmZ+N3EhR2lybHNNb3JuaW5nc3RhciMyMDI2L0s="), StandardCharsets.UTF_8);
   }

   public static InputStream rdbsohkbswbutkbp(InputStream raw, byte[] key, String path) throws IOException {
      PushbackInputStream var3 = new PushbackInputStream(raw, rvlzyzmwfjcesrqw.length);
      byte[] var4 = var3.readNBytes(rvlzyzmwfjcesrqw.length);
      boolean var5 = Arrays.equals(var4, rvvxttgqexknqmhs);
      if (!var5 && !Arrays.equals(var4, rvlzyzmwfjcesrqw)) {
         var3.unread(var4);
         return var3;
      } else if (key == null) {
         var3.close();
         return new ByteArrayInputStream(rjdwiwwiztpwhwgf(path));
      } else {
         try {
            CipherInputStream var6 = new CipherInputStream(var3, rynxuhtvhxitfvtx(2, key, path, var5));
            return (InputStream)(var5 ? new InflaterInputStream(var6) : var6);
         } catch (Exception var7) {
            throw new IOException(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie: не расшифровать ">(path), var7);
         }
      }
   }

   private static byte[] rouepkhemksvkltt(byte[] plain) {
      Deflater var1 = new Deflater(9);

      byte[] var4;
      try {
         var1.setInput(plain);
         var1.finish();
         ByteArrayOutputStream var2 = new ByteArrayOutputStream(Math.max(64, plain.length / 4));
         byte[] var3 = new byte[65536];

         while (!var1.finished()) {
            var2.write(var3, 0, var1.deflate(var3));
         }

         var4 = var2.toByteArray();
      } finally {
         var1.end();
      }

      return var4;
   }

   private static Cipher rynxuhtvhxitfvtx(int mode, byte[] key, String path, boolean deflated) throws Exception {
      Cipher var4 = Cipher.getInstance("AES/CTR/NoPadding");
      byte[] var5 = Arrays.copyOf(rtxrrmjlynsirejg(((deflated ? "bonfie-iv2|" : "bonfie-iv|") + path).getBytes(StandardCharsets.UTF_8)), 16);
      var4.init(mode, new SecretKeySpec(key, "AES"), new IvParameterSpec(var5));
      return var4;
   }

   public static String rdnkgnmdshjzfnsn(byte[] key, String sealPublicHex, String scope) {
      try {
         KeyPair var3 = riwrhqwcryxchdtj();
         String var4 = rxbmbmiwdvyqmswf(var3.getPublic());
         byte[] var5 = rtkxgayfzxtlgzqd(var3.getPrivate(), revrgylmlbkmhqse(sealPublicHex), scope, var4, sealPublicHex);
         return var4 + HexFormat.of().withUpperCase().formatHex(rqgglbqbvxhngwal(key, var5));
      } catch (GeneralSecurityException var6) {
         throw new IllegalStateException(var6);
      }
   }

   public static KeyPair riwrhqwcryxchdtj() {
      try {
         return KeyPairGenerator.getInstance("X25519").generateKeyPair();
      } catch (Exception var1) {
         throw new IllegalStateException(var1);
      }
   }

   private Df() {
   }

   public static String rajwnaxcdogzaimf(byte[] master, String sealPublicHex, String keyVersion, Collection<String> dlc) {
      StringBuilder var4 = new StringBuilder(rdnkgnmdshjzfnsn(rmnmrcxpzhxeakum(master, keyVersion), sealPublicHex, keyVersion));

      for (String var6 : new TreeSet(dlc)) {
         var4.append(',').append(var6).append(':').append(rdnkgnmdshjzfnsn(rwfzqijipmwxqvmn(master, var6, keyVersion), sealPublicHex, roilfnoknocbxqus(var6)));
      }

      return var4.toString();
   }

   public static PublicKey revrgylmlbkmhqse(String hex) throws GeneralSecurityException {
      byte[] var1 = HexFormat.of().parseHex(hex);
      if (var1.length != 32) {
         throw new InvalidKeyException("ключ X25519 не 32 байта");
      } else {
         return KeyFactory.getInstance("X25519").generatePublic(new X509EncodedKeySpec(rxbjhcjeqlxankhh(rqykjoohwibnhqsy, var1)));
      }
   }

   private static byte[] rxbjhcjeqlxankhh(byte[] a, byte[] b) {
      byte[] var2 = Arrays.copyOf(a, a.length + b.length);
      System.arraycopy(b, 0, var2, a.length, b.length);
      return var2;
   }

   public static byte[] rmnmrcxpzhxeakum(byte[] master, String version) {
      try {
         Mac var2 = Mac.getInstance("HmacSHA256");
         var2.init(new SecretKeySpec(master, "HmacSHA256"));
         byte[] var3 = var2.doFinal(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie-res|">(version.toLowerCase())
               .getBytes(StandardCharsets.UTF_8)
         );
         return Arrays.copyOf(var3, 16);
      } catch (Exception var4) {
         throw new IllegalStateException(var4);
      }
   }

   public static String ryphixpctjgwfeyb(byte[] key, String machine, String version) {
      return HexFormat.of().formatHex(rqgglbqbvxhngwal(key, rkkmmslstxykyvgx(machine, version)));
   }

   public static String rxbmbmiwdvyqmswf(PublicKey key) {
      byte[] var1 = key.getEncoded();
      return HexFormat.of().withUpperCase().formatHex(var1, var1.length - 32, var1.length);
   }

   public static byte[] rjdwiwwiztpwhwgf(String path) {
      if (path.startsWith("geo/")) {
         return "{\"format_version\":\"1.12.0\",\"minecraft:geometry\":[{\"description\":{\"identifier\":\"geometry.bonfie_locked\",\"texture_width\":16,\"texture_height\":16},\"bones\":[]}]}"
            .getBytes(StandardCharsets.UTF_8);
      } else if (path.startsWith("animations/")) {
         return "{\"format_version\":\"1.8.0\",\"animations\":{}}".getBytes(StandardCharsets.UTF_8);
      } else {
         return path.endsWith(".png") ? (byte[])rvjgvimbxgvqqswx.clone() : new byte[0];
      }
   }

   public static String rqsksgsrbexrnsxf(byte[] key) {
      byte[] var1 = rtxrrmjlynsirejg(rxbjhcjeqlxankhh("bonfie-check|".getBytes(StandardCharsets.UTF_8), key));
      return HexFormat.of().formatHex(Arrays.copyOf(var1, 8));
   }

   private static byte[] rqgglbqbvxhngwal(byte[] a, byte[] b) {
      byte[] var2 = new byte[a.length];

      for (int var3 = 0; var3 < a.length; var3++) {
         var2[var3] = (byte)(a[var3] ^ b[var3 % b.length]);
      }

      return var2;
   }

   private static byte[] rtkxgayfzxtlgzqd(PrivateKey own, PublicKey other, String scope, String ephHex, String devicePublicHex) throws GeneralSecurityException {
      KeyAgreement var5 = KeyAgreement.getInstance("X25519");
      var5.init(own);
      var5.doPhase(other, true);
      byte[] var6 = var5.generateSecret();
      Mac var7 = Mac.getInstance("HmacSHA256");
      var7.init(new SecretKeySpec(var6, "HmacSHA256"));
      byte[] var8 = var7.doFinal((scope.toLowerCase() + ephHex + devicePublicHex).getBytes(StandardCharsets.UTF_8));
      return Arrays.copyOf(var8, 16);
   }

   public static byte[] rwfzqijipmwxqvmn(byte[] master, String dlcId, String version) {
      try {
         Mac var3 = Mac.getInstance("HmacSHA256");
         var3.init(new SecretKeySpec(master, "HmacSHA256"));
         return Arrays.copyOf(var3.doFinal((dlcId + version.toLowerCase()).getBytes(StandardCharsets.UTF_8)), 16);
      } catch (Exception var4) {
         throw new IllegalStateException(var4);
      }
   }

   public static boolean rimbzjfweycvqazp(String path) {
      for (String var2 : rvkrqiwgszqztrot) {
         if (path.startsWith(var2)) {
            return true;
         }
      }

      return false;
   }

   public static PrivateKey rfpdjiiuhyottoky(String pkcs8Base64) throws GeneralSecurityException {
      return KeyFactory.getInstance("X25519").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(pkcs8Base64.trim())));
   }

   private static byte[] rkkmmslstxykyvgx(String machine, String version) {
      String var2 = rlofhwapfwbyvtvg + machine.toUpperCase() + version.toLowerCase();
      return Arrays.copyOf(rtxrrmjlynsirejg(var2.getBytes(StandardCharsets.UTF_8)), 16);
   }

   public static String roilfnoknocbxqus(String dlcId) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","dlc:">(dlcId);
   }

   public static byte[] ryrbkgnrctragyzm(byte[] plain, byte[] key, String path) {
      try {
         byte[] var3 = rouepkhemksvkltt(plain);
         return var3.length < plain.length
            ? rxbjhcjeqlxankhh(rvvxttgqexknqmhs, rynxuhtvhxitfvtx(1, key, path, true).doFinal(var3))
            : rxbjhcjeqlxankhh(rvlzyzmwfjcesrqw, rynxuhtvhxitfvtx(1, key, path, false).doFinal(plain));
      } catch (Exception var4) {
         throw new IllegalStateException(var4);
      }
   }
}
