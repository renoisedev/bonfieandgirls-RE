package ru.bonfiemod.obf;

public class nx {
   public final int round;
   public final float shake;
   public final float thrown;
   public final float local;
   public nx(int round, float shake, float thrown, float local) { this.round = round; this.shake = shake; this.thrown = thrown; this.local = local; }
   public int round() { return this.round; }
   public float shake() { return this.shake; }
   public float thrown() { return this.thrown; }
   public float local() { return this.local; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof nx)) return false; nx o = (nx) other; return round == o.round && shake == o.shake && thrown == o.thrown && local == o.local; }
   @Override public int hashCode() { return java.util.Objects.hash(round, shake, thrown, local); }
   @Override public String toString() { return "nx[" + "round=" + round + ", " + "shake=" + shake + ", " + "thrown=" + thrown + ", " + "local=" + local + "]"; }

}
