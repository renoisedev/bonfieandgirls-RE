package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class iG {
   public final byte id;
   public final String titleKey;
   public final class_1792 icon;
   public iG(byte id, String titleKey, class_1792 icon) { this.id = id; this.titleKey = titleKey; this.icon = icon; }
   public byte id() { return this.id; }
   public String titleKey() { return this.titleKey; }
   public class_1792 icon() { return this.icon; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof iG)) return false; iG o = (iG) other; return id == o.id && java.util.Objects.equals(titleKey, o.titleKey) && java.util.Objects.equals(icon, o.icon); }
   @Override public int hashCode() { return java.util.Objects.hash(id, titleKey, icon); }
   @Override public String toString() { return "iG[" + "id=" + id + ", " + "titleKey=" + titleKey + ", " + "icon=" + icon + "]"; }

}
