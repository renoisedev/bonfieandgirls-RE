package ru.bonfiemod.obf;

import net.minecraft.class_1295;

class yK {
   public final class_1295 cloud;
   public final xY girl;
   public final long until;
   public yK(class_1295 cloud, xY girl, long until) { this.cloud = cloud; this.girl = girl; this.until = until; }
   public class_1295 cloud() { return this.cloud; }
   public xY girl() { return this.girl; }
   public long until() { return this.until; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yK)) return false; yK o = (yK) other; return java.util.Objects.equals(cloud, o.cloud) && java.util.Objects.equals(girl, o.girl) && until == o.until; }
   @Override public int hashCode() { return java.util.Objects.hash(cloud, girl, until); }
   @Override public String toString() { return "yK[" + "cloud=" + cloud + ", " + "girl=" + girl + ", " + "until=" + until + "]"; }

}
