package ru.bonfiemod.obf;

class jS {
   public final String titleKey;
   public final int progress;
   public final int goal;
   public final boolean done;
   public jS(String titleKey, int progress, int goal, boolean done) { this.titleKey = titleKey; this.progress = progress; this.goal = goal; this.done = done; }
   public String titleKey() { return this.titleKey; }
   public int progress() { return this.progress; }
   public int goal() { return this.goal; }
   public boolean done() { return this.done; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jS)) return false; jS o = (jS) other; return java.util.Objects.equals(titleKey, o.titleKey) && progress == o.progress && goal == o.goal && done == o.done; }
   @Override public int hashCode() { return java.util.Objects.hash(titleKey, progress, goal, done); }
   @Override public String toString() { return "jS[" + "titleKey=" + titleKey + ", " + "progress=" + progress + ", " + "goal=" + goal + ", " + "done=" + done + "]"; }

   jS(String titleKey, int progress, int goal) {
      this(titleKey, Math.min(progress, goal), goal, progress >= goal);
   }
}
