package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1813;
import net.minecraft.class_2561;
import net.minecraft.class_3414;
import ru.bonfiemod.sound.BonfieSong;

public record FR(BonfieSong song, class_1792 disc, String[] lines) {
   public class_3414 sound() {
      return this.song != null ? this.song.getSound() : ((class_1813)this.disc).method_8009();
   }

   public class_2561 name() {
      return (class_2561)(this.song != null ? this.song.getDisplayName() : ((class_1813)this.disc).method_8011());
   }

   public int lengthTicks() {
      return this.song != null ? this.song.getLengthTicks() : 4800;
   }

   public float volume() {
      return this.song != null ? 2.0F : 4.0F;
   }
}
