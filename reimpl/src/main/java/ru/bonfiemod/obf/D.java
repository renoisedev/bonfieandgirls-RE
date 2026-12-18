package ru.bonfiemod.obf;

public class D {
   public final int total;
   public final int failed;
   public final String lastError;
   public final int lastErrorCode;
   public final long lastErrorAt;
   public final long lastOkAt;
   public D(int total, int failed, String lastError, int lastErrorCode, long lastErrorAt, long lastOkAt) { this.total = total; this.failed = failed; this.lastError = lastError; this.lastErrorCode = lastErrorCode; this.lastErrorAt = lastErrorAt; this.lastOkAt = lastOkAt; }
   public int total() { return this.total; }
   public int failed() { return this.failed; }
   public String lastError() { return this.lastError; }
   public int lastErrorCode() { return this.lastErrorCode; }
   public long lastErrorAt() { return this.lastErrorAt; }
   public long lastOkAt() { return this.lastOkAt; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof D)) return false; D o = (D) other; return total == o.total && failed == o.failed && java.util.Objects.equals(lastError, o.lastError) && lastErrorCode == o.lastErrorCode && lastErrorAt == o.lastErrorAt && lastOkAt == o.lastOkAt; }
   @Override public int hashCode() { return java.util.Objects.hash(total, failed, lastError, lastErrorCode, lastErrorAt, lastOkAt); }
   @Override public String toString() { return "D[" + "total=" + total + ", " + "failed=" + failed + ", " + "lastError=" + lastError + ", " + "lastErrorCode=" + lastErrorCode + ", " + "lastErrorAt=" + lastErrorAt + ", " + "lastOkAt=" + lastOkAt + "]"; }

   public boolean hasError() {
      return this.lastErrorAt > 0L;
   }

   public boolean isRateLimited() {
      return this.lastErrorCode == 429;
   }
}
