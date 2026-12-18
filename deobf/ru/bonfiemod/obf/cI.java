package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;
import net.minecraft.class_3414;
import net.minecraft.class_3675.class_307;
import ru.bonfiemod.voice.VoiceAudience;

public final class cI {
   public static final int TOUCH_PART_MIN = 0;
   private static int touchMusicTrack;
   public static final int TOUCH_HEART_DISTANCE_MIN = 20;
   private static boolean touchVignette = true;
   public static final int TOUCH_MUSIC_TRACK_COUNT = 8;
   private static final int DEFAULT_TOUCH_RANGE = 100;
   private static int sceneBlur = 1;
   public static final int SCENE_FOG_PROXIMITY_MIN = 50;
   public static final int TOUCH_CHEST_COMPRESSION_MAX = 200;
   private static boolean sceneMusic = true;
   public static final int TOUCH_PART_MAX = 200;
   private static final Map<String, String> introducedWorldVersions = new LinkedHashMap<>();
   public static final int SCENE_BLUR_STRENGTH_MIN = 10;
   private static int voiceSensitivity = 25;
   private static int romanticMusicVolume = 42;
   private static final int DEFAULT_TOUCH_HEART_DISTANCE = 42;
   public static final int TOUCH_SENSITIVITY_MAX = 250;
   public static final int TOUCH_HEART_DISTANCE_MAX = 80;
   private static int touchChestSensitivity = 100;
   public static final int SCENE_BLUR_ALL = 2;
   private static final int DEFAULT_TOUCH_CHEST_SENSITIVITY = 100;
   private static boolean tutorials = true;
   private static boolean romanticBars;
   private static String voiceDevice = "";
   private static int sceneFogBrightness = 100;
   private static final boolean DEFAULT_TOUCH_PULSE = true;
   private static boolean romanticFog;
   private static boolean rememberAgeConfirmation;
   private static final boolean DEFAULT_TOUCH_MUSIC = true;
   public static final int TOUCH_RANGE_MAX = 200;
   private static int touchSensitivity = 100;
   private static int sceneHeartCount = 2;
   private static final boolean DEFAULT_TOUCH_VIGNETTE = true;
   private static final boolean DEFAULT_TOUCH_LABELS = true;
   private static boolean romanticVignette;
   public static final int SCENE_HEART_DISTANCE_MIN = 2;
   public static final int TOUCH_SENSITIVITY_MIN = 25;
   private static final Map<String, String> titleStyles = new HashMap<>();
   private static boolean titleLive = true;
   public static final int SCENE_HEART_COUNT_MIN = 0;
   private static int touchRange = 100;
   private static int romanticMusicTrack;
   private static int[] guitarKeys = (int[])cI.DEFAULT_GUITAR_KEYS.clone();
   private static int sceneBlurStrength = 100;
   private static int menuMusicTrack;
   private static boolean touchHearts = true;
   private static int novelMusicVolume = 70;
   private static boolean skipStartupCredits;
   private static int virtualMusicTrack;
   private static int runnerMusicVolume = 100;
   public static final int TOUCH_RANGE_MIN = 25;
   public static final int SCENE_BLUR_BACKGROUND = 1;
   private static boolean sceneFirstPerson = false;
   private static final boolean DEFAULT_TOUCH_HEARTS = true;
   private static boolean voiceMuted = false;
   private static int girlMusicVolume = 70;
   private static final int DEFAULT_TOUCH_MUSIC_VOLUME = 42;
   private static boolean touchFog = true;
   public static final int MENU_MUSIC_TRACKS = 4;
   private static boolean menuMusic = true;
   private static final int DEFAULT_TOUCH_CHEST_COMPRESSION = 100;
   private static final Map<String, Integer> touchParts = new HashMap<>();
   public static final int SCENE_HEART_COUNT_MAX = 8;
   private static boolean voiceMonitor = false;
   private static boolean hudBars = true;
   private static int touchHeartDistance = 42;
   private static boolean sceneHearts = true;
   private static String voiceAudience = "girls";
   private static boolean voiceOpenMic = false;
   private static int sceneFogDensity = 100;
   private static String piperPath = "";
   private static int sceneHeartDistance = 12;
   private static int touchMusicVolume = 42;
   private static int voiceVolume = 100;
   private static boolean sceneEffects = true;
   public static final int SCENE_FOG_BRIGHTNESS_MAX = 140;
   public static final int TOUCH_HEART_INTERVAL_MIN = 4;
   private static final int DEFAULT_TOUCH_SENSITIVITY = 100;
   private static final int DEFAULT_TOUCH_HEART_INTERVAL = 12;
   public static final int SCENE_HEART_DISTANCE_MAX = 40;
   private static boolean romanticMusic;
   private static final boolean DEFAULT_TOUCH_FOG = true;
   private static boolean romanticHearts;
   private static int sceneFogProximity = 100;
   private static long novelMusicPositionFrames;
   private static boolean touchMusic = true;
   private static List<String> titleGirls = List.of("bonfie", "frenni", "fexa", "chiku");
   public static final int SCENE_FOG_PROXIMITY_MAX = 200;
   private static final int DEFAULT_TOUCH_PART = 100;
   private static boolean dirty;
   private static int novelMusicTrack;
   public static final int SCENE_FOG_DENSITY_MAX = 200;
   private static final String FILE_NAME = "bonfie_client.json";
   private static int touchHeartInterval = 12;
   public static final int SCENE_BLUR_STRENGTH_MAX = 200;
   private static boolean novelMusic = true;
   private static boolean vanillaTitle = false;
   private static volatile int introductionVolume = 80;
   private static final Set<String> tutorialsSeen = new LinkedHashSet<>();
   private static int voiceGain = 100;
   public static final int SCENE_FOG_DENSITY_MIN = 50;
   private static boolean sceneFog = true;
   private static long virtualMusicPositionFrames;
   private static int menuMusicVolume = 70;
   public static final int SCENE_FOG_BRIGHTNESS_MIN = 50;
   private static boolean touchLabels = true;
   private static boolean touchPulse = true;
   private static int romanticEffectStrength = 65;
   private static final int[] DEFAULT_GUITAR_KEYS = new int[]{263, 264, 265, 262};
   private static boolean scenePreludeAlways = false;
   private static int novelPortraitParticles;
   private static int touchChestCompression = 100;
   public static final int TOUCH_HEART_INTERVAL_MAX = 40;
   private static int romanticAppearance;
   public static final int SCENE_BLUR_OFF = 0;
   public static final int TOUCH_CHEST_COMPRESSION_MIN = 0;

