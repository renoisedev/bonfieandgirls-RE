package ru.bonfiemod.obf;

import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.GeoBone;

class qv {
   public final GeoBone root;
   public final qD part;
   public final Vector3f anchor;
   public qv(GeoBone root, qD part, Vector3f anchor) { this.root = root; this.part = part; this.anchor = anchor; }
   public GeoBone root() { return this.root; }
   public qD part() { return this.part; }
   public Vector3f anchor() { return this.anchor; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qv)) return false; qv o = (qv) other; return java.util.Objects.equals(root, o.root) && java.util.Objects.equals(part, o.part) && java.util.Objects.equals(anchor, o.anchor); }
   @Override public int hashCode() { return java.util.Objects.hash(root, part, anchor); }
   @Override public String toString() { return "qv[" + "root=" + root + ", " + "part=" + part + ", " + "anchor=" + anchor + "]"; }

}
