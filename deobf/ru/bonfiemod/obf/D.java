package ru.bonfiemod.obf;

public record D(int total, int failed, String lastError, int lastErrorCode, long lastErrorAt, long lastOkAt) {
   public boolean hasError() {
      return this.lastErrorAt > 0L;
   }

   public boolean isRateLimited() {
      return this.lastErrorCode == 429;
   }
}
