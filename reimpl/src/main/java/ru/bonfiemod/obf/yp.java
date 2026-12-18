package ru.bonfiemod.obf;

class yp {
   public final String[] lines;
   public final int next;
   public final long at;
   public yp(String[] lines, int next, long at) { this.lines = lines; this.next = next; this.at = at; }
   public String[] lines() { return this.lines; }
   public int next() { return this.next; }
   public long at() { return this.at; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yp)) return false; yp o = (yp) other; return java.util.Arrays.equals(lines, o.lines) && next == o.next && at == o.at; }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(lines), next, at); }
   @Override public String toString() { return "yp[" + "lines=" + java.util.Arrays.toString(lines) + ", " + "next=" + next + ", " + "at=" + at + "]"; }

}
