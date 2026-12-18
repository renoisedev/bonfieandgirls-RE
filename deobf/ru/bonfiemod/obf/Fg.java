package ru.bonfiemod.obf;

public record Fg(int ms, byte type) {
   public boolean partner() {
      return this.type != 0;
   }
}
