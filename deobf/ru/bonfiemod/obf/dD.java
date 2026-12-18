package ru.bonfiemod.obf;

import com.google.gson.JsonObject;

public final class dD {
   private static byte pace = 1;
   private static final boolean DEFAULT_MUSIC = true;
   private static boolean pressure = true;
   private static final int DEFAULT_TRACK = 2;
   private static final byte DEFAULT_PACE = 1;
   private static boolean hearts = true;
   public static final int PACE_COUNT = 3;
   private static final boolean DEFAULT_VIGNETTE = true;
   private static boolean music = true;
   private static final int DEFAULT_VOLUME = 42;
   private static final int DEFAULT_HEART_INTERVAL = 16;
   private static int heartInterval = 16;
   private static final boolean DEFAULT_FOG = true;
   private static byte strength = 1;
   private static final byte DEFAULT_STRENGTH = 1;
   private static boolean vignette = true;
   private static boolean fog = true;
   private static final boolean DEFAULT_PRESSURE = true;
   private static final boolean DEFAULT_HEARTS = true;
   public static final int HEART_INTERVAL_MIN = 6;
   public static final int HEART_INTERVAL_MAX = 60;
   private static int track = 2;
   private static int volume = 42;

   public static void setTrack(int v) {
      int var1 = Math.max(0, Math.min(7, v));
      if (track != var1) {
         track = var1;
         cI.markDirty();
      }
   }

   public static void setPace(byte v) {
      byte var1 = (byte)Math.max(0, Math.min(2, v));
      if (pace != var1) {
         pace = var1;
         cI.markDirty();
      }
   }

   public static boolean pressure() {
      return pressure;
   }

   public static int track() {
      return track;
   }

   public static void setVignette(boolean v) {
      if (vignette != v) {
         vignette = v;
         cI.markDirty();
      }
   }

   public static void setFog(boolean v) {
      if (fog != v) {
         fog = v;
         cI.markDirty();
      }
   }

   public static void setVolume(int v) {
      int var1 = Math.max(0, Math.min(100, v));
      if (volume != var1) {
         volume = var1;
         cI.markDirty();
      }
   }

   public static boolean music() {
      return music;
   }

   public static boolean fogSetting() {
      return fog;
   }

   public static byte strength() {
      return strength;
   }

   public static void setStrength(byte v) {
      byte var1 = (byte)Math.max(0, Math.min(2, v));
      if (strength != var1) {
         strength = var1;
         cI.markDirty();
      }
   }

   private dD() {
   }

   public static int heartInterval() {
      return heartInterval;
   }

   public static void setHearts(boolean v) {
      if (hearts != v) {
         hearts = v;
         cI.markDirty();
      }
   }

   public static boolean hearts() {
      return hearts;
   }

   public static void reset() {
      fog = true;
      music = true;
      track = 2;
      volume = 42;
      hearts = true;
      heartInterval = 16;
      vignette = true;
      pressure = true;
      strength = 1;
      pace = 1;
      cI.markDirty();
   }

   static JsonObject write() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("fog", fog);
      var0.addProperty("music", music);
      var0.addProperty("track", track);
      var0.addProperty("volume", volume);
      var0.addProperty("hearts", hearts);
      var0.addProperty("heart_interval", heartInterval);
      var0.addProperty("vignette", vignette);
      var0.addProperty("pressure", pressure);
      var0.addProperty("strength", strength);
      var0.addProperty("pace", pace);
      return var0;
   }

   public static boolean fog() {
      return fog && dl.enabled(dk.SCENE_FOG);
   }

   static void read(JsonObject json) {
      try {
         if (json.has("fog")) {
            fog = json.get("fog").getAsBoolean();
         }

         if (json.has("music")) {
            music = json.get("music").getAsBoolean();
         }

         if (json.has("track")) {
            track = Math.max(0, Math.min(7, json.get("track").getAsInt()));
         }

         if (json.has("volume")) {
            volume = Math.max(0, Math.min(100, json.get("volume").getAsInt()));
         }

         if (json.has("hearts")) {
            hearts = json.get("hearts").getAsBoolean();
         }

         if (json.has("heart_interval")) {
            heartInterval = Math.max(6, Math.min(60, json.get("heart_interval").getAsInt()));
         }

         if (json.has("vignette")) {
            vignette = json.get("vignette").getAsBoolean();
         }

         if (json.has("pressure")) {
            pressure = json.get("pressure").getAsBoolean();
         }

         if (json.has("strength")) {
            strength = (byte)Math.max(0, Math.min(2, json.get("strength").getAsInt()));
         }

         if (json.has("pace")) {
            pace = (byte)Math.max(0, Math.min(2, json.get("pace").getAsInt()));
         }
      } catch (RuntimeException var2) {
      }
   }

   public static boolean vignette() {
      return vignette;
   }

   public static int volume() {
      return volume;
   }

   public static void setPressure(boolean v) {
      if (pressure != v) {
         pressure = v;
         cI.markDirty();
      }
   }

   public static void setMusic(boolean v) {
      if (music != v) {
         music = v;
         cI.markDirty();
      }
   }

   public static void setHeartInterval(int v) {
      int var1 = Math.max(6, Math.min(60, v));
      if (heartInterval != var1) {
         heartInterval = var1;
         cI.markDirty();
      }
   }

   public static byte pace() {
      return pace;
   }
}
