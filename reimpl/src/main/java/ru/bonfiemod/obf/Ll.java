package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_5321;

public class Ll {
   public final class_5321<class_1937> world;
   public final class_243 pos;
   public final UUID girl;
   public Ll(class_5321<class_1937> world, class_243 pos, UUID girl) { this.world = world; this.pos = pos; this.girl = girl; }
   public class_5321<class_1937> world() { return this.world; }
   public class_243 pos() { return this.pos; }
   public UUID girl() { return this.girl; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ll)) return false; Ll o = (Ll) other; return java.util.Objects.equals(world, o.world) && java.util.Objects.equals(pos, o.pos) && java.util.Objects.equals(girl, o.girl); }
   @Override public int hashCode() { return java.util.Objects.hash(world, pos, girl); }
   @Override public String toString() { return "Ll[" + "world=" + world + ", " + "pos=" + pos + ", " + "girl=" + girl + "]"; }

}
