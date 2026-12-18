package ru.bonfiemod.obf;

import net.minecraft.class_3222;

class rB {
   public final long due;
   public final class_3222 player;
   public final GirlEntity girl;
   public final String key;
   public rB(long due, class_3222 player, GirlEntity girl, String key) { this.due = due; this.player = player; this.girl = girl; this.key = key; }
   public long due() { return this.due; }
   public class_3222 player() { return this.player; }
   public GirlEntity girl() { return this.girl; }
   public String key() { return this.key; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof rB)) return false; rB o = (rB) other; return due == o.due && java.util.Objects.equals(player, o.player) && java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(key, o.key); }
   @Override public int hashCode() { return java.util.Objects.hash(due, player, girl, key); }
   @Override public String toString() { return "rB[" + "due=" + due + ", " + "player=" + player + ", " + "girl=" + girl + ", " + "key=" + key + "]"; }

}
