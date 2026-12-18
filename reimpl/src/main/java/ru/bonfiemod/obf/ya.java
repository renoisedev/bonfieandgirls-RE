package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_243;
import net.minecraft.class_3218;

class ya {
   public final class_3218 world;
   public final class_243 at;
   public final UUID girl;
   public final long until;
   public ya(class_3218 world, class_243 at, UUID girl, long until) { this.world = world; this.at = at; this.girl = girl; this.until = until; }
   public class_3218 world() { return this.world; }
   public class_243 at() { return this.at; }
   public UUID girl() { return this.girl; }
   public long until() { return this.until; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ya)) return false; ya o = (ya) other; return java.util.Objects.equals(world, o.world) && java.util.Objects.equals(at, o.at) && java.util.Objects.equals(girl, o.girl) && until == o.until; }
   @Override public int hashCode() { return java.util.Objects.hash(world, at, girl, until); }
   @Override public String toString() { return "ya[" + "world=" + world + ", " + "at=" + at + ", " + "girl=" + girl + ", " + "until=" + until + "]"; }

}
