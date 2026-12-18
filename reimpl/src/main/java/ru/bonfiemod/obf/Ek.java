package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.nio.file.Path;
import net.minecraft.class_2960;

class Ek {
   public final Ei track;
   public final Path file;
   public Ek(Ei track, Path file) { this.track = track; this.file = file; }
   public Ei track() { return this.track; }
   public Path file() { return this.file; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ek)) return false; Ek o = (Ek) other; return java.util.Objects.equals(track, o.track) && java.util.Objects.equals(file, o.file); }
   @Override public int hashCode() { return java.util.Objects.hash(track, file); }
   @Override public String toString() { return "Ek[" + "track=" + track + ", " + "file=" + file + "]"; }

   class_2960 resourceId() {
      return new class_2960(
         "bonfie",
         "sounds/" + (this.track.soundId().method_12832()) + ".ogg"
      );
   }
}
