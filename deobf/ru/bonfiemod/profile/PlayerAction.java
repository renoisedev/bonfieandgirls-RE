package ru.bonfiemod.profile;

import java.util.Locale;

public enum PlayerAction {
   COMPLIMENT(Preference.COMPLIMENTS, 0.05F),
   GIFT(Preference.GIFTS, 0.05F),
   CONTACT(Preference.PHYSICAL_CONTACT, 0.05F),
   ADVENTURE(Preference.ADVENTURE, 0.03F),
   BUILD(Preference.BASE_BUILDING, 0.03F),
   FARM(Preference.FARMING, 0.03F),
   MINE(Preference.MINING, 0.03F),
   COMBAT(Preference.COMBAT, 0.03F),
   EXPLORE(Preference.EXPLORATION, 0.03F),
   REST(Preference.REST, 0.03F),
   TALK(null, 0.0F),
   GAME(null, 0.0F),
   IGNORE(null, 0.0F);

   private final Preference preference;
   private final float gain;

   private PlayerAction(Preference var3, float var4) {
      this.preference = var3;
      this.gain = var4;
   }

   public Preference preference() {
      return this.preference;
   }

   public float gain() {
      return this.gain;
   }

   public String getId() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   public static PlayerAction byId(String id) {
      if (id != null) {
         for (PlayerAction var4 : values()) {
            if (var4.name().equalsIgnoreCase(id)) {
               return var4;
            }
         }
      }

      return null;
   }

   public static enum Context {
      NONE,
      RAIN,
      NIGHT,
      AFTER_FIGHT,
      AT_HOME,
      UNDERGROUND,
      HURT;

      public String getId() {
         return this.name().toLowerCase(Locale.ROOT);
      }

      public static PlayerAction.Context byId(String id) {
         if (id != null) {
            for (PlayerAction.Context var4 : values()) {
               if (var4.name().equalsIgnoreCase(id)) {
                  return var4;
               }
            }
         }

         return NONE;
      }
   }
}
