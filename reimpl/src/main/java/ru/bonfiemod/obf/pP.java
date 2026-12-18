package ru.bonfiemod.obf;

public class pP {
   public final boolean rendered;
   public final float elapsedSeconds;
   public final float amount;
   public final int frame;
   public pP(boolean rendered, float elapsedSeconds, float amount, int frame) { this.rendered = rendered; this.elapsedSeconds = elapsedSeconds; this.amount = amount; this.frame = frame; }
   public boolean rendered() { return this.rendered; }
   public float elapsedSeconds() { return this.elapsedSeconds; }
   public float amount() { return this.amount; }
   public int frame() { return this.frame; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pP)) return false; pP o = (pP) other; return rendered == o.rendered && elapsedSeconds == o.elapsedSeconds && amount == o.amount && frame == o.frame; }
   @Override public int hashCode() { return java.util.Objects.hash(rendered, elapsedSeconds, amount, frame); }
   @Override public String toString() { return "pP[" + "rendered=" + rendered + ", " + "elapsedSeconds=" + elapsedSeconds + ", " + "amount=" + amount + ", " + "frame=" + frame + "]"; }

}
