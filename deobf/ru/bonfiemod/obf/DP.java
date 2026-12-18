package ru.bonfiemod.obf;

public record DP(int from, int to, boolean capture) {
   public int code() {
      return this.from * 64 + this.to;
   }
}
