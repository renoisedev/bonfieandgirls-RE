package ru.bonfiemod.obf;

class ls {
   public final boolean her;
   public final String key;
   public ls(boolean her, String key) { this.her = her; this.key = key; }
   public boolean her() { return this.her; }
   public String key() { return this.key; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ls)) return false; ls o = (ls) other; return her == o.her && java.util.Objects.equals(key, o.key); }
   @Override public int hashCode() { return java.util.Objects.hash(her, key); }
   @Override public String toString() { return "ls[" + "her=" + her + ", " + "key=" + key + "]"; }

}
