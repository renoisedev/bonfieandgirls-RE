package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class Dt {
   public final String event;
   public final class_2561 arg;
   public Dt(String event, class_2561 arg) { this.event = event; this.arg = arg; }
   public String event() { return this.event; }
   public class_2561 arg() { return this.arg; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Dt)) return false; Dt o = (Dt) other; return java.util.Objects.equals(event, o.event) && java.util.Objects.equals(arg, o.arg); }
   @Override public int hashCode() { return java.util.Objects.hash(event, arg); }
   @Override public String toString() { return "Dt[" + "event=" + event + ", " + "arg=" + arg + "]"; }

   public static final Dt MOVE = new Dt("move", null);

   public static Dt of(String event) {
      return new Dt(event, null);
   }
}
