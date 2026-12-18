package ru.bonfiemod.obf;

public class IL {
   public final float rootY;
   public final IK frontLeft;
   public final IK frontRight;
   public final IK backLeft;
   public final IK backRight;
   public IL(float rootY, IK frontLeft, IK frontRight, IK backLeft, IK backRight) { this.rootY = rootY; this.frontLeft = frontLeft; this.frontRight = frontRight; this.backLeft = backLeft; this.backRight = backRight; }
   public float rootY() { return this.rootY; }
   public IK frontLeft() { return this.frontLeft; }
   public IK frontRight() { return this.frontRight; }
   public IK backLeft() { return this.backLeft; }
   public IK backRight() { return this.backRight; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof IL)) return false; IL o = (IL) other; return rootY == o.rootY && java.util.Objects.equals(frontLeft, o.frontLeft) && java.util.Objects.equals(frontRight, o.frontRight) && java.util.Objects.equals(backLeft, o.backLeft) && java.util.Objects.equals(backRight, o.backRight); }
   @Override public int hashCode() { return java.util.Objects.hash(rootY, frontLeft, frontRight, backLeft, backRight); }
   @Override public String toString() { return "IL[" + "rootY=" + rootY + ", " + "frontLeft=" + frontLeft + ", " + "frontRight=" + frontRight + ", " + "backLeft=" + backLeft + ", " + "backRight=" + backRight + "]"; }

   public IK leg(int index) {
      return switch (index) {
         case 0 -> this.frontLeft;
         case 1 -> this.frontRight;
         case 2 -> this.backLeft;
         default -> this.backRight;
      };
   }
}
