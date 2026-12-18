package ru.bonfiemod.obf;

public record eT(String bone, sh channel, float t) {
   public boolean isFace() {
      return "#face".equals(this.bone);
   }
}
