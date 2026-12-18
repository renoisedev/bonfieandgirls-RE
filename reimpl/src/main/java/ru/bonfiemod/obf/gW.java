package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class gW {
   public final String action;
   public final String label;
   public final String hint;
   public final class_1792 icon;
   public gW(String action, String label, String hint, class_1792 icon) { this.action = action; this.label = label; this.hint = hint; this.icon = icon; }
   public String action() { return this.action; }
   public String label() { return this.label; }
   public String hint() { return this.hint; }
   public class_1792 icon() { return this.icon; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gW)) return false; gW o = (gW) other; return java.util.Objects.equals(action, o.action) && java.util.Objects.equals(label, o.label) && java.util.Objects.equals(hint, o.hint) && java.util.Objects.equals(icon, o.icon); }
   @Override public int hashCode() { return java.util.Objects.hash(action, label, hint, icon); }
   @Override public String toString() { return "gW[" + "action=" + action + ", " + "label=" + label + ", " + "hint=" + hint + ", " + "icon=" + icon + "]"; }

}
