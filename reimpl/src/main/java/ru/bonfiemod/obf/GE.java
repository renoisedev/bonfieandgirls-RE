package ru.bonfiemod.obf;

import java.util.List;

public class GE {
   public final List<GA> acts;
   public final List<String> lines;
   public final String titleKey;
   public final String captionKey;
   public final int accent;
   public final double stand;
   public final List<Boolean> memory;
   public final boolean dying;
   public GE(List<GA> acts, List<String> lines, String titleKey, String captionKey, int accent, double stand, List<Boolean> memory, boolean dying) { this.acts = acts; this.lines = lines; this.titleKey = titleKey; this.captionKey = captionKey; this.accent = accent; this.stand = stand; this.memory = memory; this.dying = dying; }
   public List<GA> acts() { return this.acts; }
   public List<String> lines() { return this.lines; }
   public String titleKey() { return this.titleKey; }
   public String captionKey() { return this.captionKey; }
   public int accent() { return this.accent; }
   public double stand() { return this.stand; }
   public List<Boolean> memory() { return this.memory; }
   public boolean dying() { return this.dying; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof GE)) return false; GE o = (GE) other; return java.util.Objects.equals(acts, o.acts) && java.util.Objects.equals(lines, o.lines) && java.util.Objects.equals(titleKey, o.titleKey) && java.util.Objects.equals(captionKey, o.captionKey) && accent == o.accent && stand == o.stand && java.util.Objects.equals(memory, o.memory) && dying == o.dying; }
   @Override public int hashCode() { return java.util.Objects.hash(acts, lines, titleKey, captionKey, accent, stand, memory, dying); }
   @Override public String toString() { return "GE[" + "acts=" + acts + ", " + "lines=" + lines + ", " + "titleKey=" + titleKey + ", " + "captionKey=" + captionKey + ", " + "accent=" + accent + ", " + "stand=" + stand + ", " + "memory=" + memory + ", " + "dying=" + dying + "]"; }

   public boolean memory(int act) {
      return this.memory.get(act);
   }

   public int spokenIndex(int act) {
      int var2 = 0;

      for (int var3 = 0; var3 <= act && var3 < this.lines.size(); var3++) {
         if (this.lines.get(var3) != null) {
            var2++;
         }
      }

      return var2;
   }

   public int spoken() {
      int var1 = 0;

      for (String var3 : this.lines) {
         if (var3 != null) {
            var1++;
         }
      }

      return var1;
   }

   public String line(int act) {
      return this.lines.get(act);
   }

   public boolean lastSpoken(int act) {
      if (this.lines.get(act) == null) {
         return false;
      } else {
         for (int var2 = act + 1; var2 < this.lines.size(); var2++) {
            if (this.lines.get(var2) != null) {
               return false;
            }
         }

         return true;
      }
   }
}
