package ru.bonfiemod.obf;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.PublicKey;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.loader.api.FabricLoader;

public final class LicenseManager {
   private static final String LICENSE_FILE_NAME = "bonfie_license.txt";
   private static final String DEVICE_KEY_FILE_NAME = "bonfie_device.key";
   private static volatile KeyPair ed25519KeyPair;
   private static volatile KeyPair x25519KeyPair;
   private static volatile byte[] resourceKey;
   private static volatile String normalizedLicense = "";
   private static volatile String cachedResourceCheck;
   private static final ConcurrentHashMap<String, CP> dlcKeyCache = new ConcurrentHashMap<>();
   private static volatile Boolean devModeFlag;
   private static volatile CQ cachedStatus;
   private static volatile CZ resourceKeyLicense;
   private static volatile CZ currentLicense;

   private static CO validateLicense(String text, PublicKey key, String machine, String device, String version, String jarCheck, KeyPair sealPair) {
      Da var7;
      try {
         var7 = Db.ryeehdqfjbwsnomn(text);
      } catch (RuntimeException var9) {
         return new CO(text != null && !text.isBlank() ? CQ.DAMAGED : CQ.MISSING, null);
      }

      if (key != null && CY.rslftfydeqavjrmw(var7, key)) {
         CZ var8 = var7.license();
         if (!var8.coversMachine(machine)) {
            return new CO(CQ.OTHER_MACHINE, var8);
         } else if (device != null && !var8.coversDevice(device)) {
            return new CO(CQ.OTHER_MACHINE, var8);
         } else if (!var8.coversVersion(version)) {
            return new CO(CQ.OTHER_VERSION, var8);
         } else {
            return !jarCheck.isEmpty() && unwrapResourceKey(var8, version, jarCheck, sealPair) == null ? new CO(CQ.NEEDS_KEY, var8) : new CO(CQ.VALID, var8);
         }
      } else {
         return new CO(CQ.DAMAGED, null);
      }
   }

   public static CQ getStatus() {
      JarIntegrityVerifier.ensureVerified();
      CQ var0 = cachedStatus;
      if (var0 == null) {
         var0 = loadLocalLicense();
         cachedStatus = var0;
      }

      return var0;
   }

   public static boolean isActive() {
      return getStatus().active();
   }

   public static boolean isDevMode() {
      Boolean var0 = devModeFlag;
      if (var0 == null) {
         FabricLoader var1 = FabricLoader.getInstance();
         var0 = false && var1.isDevelopmentEnvironment() && !Files.exists(var1.getConfigDir().resolve("bonfie_license_enforce"));
         devModeFlag = var0;
      }

      return var0;
   }

   private static CP resolveDlcKey(String dlcId, CZ license) {
      String var2 = license.dlcKey(dlcId);
      if (var2 == null) {
         return new CP(license, null, "");
      } else {
         KeyPair var3 = getX25519KeyPair();
         byte[] var4 = Df.rvlwplmagshvhsku(var2, var3.getPrivate(), Df.rxbmbmiwdvyqmswf(var3.getPublic()), Df.roilfnoknocbxqus(dlcId));
         return new CP(license, var4, var4 == null ? "" : Df.rqsksgsrbexrnsxf(var4));
      }
   }

   public static String getDeviceHash() {
      return CX.rktrkepmaxmhuacs(getEd25519KeyPair().getPublic());
   }

   public static CZ verifyLicenseForMachine(String text, PublicKey key, String machine, String version, CQ[] out) {
      CO var5 = validateLicense(text, key, machine, null, version, "", null);
      out[0] = var5.status;
      return var5.license;
   }

   public static Set<String> getLicensedDlcIds() {
      getStatus();
      CZ var0 = currentLicense;
      return var0 == null ? Set.of() : var0.dlc();
   }

   public static CZ parseLicenseForMachine(String text, String machine, CQ[] out) {
      return verifyLicenseForMachine(text, getEmbeddedLicenseKey(), machine, getModVersion(), out);
   }

   public static CQ getStatusForText(String text) {
      return validateLocalLicense(text).status;
   }

   public static CQ validateLicenseStatus(String text, PublicKey key, String machine, String version, String jarCheck, KeyPair sealPair) {
      return validateLicense(text, key, machine, null, version, jarCheck, sealPair).status;
   }

   public static String buildActivationCode() {
      return De.rvutebsktgwynmvu(Dc.rjajgyuqqpqhyguq(), getDeviceHash(), Df.rxbmbmiwdvyqmswf(getX25519KeyPair().getPublic()), getModVersion());
   }

   private static CQ loadLocalLicense() {
      if (isDevMode()) {
         return CQ.DEV;
      } else {
         try {
            Path var0 = getLicenseFilePath();
            if (!Files.exists(var0)) {
               return CQ.MISSING;
            } else {
               String var1 = Files.readString(var0, StandardCharsets.UTF_8);
               CO var2 = validateLocalLicense(var1);
               currentLicense = var2.license;
               normalizedLicense = var1.replaceAll("\\s+", "");
               return var2.status;
            }
         } catch (Exception var3) {
            return CQ.MISSING;
         }
      }
   }

   public static KeyPair getX25519KeyPair() {
      KeyPair var0 = x25519KeyPair;
      if (var0 == null) {
         synchronized (LicenseManager.class) {
            var0 = x25519KeyPair;
            if (var0 == null) {
               getEd25519KeyPair();
               var0 = CX.rirriihywsycbuyr(FabricLoader.getInstance().getConfigDir().resolve("bonfie_device.key"));
               x25519KeyPair = var0;
            }
         }
      }

      return var0;
   }

