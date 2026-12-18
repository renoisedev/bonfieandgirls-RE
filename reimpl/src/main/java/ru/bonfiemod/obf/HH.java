package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public class HH {
   public final String id;
   public final int days;
   public final int lines;
   public final int recalls;
   public final boolean prophecy;
   public HH(String id, int days, int lines, int recalls, boolean prophecy) { this.id = id; this.days = days; this.lines = lines; this.recalls = recalls; this.prophecy = prophecy; }
   public String id() { return this.id; }
   public int days() { return this.days; }
   public int lines() { return this.lines; }
   public int recalls() { return this.recalls; }
   public boolean prophecy() { return this.prophecy; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof HH)) return false; HH o = (HH) other; return java.util.Objects.equals(id, o.id) && days == o.days && lines == o.lines && recalls == o.recalls && prophecy == o.prophecy; }
   @Override public int hashCode() { return java.util.Objects.hash(id, days, lines, recalls, prophecy); }
   @Override public String toString() { return "HH[" + "id=" + id + ", " + "days=" + days + ", " + "lines=" + lines + ", " + "recalls=" + recalls + ", " + "prophecy=" + prophecy + "]"; }

   public static final int CHOICES = 3;

   public String choiceKey(int n) {
        return ("bonfie.survival." + ((String)this.id) + ".choice." + ((int)n));
    }

   public String titleKey() {
      return "bonfie.survival." + (this.id) + ".title";
   }

   public String questionKey() {
      return "bonfie.survival." + (this.id) + ".question";
   }

   public String resultKey(int n) {
        return ("bonfie.survival." + ((String)this.id) + ".result." + ((int)n));
    }

   public String reactionKey(String string) {
        return ("bonfie.survival." + ((String)this.id) + ".reaction." + (string));
    }

   public String lineKey(int n) {
        return ("bonfie.survival." + ((String)this.id) + ".line." + ((int)n));
    }
}
