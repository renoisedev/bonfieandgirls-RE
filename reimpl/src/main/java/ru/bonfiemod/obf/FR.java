package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1813;
import net.minecraft.class_2561;
import net.minecraft.class_3414;
import ru.bonfiemod.sound.BonfieSong;

public class FR {
   public final BonfieSong song;
   public final class_1792 disc;
   public final String[] lines;
   public FR(BonfieSong song, class_1792 disc, String[] lines) { this.song = song; this.disc = disc; this.lines = lines; }
   public BonfieSong song() { return this.song; }
   public class_1792 disc() { return this.disc; }
   public String[] lines() { return this.lines; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof FR)) return false; FR o = (FR) other; return java.util.Objects.equals(song, o.song) && java.util.Objects.equals(disc, o.disc) && java.util.Arrays.equals(lines, o.lines); }
   @Override public int hashCode() { return java.util.Objects.hash(song, disc, java.util.Arrays.hashCode(lines)); }
   @Override public String toString() { return "FR[" + "song=" + song + ", " + "disc=" + disc + ", " + "lines=" + java.util.Arrays.toString(lines) + "]"; }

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
