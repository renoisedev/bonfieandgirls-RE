package ru.bonfiemod.obf;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

public record CZ(long buyer, String machine, String version, Set<String> dlc, long issuedDay, String wrappedKey, String device) {
   public boolean coversMachine(String machineCode) {
      return "*".equals(this.machine) || this.machine.equalsIgnoreCase(machineCode);
   }

   public boolean coversDevice(String deviceHash) {
      return this.device.isEmpty() || "*".equals(this.device) || this.device.equalsIgnoreCase(deviceHash);
   }

   public CZ(long buyer, String machine, String version, Set<String> dlc, long issuedDay, String wrappedKey, String device) {
      dlc = Collections.unmodifiableSet(new TreeSet(dlc));
      wrappedKey = wrappedKey == null ? "" : wrappedKey;
      device = device == null ? "" : device;
      this.buyer = buyer;
      this.machine = machine;
      this.version = version;
      this.dlc = dlc;
      this.issuedDay = issuedDay;
      this.wrappedKey = wrappedKey;
      this.device = device;
   }

   public boolean isEternal() {
      return "*".equals(this.version);
   }

   public boolean coversVersion(String modVersion) {
      return this.isEternal() || this.version.equals(modVersion);
   }

   public CZ(long buyer, String machine, String version, Set<String> dlc, long issuedDay) {
      this(buyerx, machinex, versionx, dlcx, issuedDayx, "");
   }

   public CZ(long buyer, String machine, String version, Set<String> dlc, long issuedDay, String wrappedKey) {
      this(buyerx, machinex, versionx, dlcx, issuedDayx, wrappedKeyx, "");
   }

   public String dlcKey(String dlcId) {
      for (String var5 : this.wrappedKey.split(",")) {
         int var6 = var5.indexOf(58);
         if (var6 > 0 && var5.substring(0, var6).equals(dlcId)) {
            return var5.substring(var6 + 1);
         }
      }

      return null;
   }

   public boolean hasKey() {
      return !this.wrappedKey.isEmpty();
   }

   public boolean hasDevice() {
      return !this.device.isEmpty();
   }

   public String versionKey() {
      int var1 = this.wrappedKey.indexOf(44);
      return var1 < 0 ? this.wrappedKey : this.wrappedKey.substring(0, var1);
   }
}
