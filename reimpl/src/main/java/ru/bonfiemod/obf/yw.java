package ru.bonfiemod.obf;

class yw {
   public final xY girl;
   public final int atTick;
   public yw(xY girl, int atTick) { this.girl = girl; this.atTick = atTick; }
   public xY girl() { return this.girl; }
   public int atTick() { return this.atTick; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yw)) return false; yw o = (yw) other; return java.util.Objects.equals(girl, o.girl) && atTick == o.atTick; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, atTick); }
   @Override public String toString() { return "yw[" + "girl=" + girl + ", " + "atTick=" + atTick + "]"; }

}
