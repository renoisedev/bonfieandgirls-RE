package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;

public enum Ib {
   SUN_SIZE("sun_size", Ia.LIGHTS, 4, 1),
   ALLOW_ANIMALS("allow_animals", Ia.RULES, 2, 1),
   ALLOW_PLACE("allow_place", Ia.RULES, 2, 1),
   MUSIC("music", Ia.NATURE, 2, 1),
   AIR_DENSITY("air_density", Ia.NATURE, 3, 1),
   WEATHER_MODE("weather_mode", Ia.WEATHER, 2, 1),
   KEEP_INVENTORY("keep_inventory", Ia.RULES, 2, 1),
   MOON_COLOR("moon_color", Ia.LIGHTS, Ic.MOON.length, 0),
   ALLOW_FIRE("allow_fire", Ia.RULES, 2, 0),
   STARS("stars", Ia.SKY, 3, 1),
   CYCLE_MINUTES("cycle_minutes", Ia.WEATHER, 4, 1),
   MOON_SIZE("moon_size", Ia.LIGHTS, 4, 1),
   ALLOW_LEAF_DECAY("allow_leaf_decay", Ia.RULES, 2, 1),
   SKY("sky", Ia.SKY, Ic.SKY.length, 0),
   ALLOW_PVP("allow_pvp", Ia.RULES, 2, 0),
   CLOUD_COLOR("cloud_color", Ia.SKY, Ic.CLOUD.length, 0),
   ORE_REGROWTH("ore_regrowth", Ia.RULES, 2, 1),
   ALLOW_BREAK("allow_break", Ia.RULES, 2, 1),
   FOLIAGE("foliage", Ia.NATURE, Ic.GRASS.length, 0),
   CLOUDS("clouds", Ia.SKY, 5, 1),
   SEASON("season", Ia.WEATHER, 2, 0),
   AIR("air", Ia.NATURE, 6, 2),
   ALLOW_HOSTILES("allow_hostiles", Ia.RULES, 2, 0),
   CLOUD_SPEED("cloud_speed", Ia.SKY, 4, 2),
   SUN_COLOR("sun_color", Ia.LIGHTS, Ic.SUN.length, 0),
   ALLOW_GROWTH("allow_growth", Ia.RULES, 2, 1),
   MOB_COUNT("mob_count", Ia.NATURE, 4, 1),
   MUSIC_VOLUME("music_volume", Ia.NATURE, 3, 1),
   ALLOW_EXPLOSIONS("allow_explosions", Ia.RULES, 2, 0),
   WEATHER("weather", Ia.WEATHER, Iz.values().length, 0),
   TIME("time", Ia.WEATHER, 5, 0),
   CLOUD_HEIGHT("cloud_height", Ia.SKY, 3, 1);

   public final Ia group;
   // $VF: synthetic field
   private static final Ib[] $VALUES = $values();
   public final int fallback;
   public final int choices;
   public final String id;

   public String labelKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.virtual.opt.">(this.id);
   }

   private Ib(String var3, Ia var4, int var5, int var6) {
      this.id = var3;
      this.group = var4;
      this.choices = var5;
      this.fallback = var6;
   }

   public String valueKey(int value) {
      if (this == WEATHER) {
         return Iz.byIndex(value).nameKey();
      } else if (this.isToggle()) {
         return value != 0 ? "bonfie.virtual.on" : "bonfie.virtual.off";
      } else {
         return this.id + value;
      }
   }

   public boolean isToggle() {
      return this.choices == 2 && (this.group == Ia.RULES || this == MUSIC);
   }

   public static Ib byIndex(int i) {
      Ib[] var1 = values();
      return i >= 0 && i < var1.length ? var1[i] : null;
   }
}