   public static void setRomanticHearts(boolean value) {
      romanticHearts = value;
      dirty = true;
   }

   public static void setTouchHeartIntervalTicks(int ticks) {
      int var1 = Math.max(4, Math.min(40, ticks));
      if (touchHeartInterval != var1) {
         touchHeartInterval = var1;
         dirty = true;
      }
   }

   public static int getRomanticMusicTrack() {
      return romanticMusicTrack;
   }

   public static boolean isRomanticMusic() {
      return romanticMusic;
   }

   public static int getTouchMusicTrack() {
      return touchMusicTrack;
   }

   public static void setGuitarKey(int lane, int key) {
      if (isGuitarKeyValid(key) && guitarKeys[lane] != key) {
         int var2 = guitarKeys[lane];

         for (int var3 = 0; var3 < guitarKeys.length; var3++) {
            if (var3 != lane && guitarKeys[var3] == key) {
               guitarKeys[var3] = var2;
            }
         }

         guitarKeys[lane] = key;
         dirty = true;
      }
   }

   public static boolean isTouchFog() {
      return touchFog && dl.enabled(dk.SCENE_FOG);
   }

   public static void setTitleGirls(List<String> girls) {
      if (girls != null && girls.size() == 4 && !titleGirls.equals(girls)) {
         titleGirls = List.copyOf(girls);
         dirty = true;
      }
   }

   public static class_2561 touchMusicTrackName() {
      return musicTrackName(touchMusicTrack);
   }

   public static int getSceneBlurStrength() {
      return sceneBlurStrength;
   }

   public static int getSceneHeartCount() {
      return sceneHeartCount;
   }

   public static boolean isAgeConfirmationRemembered() {
      return rememberAgeConfirmation;
   }

   public static void resetRomanticSettings() {
      setRomanticAppearance(0);
      romanticMusic = false;
      romanticMusicTrack = 0;
      romanticMusicVolume = 42;
      romanticEffectStrength = 65;
      dirty = true;
   }

