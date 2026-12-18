package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import net.minecraft.class_1935;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.dr;
import ru.bonfiemod.obf.du;
import ru.bonfiemod.obf.iX;

public final class lT extends iX {
   final class_437 parent;
   final Long nonce;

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

   lT(int entityId, class_437 parent, Long nonce) {
      super("bonfie.romantic.settings.title", speakerName(entityId), "bonfie.romantic.settings.subtitle", entityId);
      this.parent = parent;
      this.nonce = nonce;
   }

   public lT(int entityId, class_437 parent) {
      this(entityId, parent, null);
   }

   protected void method_25426() {
        boolean bl2 = cI.isRomanticMusic();
        this.beginPanel(bl2 ? 11 : 9, 304);
        this.row((class_2561)class_2561.method_43469((String)"bonfie.romantic.settings.appearance", (Object[])new Object[]{class_2561.method_43471((String)((Object)("bonfie.romantic.settings.appearance." + ((int)cI.getRomanticAppearance()))))}), new class_1799((class_1935)class_1802.field_8892), class_41852 -> {
            cI.setRomanticAppearance((cI.getRomanticAppearance() + 1) % 3);
            this.rebuild();
        });
        this.toggle("bonfie.romantic.settings.fog", cI.isRomanticFog(), class_1802.field_8500, cI::setRomanticFog);
        this.toggle("bonfie.romantic.settings.hearts", cI.isRomanticHearts(), class_1802.field_8330, cI::setRomanticHearts);
        this.toggle("bonfie.romantic.settings.vignette", cI.isRomanticVignette(), class_1802.field_8119, cI::setRomanticVignette);
        this.toggle("bonfie.romantic.settings.bars", cI.isRomanticBars(), class_1802.field_8157, cI::setRomanticBars);
        this.sliderRow(new class_1799((class_1935)class_1802.field_8601), (double)cI.getRomanticEffectStrength() / 100.0, d -> class_2561.method_43469((String)"bonfie.romantic.settings.strength", (Object[])new Object[]{lT.percent(d)}), d -> cI.setRomanticEffectStrength(lT.percent(d)));
        this.toggle("bonfie.romantic.settings.music", bl2, class_1802.field_8075, bl -> {
            cI.setRomanticMusic(bl);
            dr.musicChanged(this.field_22787);
        });
        if (bl2) {
            this.row((class_2561)class_2561.method_43469((String)"bonfie.romantic.settings.track", (Object[])new Object[]{cI.musicTrackName(cI.getRomanticMusicTrack())}), new class_1799((class_1935)class_1802.field_8144), class_41852 -> {
                cI.setRomanticMusicTrack((cI.getRomanticMusicTrack() + 1) % 8);
                dr.musicChanged(this.field_22787);
                this.rebuild();
            });
            this.sliderRow(new class_1799((class_1935)class_1802.field_8643), (double)cI.getRomanticMusicVolume() / 100.0, d -> class_2561.method_43469((String)"bonfie.touch.settings.music_volume", (Object[])new Object[]{lT.percent(d)}), d -> cI.setRomanticMusicVolume(lT.percent(d)));
        }
        this.row("bonfie.romantic.settings.reset", new class_1799((class_1935)class_1802.field_8251), class_41852 -> {
            cI.resetRomanticSettings();
            dr.musicChanged(this.field_22787);
            this.rebuild();
        });
        this.row(this.nonce == null ? "bonfie.game.close" : "bonfie.romantic.settings.back", new class_1799((class_1935)class_1802.field_8107), class_41852 -> this.method_25419());
    }

   public lT(int entityId, class_437 parent, long nonce) {
      this(entityId, parent, Long.valueOf(nonce));
   }

   boolean sessionAlive() {
      return this.nonce == null || du.configurationAlive(this.entityId, this.nonce);
   }

   void toggle(String key, boolean value, class_1792 icon, Consumer<Boolean> setter) {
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
