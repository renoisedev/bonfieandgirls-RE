package ru.bonfiemod.obf;

import software.bernie.geckolib.cache.object.GeoBone;

class gb {
   public final GeoBone bone;
   public final boolean hidden;
   public final boolean childrenHidden;
   public gb(GeoBone bone, boolean hidden, boolean childrenHidden) { this.bone = bone; this.hidden = hidden; this.childrenHidden = childrenHidden; }
   public GeoBone bone() { return this.bone; }
   public boolean hidden() { return this.hidden; }
   public boolean childrenHidden() { return this.childrenHidden; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gb)) return false; gb o = (gb) other; return java.util.Objects.equals(bone, o.bone) && hidden == o.hidden && childrenHidden == o.childrenHidden; }
   @Override public int hashCode() { return java.util.Objects.hash(bone, hidden, childrenHidden); }
   @Override public String toString() { return "gb[" + "bone=" + bone + ", " + "hidden=" + hidden + ", " + "childrenHidden=" + childrenHidden + "]"; }

}
