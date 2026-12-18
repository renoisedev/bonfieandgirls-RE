package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_2561;

class U {
   public final UUID player;
   public final UUID girl;
   public final class_2561 text;
   public final int at;
   public U(UUID player, UUID girl, class_2561 text, int at) { this.player = player; this.girl = girl; this.text = text; this.at = at; }
   public UUID player() { return this.player; }
   public UUID girl() { return this.girl; }
   public class_2561 text() { return this.text; }
   public int at() { return this.at; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof U)) return false; U o = (U) other; return java.util.Objects.equals(player, o.player) && java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(text, o.text) && at == o.at; }
   @Override public int hashCode() { return java.util.Objects.hash(player, girl, text, at); }
   @Override public String toString() { return "U[" + "player=" + player + ", " + "girl=" + girl + ", " + "text=" + text + ", " + "at=" + at + "]"; }

}
