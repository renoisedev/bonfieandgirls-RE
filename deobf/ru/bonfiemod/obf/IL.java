package ru.bonfiemod.obf;

public record IL(float rootY, IK frontLeft, IK frontRight, IK backLeft, IK backRight) {
   public IK leg(int index) {
      return switch (index) {
         case 0 -> this.frontLeft;
         case 1 -> this.frontRight;
         case 2 -> this.backLeft;
         default -> this.backRight;
      };
   }
}
