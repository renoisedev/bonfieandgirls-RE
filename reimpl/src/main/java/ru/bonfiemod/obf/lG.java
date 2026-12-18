package ru.bonfiemod.obf;

import net.minecraft.class_2338;

public class lG {
   public final int mech;
   public final class_2338 pos;
   public final int status;
   public final String icon;
   public lG(int mech, class_2338 pos, int status, String icon) { this.mech = mech; this.pos = pos; this.status = status; this.icon = icon; }
   public int mech() { return this.mech; }
   public class_2338 pos() { return this.pos; }
   public int status() { return this.status; }
   public String icon() { return this.icon; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof lG)) return false; lG o = (lG) other; return mech == o.mech && java.util.Objects.equals(pos, o.pos) && status == o.status && java.util.Objects.equals(icon, o.icon); }
   @Override public int hashCode() { return java.util.Objects.hash(mech, pos, status, icon); }
   @Override public String toString() { return "lG[" + "mech=" + mech + ", " + "pos=" + pos + ", " + "status=" + status + ", " + "icon=" + icon + "]"; }

}
