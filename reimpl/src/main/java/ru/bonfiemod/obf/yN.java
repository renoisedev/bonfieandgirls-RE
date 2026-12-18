package ru.bonfiemod.obf;

public class yN {
   public final String action;
   public final String titleKey;
   public final String descriptionKey;
   public final boolean passive;
   public final int cooldownSeconds;
   public yN(String action, String titleKey, String descriptionKey, boolean passive, int cooldownSeconds) { this.action = action; this.titleKey = titleKey; this.descriptionKey = descriptionKey; this.passive = passive; this.cooldownSeconds = cooldownSeconds; }
   public String action() { return this.action; }
   public String titleKey() { return this.titleKey; }
   public String descriptionKey() { return this.descriptionKey; }
   public boolean passive() { return this.passive; }
   public int cooldownSeconds() { return this.cooldownSeconds; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yN)) return false; yN o = (yN) other; return java.util.Objects.equals(action, o.action) && java.util.Objects.equals(titleKey, o.titleKey) && java.util.Objects.equals(descriptionKey, o.descriptionKey) && passive == o.passive && cooldownSeconds == o.cooldownSeconds; }
   @Override public int hashCode() { return java.util.Objects.hash(action, titleKey, descriptionKey, passive, cooldownSeconds); }
   @Override public String toString() { return "yN[" + "action=" + action + ", " + "titleKey=" + titleKey + ", " + "descriptionKey=" + descriptionKey + ", " + "passive=" + passive + ", " + "cooldownSeconds=" + cooldownSeconds + "]"; }

}
