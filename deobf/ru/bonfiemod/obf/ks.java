package ru.bonfiemod.obf;

import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public final class ks extends iX {
   private static int heartInterval(double value) {
      return (int)Math.round(40.0 - value * 36.0);
   }

   private static String decimal(double value) {
      return String.format(Locale.ROOT, "%.1f", value);
   }

   private static double normalize(int value, int min, int max) {
      return (double)(value - min) / (max - min);
   }

   private static int denormalize(double value, int min, int max) {
      return (int)Math.round(min + value * (max - min));
   }

   private static double heartFrequencyValue() {
      byte var0 = 4;
      byte var1 = 40;
      return (double)(var1 - cI.getTouchHeartIntervalTicks()) / (var1 - var0);
   }

   private void percentSlider(class_1792 icon, String key, int current, int min, int max, IntConsumer setter) {
      this.sliderRow(
         new class_1799(icon),
         normalize(current, min, max),
         value -> class_2561.method_43469(key, new Object[]{denormalize(value, min, max)}),
         value -> setter.accept(denormalize(value, min, max))
      );
   }

   protected void method_25426() {
      boolean var1 = cI.isTouchMusic();
      boolean var2 = cI.isTouchHearts();
      int var3 = 13 + (var1 ? 2 : 0) + (var2 ? 2 : 0);
      this.beginPanel(var3, 276);
      this.toggle("bonfie.ui.row_touch_fog", cI.isTouchFog(), class_1802.field_8500, cI::setTouchFog);
      this.toggle("bonfie.ui.row_touch_music", var1, class_1802.field_8075, enabled -> {
         cI.setTouchMusic(enabled);
         if (enabled && dH.isActive()) {
            pv.start(this.field_22787);
         } else {
            pv.stop(this.field_22787);
         }
      });
      if (var1) {
         int var4 = cI.getTouchMusicTrack();
         this.row(
            class_2561.method_43469("bonfie.ui.row_touch_music_track", new Object[]{cI.touchMusicTrackName()}), new class_1799(class_1802.field_8144), b -> {
               cI.setTouchMusicTrack((var4 + 1) % 8);
               if (dH.isActive()) {
                  pv.start(this.field_22787);
               }

               this.rebuild();
            }
         );
         this.sliderRow(
            new class_1799(class_1802.field_8643),
            cI.getTouchMusicVolume() / 100.0,
            value -> class_2561.method_43469("bonfie.touch.settings.music_volume", new Object[]{percent(value)}),
            value -> cI.setTouchMusicVolume(percent(value))
         );
      }

      this.toggle("bonfie.touch.settings.hearts", var2, class_1802.field_8330, cI::setTouchHearts);
      if (var2) {
         this.sliderRow(
            new class_1799(class_1802.field_8557),
            heartFrequencyValue(),
            value -> class_2561.method_43469("bonfie.touch.settings.heart_frequency", new Object[]{decimal(40.0 / heartInterval(value))}),
            value -> cI.setTouchHeartIntervalTicks(heartInterval(value))
         );
         this.sliderRow(
            new class_1799(class_1802.field_27070),
            normalize(cI.getTouchHeartDistanceTenths(), 20, 80),
            value -> class_2561.method_43469("bonfie.touch.settings.heart_distance", new Object[]{decimal(denormalize(value, 20, 80) / 10.0)}),
            value -> cI.setTouchHeartDistanceTenths(denormalize(value, 20, 80))
         );
      }

      this.percentSlider(class_1802.field_8153, "bonfie.touch.settings.sensitivity", cI.getTouchSensitivity(), 25, 250, cI::setTouchSensitivity);
      this.percentSlider(class_1802.field_8249, "bonfie.touch.settings.range", cI.getTouchRange(), 25, 200, cI::setTouchRange);
      this.percentSlider(class_1802.field_8073, "bonfie.touch.settings.chest_sensitivity", cI.getTouchChestSensitivity(), 25, 250, cI::setTouchChestSensitivity);
      this.percentSlider(class_1802.field_8577, "bonfie.touch.settings.chest_compression", cI.getTouchChestCompression(), 0, 200, cI::setTouchChestCompression);
      this.toggle("bonfie.touch.settings.vignette", cI.isTouchVignette(), class_1802.field_8119, cI::setTouchVignette);
      this.toggle("bonfie.touch.settings.pulse", cI.isTouchPulse(), class_1802.field_8601, cI::setTouchPulse);
      this.toggle("bonfie.touch.settings.labels", cI.isTouchLabels(), class_1802.field_8448, cI::setTouchLabels);
      this.row("bonfie.touch.parts.open", new class_1799(class_1802.field_8366), b -> this.field_22787.method_1507(new kr(this.entityId)));
      this.row("bonfie.touch.settings.reset", new class_1799(class_1802.field_8251), b -> {
         cI.resetTouchSettings();
         pv.stop(this.field_22787);
         if (dH.isActive()) {
            pv.start(this.field_22787);
         }

         this.rebuild();
      });
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(ju.appearance(this.entityId)));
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

   public ks(int entityId) {
      super("bonfie.touch.settings.title", speakerName(entityId), "bonfie.touch.settings.subtitle", entityId);
   }
}
