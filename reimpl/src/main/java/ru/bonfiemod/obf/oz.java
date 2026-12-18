package ru.bonfiemod.obf;

class oz {
   public final xY girl;
   public final int direction;
   public oz(xY girl, int direction) { this.girl = girl; this.direction = direction; }
   public xY girl() { return this.girl; }
   public int direction() { return this.direction; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof oz)) return false; oz o = (oz) other; return java.util.Objects.equals(girl, o.girl) && direction == o.direction; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, direction); }
   @Override public String toString() { return "oz[" + "girl=" + girl + ", " + "direction=" + direction + "]"; }

}
