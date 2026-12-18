package ru.bonfiemod.obf;

import java.util.List;

class Gx {
   public final String id;
   public final int accent;
   public final Gy temper;
   public final String sig;
   public final String think;
   public final String fail;
   public final String farewell;
   public final List<String> mem;
   public final boolean kneels;
   public Gx(String id, int accent, Gy temper, String sig, String think, String fail, String farewell, List<String> mem, boolean kneels) { this.id = id; this.accent = accent; this.temper = temper; this.sig = sig; this.think = think; this.fail = fail; this.farewell = farewell; this.mem = mem; this.kneels = kneels; }
   public String id() { return this.id; }
   public int accent() { return this.accent; }
   public Gy temper() { return this.temper; }
   public String sig() { return this.sig; }
   public String think() { return this.think; }
   public String fail() { return this.fail; }
   public String farewell() { return this.farewell; }
   public List<String> mem() { return this.mem; }
   public boolean kneels() { return this.kneels; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Gx)) return false; Gx o = (Gx) other; return java.util.Objects.equals(id, o.id) && accent == o.accent && java.util.Objects.equals(temper, o.temper) && java.util.Objects.equals(sig, o.sig) && java.util.Objects.equals(think, o.think) && java.util.Objects.equals(fail, o.fail) && java.util.Objects.equals(farewell, o.farewell) && java.util.Objects.equals(mem, o.mem) && kneels == o.kneels; }
   @Override public int hashCode() { return java.util.Objects.hash(id, accent, temper, sig, think, fail, farewell, mem, kneels); }
   @Override public String toString() { return "Gx[" + "id=" + id + ", " + "accent=" + accent + ", " + "temper=" + temper + ", " + "sig=" + sig + ", " + "think=" + think + ", " + "fail=" + fail + ", " + "farewell=" + farewell + ", " + "mem=" + mem + ", " + "kneels=" + kneels + "]"; }

}
