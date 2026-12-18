package ru.bonfiemod.obf;

public record gJ(int total, int failed, int code, String error, int errorSecondsAgo, int okSecondsAgo) {
   public boolean hasError() {
      return this.errorSecondsAgo >= 0;
   }
}
