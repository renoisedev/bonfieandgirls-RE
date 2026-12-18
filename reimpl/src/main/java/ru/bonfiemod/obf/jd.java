package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class jd {
   public final class_2561 label;
   public final boolean met;
   public jd(class_2561 label, boolean met) { this.label = label; this.met = met; }
   public class_2561 label() { return this.label; }
   public boolean met() { return this.met; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jd)) return false; jd o = (jd) other; return java.util.Objects.equals(label, o.label) && met == o.met; }
   @Override public int hashCode() { return java.util.Objects.hash(label, met); }
   @Override public String toString() { return "jd[" + "label=" + label + ", " + "met=" + met + "]"; }

}
