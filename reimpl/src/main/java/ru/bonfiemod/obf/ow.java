package ru.bonfiemod.obf;

import java.lang.ref.WeakReference;

class ow {
   public final byte[] digest;
   public final WeakReference<Object> baked;
   public ow(byte[] digest, WeakReference<Object> baked) { this.digest = digest; this.baked = baked; }
   public byte[] digest() { return this.digest; }
   public WeakReference<Object> baked() { return this.baked; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ow)) return false; ow o = (ow) other; return java.util.Arrays.equals(digest, o.digest) && java.util.Objects.equals(baked, o.baked); }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(digest), baked); }
   @Override public String toString() { return "ow[" + "digest=" + java.util.Arrays.toString(digest) + ", " + "baked=" + baked + "]"; }

}
