package ru.bonfiemod.obf;

import java.util.ArrayDeque;

public final class pe {
   private long writtenFrames;
   private double previous;
   private float audiblePulse;
   private double sum;
   private double slow;
   private double fast;
   private final double fastRate;
   private final int channels;
   private final int windowFrames;
   private final ArrayDeque<pd> samples = new ArrayDeque<>();
   private float pulse;
   private double average;
   private int windowCount;
   private final double slowRate;

   public synchronized void append(byte[] pcm) {
      int var2 = 0;

      while (var2 + this.channels * 2 <= pcm.length) {
         double var3 = 0.0;

         for (int var5 = 0; var5 < this.channels; var5++) {
            int var6 = var2 + var5 * 2;
            var3 += (short)(pcm[var6] & 255 | pcm[var6 + 1] << 8);
         }

         var3 /= this.channels * 32768.0;
         this.fast = this.fast + (var3 - this.fast) * this.fastRate;
         this.slow = this.slow + (var3 - this.slow) * this.slowRate;
         double var15 = this.fast - this.slow;
         this.sum += var15 * var15;
         this.writtenFrames++;
         if (++this.windowCount >= this.windowFrames) {
            double var7 = Math.sqrt(this.sum / this.windowCount);
            this.average = this.average == 0.0 ? var7 : this.average * 0.98 + var7 * 0.02;
            double var9 = this.average > 1.0E-5 ? var7 / this.average : 0.0;
            double var11 = this.average > 1.0E-5 ? Math.max(0.0, var7 - this.previous) / this.average : 0.0;
            float var13 = var7 < 2.0E-4 ? 0.0F : (float)Math.max(0.0, Math.min(1.0, (var9 - 1.12) / 1.25 + var11 * 0.35));
            this.pulse = Math.max(var13, this.pulse * 0.88F);
            this.samples.addLast(new pd(this.writtenFrames, this.pulse));
            this.previous = var7;
            this.sum = 0.0;
            this.windowCount = 0;
         }

         var2 += this.channels * 2;
      }
   }

   public pe(float sampleRate, int channels) {
      this.channels = channelsx;
      this.windowFrames = Math.max(1, Math.round(sampleRate / 100.0F));
      this.fastRate = 1.0 - Math.exp(-1130.9733552923256 / sampleRate);
      this.slowRate = 1.0 - Math.exp(-219.9114857512855 / sampleRate);
   }

   public synchronized float level(long playedFrames) {
      while (!this.samples.isEmpty() && this.samples.peekFirst().frame <= playedFrames) {
         this.audiblePulse = this.samples.removeFirst().pulse;
      }

      return this.audiblePulse;
   }
}
