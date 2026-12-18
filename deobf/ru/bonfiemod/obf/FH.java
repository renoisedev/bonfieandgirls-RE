package ru.bonfiemod.obf;

public record FH(double turn, double sway, double chestPitch, double chestRoll) {
   public FH lerp(FH other, double amount) {
      return new FH(
         this.turn + (other.turn - this.turn) * amount,
         this.sway + (other.sway - this.sway) * amount,
         this.chestPitch + (other.chestPitch - this.chestPitch) * amount,
         this.chestRoll + (other.chestRoll - this.chestRoll) * amount
      );
   }
}
