package ru.bonfiemod.obf;

class eR {
   public final si key;
   public final eT sel;
   public eR(si key, eT sel) { this.key = key; this.sel = sel; }
   public si key() { return this.key; }
   public eT sel() { return this.sel; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eR)) return false; eR o = (eR) other; return java.util.Objects.equals(key, o.key) && java.util.Objects.equals(sel, o.sel); }
   @Override public int hashCode() { return java.util.Objects.hash(key, sel); }
   @Override public String toString() { return "eR[" + "key=" + key + ", " + "sel=" + sel + "]"; }

}
