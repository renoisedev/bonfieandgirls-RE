package ru.bonfiemod.profile;

import java.util.Locale;

public enum Preference {
   COMPLIMENTS,
   GIFTS,
   PHYSICAL_CONTACT,
   ADVENTURE,
   BASE_BUILDING,
   FARMING,
   MINING,
   COMBAT,
   EXPLORATION,
   REST;

   public static final float NEUTRAL = 0.5F;
   public static final float FLOOR = 0.05F;

   public String getId() {
      return this.name().toLowerCase(Locale.ROOT);
   }
}
