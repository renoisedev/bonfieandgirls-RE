package ru.bonfiemod.obf;

import net.minecraft.class_2561;

class md {
   public final String key;
   public final class_2561 label;
   public final boolean selected;
   public final class_2561 tooltip;
   public final boolean available;
   public final boolean character;
   public final boolean locked;
   public md(String key, class_2561 label, boolean selected, class_2561 tooltip, boolean available, boolean character, boolean locked) { this.key = key; this.label = label; this.selected = selected; this.tooltip = tooltip; this.available = available; this.character = character; this.locked = locked; }
   public String key() { return this.key; }
   public class_2561 label() { return this.label; }
   public boolean selected() { return this.selected; }
   public class_2561 tooltip() { return this.tooltip; }
   public boolean available() { return this.available; }
   public boolean character() { return this.character; }
   public boolean locked() { return this.locked; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof md)) return false; md o = (md) other; return java.util.Objects.equals(key, o.key) && java.util.Objects.equals(label, o.label) && selected == o.selected && java.util.Objects.equals(tooltip, o.tooltip) && available == o.available && character == o.character && locked == o.locked; }
   @Override public int hashCode() { return java.util.Objects.hash(key, label, selected, tooltip, available, character, locked); }
   @Override public String toString() { return "md[" + "key=" + key + ", " + "label=" + label + ", " + "selected=" + selected + ", " + "tooltip=" + tooltip + ", " + "available=" + available + ", " + "character=" + character + ", " + "locked=" + locked + "]"; }

}
