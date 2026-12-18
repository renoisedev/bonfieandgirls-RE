package ru.bonfiemod.obf;

import software.bernie.geckolib.cache.object.GeoBone;

class qJ {
   public final float x;
   public final float y;
   public final float z;
   public qJ(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }
   public float x() { return this.x; }
   public float y() { return this.y; }
   public float z() { return this.z; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qJ)) return false; qJ o = (qJ) other; return x == o.x && y == o.y && z == o.z; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, z); }
   @Override public String toString() { return "qJ[" + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + "]"; }

   static qJ capture(GeoBone bone) {
      return new qJ(bone.getRotX(), bone.getRotY(), bone.getRotZ());
   }
}
