package ru.bonfiemod.obf;

public class FZ {
   public final int tick;
   public final Ga sound;
   public FZ(int tick, Ga sound) { this.tick = tick; this.sound = sound; }
   public int tick() { return this.tick; }
   public Ga sound() { return this.sound; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof FZ)) return false; FZ o = (FZ) other; return tick == o.tick && java.util.Objects.equals(sound, o.sound); }
   @Override public int hashCode() { return java.util.Objects.hash(tick, sound); }
   @Override public String toString() { return "FZ[" + "tick=" + tick + ", " + "sound=" + sound + "]"; }

}
