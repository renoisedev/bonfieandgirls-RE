package ru.bonfiemod.obf;

public class pD {
   public final pE phase;
   public final float elapsedSeconds;
   public final float alpha;
   public final boolean startIntro;
   public pD(pE phase, float elapsedSeconds, float alpha, boolean startIntro) { this.phase = phase; this.elapsedSeconds = elapsedSeconds; this.alpha = alpha; this.startIntro = startIntro; }
   public pE phase() { return this.phase; }
   public float elapsedSeconds() { return this.elapsedSeconds; }
   public float alpha() { return this.alpha; }
   public boolean startIntro() { return this.startIntro; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pD)) return false; pD o = (pD) other; return java.util.Objects.equals(phase, o.phase) && elapsedSeconds == o.elapsedSeconds && alpha == o.alpha && startIntro == o.startIntro; }
   @Override public int hashCode() { return java.util.Objects.hash(phase, elapsedSeconds, alpha, startIntro); }
   @Override public String toString() { return "pD[" + "phase=" + phase + ", " + "elapsedSeconds=" + elapsedSeconds + ", " + "alpha=" + alpha + ", " + "startIntro=" + startIntro + "]"; }

}
