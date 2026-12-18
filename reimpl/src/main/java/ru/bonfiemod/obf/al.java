package ru.bonfiemod.obf;

import java.util.function.Consumer;

final class al {
   final Consumer<byte[]> whenReady;
   final int deadline;
   final int token;

   al(int token, Consumer<byte[]> whenReady, int deadline) {
      this.token = token;
      this.whenReady = whenReady;
      this.deadline = deadline;
   }
}
