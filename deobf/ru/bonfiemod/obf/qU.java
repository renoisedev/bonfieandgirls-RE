package ru.bonfiemod.obf;

public final class qU {
   public final String girl;
   public final Ik settings;
   public final float[] crater;
   public final int flags;
   public final Iz weather;

   public boolean hostessInside() {
      return (this.flags & 4) != 0;
   }

   public boolean regenerating() {
      return (this.flags & 16) != 0;
   }

   qU(String girl, int flags, Ik settings, Iz weather, float[] crater) {
      this.girl = girlx;
      this.flags = flagsx;
      this.settings = settingsx;
      this.weather = weatherx;
      this.crater = craterx;
   }

   public boolean inside() {
      return (this.flags & 2) != 0;
   }

   public boolean hasHostess() {
      return (this.flags & 8) != 0;
   }
}
