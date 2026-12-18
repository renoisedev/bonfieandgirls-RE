package ru.bonfiemod.obf;

public class gJ {
   public final int total;
   public final int failed;
   public final int code;
   public final String error;
   public final int errorSecondsAgo;
   public final int okSecondsAgo;
   public gJ(int total, int failed, int code, String error, int errorSecondsAgo, int okSecondsAgo) { this.total = total; this.failed = failed; this.code = code; this.error = error; this.errorSecondsAgo = errorSecondsAgo; this.okSecondsAgo = okSecondsAgo; }
   public int total() { return this.total; }
   public int failed() { return this.failed; }
   public int code() { return this.code; }
   public String error() { return this.error; }
   public int errorSecondsAgo() { return this.errorSecondsAgo; }
   public int okSecondsAgo() { return this.okSecondsAgo; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gJ)) return false; gJ o = (gJ) other; return total == o.total && failed == o.failed && code == o.code && java.util.Objects.equals(error, o.error) && errorSecondsAgo == o.errorSecondsAgo && okSecondsAgo == o.okSecondsAgo; }
   @Override public int hashCode() { return java.util.Objects.hash(total, failed, code, error, errorSecondsAgo, okSecondsAgo); }
   @Override public String toString() { return "gJ[" + "total=" + total + ", " + "failed=" + failed + ", " + "code=" + code + ", " + "error=" + error + ", " + "errorSecondsAgo=" + errorSecondsAgo + ", " + "okSecondsAgo=" + okSecondsAgo + "]"; }

   public boolean hasError() {
      return this.errorSecondsAgo >= 0;
   }
}
