package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

final class Gw {
   private final List<GB> beats = new ArrayList<>();
   private final int min;

   Gw cut(int t, GG shot, float side, float b) {
      return this.shot(t, shot, side, b, 0);
   }

   Gw(int min) {
      this.min = minx;
   }

   Gw slowHeartbeat(int t, float power, int step, int dur) {
      this.beats.add(new GB(t, GD.FX, GC.SLOW_HEARTBEAT.name(), power, step, dur));
      return this;
   }

   Gw cut(int t, GG shot, float side) {
      return this.shot(t, shot, side, 0.0F, 0);
   }

   Gw shot(int t, GG shot, float side, float b, int dur) {
      this.beats.add(new GB(t, GD.SHOT, shot.name(), side, b, dur));
      return this;
   }

   int gesture(int t, String clip) {
      this.beats.add(new GB(t, GD.GESTURE, clip, 0.0F, 0.0F, 0));
      return t + GirlEntity.lengthOf(clip);
   }

   Gw fx(int t, GC fx, float a, int dur) {
      this.beats.add(new GB(t, GD.FX, fx.name(), a, 0.0F, dur));
      return this;
   }

   GA act() {
      return new GA(this.min, List.copyOf(this.beats));
   }

   Gw cry(int t, int dur) {
      this.beats.add(new GB(t, GD.FACE, "SAD", 0.0F, 0.0F, dur));
      this.beats.add(new GB(t, GD.CRY, "", 0.0F, 0.0F, dur));
      return this;
   }

   Gw face(int t, String emotion, int dur) {
      this.beats.add(new GB(t, GD.FACE, emotion, 0.0F, 0.0F, dur));
      return this;
   }

   Gw stage(int t, double distance) {
      this.beats.add(new GB(t, GD.STAGE, "", (float)distance, 0.0F, 0));
      return this;
   }

   Gw player(int t, String clip) {
      this.beats.add(new GB(t, GD.PLAYER, clip, 0.0F, 0.0F, 0));
      return this;
   }
}
