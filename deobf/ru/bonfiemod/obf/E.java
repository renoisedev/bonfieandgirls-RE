package ru.bonfiemod.obf;

import java.util.concurrent.atomic.AtomicInteger;

final class E {
   volatile long lastErrorAt;
   final AtomicInteger failed;
   final AtomicInteger total = new AtomicInteger();
   volatile long lastOkAt;
   volatile int lastErrorCode;
   volatile String lastError;

   private E() {
      this.failed = new AtomicInteger();
      this.lastError = "";
   }
}
