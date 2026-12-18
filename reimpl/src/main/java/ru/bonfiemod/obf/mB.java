package ru.bonfiemod.obf;

public class mB {
   public final mE kind;
   public final String value;
   public mB(mE kind, String value) { this.kind = kind; this.value = value; }
   public mE kind() { return this.kind; }
   public String value() { return this.value; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mB)) return false; mB o = (mB) other; return java.util.Objects.equals(kind, o.kind) && java.util.Objects.equals(value, o.value); }
   @Override public int hashCode() { return java.util.Objects.hash(kind, value); }
   @Override public String toString() { return "mB[" + "kind=" + kind + ", " + "value=" + value + "]"; }

}
