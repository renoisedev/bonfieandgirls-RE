package ru.bonfiemod.obf;

final class pB {
   final float onsetSeconds;
   static final pB SILENT = new pB(0.0F, 0.0F);
   static final int HZ = 100;
   final float endSeconds;
   static final float FLOOR = (float)Math.pow(10.0, -2.25);

   float at(float seconds) {
      if (Float.isFinite(seconds) && !(seconds <= this.onsetSeconds) && !(seconds >= this.endSeconds)) {
         float var2 = (seconds - this.onsetSeconds) / (this.endSeconds - this.onsetSeconds);
         float var3 = var2 * (1.0F - var2);
         return 64.0F * var3 * var3 * var3;
      } else {
         return 0.0F;
      }
   }

   private pB(float onsetSeconds, float endSeconds) {
      this.onsetSeconds = onsetSecondsx;
      this.endSeconds = endSecondsx;
   }

   static pB fromPcm(float[] samples, int sampleRate, int channels) {
      if (samples.length != 0 && sampleRate > 0 && channels > 0) {
         int var3 = samples.length / channels;
         int var4 = Math.max(1, Math.round(sampleRate * 0.02F));
         int var5 = (int)Math.ceil(var3 * 100.0 / sampleRate) + 26;
         double var6 = 0.0;
         int var8 = 0;
         int var9 = -1;
         int var10 = -1;

         for (int var11 = 1; var11 < var5; var11++) {
            int var12 = (int)Math.round((double)var11 * sampleRate / 100.0);

            for (int var13 = var8; var13 < var12; var13++) {
               var6 += power(samples, var13, var3, channels);
               var6 -= power(samples, var13 - var4, var3, channels);
            }

            var8 = var12;
            if (Math.sqrt(Math.max(0.0, var6 / var4)) > FLOOR) {
               if (var9 < 0) {
                  var9 = var11;
               }

               var10 = var11;
            }
         }

         return var9 < 0 ? SILENT : new pB(var9 / 100.0F, (var10 + 1) / 100.0F);
      } else {
         return SILENT;
      }
   }

   private static double power(float[] samples, int frame, int frames, int channels) {
      if (frame >= 0 && frame < frames) {
         double var4 = 0.0;

         for (int var6 = 0; var6 < channels; var6++) {
            double var7 = samples[frame * channels + var6];
            var4 += var7 * var7;
         }

         return var4 / channels;
      } else {
         return 0.0;
      }
   }
}
