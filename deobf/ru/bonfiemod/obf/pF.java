package ru.bonfiemod.obf;

public final class pF {
   public static final float MIN_SCENE_SECONDS = 2.5F;
   private final boolean scene;
   private long exitAt;
   public static final long FADE_MS = 350L;
   private long startedAt;
   private long readyAt = -1L;
   private boolean finished;
   public static final long INTRO_DELAY_MS = 2500L;
   private pD frame;
   public static final long ASSET_WAIT_MS = 5000L;
   private float elapsed;

   private static float smooth(float value) {
      return value * value * (3.0F - 2.0F * value);
   }

   public pD advance(long now, boolean resourcesReady, boolean assetsReady, boolean failed, boolean nativeRemoval, float playbackSeconds, float durationSeconds) {
      boolean var9 = false;
      if (resourcesReady && this.readyAt < 0L) {
         this.readyAt = now;
      }

      if (this.scene && !failed && this.startedAt < 0L && resourcesReady && now - this.readyAt >= 2500L && (assetsReady || now - this.readyAt >= 5000L)) {
         this.startedAt = now;
         var9 = true;
      }

      float var10 = Math.max(2.5F, Float.isFinite(durationSeconds) ? durationSeconds : 8.8F);
      if (this.startedAt >= 0L) {
         float var11 = Math.max(0.0F, (float)(now - this.startedAt) / 1000.0F);
         float var12 = Float.isFinite(playbackSeconds) ? Math.max(0.0F, playbackSeconds) : var11;
         this.elapsed = Math.max(this.elapsed, var12);
         if (var11 > var10 + 2.5F) {
            this.elapsed = Math.max(this.elapsed, var10);
         }

         if (this.elapsed >= var10 && var11 >= 2.5F) {
            this.finished = true;
         }
      }

      if (nativeRemoval && (!this.scene || failed || this.finished) && this.exitAt < 0L) {
         this.exitAt = now;
      }

      if (this.exitAt >= 0L) {
         float var13 = Math.max(0.0F, Math.min(1.0F, (float)(now - this.exitAt) / 350.0F));
         this.frame = new pD(var13 >= 1.0F ? pE.DONE : pE.OUTRO, this.elapsed, 1.0F - smooth(var13), var9);
      } else {
         pE var14 = this.startedAt >= 0L ? pE.INTRO : (resourcesReady ? pE.WAITING : pE.LOADING);
         this.frame = new pD(var14, this.elapsed, 1.0F, var9);
      }

      return this.frame;
   }

   public long startedAt() {
      return this.startedAt;
   }

   public pD frame() {
      return this.frame;
   }

   public long readyAt() {
      return this.readyAt;
   }

   public pF(boolean scene) {
      this.startedAt = -1L;
      this.exitAt = -1L;
      this.frame = new pD(pE.LOADING, 0.0F, 1.0F, false);
      this.scene = scenex;
   }

   public float wallSeconds(long now) {
      return this.startedAt < 0L ? 0.0F : Math.max(0.0F, (float)(now - this.startedAt) / 1000.0F);
   }

   public boolean started() {
      return this.startedAt >= 0L;
   }
}
