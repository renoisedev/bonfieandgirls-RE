package ru.bonfiemod.obf;

public final class HX {
   public final Iz weather;
   public final Ik settings;
   public final Iz previous;
   public final long changedAt;

   public long fixedTime() {
      return switch (this.settings.get(Ib.TIME)) {
         case 1 -> 6000L;
         case 2 -> 23800L;
         case 3 -> 12200L;
         case 4 -> 18000L;
         default -> -1L;
      };
   }

   public boolean snows() {
      return this.weather.snow || this.settings.winter() && this.weather.rain > 0.0F;
   }

   public float blend(long now) {
      return Math.max(0.0F, Math.min(1.0F, (float)(now - this.changedAt) / 200.0F));
   }

   public float rain(long now) {
      float var3 = this.blend(now);
      return this.previous.rain + (this.weather.rain - this.previous.rain) * var3;
   }

   HX(Ik settings, Iz weather, Iz previous, long changedAt) {
      this.settings = settingsx;
      this.weather = weatherx;
      this.previous = previousx;
      this.changedAt = changedAtx;
   }
}
