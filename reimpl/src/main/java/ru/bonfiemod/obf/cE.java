package ru.bonfiemod.obf;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

class cE {
   public final DirectTouchPart part;
   public final Matrix4f inverse;
   public final Vector3f center;
   public final Vector3f radii;
   public cE(DirectTouchPart part, Matrix4f inverse, Vector3f center, Vector3f radii) { this.part = part; this.inverse = inverse; this.center = center; this.radii = radii; }
   public DirectTouchPart part() { return this.part; }
   public Matrix4f inverse() { return this.inverse; }
   public Vector3f center() { return this.center; }
   public Vector3f radii() { return this.radii; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cE)) return false; cE o = (cE) other; return java.util.Objects.equals(part, o.part) && java.util.Objects.equals(inverse, o.inverse) && java.util.Objects.equals(center, o.center) && java.util.Objects.equals(radii, o.radii); }
   @Override public int hashCode() { return java.util.Objects.hash(part, inverse, center, radii); }
   @Override public String toString() { return "cE[" + "part=" + part + ", " + "inverse=" + inverse + ", " + "center=" + center + ", " + "radii=" + radii + "]"; }

}
