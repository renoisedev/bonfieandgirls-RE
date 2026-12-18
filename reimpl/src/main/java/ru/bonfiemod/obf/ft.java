package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class ft {
   public final boolean ok;
   public final String id;
   public final class_2561 message;
   public ft(boolean ok, String id, class_2561 message) { this.ok = ok; this.id = id; this.message = message; }
   public boolean ok() { return this.ok; }
   public String id() { return this.id; }
   public class_2561 message() { return this.message; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ft)) return false; ft o = (ft) other; return ok == o.ok && java.util.Objects.equals(id, o.id) && java.util.Objects.equals(message, o.message); }
   @Override public int hashCode() { return java.util.Objects.hash(ok, id, message); }
   @Override public String toString() { return "ft[" + "ok=" + ok + ", " + "id=" + id + ", " + "message=" + message + "]"; }

}
