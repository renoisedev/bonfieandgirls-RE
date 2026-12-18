package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public final class ki extends iX {
   private static final String[] STRENGTH_KEYS = new String[]{"bonfie.thighs.strength.0", "bonfie.thighs.strength.1", "bonfie.thighs.strength.2"};
   private static final String[] PACE_KEYS = new String[]{"bonfie.thighs.pace.0", "bonfie.thighs.pace.1", "bonfie.thighs.pace.2"};
   private final long romanticNonce;
   private final boolean romantic;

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

   private ki(int entityId, long romanticNonce, boolean romantic) {
      super("bonfie.thighs.title", speakerName(entityId), "bonfie.thighs.sub", entityId);
      this.romanticNonce = romanticNoncex;
      this.romantic = romanticx;
   }

   protected void method_25426() {
      boolean var1 = dD.music();
      boolean var2 = dD.hearts();
      this.beginPanel(10 + (var1 ? 2 : 0) + (var2 ? 1 : 0), 276);
      this.row("bonfie.thighs.start", new class_1799(class_1802.field_8417), b -> {
         if (this.romantic) {
            du.configure(this.entityId, this.romanticNonce, GQ.THIGHS, packed());
         } else {
            this.sendByte(Ev.START_THIGHS, packed());
         }

         this.field_22787.method_1507(null);
      });
      byte var3 = dD.strength();
      this.row(
         class_2561.method_43469("bonfie.thighs.strength", new Object[]{class_2561.method_43471(STRENGTH_KEYS[var3])}),
         new class_1799(class_1802.field_8249),
         b -> {
            dD.setStrength((byte)((var3 + 1) % 3));
            this.rebuild();
         }
      );
      byte var4 = dD.pace();
      this.row(
         class_2561.method_43469("bonfie.thighs.pace", new Object[]{class_2561.method_43471(PACE_KEYS[var4])}), new class_1799(class_1802.field_8557), b -> {
            dD.setPace((byte)((var4 + 1) % 3));
            this.rebuild();
         }
      );
      this.toggle("bonfie.thighs.fog", dD.fogSetting(), class_1802.field_8500, dD::setFog);
      this.toggle("bonfie.thighs.music", var1, class_1802.field_8075, enabled -> {
         dD.setMusic(enabled);
         dC.restartMusic(this.field_22787);
      });
      if (var1) {
         int var5 = dD.track();
         this.row(
            class_2561.method_43469("bonfie.ui.row_touch_music_track", new Object[]{cI.musicTrackName(var5)}), new class_1799(class_1802.field_8144), b -> {
               dD.setTrack((var5 + 1) % 8);
               dC.restartMusic(this.field_22787);
               this.rebuild();
            }
         );
         this.sliderRow(
            new class_1799(class_1802.field_8643),
            dD.volume() / 100.0,
            value -> class_2561.method_43469("bonfie.touch.settings.music_volume", new Object[]{percent(value)}),
            value -> dD.setVolume(percent(value))
         );
      }

      this.toggle("bonfie.touch.settings.hearts", var2, class_1802.field_8330, dD::setHearts);
      if (var2) {
         byte var7 = 6;
         byte var6 = 60;
         this.sliderRow(
            new class_1799(class_1802.field_8557),
            (double)(var6 - dD.heartInterval()) / (var6 - var7),
            value -> class_2561.method_43469("bonfie.thighs.heart_frequency", new Object[]{percent(value)}),
            value -> dD.setHeartInterval((int)Math.round(var6 - value * (var6 - var7)))
         );
      }

      this.toggle("bonfie.touch.settings.vignette", dD.vignette(), class_1802.field_8119, dD::setVignette);
      this.toggle("bonfie.thighs.pressure", dD.pressure(), class_1802.field_8725, dD::setPressure);
      this.row("bonfie.touch.settings.reset", new class_1799(class_1802.field_8251), b -> {
         dD.reset();
         dC.restartMusic(this.field_22787);
         this.rebuild();
      });
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.method_25419());
   }

   public ki(int entityId, long romanticNonce) {
      this(entityId, romanticNoncex, true);
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         if (this.romantic) {
            this.field_22787.method_1507(du.configurationAlive(this.entityId, this.romanticNonce) ? new lS(this.entityId) : null);
         } else {
            this.field_22787.method_1507(new gq(this.entityId));
         }
      }
   }

   public static int packed() {
      return dD.strength() * 4 + dD.pace();
   }

   public ki(int entityId) {
      this(entityId, 0L, false);
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (this.romantic && !du.configurationAlive(this.entityId, this.romanticNonce) && this.field_22787 != null && this.field_22787.field_1755 == this) {
         this.field_22787.method_1507(null);
      }
   }
}
