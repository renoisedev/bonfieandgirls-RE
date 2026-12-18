package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public final class lT extends iX {
   private final class_437 parent;
   private final Long nonce;

   @Override
   public void method_25393() {
      if (!this.sessionAlive()) {
         if (this.field_22787 != null) {
            this.field_22787.method_1507(null);
         }
      } else {
         super.method_25393();
      }
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.sessionAlive() ? this.parent : null);
      }
   }

   private lT(int entityId, class_437 parent, Long nonce) {
      super("bonfie.romantic.settings.title", speakerName(entityId), "bonfie.romantic.settings.subtitle", entityId);
      this.parent = parentx;
      this.nonce = noncex;
   }

   public lT(int entityId, class_437 parent) {
      this(entityId, parentx, null);
   }

   protected void method_25426() {
      boolean var1 = cI.isRomanticMusic();
      this.beginPanel(var1 ? 11 : 9, 304);
      this.row(
         class_2561.method_43469("bonfie.romantic.settings.appearance", new Object[]{class_2561.method_43471(cI.getRomanticAppearance() + "")}),
         new class_1799(class_1802.field_8892),
         button -> {
            cI.setRomanticAppearance((cI.getRomanticAppearance() + 1) % 3);
            this.rebuild();
         }
      );
      this.toggle("bonfie.romantic.settings.fog", cI.isRomanticFog(), class_1802.field_8500, cI::setRomanticFog);
      this.toggle("bonfie.romantic.settings.hearts", cI.isRomanticHearts(), class_1802.field_8330, cI::setRomanticHearts);
      this.toggle("bonfie.romantic.settings.vignette", cI.isRomanticVignette(), class_1802.field_8119, cI::setRomanticVignette);
      this.toggle("bonfie.romantic.settings.bars", cI.isRomanticBars(), class_1802.field_8157, cI::setRomanticBars);
      this.sliderRow(
         new class_1799(class_1802.field_8601),
         cI.getRomanticEffectStrength() / 100.0,
         value -> class_2561.method_43469("bonfie.romantic.settings.strength", new Object[]{percent(value)}),
         value -> cI.setRomanticEffectStrength(percent(value))
      );
      this.toggle("bonfie.romantic.settings.music", var1, class_1802.field_8075, value -> {
         cI.setRomanticMusic(value);
         dr.musicChanged(this.field_22787);
      });
      if (var1) {
         this.row(
            class_2561.method_43469("bonfie.romantic.settings.track", new Object[]{cI.musicTrackName(cI.getRomanticMusicTrack())}),
            new class_1799(class_1802.field_8144),
            button -> {
               cI.setRomanticMusicTrack((cI.getRomanticMusicTrack() + 1) % 8);
               dr.musicChanged(this.field_22787);
               this.rebuild();
            }
         );
         this.sliderRow(
            new class_1799(class_1802.field_8643),
            cI.getRomanticMusicVolume() / 100.0,
            value -> class_2561.method_43469("bonfie.touch.settings.music_volume", new Object[]{percent(value)}),
            value -> cI.setRomanticMusicVolume(percent(value))
         );
      }

      this.row("bonfie.romantic.settings.reset", new class_1799(class_1802.field_8251), button -> {
         cI.resetRomanticSettings();
         dr.musicChanged(this.field_22787);
         this.rebuild();
      });
      this.row(this.nonce == null ? "bonfie.game.close" : "bonfie.romantic.settings.back", new class_1799(class_1802.field_8107), button -> this.method_25419());
   }

   public lT(int entityId, class_437 parent, long nonce) {
      this(entityId, parentx, Long.valueOf(noncex));
   }

   private boolean sessionAlive() {
      return this.nonce == null || du.configurationAlive(this.entityId, this.nonce);
   }

   private void toggle(String key, boolean value, class_1792 icon, Consumer<Boolean> setter) {
      this.row(
         class_2561.method_43469(key, new Object[]{class_2561.method_43471(value ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}),
         new class_1799(icon),
         button -> {
            setter.accept(!value);
            this.rebuild();
         }
      );
   }
}
