package ru.bonfiemod.obf;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

class q implements ThreadFactory {
   final AtomicInteger n = new AtomicInteger(1);

   @Override
   public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, (String)((Object)("bonfie-ai-" + ((int)this.n.getAndIncrement()))));
        thread.setDaemon(true);
        return thread;
    }
}
