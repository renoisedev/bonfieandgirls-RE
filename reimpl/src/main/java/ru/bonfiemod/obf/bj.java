package ru.bonfiemod.obf;

class bj {
   public final String name;
   public final bi kind;
   public final int light;
   public bj(String name, bi kind, int light) { this.name = name; this.kind = kind; this.light = light; }
   public String name() { return this.name; }
   public bi kind() { return this.kind; }
   public int light() { return this.light; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof bj)) return false; bj o = (bj) other; return java.util.Objects.equals(name, o.name) && java.util.Objects.equals(kind, o.kind) && light == o.light; }
   @Override public int hashCode() { return java.util.Objects.hash(name, kind, light); }
   @Override public String toString() { return "bj[" + "name=" + name + ", " + "kind=" + kind + ", " + "light=" + light + "]"; }

}
