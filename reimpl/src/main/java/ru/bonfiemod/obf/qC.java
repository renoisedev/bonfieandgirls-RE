package ru.bonfiemod.obf;

class qC {
   public final int slot;
   public final qD part;
   public final double distance;
   public final String bone;
   public qC(int slot, qD part, double distance, String bone) { this.slot = slot; this.part = part; this.distance = distance; this.bone = bone; }
   public int slot() { return this.slot; }
   public qD part() { return this.part; }
   public double distance() { return this.distance; }
   public String bone() { return this.bone; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qC)) return false; qC o = (qC) other; return slot == o.slot && java.util.Objects.equals(part, o.part) && distance == o.distance && java.util.Objects.equals(bone, o.bone); }
   @Override public int hashCode() { return java.util.Objects.hash(slot, part, distance, bone); }
   @Override public String toString() { return "qC[" + "slot=" + slot + ", " + "part=" + part + ", " + "distance=" + distance + ", " + "bone=" + bone + "]"; }

   qC(int slot, qD part, double distance) {
      this(slot, part, distance, null);
   }
}
