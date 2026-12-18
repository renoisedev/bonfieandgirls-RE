package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;

class lN {
   public final class_2561 label;
   public final class_1799 icon;
   public final class_2960 channel;
   public final int value;
   public lN(class_2561 label, class_1799 icon, class_2960 channel, int value) { this.label = label; this.icon = icon; this.channel = channel; this.value = value; }
   public class_2561 label() { return this.label; }
   public class_1799 icon() { return this.icon; }
   public class_2960 channel() { return this.channel; }
   public int value() { return this.value; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof lN)) return false; lN o = (lN) other; return java.util.Objects.equals(label, o.label) && java.util.Objects.equals(icon, o.icon) && java.util.Objects.equals(channel, o.channel) && value == o.value; }
   @Override public int hashCode() { return java.util.Objects.hash(label, icon, channel, value); }
   @Override public String toString() { return "lN[" + "label=" + label + ", " + "icon=" + icon + ", " + "channel=" + channel + ", " + "value=" + value + "]"; }

}
