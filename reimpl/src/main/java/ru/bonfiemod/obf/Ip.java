package ru.bonfiemod.obf;

public class Ip {
   public final long pos;
   public final String ore;
   public final long due;
   public Ip(long pos, String ore, long due) { this.pos = pos; this.ore = ore; this.due = due; }
   public long pos() { return this.pos; }
   public String ore() { return this.ore; }
   public long due() { return this.due; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ip)) return false; Ip o = (Ip) other; return pos == o.pos && java.util.Objects.equals(ore, o.ore) && due == o.due; }
   @Override public int hashCode() { return java.util.Objects.hash(pos, ore, due); }
   @Override public String toString() { return "Ip[" + "pos=" + pos + ", " + "ore=" + ore + ", " + "due=" + due + "]"; }

}
