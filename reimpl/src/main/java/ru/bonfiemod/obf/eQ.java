package ru.bonfiemod.obf;

import java.util.List;

class eQ {
   public final List<sj> list;
   public final sj key;
   public final eT sel;
   public eQ(List<sj> list, sj key, eT sel) { this.list = list; this.key = key; this.sel = sel; }
   public List<sj> list() { return this.list; }
   public sj key() { return this.key; }
   public eT sel() { return this.sel; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eQ)) return false; eQ o = (eQ) other; return java.util.Objects.equals(list, o.list) && java.util.Objects.equals(key, o.key) && java.util.Objects.equals(sel, o.sel); }
   @Override public int hashCode() { return java.util.Objects.hash(list, key, sel); }
   @Override public String toString() { return "eQ[" + "list=" + list + ", " + "key=" + key + ", " + "sel=" + sel + "]"; }

}
