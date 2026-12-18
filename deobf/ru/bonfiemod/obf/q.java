package ru.bonfiemod.obf;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

class q implements ThreadFactory {
   private final AtomicInteger n = new AtomicInteger(1);

   @Override
   public Thread newThread(Runnable r) {
      Thread var2 = new Thread(r, this.n.getAndIncrement() + "");
      var2.setDaemon(true);
      return var2;
   }
}
