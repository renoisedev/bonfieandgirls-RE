package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3414;

class FA {
   public final class_2960 soundId;
   public final class_3414 serverSound;
   public final class_2561 name;
   public final float volume;
   public final String[] lines;
   public FA(class_2960 soundId, class_3414 serverSound, class_2561 name, float volume, String[] lines) { this.soundId = soundId; this.serverSound = serverSound; this.name = name; this.volume = volume; this.lines = lines; }
   public class_2960 soundId() { return this.soundId; }
   public class_3414 serverSound() { return this.serverSound; }
   public class_2561 name() { return this.name; }
   public float volume() { return this.volume; }
   public String[] lines() { return this.lines; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof FA)) return false; FA o = (FA) other; return java.util.Objects.equals(soundId, o.soundId) && java.util.Objects.equals(serverSound, o.serverSound) && java.util.Objects.equals(name, o.name) && volume == o.volume && java.util.Arrays.equals(lines, o.lines); }
   @Override public int hashCode() { return java.util.Objects.hash(soundId, serverSound, name, volume, java.util.Arrays.hashCode(lines)); }
   @Override public String toString() { return "FA[" + "soundId=" + soundId + ", " + "serverSound=" + serverSound + ", " + "name=" + name + ", " + "volume=" + volume + ", " + "lines=" + java.util.Arrays.toString(lines) + "]"; }

}
