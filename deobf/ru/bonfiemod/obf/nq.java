package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;

final class nq {
   long noteTick;
   final nr chest;
   final no revision;
   float previousBody;
   float previousHead;
   double clock;
   final nr hair;
   final Map<String, float[]> channels = new HashMap<>();
   boolean secondaryReady;
   final Map<String, float[]> noteStart = new HashMap<>();

   float[] follow(String key, float[] target, float[] neutral, float seconds, boolean rotation, float response, float speed) {
      float[] var8 = this.channels.computeIfAbsent(key, unused -> (float[])neutral.clone());
      float[] var9 = new float[3];
      float var10 = (float)(1.0 - Math.exp(-response * seconds));

      for (int var11 = 0; var11 < 3; var11++) {
         float var12 = target[var11] - var8[var11];
         if (rotation) {
            var12 = (float)Math.IEEEremainder(var12, 360.0);
         }

         float var13 = (rotation ? speed : 60.0F) * seconds;
         var9[var11] = var8[var11] + Math.max(-var13, Math.min(var13, var12 * var10));
      }

      this.channels.put(key, var9);
      return var9;
   }

   nq(no revision, double clock) {
      this.noteTick = -1L;
      this.hair = new nr(2.5F, 45.0F);
      this.chest = new nr(1.4F, 30.0F);
      this.revision = revisionx;
      this.clock = clockx;
   }
}
