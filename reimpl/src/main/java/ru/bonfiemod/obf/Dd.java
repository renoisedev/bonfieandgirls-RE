package ru.bonfiemod.obf;

public class Dd {
   public final String machine;
   public final String device;
   public final String seal;
   public final String version;
   public Dd(String machine, String device, String seal, String version) { this.machine = machine; this.device = device; this.seal = seal; this.version = version; }
   public String machine() { return this.machine; }
   public String device() { return this.device; }
   public String seal() { return this.seal; }
   public String version() { return this.version; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Dd)) return false; Dd o = (Dd) other; return java.util.Objects.equals(machine, o.machine) && java.util.Objects.equals(device, o.device) && java.util.Objects.equals(seal, o.seal) && java.util.Objects.equals(version, o.version); }
   @Override public int hashCode() { return java.util.Objects.hash(machine, device, seal, version); }
   @Override public String toString() { return "Dd[" + "machine=" + machine + ", " + "device=" + device + ", " + "seal=" + seal + ", " + "version=" + version + "]"; }

}
