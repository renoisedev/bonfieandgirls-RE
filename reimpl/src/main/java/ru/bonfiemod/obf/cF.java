package ru.bonfiemod.obf;

import ru.bonfiemod.entity.interaction.DirectTouchPart;

class cF {
   public final DirectTouchPart part;
   public final String[] bones;
   public final float low;
   public final float high;
   public cF(DirectTouchPart part, String[] bones, float low, float high) { this.part = part; this.bones = bones; this.low = low; this.high = high; }
   public DirectTouchPart part() { return this.part; }
   public String[] bones() { return this.bones; }
   public float low() { return this.low; }
   public float high() { return this.high; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cF)) return false; cF o = (cF) other; return java.util.Objects.equals(part, o.part) && java.util.Arrays.equals(bones, o.bones) && low == o.low && high == o.high; }
   @Override public int hashCode() { return java.util.Objects.hash(part, java.util.Arrays.hashCode(bones), low, high); }
   @Override public String toString() { return "cF[" + "part=" + part + ", " + "bones=" + java.util.Arrays.toString(bones) + ", " + "low=" + low + ", " + "high=" + high + "]"; }

}
