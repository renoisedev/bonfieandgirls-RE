package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;

public enum Iz {
   AURORA("aurora", 0.0F, false, 0.0F, false, 0.0F, 1.0F, 0.3F, Iy.NONE),
   STARFALL("starfall", 0.0F, false, 0.0F, false, 0.0F, 0.0F, 1.0F, Iy.GLINTS_FALL),
   SNOWFALL("snowfall", 1.0F, true, 0.35F, false, 0.0F, 0.0F, 0.0F, Iy.NONE),
   HEART_RAIN("heart_rain", 0.0F, false, 0.0F, false, 0.0F, 0.0F, 0.0F, Iy.HEARTS_FALL),
   SUNSHOWER("sunshower", 0.45F, false, 0.0F, false, 0.85F, 0.0F, 0.0F, Iy.NONE),
   CLEAR("clear", 0.0F, false, 0.0F, false, 0.0F, 0.0F, 0.0F, Iy.NONE),
   FIREFLIES("fireflies", 0.0F, false, 0.1F, false, 0.0F, 0.0F, 0.0F, Iy.FIREFLIES),
   PETALS("petals", 0.0F, false, 0.0F, false, 0.0F, 0.0F, 0.0F, Iy.PETALS),
   FOG("fog", 0.0F, false, 1.0F, false, 0.0F, 0.0F, 0.0F, Iy.NONE),
   RAIN("rain", 1.0F, false, 0.25F, false, 0.0F, 0.0F, 0.0F, Iy.NONE),
   RAINBOW("rainbow", 0.0F, false, 0.0F, false, 1.0F, 0.0F, 0.0F, Iy.NONE),
   PINK_FOG("pink_fog", 0.0F, false, 0.85F, true, 0.0F, 0.0F, 0.0F, Iy.HEARTS_SOFT);

   public final float aurora;
   public final float rain;
   public final float starfall;
   public final float fog;
   public final float rainbow;
   public final boolean snow;
   public final Iy motes;
   // $VF: synthetic field
   private static final Iz[] $VALUES = $values();
   public final boolean pinkFog;
   public final String id;

   public static Iz byIndex(int i) {
      Iz[] var1 = values();
      return i >= 0 && i < var1.length ? var1[i] : CLEAR;
   }

   private Iz(String var3, float var4, boolean var5, float var6, boolean var7, float var8, float var9, float var10, Iy var11) {
      this.id = var3;
      this.rain = var4;
      this.snow = var5;
      this.fog = var6;
      this.pinkFog = var7;
      this.rainbow = var8;
      this.aurora = var9;
      this.starfall = var10;
      this.motes = var11;
   }

   public static int allMask() {
      return (1 << values().length) - 1;
   }

   public static Iz byId(String id) {
      for (Iz var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return CLEAR;
   }

   public String nameKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.virtual.weather.">(this.id);
   }
}
