package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class eK {
   public final class_2561 label;
   public final Runnable action;
   public eK(class_2561 label, Runnable action) { this.label = label; this.action = action; }
   public class_2561 label() { return this.label; }
   public Runnable action() { return this.action; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eK)) return false; eK o = (eK) other; return java.util.Objects.equals(label, o.label) && java.util.Objects.equals(action, o.action); }
   @Override public int hashCode() { return java.util.Objects.hash(label, action); }
   @Override public String toString() { return "eK[" + "label=" + label + ", " + "action=" + action + "]"; }

}
