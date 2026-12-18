package ru.bonfiemod.obf;

import ru.bonfiemod.profile.PlayerAction;

public class Fk {
   public final PlayerAction action;
   public final PlayerAction.Context context;
   public final long day;
   public Fk(PlayerAction action, PlayerAction.Context context, long day) { this.action = action; this.context = context; this.day = day; }
   public PlayerAction action() { return this.action; }
   public PlayerAction.Context context() { return this.context; }
   public long day() { return this.day; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Fk)) return false; Fk o = (Fk) other; return java.util.Objects.equals(action, o.action) && java.util.Objects.equals(context, o.context) && day == o.day; }
   @Override public int hashCode() { return java.util.Objects.hash(action, context, day); }
   @Override public String toString() { return "Fk[" + "action=" + action + ", " + "context=" + context + ", " + "day=" + day + "]"; }

}