   public static String getModVersion() {
      return FabricLoader.getInstance().getModContainer("bonfie").map(c -> c.getMetadata().getVersion().getFriendlyString()).orElse("0");
   }

   public static boolean isDlcLicensed(String packId) {
      if (isDevMode()) {
         return true;
      } else if (!getStatus().active()) {
         return false;
      } else {
         CZ var1 = currentLicense;
         return var1 != null && var1.dlc().contains(packId);
      }
   }

   private static byte[] unwrapResourceKey(CZ l, String version, String check, KeyPair s) {
      if (s == null) {
         return null;
      } else {
         byte[] var4 = Df.rvlwplmagshvhsku(l.versionKey(), s.getPrivate(), Df.rxbmbmiwdvyqmswf(s.getPublic()), version);
         return var4 != null && Df.rqsksgsrbexrnsxf(var4).equals(check) ? var4 : null;
      }
   }

   public static CQ checkLicenseWithDevice(String text, PublicKey key, String machine, String deviceHash, String version) {
      return validateLicense(text, key, machine, deviceHash, version, "", null).status;
   }

   public static byte[] getBaseResourceKey() {
      if (!isDevMode() && !getResourceCheck().isEmpty() && getStatus().active()) {
         CZ var0 = currentLicense;
         if (var0 == null) {
            return null;
         } else {
            if (resourceKeyLicense != var0) {
               resourceKey = unwrapResourceKey(var0, getModVersion(), getResourceCheck(), getX25519KeyPair());
               resourceKeyLicense = var0;
            }

            return resourceKey;
         }
      } else {
         return null;
      }
   }

   private LicenseManager() {
   }

   private static String getResourceCheck() {
      if (true) {
         return JarIntegrityVerifier.getResourceCheck();
      } else {
         String var0 = cachedResourceCheck;
         if (var0 == null) {
            var0 = "";

            try (InputStream var1 = LicenseManager.class.getClassLoader().getResourceAsStream("bonfie_resenc.check")) {
               if (var1 != null) {
                  var0 = new String(var1.readAllBytes(), StandardCharsets.US_ASCII).trim();
               }
            } catch (Exception var6) {
            }

            cachedResourceCheck = var0;
         }

         return var0;
      }
   }

   public static byte[] getDlcResourceKey(String dlcId, String checkValue) {
      if (!isDevMode() && checkValue != null && !checkValue.isEmpty() && getStatus().active()) {
         CZ var2 = currentLicense;
         if (var2 != null && var2.dlc().contains(dlcId)) {
            CP var3 = dlcKeyCache.get(dlcId);
            if (var3 == null || var3.license() != var2) {
               var3 = dlcKeyCache.compute(dlcId, (id, old) -> (CP)(old != null && old.license() == var2 ? old : resolveDlcKey(id, var2)));
            }

            return checkValue.equals(var3.check()) ? var3.key() : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static KeyPair getEd25519KeyPair() {
      KeyPair var0 = ed25519KeyPair;
      if (var0 == null) {
         synchronized (LicenseManager.class) {
            var0 = ed25519KeyPair;
            if (var0 == null) {
               try {
                  var0 = CX.rrhxgtlmcpopiefr(FabricLoader.getInstance().getConfigDir().resolve("bonfie_device.key"));
               } catch (Exception var4) {
                  throw new IllegalStateException("bonfie: нет Ed25519 для ключа устройства", var4);
               }

               ed25519KeyPair = var0;
            }
         }
      }

      return var0;
   }

   public static CQ activateLicense(String text) {
      CO var1 = validateLocalLicense(text);
      if (var1.status == CQ.VALID) {
         try {
            Files.writeString(getLicenseFilePath(), text.replaceAll("\\s+", ""), StandardCharsets.UTF_8);
         } catch (Exception var3) {
         }

         currentLicense = var1.license;
         normalizedLicense = text.replaceAll("\\s+", "");
         cachedStatus = CQ.VALID;
      }

      return var1.status;
   }

   private static PublicKey getEmbeddedLicenseKey() {
      try {
         return CY.rdybrnsncwxhxorj("MCowBQYDK2VwAyEATiHZ1uqa3tJ+hv1JUc/cmnT9WVQWIZY95As82ELcuVI=");
      } catch (Exception var1) {
         return null;
      }
   }

   private static Path getLicenseFilePath() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_license.txt");
   }

   public static CQ validateLicenseStatusNoDevice(String text, PublicKey key, String machine, String version) {
      return validateLicense(text, key, machine, null, version, "", null).status;
   }

   static CO validateLocalLicense(String text) {
      return validateLicense(
         text,
         getEmbeddedLicenseKey(),
         Dc.rjajgyuqqpqhyguq(),
         getDeviceHash(),
         getModVersion(),
         isDevMode() ? "" : getResourceCheck(),
         isDevMode() ? null : getX25519KeyPair()
      );
   }

   public static boolean hasResourceCheck() {
      return !getResourceCheck().isEmpty();
   }

   public static String getLicenseProof() {
      if (getStatus() != CQ.VALID) {
         return "";
      } else {
         try {
            return Db.ryeehdqfjbwsnomn(normalizedLicense).proof();
         } catch (RuntimeException var1) {
            return "";
         }
      }
   }
}
