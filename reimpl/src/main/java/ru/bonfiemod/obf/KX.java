package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;

public class KX {
   public final class_1297 girl;
   public final class_1657 owner;
   public final class_2338 home;
   public final class_1937 homeWorld;
   public final int rideTicks;
   public final boolean delivered;
   public final class_2338 layoutHome;
   public final class_1937 layoutWorld;
   public KX(class_1297 girl, class_1657 owner, class_2338 home, class_1937 homeWorld, int rideTicks, boolean delivered, class_2338 layoutHome, class_1937 layoutWorld) { this.girl = girl; this.owner = owner; this.home = home; this.homeWorld = homeWorld; this.rideTicks = rideTicks; this.delivered = delivered; this.layoutHome = layoutHome; this.layoutWorld = layoutWorld; }
   public class_1297 girl() { return this.girl; }
   public class_1657 owner() { return this.owner; }
   public class_2338 home() { return this.home; }
   public class_1937 homeWorld() { return this.homeWorld; }
   public int rideTicks() { return this.rideTicks; }
   public boolean delivered() { return this.delivered; }
   public class_2338 layoutHome() { return this.layoutHome; }
   public class_1937 layoutWorld() { return this.layoutWorld; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof KX)) return false; KX o = (KX) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(owner, o.owner) && java.util.Objects.equals(home, o.home) && java.util.Objects.equals(homeWorld, o.homeWorld) && rideTicks == o.rideTicks && delivered == o.delivered && java.util.Objects.equals(layoutHome, o.layoutHome) && java.util.Objects.equals(layoutWorld, o.layoutWorld); }
   @Override public int hashCode() { return java.util.Objects.hash(girl, owner, home, homeWorld, rideTicks, delivered, layoutHome, layoutWorld); }
   @Override public String toString() { return "KX[" + "girl=" + girl + ", " + "owner=" + owner + ", " + "home=" + home + ", " + "homeWorld=" + homeWorld + ", " + "rideTicks=" + rideTicks + ", " + "delivered=" + delivered + ", " + "layoutHome=" + layoutHome + ", " + "layoutWorld=" + layoutWorld + "]"; }

}
