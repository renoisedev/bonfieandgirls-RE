package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2350;

class Jz {
   public final class_2338 pos;
   public final class_2350 facing;
   public final HP kind;
   public Jz(class_2338 pos, class_2350 facing, HP kind) { this.pos = pos; this.facing = facing; this.kind = kind; }
   public class_2338 pos() { return this.pos; }
   public class_2350 facing() { return this.facing; }
   public HP kind() { return this.kind; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Jz)) return false; Jz o = (Jz) other; return java.util.Objects.equals(pos, o.pos) && java.util.Objects.equals(facing, o.facing) && java.util.Objects.equals(kind, o.kind); }
   @Override public int hashCode() { return java.util.Objects.hash(pos, facing, kind); }
   @Override public String toString() { return "Jz[" + "pos=" + pos + ", " + "facing=" + facing + ", " + "kind=" + kind + "]"; }

}
