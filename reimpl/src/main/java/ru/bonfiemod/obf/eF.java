package ru.bonfiemod.obf;

class eF {
   public final eE group;
   public final String key;
   public eF(eE group, String key) { this.group = group; this.key = key; }
   public eE group() { return this.group; }
   public String key() { return this.key; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eF)) return false; eF o = (eF) other; return java.util.Objects.equals(group, o.group) && java.util.Objects.equals(key, o.key); }
   @Override public int hashCode() { return java.util.Objects.hash(group, key); }
   @Override public String toString() { return "eF[" + "group=" + group + ", " + "key=" + key + "]"; }

}
