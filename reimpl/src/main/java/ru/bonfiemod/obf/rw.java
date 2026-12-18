package ru.bonfiemod.obf;

class rw {
   public final int generation;
   public final byte[] pcm;
   public final float volume;
   public final boolean last;
   public rw(int generation, byte[] pcm, float volume, boolean last) { this.generation = generation; this.pcm = pcm; this.volume = volume; this.last = last; }
   public int generation() { return this.generation; }
   public byte[] pcm() { return this.pcm; }
   public float volume() { return this.volume; }
   public boolean last() { return this.last; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof rw)) return false; rw o = (rw) other; return generation == o.generation && java.util.Arrays.equals(pcm, o.pcm) && volume == o.volume && last == o.last; }
   @Override public int hashCode() { return java.util.Objects.hash(generation, java.util.Arrays.hashCode(pcm), volume, last); }
   @Override public String toString() { return "rw[" + "generation=" + generation + ", " + "pcm=" + java.util.Arrays.toString(pcm) + ", " + "volume=" + volume + ", " + "last=" + last + "]"; }

}
