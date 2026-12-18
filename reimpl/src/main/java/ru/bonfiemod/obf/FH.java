package ru.bonfiemod.obf;

public class FH {
   public final double turn;
   public final double sway;
   public final double chestPitch;
   public final double chestRoll;
   public FH(double turn, double sway, double chestPitch, double chestRoll) { this.turn = turn; this.sway = sway; this.chestPitch = chestPitch; this.chestRoll = chestRoll; }
   public double turn() { return this.turn; }
   public double sway() { return this.sway; }
   public double chestPitch() { return this.chestPitch; }
   public double chestRoll() { return this.chestRoll; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof FH)) return false; FH o = (FH) other; return turn == o.turn && sway == o.sway && chestPitch == o.chestPitch && chestRoll == o.chestRoll; }
   @Override public int hashCode() { return java.util.Objects.hash(turn, sway, chestPitch, chestRoll); }
   @Override public String toString() { return "FH[" + "turn=" + turn + ", " + "sway=" + sway + ", " + "chestPitch=" + chestPitch + ", " + "chestRoll=" + chestRoll + "]"; }

   public FH lerp(FH other, double amount) {
      return new FH(
         this.turn + (other.turn - this.turn) * amount,
         this.sway + (other.sway - this.sway) * amount,
         this.chestPitch + (other.chestPitch - this.chestPitch) * amount,
         this.chestRoll + (other.chestRoll - this.chestRoll) * amount
      );
   }
}
