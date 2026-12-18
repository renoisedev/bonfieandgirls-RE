package ru.bonfiemod.obf;

public class S {
   public final R kind;
   public final String id;
   public S(R kind, String id) { this.kind = kind; this.id = id; }
   public R kind() { return this.kind; }
   public String id() { return this.id; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof S)) return false; S o = (S) other; return java.util.Objects.equals(kind, o.kind) && java.util.Objects.equals(id, o.id); }
   @Override public int hashCode() { return java.util.Objects.hash(kind, id); }
   @Override public String toString() { return "S[" + "kind=" + kind + ", " + "id=" + id + "]"; }

}
