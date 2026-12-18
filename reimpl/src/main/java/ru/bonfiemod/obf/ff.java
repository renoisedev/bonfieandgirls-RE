package ru.bonfiemod.obf;

class ff {
   public final String labelKey;
   public final String hotkey;
   public final fn help;
   public final boolean enabled;
   public final Runnable run;
   public ff(String labelKey, String hotkey, fn help, boolean enabled, Runnable run) { this.labelKey = labelKey; this.hotkey = hotkey; this.help = help; this.enabled = enabled; this.run = run; }
   public String labelKey() { return this.labelKey; }
   public String hotkey() { return this.hotkey; }
   public fn help() { return this.help; }
   public boolean enabled() { return this.enabled; }
   public Runnable run() { return this.run; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ff)) return false; ff o = (ff) other; return java.util.Objects.equals(labelKey, o.labelKey) && java.util.Objects.equals(hotkey, o.hotkey) && java.util.Objects.equals(help, o.help) && enabled == o.enabled && java.util.Objects.equals(run, o.run); }
   @Override public int hashCode() { return java.util.Objects.hash(labelKey, hotkey, help, enabled, run); }
   @Override public String toString() { return "ff[" + "labelKey=" + labelKey + ", " + "hotkey=" + hotkey + ", " + "help=" + help + ", " + "enabled=" + enabled + ", " + "run=" + run + "]"; }

}
