package ru.bonfiemod.obf;

import java.util.List;

class eV {
   public final String json;
   public final List<Integer> cast;
   public eV(String json, List<Integer> cast) { this.json = json; this.cast = cast; }
   public String json() { return this.json; }
   public List<Integer> cast() { return this.cast; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eV)) return false; eV o = (eV) other; return java.util.Objects.equals(json, o.json) && java.util.Objects.equals(cast, o.cast); }
   @Override public int hashCode() { return java.util.Objects.hash(json, cast); }
   @Override public String toString() { return "eV[" + "json=" + json + ", " + "cast=" + cast + "]"; }

}
