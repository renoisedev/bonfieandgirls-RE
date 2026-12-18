package ru.bonfiemod.obf;

class dM {
   public final float rotX;
   public final float rotY;
   public final float rotZ;
   public final float scaleX;
   public final float scaleY;
   public final float scaleZ;
   public dM(float rotX, float rotY, float rotZ, float scaleX, float scaleY, float scaleZ) { this.rotX = rotX; this.rotY = rotY; this.rotZ = rotZ; this.scaleX = scaleX; this.scaleY = scaleY; this.scaleZ = scaleZ; }
   public float rotX() { return this.rotX; }
   public float rotY() { return this.rotY; }
   public float rotZ() { return this.rotZ; }
   public float scaleX() { return this.scaleX; }
   public float scaleY() { return this.scaleY; }
   public float scaleZ() { return this.scaleZ; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof dM)) return false; dM o = (dM) other; return rotX == o.rotX && rotY == o.rotY && rotZ == o.rotZ && scaleX == o.scaleX && scaleY == o.scaleY && scaleZ == o.scaleZ; }
   @Override public int hashCode() { return java.util.Objects.hash(rotX, rotY, rotZ, scaleX, scaleY, scaleZ); }
   @Override public String toString() { return "dM[" + "rotX=" + rotX + ", " + "rotY=" + rotY + ", " + "rotZ=" + rotZ + ", " + "scaleX=" + scaleX + ", " + "scaleY=" + scaleY + ", " + "scaleZ=" + scaleZ + "]"; }

}
