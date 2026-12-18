package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_3414;

class ka {
   public final class_2561 title;
   public final class_3414 sound;
   public ka(class_2561 title, class_3414 sound) { this.title = title; this.sound = sound; }
   public class_2561 title() { return this.title; }
   public class_3414 sound() { return this.sound; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ka)) return false; ka o = (ka) other; return java.util.Objects.equals(title, o.title) && java.util.Objects.equals(sound, o.sound); }
   @Override public int hashCode() { return java.util.Objects.hash(title, sound); }
   @Override public String toString() { return "ka[" + "title=" + title + ", " + "sound=" + sound + "]"; }

}
