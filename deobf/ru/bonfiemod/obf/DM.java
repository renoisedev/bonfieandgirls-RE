package ru.bonfiemod.obf;

public record DM(int from, int to, int captured) {
   public boolean isCapture() {
      return this.captured >= 0;
   }

   public int code() {
      return this.from * 64 + this.to;
   }
}