   public static void load() {
      skipStartupCredits = false;
      Path var0 = path();
      if (Files.exists(var0)) {
         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.has("guitar_keys") && var1.get("guitar_keys").isJsonArray()) {
               JsonArray var2 = var1.getAsJsonArray("guitar_keys");
               if (var2.size() == 4) {
                  int[] var3 = new int[4];
                  boolean var4 = true;

                  for (int var5 = 0; var5 < 4; var5++) {
                     var3[var5] = var2.get(var5).getAsInt();
                     var4 &= isGuitarKeyValid(var3[var5]);
                  }

                  if (var4 && Arrays.stream(var3).distinct().count() == 4L) {
                     guitarKeys = var3;
                  }
               }
            }

            if (var1.has("menu_music")) {
               menuMusic = var1.get("menu_music").getAsBoolean();
            }

            if (var1.has("menu_music_track")) {
               menuMusicTrack = Math.max(0, Math.min(3, var1.get("menu_music_track").getAsInt()));
            }

            if (var1.has("vanilla_title")) {
               vanillaTitle = var1.get("vanilla_title").getAsBoolean();
            }

            if (var1.has("title_live")) {
               titleLive = var1.get("title_live").getAsBoolean();
            }

            if (var1.has("remember_age_confirmation")
               && var1.get("remember_age_confirmation").isJsonPrimitive()
               && var1.getAsJsonPrimitive("remember_age_confirmation").isBoolean()) {
               rememberAgeConfirmation = var1.get("remember_age_confirmation").getAsBoolean();
            }

            if (var1.has("skip_startup_credits")
               && var1.get("skip_startup_credits").isJsonPrimitive()
               && var1.getAsJsonPrimitive("skip_startup_credits").isBoolean()) {
               skipStartupCredits = var1.get("skip_startup_credits").getAsBoolean();
            }

            if (var1.has("title_styles") && var1.get("title_styles").isJsonObject()) {
               for (Entry var13 : var1.getAsJsonObject("title_styles").entrySet()) {
                  if (((JsonElement)var13.getValue()).isJsonPrimitive()) {
                     titleStyles.put((String)var13.getKey(), ((JsonElement)var13.getValue()).getAsString());
                  }
               }
            }

            if (var1.has("title_girls") && var1.get("title_girls").isJsonArray()) {
               JsonArray var9 = var1.getAsJsonArray("title_girls");
               ArrayList var14 = new ArrayList<>(List.of("bonfie", "frenni", "fexa", "chiku"));

               for (int var18 = 0; var18 < Math.min(4, var9.size()); var18++) {
                  if (var9.get(var18).isJsonPrimitive() && var9.get(var18).getAsJsonPrimitive().isString()) {
                     var14.set(var18, var9.get(var18).getAsString());
                  }
               }

               titleGirls = List.copyOf(var14);
            }

            if (var1.has("menu_music_volume")) {
               menuMusicVolume = Math.max(0, Math.min(100, var1.get("menu_music_volume").getAsInt()));
            }

            if (var1.has("novel_music")) {
               novelMusic = var1.get("novel_music").getAsBoolean();
            }

            if (var1.has("novel_music_volume")) {
               novelMusicVolume = Math.max(0, Math.min(100, var1.get("novel_music_volume").getAsInt()));
            }

            if (var1.has("novel_music_track")) {
               novelMusicTrack = Math.max(0, Math.min(7, var1.get("novel_music_track").getAsInt()));
            }

            if (var1.has("novel_music_position_frames")) {
               novelMusicPositionFrames = Math.max(0L, var1.get("novel_music_position_frames").getAsLong());
            }

            if (var1.has("virtual_music_track")) {
               virtualMusicTrack = Math.max(0, var1.get("virtual_music_track").getAsInt());
            }

            if (var1.has("virtual_music_position_frames")) {
               virtualMusicPositionFrames = Math.max(0L, var1.get("virtual_music_position_frames").getAsLong());
            }

            if (var1.has("novel_portrait_particles")) {
               novelPortraitParticles = Math.max(0, Math.min(2, var1.get("novel_portrait_particles").getAsInt()));
            }

            if (var1.has("girl_music_volume")) {
               girlMusicVolume = Math.max(0, Math.min(100, var1.get("girl_music_volume").getAsInt()));
            }

            if (var1.has("runner_music_volume")) {
               runnerMusicVolume = Math.max(0, Math.min(100, var1.get("runner_music_volume").getAsInt()));
            }

            if (var1.has("hud_bars")) {
               hudBars = var1.get("hud_bars").getAsBoolean();
            }

            if (var1.has("tutorials")) {
               tutorials = var1.get("tutorials").getAsBoolean();
            }

            if (var1.has("introduced_world_versions") && var1.get("introduced_world_versions").isJsonObject()) {
               introducedWorldVersions.clear();

               for (Entry var15 : var1.getAsJsonObject("introduced_world_versions").entrySet()) {
                  if (((JsonElement)var15.getValue()).isJsonPrimitive() && ((JsonElement)var15.getValue()).getAsJsonPrimitive().isString()) {
                     introducedWorldVersions.put((String)var15.getKey(), ((JsonElement)var15.getValue()).getAsString());
                  }
               }
            }

            if (var1.has("introduction_volume")) {
               introductionVolume = Math.max(0, Math.min(100, var1.get("introduction_volume").getAsInt()));
            }

            if (var1.has("tutorials_seen") && var1.get("tutorials_seen").isJsonArray()) {
               tutorialsSeen.clear();

               for (JsonElement var16 : var1.getAsJsonArray("tutorials_seen")) {
                  tutorialsSeen.add(var16.getAsString());
               }
            }

            if (var1.has("touch_parts") && var1.get("touch_parts").isJsonObject()) {
               touchParts.clear();

               for (Entry var17 : var1.getAsJsonObject("touch_parts").entrySet()) {
                  try {
                     touchParts.put((String)var17.getKey(), Math.max(0, Math.min(200, ((JsonElement)var17.getValue()).getAsInt())));
                  } catch (RuntimeException var6) {
                  }
               }
            }

            if (var1.has("touch_fog")) {
               touchFog = var1.get("touch_fog").getAsBoolean();
            }

            if (var1.has("romantic_appearance")) {
               romanticAppearance = Math.max(0, Math.min(2, var1.get("romantic_appearance").getAsInt()));
            }

            if (var1.has("romantic_music")) {
               romanticMusic = var1.get("romantic_music").getAsBoolean();
            }

            if (var1.has("romantic_music_track")) {
               romanticMusicTrack = Math.max(0, Math.min(7, var1.get("romantic_music_track").getAsInt()));
            }

            if (var1.has("romantic_music_volume")) {
               romanticMusicVolume = Math.max(0, Math.min(100, var1.get("romantic_music_volume").getAsInt()));
            }

            if (var1.has("romantic_fog")) {
               romanticFog = var1.get("romantic_fog").getAsBoolean();
            }

            if (var1.has("romantic_hearts")) {
               romanticHearts = var1.get("romantic_hearts").getAsBoolean();
            }

            if (var1.has("romantic_vignette")) {
               romanticVignette = var1.get("romantic_vignette").getAsBoolean();
            }

            if (var1.has("romantic_bars")) {
               romanticBars = var1.get("romantic_bars").getAsBoolean();
            }

            if (var1.has("romantic_effect_strength")) {
               romanticEffectStrength = Math.max(0, Math.min(100, var1.get("romantic_effect_strength").getAsInt()));
            }

            if (var1.has("touch_music")) {
               touchMusic = var1.get("touch_music").getAsBoolean();
            }

            if (var1.has("touch_music_track")) {
               touchMusicTrack = Math.max(0, Math.min(7, var1.get("touch_music_track").getAsInt()));
            }

            if (var1.has("touch_music_volume")) {
               touchMusicVolume = Math.max(0, Math.min(100, var1.get("touch_music_volume").getAsInt()));
            }

            if (var1.has("touch_hearts")) {
               touchHearts = var1.get("touch_hearts").getAsBoolean();
            }

            if (var1.has("touch_heart_interval")) {
               touchHeartInterval = Math.max(4, Math.min(40, var1.get("touch_heart_interval").getAsInt()));
            }

            if (var1.has("touch_heart_distance")) {
               touchHeartDistance = Math.max(20, Math.min(80, var1.get("touch_heart_distance").getAsInt()));
            }

            if (var1.has("touch_sensitivity")) {
               touchSensitivity = Math.max(25, Math.min(250, var1.get("touch_sensitivity").getAsInt()));
            }

            if (var1.has("touch_range")) {
               touchRange = Math.max(25, Math.min(200, var1.get("touch_range").getAsInt()));
            }

            if (var1.has("touch_chest_sensitivity")) {
               touchChestSensitivity = Math.max(25, Math.min(250, var1.get("touch_chest_sensitivity").getAsInt()));
            }

            if (var1.has("touch_chest_compression")) {
               touchChestCompression = Math.max(0, Math.min(200, var1.get("touch_chest_compression").getAsInt()));
            }

            if (var1.has("touch_vignette")) {
               touchVignette = var1.get("touch_vignette").getAsBoolean();
            }

            if (var1.has("touch_pulse")) {
               touchPulse = var1.get("touch_pulse").getAsBoolean();
            }

            if (var1.has("touch_labels")) {
               touchLabels = var1.get("touch_labels").getAsBoolean();
            }

            if (var1.has("thighs") && var1.get("thighs").isJsonObject()) {
               dD.read(var1.getAsJsonObject("thighs"));
            }

            if (var1.has("scene_blur")) {
               sceneBlur = Math.max(0, Math.min(2, var1.get("scene_blur").getAsInt()));
            }

            if (var1.has("scene_blur_strength")) {
               sceneBlurStrength = Math.max(10, Math.min(200, var1.get("scene_blur_strength").getAsInt()));
            }

            if (var1.has("scene_fog")) {
               sceneFog = var1.get("scene_fog").getAsBoolean();
            }

            if (var1.has("scene_prelude_always")) {
               scenePreludeAlways = var1.get("scene_prelude_always").getAsBoolean();
            }

            if (var1.has("scene_fog_density")) {
               sceneFogDensity = Math.max(50, Math.min(200, var1.get("scene_fog_density").getAsInt()));
            }

            if (var1.has("scene_fog_brightness")) {
               sceneFogBrightness = Math.max(50, Math.min(140, var1.get("scene_fog_brightness").getAsInt()));
            }

            if (var1.has("scene_fog_proximity")) {
               sceneFogProximity = Math.max(50, Math.min(200, var1.get("scene_fog_proximity").getAsInt()));
            }

            if (var1.has("scene_music")) {
               sceneMusic = var1.get("scene_music").getAsBoolean();
            }

            if (var1.has("scene_effects")) {
               sceneEffects = var1.get("scene_effects").getAsBoolean();
            }

            if (var1.has("scene_hearts")) {
               sceneHearts = var1.get("scene_hearts").getAsBoolean();
            }

            if (var1.has("scene_heart_count")) {
               sceneHeartCount = Math.max(0, Math.min(8, var1.get("scene_heart_count").getAsInt()));
            }

            if (var1.has("scene_heart_distance")) {
               sceneHeartDistance = Math.max(2, Math.min(40, var1.get("scene_heart_distance").getAsInt()));
            }

            if (var1.has("scene_first_person")) {
               sceneFirstPerson = var1.get("scene_first_person").getAsBoolean();
            }

            if (var1.has("piper_path")) {
               piperPath = var1.get("piper_path").getAsString().trim();
            }

            if (var1.has("voice_audience")) {
               voiceAudience = var1.get("voice_audience").getAsString().trim();
            }

            if (var1.has("voice_open_mic")) {
               voiceOpenMic = var1.get("voice_open_mic").getAsBoolean();
            }

            if (var1.has("voice_sensitivity")) {
               voiceSensitivity = Math.max(0, Math.min(100, var1.get("voice_sensitivity").getAsInt()));
            }

            if (var1.has("voice_gain")) {
               voiceGain = Math.max(50, Math.min(300, var1.get("voice_gain").getAsInt()));
            }

            if (var1.has("voice_volume")) {
               voiceVolume = Math.max(0, Math.min(200, var1.get("voice_volume").getAsInt()));
            }

            if (var1.has("voice_monitor")) {
               voiceMonitor = var1.get("voice_monitor").getAsBoolean();
            }

            if (var1.has("voice_muted")) {
               voiceMuted = var1.get("voice_muted").getAsBoolean();
            }

            if (var1.has("voice_device")) {
               voiceDevice = var1.get("voice_device").getAsString().trim();
            }
         } catch (Exception var7) {
            System.err.println("" + var0 + var7);
         }
      }
   }

   public static void setVoiceDevice(String value) {
      String var1 = value == null ? "" : value.trim();
      if (!voiceDevice.equals(var1)) {
         voiceDevice = var1;
         dirty = true;
         rg.forgetDevice();
      }
   }

   public static void setTouchRange(int percent) {
      int var1 = Math.max(25, Math.min(200, percent));
      if (touchRange != var1) {
         touchRange = var1;
         dirty = true;
      }
   }

   public static int getSceneHeartDistanceTenths() {
      return sceneHeartDistance;
   }

   public static int getTouchHeartDistanceTenths() {
      return touchHeartDistance;
   }

   public static void setTouchVignette(boolean value) {
      if (touchVignette != value) {
         touchVignette = value;
         dirty = true;
      }
   }

   public static void setVanillaTitle(boolean value) {
      if (vanillaTitle != value) {
         vanillaTitle = value;
         dirty = true;
      }
   }

   public static boolean isTouchVignette() {
      return touchVignette;
   }

   public static void setVoiceOpenMic(boolean value) {
      if (voiceOpenMic != value) {
         voiceOpenMic = value;
         dirty = true;
      }
   }

   private cI() {
   }

   public static int getRomanticMusicVolume() {
      return romanticMusicVolume;
   }

   public static void setTouchFog(boolean value) {
      if (touchFog != value) {
         touchFog = value;
         dirty = true;
      }
   }

   public static int getTouchHeartIntervalTicks() {
      return touchHeartInterval;
   }

   public static void markDirty() {
      dirty = true;
   }

   public static int getTouchPart(String part) {
      return touchParts.getOrDefault(part, 100);
   }

   public static void setTitleStyle(String girlId, String key) {
      if (!key.equals(titleStyles.get(girlId))) {
         titleStyles.put(girlId, key);
         dirty = true;
      }
   }

   public static void setRomanticBars(boolean value) {
      romanticBars = value;
      dirty = true;
   }

   public static void setSceneBlur(int mode) {
      int var1 = Math.max(0, Math.min(2, mode));
      if (sceneBlur != var1) {
         sceneBlur = var1;
         dirty = true;
      }
   }

   public static void setSceneBlurStrength(int percent) {
      int var1 = Math.max(10, Math.min(200, percent));
      if (sceneBlurStrength != var1) {
         sceneBlurStrength = var1;
         dirty = true;
      }
   }

   public static int getNovelMusicVolume() {
      return novelMusicVolume;
   }

   public static void setSceneFogDensity(int percent) {
      int var1 = Math.max(50, Math.min(200, percent));
      if (sceneFogDensity != var1) {
         sceneFogDensity = var1;
         dirty = true;
      }
   }

   public static boolean isVoiceMuted() {
      return voiceMuted;
   }

   public static boolean isRomanticVignette() {
      return romanticVignette;
   }

   public static boolean isTutorialSeen(String id) {
      return tutorialsSeen.contains(id);
   }

   public static void setTouchChestSensitivity(int percent) {
      int var1 = Math.max(25, Math.min(250, percent));
      if (touchChestSensitivity != var1) {
         touchChestSensitivity = var1;
         dirty = true;
      }
   }

   public static String getTitleStyle(String girlId) {
      return titleStyles.getOrDefault(girlId, "");
   }

   public static void setTouchSensitivity(int percent) {
      int var1 = Math.max(25, Math.min(250, percent));
      if (touchSensitivity != var1) {
         touchSensitivity = var1;
         dirty = true;
      }
   }

   public static int getGirlMusicVolume() {
      return girlMusicVolume;
   }

   public static void setHudBars(boolean value) {
      if (hudBars != value) {
         hudBars = value;
         dirty = true;
      }
   }

   public static void setMenuMusicTrack(int value) {
      int var1 = Math.max(0, Math.min(3, value));
      if (menuMusicTrack != var1) {
         menuMusicTrack = var1;
         dirty = true;
      }
   }

   public static int getIntroductionVolume() {
      return introductionVolume;
   }

   public static String getPiperPath() {
      return piperPath;
   }

   public static int getSceneFogProximity() {
      return sceneFogProximity;
   }

   public static void setTouchPart(String part, int percent) {
      int var2 = Math.max(0, Math.min(200, percent));
      Integer var3 = touchParts.get(part);
      if (var3 == null || var3 != var2) {
         if (var2 == 100) {
            touchParts.remove(part);
         } else {
            touchParts.put(part, var2);
         }

         dirty = true;
      }
   }

   public static boolean isMenuMusic() {
      return menuMusic;
   }

   public static void setMenuMusicVolume(int percent) {
      int var1 = Math.max(0, Math.min(100, percent));
      if (menuMusicVolume != var1) {
         menuMusicVolume = var1;
         dirty = true;
      }
   }

   public static void markTutorialSeen(String id) {
      if (tutorialsSeen.add(id)) {
         dirty = true;
      }
   }

   public static int getRomanticEffectStrength() {
      return romanticEffectStrength;
   }

   public static boolean isRomanticBars() {
      return romanticBars;
   }

   private static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_client.json");
   }

   public static void setStartupCreditsSkipped(boolean value) {
      if (skipStartupCredits != value) {
         skipStartupCredits = value;
         dirty = true;
      }
   }

   public static void setSceneHearts(boolean value) {
      if (sceneHearts != value) {
         sceneHearts = value;
         dirty = true;
      }
   }

   public static void setTouchMusicVolume(int percent) {
      int var1 = Math.max(0, Math.min(100, percent));
      if (touchMusicVolume != var1) {
         touchMusicVolume = var1;
         dirty = true;
      }
   }

   public static int getNovelPortraitParticles() {
      return novelPortraitParticles;
   }

   public static void setSceneFogBrightness(int percent) {
      int var1 = Math.max(50, Math.min(140, percent));
      if (sceneFogBrightness != var1) {
         sceneFogBrightness = var1;
         dirty = true;
      }
   }

   public static int getRunnerMusicVolume() {
      return runnerMusicVolume;
   }

   public static boolean isHudBars() {
      return hudBars;
   }

   public static boolean isSceneFirstPerson() {
      return sceneFirstPerson;
   }

   public static boolean isRomanticFog() {
      return romanticFog && dl.enabled(dk.SCENE_FOG);
   }

   public static void setScenePreludeAlways(boolean value) {
      if (scenePreludeAlways != value) {
         scenePreludeAlways = value;
         dirty = true;
      }
   }

   public static int getNovelMusicTrack() {
      return novelMusicTrack;
   }

   public static void setRomanticMusicTrack(int value) {
      romanticMusicTrack = Math.max(0, Math.min(7, value));
      dirty = true;
   }

   public static void setTouchMusic(boolean value) {
      if (touchMusic != value) {
         touchMusic = value;
         dirty = true;
      }
   }

   public static int getTouchSensitivity() {
      return touchSensitivity;
   }

   public static boolean isSceneHearts() {
      return sceneHearts;
   }

   public static void setSceneFogProximity(int percent) {
      int var1 = Math.max(50, Math.min(200, percent));
      if (sceneFogProximity != var1) {
         sceneFogProximity = var1;
         dirty = true;
      }
   }

   public static int getVoiceGain() {
      return voiceGain;
   }

   public static void setVirtualMusicPlayback(int track, long positionFrames) {
      int var3 = Math.max(0, Math.min(px.trackCount() - 1, track));
      long var4 = Math.max(0L, positionFrames);
      if (virtualMusicTrack != var3 || virtualMusicPositionFrames != var4) {
         virtualMusicTrack = var3;
         virtualMusicPositionFrames = var4;
         dirty = true;
      }
   }

   public static void setSceneFog(boolean value) {
      if (sceneFog != value) {
         sceneFog = value;
         dirty = true;
      }
   }

   public static float touchPartFactor(String part) {
      return getTouchPart(part) / 100.0F;
   }

   public static VoiceAudience getVoiceAudience() {
      return VoiceAudience.byId(voiceAudience);
   }

   public static boolean isSceneEffects() {
      return sceneEffects;
   }

   public static void setNovelMusicPlayback(int track, long positionFrames) {
      int var3 = Math.max(0, Math.min(ph.trackCount() - 1, track));
      long var4 = Math.max(0L, positionFrames);
      if (novelMusicTrack != var3 || novelMusicPositionFrames != var4) {
         novelMusicTrack = var3;
         novelMusicPositionFrames = var4;
         dirty = true;
      }
   }

   public static boolean isSceneFog() {
      return sceneFog && dl.enabled(dk.SCENE_FOG);
   }

   public static void flush() {
      dl.flush();
      if (dirty) {
         dirty = false;
         JsonObject var0 = new JsonObject();
         JsonArray var1 = new JsonArray();

         for (int var5 : guitarKeys) {
            var1.add(var5);
         }

         var0.add("guitar_keys", var1);
         var0.addProperty("menu_music", menuMusic);
         var0.addProperty("menu_music_track", menuMusicTrack);
         var0.addProperty("vanilla_title", vanillaTitle);
         var0.addProperty("title_live", titleLive);
         var0.addProperty("remember_age_confirmation", rememberAgeConfirmation);
         var0.addProperty("skip_startup_credits", skipStartupCredits);
         JsonObject var10 = new JsonObject();
         titleStyles.forEach(var10::addProperty);
         var0.add("title_styles", var10);
         JsonArray var11 = new JsonArray();
         titleGirls.forEach(var11::add);
         var0.add("title_girls", var11);
         var0.addProperty("menu_music_volume", menuMusicVolume);
         var0.addProperty("novel_music", novelMusic);
         var0.addProperty("novel_music_volume", novelMusicVolume);
         var0.addProperty("novel_music_track", novelMusicTrack);
         var0.addProperty("novel_music_position_frames", novelMusicPositionFrames);
         var0.addProperty("virtual_music_track", virtualMusicTrack);
         var0.addProperty("virtual_music_position_frames", virtualMusicPositionFrames);
         var0.addProperty("novel_portrait_particles", novelPortraitParticles);
         var0.addProperty("girl_music_volume", girlMusicVolume);
         var0.addProperty("runner_music_volume", runnerMusicVolume);
         var0.addProperty("hud_bars", hudBars);
         var0.addProperty("tutorials", tutorials);
         JsonObject var12 = new JsonObject();
         introducedWorldVersions.forEach(var12::addProperty);
         var0.add("introduced_world_versions", var12);
         var0.addProperty("introduction_volume", introductionVolume);
         JsonArray var13 = new JsonArray();

         for (String var7 : tutorialsSeen) {
            var13.add(var7);
         }

         var0.add("tutorials_seen", var13);
         var0.addProperty("touch_fog", touchFog);
         var0.addProperty("romantic_appearance", romanticAppearance);
         var0.addProperty("romantic_music", romanticMusic);
         var0.addProperty("romantic_music_track", romanticMusicTrack);
         var0.addProperty("romantic_music_volume", romanticMusicVolume);
         var0.addProperty("romantic_fog", romanticFog);
         var0.addProperty("romantic_hearts", romanticHearts);
         var0.addProperty("romantic_vignette", romanticVignette);
         var0.addProperty("romantic_bars", romanticBars);
         var0.addProperty("romantic_effect_strength", romanticEffectStrength);
         var0.addProperty("touch_music", touchMusic);
         var0.addProperty("touch_music_track", touchMusicTrack);
         var0.addProperty("touch_music_volume", touchMusicVolume);
         var0.addProperty("touch_hearts", touchHearts);
         var0.addProperty("touch_heart_interval", touchHeartInterval);
         var0.addProperty("touch_heart_distance", touchHeartDistance);
         var0.addProperty("touch_sensitivity", touchSensitivity);
         if (!touchParts.isEmpty()) {
            JsonObject var14 = new JsonObject();

            for (Entry var8 : touchParts.entrySet()) {
               var14.addProperty((String)var8.getKey(), (Number)var8.getValue());
            }

            var0.add("touch_parts", var14);
         }

         var0.addProperty("touch_range", touchRange);
         var0.addProperty("touch_chest_sensitivity", touchChestSensitivity);
         var0.addProperty("touch_chest_compression", touchChestCompression);
         var0.addProperty("touch_vignette", touchVignette);
         var0.addProperty("touch_pulse", touchPulse);
         var0.addProperty("touch_labels", touchLabels);
         var0.add("thighs", dD.write());
         var0.addProperty("scene_blur", sceneBlur);
         var0.addProperty("scene_blur_strength", sceneBlurStrength);
         var0.addProperty("scene_fog", sceneFog);
         var0.addProperty("scene_prelude_always", scenePreludeAlways);
         var0.addProperty("scene_fog_density", sceneFogDensity);
         var0.addProperty("scene_fog_brightness", sceneFogBrightness);
         var0.addProperty("scene_fog_proximity", sceneFogProximity);
         var0.addProperty("scene_music", sceneMusic);
         var0.addProperty("scene_effects", sceneEffects);
         var0.addProperty("scene_hearts", sceneHearts);
         var0.addProperty("scene_heart_count", sceneHeartCount);
         var0.addProperty("scene_heart_distance", sceneHeartDistance);
         var0.addProperty("scene_first_person", sceneFirstPerson);
         var0.addProperty(
            "_comment_piper",
            "piper_path — папка или exe местного синтеза речи Piper (github.com/rhasspy/piper). Задан — местная озвучка идёт им, пусто — голосом системы. Рядом с exe должна лежать модель голоса (.onnx) на нужном языке. Саму озвучку включает меню девушки -> «Настройки» -> «Настройки ИИ»."
         );
         var0.addProperty("piper_path", piperPath);
         var0.addProperty(
            "_comment_voice",
            "Микрофон и войс-чат: открывается клавишей (по умолчанию M). voice_audience — кто слышит: girls | players | everyone. voice_open_mic — говорить голосом, без удержания клавиши; порог задаёт voice_sensitivity. voice_gain — усиление своего микрофона, voice_volume — громкость чужих голосов. Всё это НАСТРОЙКИ ЭТОЙ МАШИНЫ и на сервер не едут."
         );
         var0.addProperty("voice_audience", voiceAudience);
         var0.addProperty("voice_open_mic", voiceOpenMic);
         var0.addProperty("voice_sensitivity", voiceSensitivity);
         var0.addProperty("voice_gain", voiceGain);
         var0.addProperty("voice_volume", voiceVolume);
         var0.addProperty("voice_monitor", voiceMonitor);
         var0.addProperty("voice_muted", voiceMuted);
         var0.addProperty("voice_device", voiceDevice);

         try {
            Files.createDirectories(path().getParent());
            Files.writeString(path(), new GsonBuilder().setPrettyPrinting().create().toJson(var0), StandardCharsets.UTF_8);
         } catch (Exception var9) {
            System.err.println("" + path() + var9);
         }
      }
   }

   public static boolean isTitleLive() {
      return titleLive;
   }

   public static boolean isTouchMusic() {
      return touchMusic;
   }

   public static void setGirlMusicVolume(int percent) {
      int var1 = Math.max(0, Math.min(100, percent));
      if (girlMusicVolume != var1) {
         girlMusicVolume = var1;
         dirty = true;
      }
   }

   public static boolean isTouchLabels() {
      return touchLabels;
   }

   public static int getVoiceSensitivity() {
      return voiceSensitivity;
   }

   public static void setSceneHeartCount(int count) {
      int var1 = Math.max(0, Math.min(8, count));
      if (sceneHeartCount != var1) {
         sceneHeartCount = var1;
         dirty = true;
      }
   }

   public static void setPiperPath(String value) {
      String var1 = value == null ? "" : value.trim();
      if (!piperPath.equals(var1)) {
         piperPath = var1;
         dirty = true;
         rs.forget();
      }
   }

   public static boolean isVoiceOpenMic() {
      return voiceOpenMic;
   }

   public static class_3414 touchMusicSound() {
      return musicTrackSound(touchMusicTrack);
   }

   public static int getSceneBlur() {
      return dl.enabled(dk.SCENE_BLUR) ? sceneBlur : 0;
   }

   public static void setSceneFirstPerson(boolean value) {
      if (sceneFirstPerson != value) {
         sceneFirstPerson = value;
         dirty = true;
      }
   }

   public static boolean isRomanticHearts() {
      return romanticHearts;
   }

   public static void setNovelMusicVolume(int percent) {
      int var1 = Math.max(0, Math.min(100, percent));
      if (novelMusicVolume != var1) {
         novelMusicVolume = var1;
         dirty = true;
      }
   }

   public static void setTouchLabels(boolean value) {
      if (touchLabels != value) {
         touchLabels = value;
         dirty = true;
      }
   }

   public static void markWorldVersionIntroduced(String worldId, String version) {
      if (!isWorldVersionIntroduced(worldId, version)) {
         introducedWorldVersions.put(worldId, version);
         dirty = true;
      }
   }

   public static int getVoiceVolume() {
      return voiceVolume;
   }

   public static void setIntroductionVolume(int value) {
      int var1 = Math.max(0, Math.min(100, value));
      if (introductionVolume != var1) {
         introductionVolume = var1;
         dirty = true;
      }
   }

   public static void setRomanticMusicVolume(int value) {
      romanticMusicVolume = Math.max(0, Math.min(100, value));
      dirty = true;
   }

   public static boolean isWorldVersionIntroduced(String worldId, String version) {
      return version.equals(introducedWorldVersions.get(worldId));
   }

   public static int getSceneFogBrightness() {
      return sceneFogBrightness;
   }

   public static boolean isScenePreludeAlways() {
      return scenePreludeAlways;
   }

   public static void setTitleLive(boolean value) {
      if (titleLive != value) {
         titleLive = value;
         dirty = true;
      }
   }

   public static void setVoiceSensitivity(int percent) {
      int var1 = Math.max(0, Math.min(100, percent));
      if (voiceSensitivity != var1) {
         voiceSensitivity = var1;
         dirty = true;
      }
   }

   public static void setMenuMusic(boolean value) {
      if (menuMusic != value) {
         menuMusic = value;
         dirty = true;
      }
   }

   public static void setTutorials(boolean value) {
      if (tutorials != value) {
         tutorials = value;
         if (value) {
            tutorialsSeen.clear();
         }

         dirty = true;
      }
   }

   public static void setNovelMusic(boolean value) {
      if (novelMusic != value) {
         novelMusic = value;
         dirty = true;
      }
   }

   public static void setTouchChestCompression(int percent) {
      int var1 = Math.max(0, Math.min(200, percent));
      if (touchChestCompression != var1) {
         touchChestCompression = var1;
         dirty = true;
      }
   }

   public static void setSceneMusic(boolean value) {
      if (sceneMusic != value) {
         sceneMusic = value;
         dirty = true;
      }
   }

   public static int getSceneFogDensity() {
      return sceneFogDensity;
   }

   public static class_2561 musicTrackName(int track) {
      return class_2561.method_43471(switch (track) {
         case 1 -> "bonfie.ui.touch_music_track.1";
         case 2 -> "bonfie.ui.touch_music_track.2";
         case 3 -> "bonfie.ui.touch_music_track.3";
         case 4 -> "bonfie.ui.touch_music_track.4";
         case 5 -> "bonfie.ui.touch_music_track.5";
         case 6 -> "bonfie.ui.touch_music_track.6";
         case 7 -> "bonfie.ui.touch_music_track.7";
         default -> "bonfie.ui.touch_music_track.0";
      });
   }

   public static long getNovelMusicPositionFrames() {
      return novelMusicPositionFrames;
   }

   public static void setRomanticEffectStrength(int value) {
      romanticEffectStrength = Math.max(0, Math.min(100, value));
      dirty = true;
   }

   public static boolean isTouchHearts() {
      return touchHearts;
   }

   public static void setTouchMusicTrack(int value) {
      int var1 = Math.max(0, Math.min(7, value));
      if (touchMusicTrack != var1) {
         touchMusicTrack = var1;
         dirty = true;
      }
   }

   public static void setVoiceAudience(VoiceAudience value) {
      if (value != null && !voiceAudience.equals(value.getId())) {
         voiceAudience = value.getId();
         dirty = true;
      }
   }

   public static void setRomanticFog(boolean value) {
      romanticFog = value;
      dirty = true;
   }

   public static void setNovelPortraitParticles(int value) {
      int var1 = Math.max(0, Math.min(2, value));
      if (novelPortraitParticles != var1) {
         novelPortraitParticles = var1;
         dirty = true;
      }
   }

   public static void resetTutorials() {
      if (!tutorialsSeen.isEmpty()) {
         tutorialsSeen.clear();
         dirty = true;
      }
   }

   public static int getTouchChestSensitivity() {
      return touchChestSensitivity;
   }

   public static boolean isVoiceMonitor() {
      return voiceMonitor;
   }

   public static boolean isTouchPulse() {
      return touchPulse;
   }

   public static void setTouchHearts(boolean value) {
      if (touchHearts != value) {
         touchHearts = value;
         dirty = true;
      }
   }

   public static void setVoiceGain(int percent) {
      int var1 = Math.max(50, Math.min(300, percent));
      if (voiceGain != var1) {
         voiceGain = var1;
         dirty = true;
      }
   }

   public static void resetTouchSettings() {
      touchFog = true;
      touchMusic = true;
      touchMusicTrack = 0;
      touchMusicVolume = 42;
      touchHearts = true;
      touchHeartInterval = 12;
      touchHeartDistance = 42;
      touchSensitivity = 100;
      touchRange = 100;
      touchChestSensitivity = 100;
      touchChestCompression = 100;
      touchVignette = true;
      touchPulse = true;
      touchLabels = true;
      touchParts.clear();
      dirty = true;
   }

   public static long getVirtualMusicPositionFrames() {
      return virtualMusicPositionFrames;
   }

   public static void resetSceneSettings() {
      sceneBlur = 1;
      sceneBlurStrength = 100;
      sceneFog = true;
      sceneFogDensity = 100;
      sceneFogBrightness = 100;
      sceneFogProximity = 100;
      sceneMusic = true;
      sceneEffects = true;
      sceneHearts = true;
      sceneHeartCount = 2;
      sceneHeartDistance = 12;
      sceneFirstPerson = false;
      dirty = true;
   }

   public static int getTouchChestCompression() {
      return touchChestCompression;
   }

   public static void setSceneHeartDistanceTenths(int tenths) {
      int var1 = Math.max(2, Math.min(40, tenths));
      if (sceneHeartDistance != var1) {
         sceneHeartDistance = var1;
         dirty = true;
      }
   }

   public static void setRememberAgeConfirmation(boolean value) {
      if (rememberAgeConfirmation != value) {
         rememberAgeConfirmation = value;
         dirty = true;
      }
   }

   public static void setTouchHeartDistanceTenths(int tenths) {
      int var1 = Math.max(20, Math.min(80, tenths));
      if (touchHeartDistance != var1) {
         touchHeartDistance = var1;
         dirty = true;
      }
   }

   public static class_3414 musicTrackSound(int track) {
      return switch (track) {
         case 1 -> Hn.TOUCH_MODE_MUSIC_2;
         case 2 -> Hn.WARMTH_IN_THE_DARK;
         case 3 -> Hn.WARMTH_IN_THE_DARK_2;
         case 4 -> Hn.ESCALATING_BEAT;
         case 5 -> Hn.TOUCH_MUSIC_18PLUS_1;
         case 6 -> Hn.TOUCH_MUSIC_18PLUS_2;
         case 7 -> Hn.TOUCH_MUSIC_18PLUS_3;
         default -> Hn.TOUCH_MODE_MUSIC;
      };
   }

   public static void setRunnerMusicVolume(int percent) {
      int var1 = Math.max(0, Math.min(100, percent));
      if (runnerMusicVolume != var1) {
         runnerMusicVolume = var1;
         dirty = true;
      }
   }

   public static int getVirtualMusicTrack() {
      return virtualMusicTrack;
   }

   public static class_2561 guitarKeyName(int lane) {
      return class_307.field_1668.method_1447(guitarKeys[lane]).method_27445();
   }

   public static String getVoiceDevice() {
      return voiceDevice;
   }

   public static int getRomanticAppearance() {
      return romanticAppearance;
   }

   public static void setVoiceVolume(int percent) {
      int var1 = Math.max(0, Math.min(200, percent));
      if (voiceVolume != var1) {
         voiceVolume = var1;
         dirty = true;
      }
   }

   public static void setRomanticVignette(boolean value) {
      romanticVignette = value;
      dirty = true;
   }

   public static int getMenuMusicTrack() {
      return menuMusicTrack;
   }

   public static void setRomanticMusic(boolean value) {
      romanticMusic = value;
      dirty = true;
   }

   public static boolean isSceneMusic() {
      return sceneMusic;
   }

   public static void resetGuitarKeys() {
      guitarKeys = (int[])DEFAULT_GUITAR_KEYS.clone();
      dirty = true;
   }

   public static boolean isTutorials() {
      return tutorials;
   }

   public static void setVoiceMonitor(boolean value) {
      if (voiceMonitor != value) {
         voiceMonitor = value;
         dirty = true;
      }
   }

   public static int getTouchRange() {
      return touchRange;
   }

   public static boolean isNovelMusic() {
      return novelMusic;
   }

   public static void setRomanticAppearance(int value) {
      romanticAppearance = Math.max(0, Math.min(2, value));
      romanticFog = romanticVignette = romanticAppearance != 0;
      romanticHearts = romanticAppearance == 1;
      romanticBars = romanticAppearance == 2;
      dirty = true;
   }

   public static boolean isGuitarKeyValid(int key) {
      return key >= 32 && key <= 348 && key != 256 && !class_307.field_1668.method_1447(key).method_1441().equals("key.keyboard.unknown");
   }

   public static boolean isStartupCreditsSkipped() {
      return skipStartupCredits;
   }

   public static int getTouchMusicVolume() {
      return touchMusicVolume;
   }

   public static void setVoiceMuted(boolean value) {
      if (voiceMuted != value) {
         voiceMuted = value;
         dirty = true;
      }
   }

   public static int getGuitarKey(int lane) {
      return guitarKeys[lane];
   }

   public static List<String> getTitleGirls() {
      return List.copyOf(titleGirls);
   }

   public static boolean isVanillaTitle() {
      return vanillaTitle;
   }

   public static void setSceneEffects(boolean value) {
      if (sceneEffects != value) {
         sceneEffects = value;
         dirty = true;
      }
   }

   public static void setTouchPulse(boolean value) {
      if (touchPulse != value) {
         touchPulse = value;
         dirty = true;
      }
   }

   public static int getMenuMusicVolume() {
      return menuMusicVolume;
   }
}
