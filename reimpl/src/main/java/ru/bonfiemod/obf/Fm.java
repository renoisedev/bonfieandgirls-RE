package ru.bonfiemod.obf;

import ru.bonfiemod.profile.PlayerAction;

public class Fm {
   public final PlayerAction action;
   public final double confidence;
   public Fm(PlayerAction action, double confidence) { this.action = action; this.confidence = confidence; }
   public PlayerAction action() { return this.action; }
   public double confidence() { return this.confidence; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Fm)) return false; Fm o = (Fm) other; return java.util.Objects.equals(action, o.action) && confidence == o.confidence; }
   @Override public int hashCode() { return java.util.Objects.hash(action, confidence); }
   @Override public String toString() { return "Fm[" + "action=" + action + ", " + "confidence=" + confidence + "]"; }

}
