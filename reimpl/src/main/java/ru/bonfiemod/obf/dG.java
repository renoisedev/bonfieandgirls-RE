package ru.bonfiemod.obf;

import ru.bonfiemod.entity.interaction.DirectTouchPart;

class dG {
   public final DirectTouchPart part;
   public final double x;
   public final double y;
   public final double z;
   public final double radiusX;
   public final double radiusY;
   public final double radiusZ;
   public dG(DirectTouchPart part, double x, double y, double z, double radiusX, double radiusY, double radiusZ) { this.part = part; this.x = x; this.y = y; this.z = z; this.radiusX = radiusX; this.radiusY = radiusY; this.radiusZ = radiusZ; }
   public DirectTouchPart part() { return this.part; }
   public double x() { return this.x; }
   public double y() { return this.y; }
   public double z() { return this.z; }
   public double radiusX() { return this.radiusX; }
   public double radiusY() { return this.radiusY; }
   public double radiusZ() { return this.radiusZ; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof dG)) return false; dG o = (dG) other; return java.util.Objects.equals(part, o.part) && x == o.x && y == o.y && z == o.z && radiusX == o.radiusX && radiusY == o.radiusY && radiusZ == o.radiusZ; }
   @Override public int hashCode() { return java.util.Objects.hash(part, x, y, z, radiusX, radiusY, radiusZ); }
   @Override public String toString() { return "dG[" + "part=" + part + ", " + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + ", " + "radiusX=" + radiusX + ", " + "radiusY=" + radiusY + ", " + "radiusZ=" + radiusZ + "]"; }

}
