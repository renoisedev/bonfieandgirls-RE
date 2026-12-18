package ru.bonfiemod.obf;

class zP {
   public final long at;
   public final Runnable action;
   public zP(long at, Runnable action) { this.at = at; this.action = action; }
   public long at() { return this.at; }
   public Runnable action() { return this.action; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof zP)) return false; zP o = (zP) other; return at == o.at && java.util.Objects.equals(action, o.action); }
   @Override public int hashCode() { return java.util.Objects.hash(at, action); }
   @Override public String toString() { return "zP[" + "at=" + at + ", " + "action=" + action + "]"; }

}
