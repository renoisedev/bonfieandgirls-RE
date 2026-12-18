package ru.bonfiemod.obf;

public class FF {
   public final boolean suspended;
   public final boolean jump;
   public final int vertical;
   public final boolean manual;
   public FF(boolean suspended, boolean jump, int vertical, boolean manual) { this.suspended = suspended; this.jump = jump; this.vertical = vertical; this.manual = manual; }
   public boolean suspended() { return this.suspended; }
   public boolean jump() { return this.jump; }
   public int vertical() { return this.vertical; }
   public boolean manual() { return this.manual; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof FF)) return false; FF o = (FF) other; return suspended == o.suspended && jump == o.jump && vertical == o.vertical && manual == o.manual; }
   @Override public int hashCode() { return java.util.Objects.hash(suspended, jump, vertical, manual); }
   @Override public String toString() { return "FF[" + "suspended=" + suspended + ", " + "jump=" + jump + ", " + "vertical=" + vertical + ", " + "manual=" + manual + "]"; }

}
