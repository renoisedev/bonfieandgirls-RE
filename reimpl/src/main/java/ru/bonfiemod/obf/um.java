package ru.bonfiemod.obf;

import net.minecraft.class_1792;

public class um {
   public final String action;
   public final String titleKey;
   public final String hintKey;
   public final class_1792 icon;
   public final ul channel;
   public final un trigger;
   public final boolean passive;
   public um(String action, String titleKey, String hintKey, class_1792 icon, ul channel, un trigger, boolean passive) { this.action = action; this.titleKey = titleKey; this.hintKey = hintKey; this.icon = icon; this.channel = channel; this.trigger = trigger; this.passive = passive; }
   public String action() { return this.action; }
   public String titleKey() { return this.titleKey; }
   public String hintKey() { return this.hintKey; }
   public class_1792 icon() { return this.icon; }
   public ul channel() { return this.channel; }
   public un trigger() { return this.trigger; }
   public boolean passive() { return this.passive; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof um)) return false; um o = (um) other; return java.util.Objects.equals(action, o.action) && java.util.Objects.equals(titleKey, o.titleKey) && java.util.Objects.equals(hintKey, o.hintKey) && java.util.Objects.equals(icon, o.icon) && java.util.Objects.equals(channel, o.channel) && java.util.Objects.equals(trigger, o.trigger) && passive == o.passive; }
   @Override public int hashCode() { return java.util.Objects.hash(action, titleKey, hintKey, icon, channel, trigger, passive); }
   @Override public String toString() { return "um[" + "action=" + action + ", " + "titleKey=" + titleKey + ", " + "hintKey=" + hintKey + ", " + "icon=" + icon + ", " + "channel=" + channel + ", " + "trigger=" + trigger + ", " + "passive=" + passive + "]"; }

}
