package ru.bonfiemod.obf;

class pW {
   public final qb from;
   public final qb to;
   public final qf fallback;
   public final long deadline;
   public pW(qb from, qb to, qf fallback, long deadline) { this.from = from; this.to = to; this.fallback = fallback; this.deadline = deadline; }
   public qb from() { return this.from; }
   public qb to() { return this.to; }
   public qf fallback() { return this.fallback; }
   public long deadline() { return this.deadline; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pW)) return false; pW o = (pW) other; return java.util.Objects.equals(from, o.from) && java.util.Objects.equals(to, o.to) && java.util.Objects.equals(fallback, o.fallback) && deadline == o.deadline; }
   @Override public int hashCode() { return java.util.Objects.hash(from, to, fallback, deadline); }
   @Override public String toString() { return "pW[" + "from=" + from + ", " + "to=" + to + ", " + "fallback=" + fallback + ", " + "deadline=" + deadline + "]"; }

}
