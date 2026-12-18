package ru.bonfiemod.obf;

import java.util.ArrayDeque;

public final class nV {
   private final ArrayDeque<Long> moteExpires;
   private int breathThisTick;
   private long tick;
   private final ArrayDeque<Long> breathExpires = new ArrayDeque<>();

   public nV() {
      this.moteExpires = new ArrayDeque<>();
      this.tick = Long.MIN_VALUE;
   }

   public boolean take(long now, boolean breath) {
      if (now < this.tick) {
         this.breathExpires.clear();
         this.moteExpires.clear();
      }

      if (now != this.tick) {
         this.tick = now;
         this.breathThisTick = 0;
      }

      while (!this.breathExpires.isEmpty() && this.breathExpires.peekFirst() <= now) {
         this.breathExpires.removeFirst();
      }

      while (!this.moteExpires.isEmpty() && this.moteExpires.peekFirst() <= now) {
         this.moteExpires.removeFirst();
      }

      if (breath) {
         if (this.breathThisTick >= 12 || this.breathExpires.size() >= 256) {
            return false;
         }

         this.breathThisTick++;
         this.breathExpires.addLast(now + 24L);
      } else {
         if (this.moteExpires.size() >= 48) {
            return false;
         }

         this.moteExpires.addLast(now + 22L);
      }

      return true;
   }
}
