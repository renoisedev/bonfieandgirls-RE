package ru.bonfiemod.obf;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public final class CY {
   private static final String raqdemcwbdbbrvag = "Ed25519";

   public static String rxkyfciuzgwqveuh(PublicKey key) {
      return Base64.getEncoder().encodeToString(key.getEncoded());
   }

   public static String rcppoosjstjzvxyy(PrivateKey key) {
      return Base64.getEncoder().encodeToString(key.getEncoded());
   }

   public static KeyPair rrnhazfoqdmbucst() throws GeneralSecurityException {
      return KeyPairGenerator.getInstance("Ed25519").generateKeyPair();
   }

   public static PublicKey rdybrnsncwxhxorj(String base64) throws GeneralSecurityException {
      return KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(base64.trim())));
   }

   private CY() {
   }

   public static String rtuyeopyxlmdippe(CZ license, PrivateKey key) throws GeneralSecurityException {
      Signature var2 = Signature.getInstance("Ed25519");
      var2.initSign(key);
      var2.update(Db.rogdrmshbuegfiuz(license));
      return Db.roaweamufxpraqru(license, var2.sign());
   }

   public static boolean rslftfydeqavjrmw(Da parsed, PublicKey key) {
      try {
         Signature var2 = Signature.getInstance("Ed25519");
         var2.initVerify(key);
         var2.update(parsed.payload());
         return var2.verify(parsed.signature());
      } catch (RuntimeException | GeneralSecurityException var3) {
         return false;
      }
   }

   public static PrivateKey ravjkxwkszjbgzxi(String base64) throws GeneralSecurityException {
      return KeyFactory.getInstance("Ed25519").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(base64.trim())));
   }
}
