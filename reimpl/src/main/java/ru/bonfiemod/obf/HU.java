package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_5321;

class HU {
   public final UUID player;
   public final UUID girl;
   public final class_5321<class_1937> world;
   public final class_1923 chunk;
   public final boolean summon;
   public final int[] ticks;
   public HU(UUID player, UUID girl, class_5321<class_1937> world, class_1923 chunk, boolean summon, int[] ticks) { this.player = player; this.girl = girl; this.world = world; this.chunk = chunk; this.summon = summon; this.ticks = ticks; }
   public UUID player() { return this.player; }
   public UUID girl() { return this.girl; }
   public class_5321<class_1937> world() { return this.world; }
   public class_1923 chunk() { return this.chunk; }
   public boolean summon() { return this.summon; }
   public int[] ticks() { return this.ticks; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof HU)) return false; HU o = (HU) other; return java.util.Objects.equals(player, o.player) && java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(world, o.world) && java.util.Objects.equals(chunk, o.chunk) && summon == o.summon && java.util.Arrays.equals(ticks, o.ticks); }
   @Override public int hashCode() { return java.util.Objects.hash(player, girl, world, chunk, summon, java.util.Arrays.hashCode(ticks)); }
   @Override public String toString() { return "HU[" + "player=" + player + ", " + "girl=" + girl + ", " + "world=" + world + ", " + "chunk=" + chunk + ", " + "summon=" + summon + ", " + "ticks=" + java.util.Arrays.toString(ticks) + "]"; }

}
