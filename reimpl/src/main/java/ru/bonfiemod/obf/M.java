package ru.bonfiemod.obf;

public class M {
   public final String subject;
   public final String body;
   public M(String subject, String body) { this.subject = subject; this.body = body; }
   public String subject() { return this.subject; }
   public String body() { return this.body; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof M)) return false; M o = (M) other; return java.util.Objects.equals(subject, o.subject) && java.util.Objects.equals(body, o.body); }
   @Override public int hashCode() { return java.util.Objects.hash(subject, body); }
   @Override public String toString() { return "M[" + "subject=" + subject + ", " + "body=" + body + "]"; }

}
