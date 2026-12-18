package ru.bonfiemod.obf;

public class fS {
   public final String file;
   public final boolean builtIn;
   public final sl anim;
   public fS(String file, boolean builtIn, sl anim) { this.file = file; this.builtIn = builtIn; this.anim = anim; }
   public String file() { return this.file; }
   public boolean builtIn() { return this.builtIn; }
   public sl anim() { return this.anim; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fS)) return false; fS o = (fS) other; return java.util.Objects.equals(file, o.file) && builtIn == o.builtIn && java.util.Objects.equals(anim, o.anim); }
   @Override public int hashCode() { return java.util.Objects.hash(file, builtIn, anim); }
   @Override public String toString() { return "fS[" + "file=" + file + ", " + "builtIn=" + builtIn + ", " + "anim=" + anim + "]"; }

   public String title() {
      return this.anim.name.isEmpty() ? this.file : this.anim.name;
   }
}
