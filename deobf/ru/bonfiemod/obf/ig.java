package ru.bonfiemod.obf;

import java.util.Locale;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

public final class ig extends iX {
   private static final String[] BLUR_KEYS = new String[]{
      "bonfie.scenes.settings.blur_off", "bonfie.scenes.settings.blur_background", "bonfie.scenes.settings.blur_all"
   };
   private static final String[] SCENE_LOOK_KEYS = new String[]{
      "bonfie.scene.look.morningstar", "bonfie.style.nude", "bonfie.style.full_nude", "bonfie.style.overhaul_nude"
   };
   private final int[] sentSteps = new int[]{-1, -1, -1, -1};

   protected void method_25426() {
      GirlEntity var1 = this.girl();
      int var2 = cI.getSceneBlur();
      boolean var3 = cI.isSceneFog();
      boolean var4 = cI.isSceneHearts();
      int var5 = var1 == null ? 0 : var1.sceneCount();
      boolean var6 = var1 != null && var1.isSceneSkipTimed();
      int var7 = 0;

      for (int var8 = 1; var8 <= var5 && var6; var8++) {
         if (var1.sceneHasLoop(var8)) {
            var7++;
         }
      }

      boolean var17 = var1 != null && var1.isBaseBonfie();
      boolean var9 = var5 > 0;
      int var10 = 9 + (var9 ? 2 : 0) + (var5 > 0 ? 1 : 0) + (var2 != 0 ? 1 : 0) + (var3 ? 3 : 0) + (var4 ? 2 : 0) + var7 + (var17 ? 1 : 0);
      this.beginPanel(var10, 276);
      this.row(
         class_2561.method_43469("bonfie.scenes.settings.blur", new Object[]{class_2561.method_43471(BLUR_KEYS[var2])}),
         new class_1799(class_1802.field_8736),
         b -> {
            cI.setSceneBlur((var2 + 1) % BLUR_KEYS.length);
            this.rebuild();
         }
      );
      if (var2 != 0) {
         this.sliderRow(
            new class_1799(class_1802.field_27070),
            normalize(cI.getSceneBlurStrength(), 10, 200),
            value -> class_2561.method_43469("bonfie.scenes.settings.blur_strength", new Object[]{denormalize(value, 10, 200)}),
            value -> cI.setSceneBlurStrength(denormalize(value, 10, 200))
         );
      }

      this.toggle("bonfie.scenes.settings.fog", var3, class_1802.field_8500, cI::setSceneFog);
      if (var3) {
         this.sliderRow(
            new class_1799(class_1802.field_8330),
            normalize(cI.getSceneFogDensity(), 50, 200),
            value -> class_2561.method_43469("bonfie.scenes.settings.fog_density", new Object[]{denormalize(value, 50, 200)}),
            value -> cI.setSceneFogDensity(denormalize(value, 50, 200))
         );
         this.sliderRow(
            new class_1799(class_1802.field_8601),
            normalize(cI.getSceneFogBrightness(), 50, 140),
            value -> class_2561.method_43469("bonfie.scenes.settings.fog_brightness", new Object[]{denormalize(value, 50, 140)}),
            value -> cI.setSceneFogBrightness(denormalize(value, 50, 140))
         );
         this.sliderRow(
            new class_1799(class_1802.field_8251),
            normalize(cI.getSceneFogProximity(), 50, 200),
            value -> class_2561.method_43469("bonfie.scenes.settings.fog_proximity", new Object[]{denormalize(value, 50, 200)}),
            value -> cI.setSceneFogProximity(denormalize(value, 50, 200))
         );
      }

      this.toggle("bonfie.scenes.settings.music", cI.isSceneMusic(), class_1802.field_8075, cI::setSceneMusic);
      int var11 = cI.getTouchMusicTrack();
      this.row(
         class_2561.method_43469("bonfie.ui.row_touch_music_track", new Object[]{cI.touchMusicTrackName()}), new class_1799(class_1802.field_8144), b -> {
            cI.setTouchMusicTrack((var11 + 1) % 8);
            this.rebuild();
         }
      );
      this.toggle("bonfie.scenes.settings.effects", cI.isSceneEffects(), class_1802.field_27063, cI::setSceneEffects);
      this.toggle("bonfie.scenes.settings.hearts", var4, class_1802.field_8330, cI::setSceneHearts);
      if (var4) {
         this.sliderRow(
            new class_1799(class_1802.field_42696),
            normalize(cI.getSceneHeartCount(), 0, 8),
            value -> class_2561.method_43469("bonfie.scenes.settings.heart_count", new Object[]{denormalize(value, 0, 8)}),
            value -> cI.setSceneHeartCount(denormalize(value, 0, 8))
         );
         this.sliderRow(
            new class_1799(class_1802.field_8251),
            normalize(cI.getSceneHeartDistanceTenths(), 2, 40),
            value -> class_2561.method_43469("bonfie.scenes.settings.heart_distance", new Object[]{decimal(denormalize(value, 2, 40) / 10.0)}),
            value -> cI.setSceneHeartDistanceTenths(denormalize(value, 2, 40))
         );
      }

      boolean var12 = cI.isSceneFirstPerson();
      this.row(
         class_2561.method_43469(
            "bonfie.scenes.settings.view",
            new Object[]{class_2561.method_43471(var12 ? "bonfie.scenes.settings.view_first" : "bonfie.scenes.settings.view_orbit")}
         ),
         new class_1799(class_1802.field_8449),
         b -> {
            cI.setSceneFirstPerson(!var12);
            this.rebuild();
         }
      );
      if (var17) {
         this.row(
            class_2561.method_43469("bonfie.request.scene_look", new Object[]{class_2561.method_43471(SCENE_LOOK_KEYS[var1.getSceneLook()])}),
            new class_1799(class_1802.field_8694),
            b -> this.sendSetting((byte)18, 0)
         );
      }

      if (var5 > 0) {
         this.row(
            class_2561.method_43469(
               "bonfie.scenes.settings.skip_mode",
               new Object[]{class_2561.method_43471(var6 ? "bonfie.scenes.settings.skip_timed" : "bonfie.scenes.settings.skip_endless")}
            ),
            new class_1799(class_1802.field_8619),
            b -> this.sendSetting((byte)27, var6 ? 0 : 1)
         );
      }

      for (int var13 = 1; var13 <= var5 && var6; var13++) {
         if (var1.sceneHasLoop(var13)) {
            int var14 = var13;
            int var15 = var1.sceneLoopSeconds(var13);
            int var16 = Math.max(1, Math.min(40, Math.round(var15 / 15.0F)));
            this.sliderRow(
               new class_1799(class_1802.field_8557),
               normalize(var16, 1, 40),
               value -> class_2561.method_43469("bonfie.scenes.settings.duration", new Object[]{var14, clock(denormalize(value, 1, 40) * 15)}),
               value -> this.sendDuration(var14, denormalize(value, 1, 40))
            );
         }
      }

      if (var9) {
         boolean var18 = cI.isScenePreludeAlways();
         this.row(
            class_2561.method_43471(var18 ? "bonfie.hot_scenes.prelude_always" : "bonfie.hot_scenes.prelude_first"),
            new class_1799(class_1802.field_8674),
            b -> {
               cI.setScenePreludeAlways(!var18);
               this.rebuild();
            }
         );
         this.row("bonfie.hot_scenes.prelude_reset", new class_1799(class_1802.field_8153), b -> this.sendSetting((byte)26, 0));
      }

      this.row("bonfie.scenes.settings.reset", new class_1799(class_1802.field_8251), b -> {
         cI.resetSceneSettings();

         for (int var2x = 1; var2x <= this.sentSteps.length; var2x++) {
            this.sendDuration(var2x, 0);
         }

         this.rebuild();
      });
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new if(this.entityId)));
   }

   private static String decimal(double value) {
      return String.format(Locale.ROOT, "%.1f", value);
   }

   @Override
   protected int trackedSignature() {
      GirlEntity var1 = this.girl();
      return var1 == null ? 0 : var1.getSceneLook() + (var1.isSceneSkipTimed() ? 1000 : 0);
   }

   private void toggle(String key, boolean enabled, class_1792 icon, Consumer<Boolean> setter) {
      this.row(
         class_2561.method_43469(key, new Object[]{class_2561.method_43471(enabled ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}),
         new class_1799(icon),
         b -> {
            setter.accept(!enabled);
            this.rebuild();
         }
      );
   }

   public ig(int entityId) {
      super("bonfie.scenes.settings.title", speakerName(entityId), "bonfie.scenes.settings.subtitle", entityId);
   }

   private static double normalize(int value, int min, int max) {
      return (double)(value - min) / (max - min);
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   private void sendDuration(int scene, int steps) {
      if (scene >= 1 && scene <= this.sentSteps.length && this.sentSteps[scene - 1] != steps) {
         this.sentSteps[scene - 1] = steps;
         this.sendSetting(Ev.sceneDurationKey(scene), steps);
      }
   }

   private static int denormalize(double value, int min, int max) {
      return (int)Math.round(min + value * (max - min));
   }

   private static String clock(int seconds) {
      return String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
   }

   private void sendSetting(byte key, int value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(key);
      var3.writeByte(value);
      ClientPlayNetworking.send(Ev.SET_SETTING, var3);
   }
}
