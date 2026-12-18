package ru.bonfiemod.obf;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import javax.sound.sampled.SourceDataLine;

final class ru {
   SourceDataLine line;
   volatile long lastFrame;
   Thread thread;
   final BlockingQueue<byte[]> queue = new ArrayBlockingQueue<>(8);
   volatile boolean alive = true;

   private ru() {
      this.lastFrame = System.currentTimeMillis();
   }
}
