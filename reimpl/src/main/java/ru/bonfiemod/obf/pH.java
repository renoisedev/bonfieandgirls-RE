package ru.bonfiemod.obf;

import org.joml.Vector3f;

class pH {
   public final float minX;
   public final float minY;
   public final float minZ;
   public final float maxX;
   public final float maxY;
   public final float maxZ;
   public pH(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) { this.minX = minX; this.minY = minY; this.minZ = minZ; this.maxX = maxX; this.maxY = maxY; this.maxZ = maxZ; }
   public float minX() { return this.minX; }
   public float minY() { return this.minY; }
   public float minZ() { return this.minZ; }
   public float maxX() { return this.maxX; }
   public float maxY() { return this.maxY; }
   public float maxZ() { return this.maxZ; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pH)) return false; pH o = (pH) other; return minX == o.minX && minY == o.minY && minZ == o.minZ && maxX == o.maxX && maxY == o.maxY && maxZ == o.maxZ; }
   @Override public int hashCode() { return java.util.Objects.hash(minX, minY, minZ, maxX, maxY, maxZ); }
   @Override public String toString() { return "pH[" + "minX=" + minX + ", " + "minY=" + minY + ", " + "minZ=" + minZ + ", " + "maxX=" + maxX + ", " + "maxY=" + maxY + ", " + "maxZ=" + maxZ + "]"; }

   float span() {
      return Math.max(this.maxX - this.minX, this.maxY - this.minY);
   }

   Vector3f center() {
      return new Vector3f((this.minX + this.maxX) * 0.5F, (this.minY + this.maxY) * 0.5F, (this.minZ + this.maxZ) * 0.5F);
   }
}
