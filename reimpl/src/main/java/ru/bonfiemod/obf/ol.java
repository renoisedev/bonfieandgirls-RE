package ru.bonfiemod.obf;

import java.util.List;
import ru.bonfiemod.minigame.GameDifficulty;

class ol {
   public final int seed;
   public final GameDifficulty level;
   public final List<Fg> beats;
   public ol(int seed, GameDifficulty level, List<Fg> beats) { this.seed = seed; this.level = level; this.beats = beats; }
   public int seed() { return this.seed; }
   public GameDifficulty level() { return this.level; }
   public List<Fg> beats() { return this.beats; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ol)) return false; ol o = (ol) other; return seed == o.seed && java.util.Objects.equals(level, o.level) && java.util.Objects.equals(beats, o.beats); }
   @Override public int hashCode() { return java.util.Objects.hash(seed, level, beats); }
   @Override public String toString() { return "ol[" + "seed=" + seed + ", " + "level=" + level + ", " + "beats=" + beats + "]"; }

}
