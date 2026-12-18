package ru.bonfiemod.obf;

public class fz {
   public final fr meta;
   public final fS file;
   public fz(fr meta, fS file) { this.meta = meta; this.file = file; }
   public fr meta() { return this.meta; }
   public fS file() { return this.file; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fz)) return false; fz o = (fz) other; return java.util.Objects.equals(meta, o.meta) && java.util.Objects.equals(file, o.file); }
   @Override public int hashCode() { return java.util.Objects.hash(meta, file); }
   @Override public String toString() { return "fz[" + "meta=" + meta + ", " + "file=" + file + "]"; }

}
