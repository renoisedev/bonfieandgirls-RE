package ru.bonfiemod.obf;

class uu {
   public final String token;
   public final int at;
   public uu(String token, int at) { this.token = token; this.at = at; }
   public String token() { return this.token; }
   public int at() { return this.at; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uu)) return false; uu o = (uu) other; return java.util.Objects.equals(token, o.token) && at == o.at; }
   @Override public int hashCode() { return java.util.Objects.hash(token, at); }
   @Override public String toString() { return "uu[" + "token=" + token + ", " + "at=" + at + "]"; }

}
