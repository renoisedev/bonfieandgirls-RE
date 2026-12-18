package ru.bonfiemod.obf;

import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4011;
import net.minecraft.class_4071;
import org.slf4j.LoggerFactory;

final class pT implements AutoCloseable {
   final long createdAt;
   int creditFrames;
   final pG font = new pG();
   final pF flow;
   int presentsFrames;
   boolean audioStarted;
   int headFrames;
   boolean loadingTextDrawn;
   int withheldFontFrames;
   pC audio;
   boolean headEnabled;
   final class_4011 reload;
   float presentsAt;
   pR head;
   final class_310 client;
   float duration;
   int loadingTextFrames;
   final class_4071 owner;
   boolean failed;
   final boolean scene;
   boolean closed;
   float creditAt;
   boolean nativeRemoval;

   void render(class_332 context, int width, int height, long reloadCompleteTime) {
      long var6 = class_156.method_658();
      boolean var8 = reloadCompleteTime >= 0L;
      boolean var9 = this.font.prepare(this.client, this.reload, var6);
      float var10 = this.font.alpha(var6);
      this.failed = this.failed | this.reload.method_18364().isCompletedExceptionally();
      if (this.failed && this.audioStarted) {
         this.audio.close();
         this.audioStarted = false;
      }

      if (this.scene && var8 && !this.failed && this.head == null) {
         this.head = new pR();
         this.audio = new pC(this.client);
      }

      boolean var11 = this.audio != null && this.audio.isReady();
      if (var11 && !this.flow.started()) {
         this.duration = Math.max(2.5F, this.audio.durationSeconds());
         this.presentsAt = this.audio.presentsAtSeconds();
         this.creditAt = this.audio.creditAtSeconds();
         this.head.setCues(0.12F, 0.12F + this.audio.laughDurationSeconds(), 0.24F + this.audio.laughDurationSeconds());
      }

      if (this.audioStarted) {
         this.audio.tick(this.flow.wallSeconds(var6));
      }

      float var12 = this.audioStarted ? this.audio.clockSeconds() : this.flow.wallSeconds(var6);
      boolean var13 = this.head != null && this.head.isReady();
      boolean var14 = var13 && var11 && var9;
      pD var15 = this.flow.advance(var6, var8, var14, this.failed, this.nativeRemoval, var12, this.duration);
      if (var15.startIntro()) {
         this.headEnabled = var13;
         if (var11) {
            this.audio.start();
            this.audioStarted = true;
         }
      }

      float var16 = var15.alpha();
      pV.background(context, width, height, (float)(var6 - this.createdAt) / 1000.0F, var16);
      boolean var17 = this.flow.started() && !this.failed;
      if (var17 && this.headEnabled && var16 > 0.0F) {
         try {
            this.head.render(context, width, height, var15.elapsedSeconds(), var16, this.audioStarted ? this.audio.mouthAmount(var15.elapsedSeconds()) : 0.0F);
            this.headFrames++;
         } catch (RuntimeException var21) {
            this.headEnabled = false;
            this.head.close();
            LoggerFactory.getLogger("bonfie/startup").warn("Голова заставки недоступна; титры продолжают загрузку", var21);
         }
      }

      this.loadingTextDrawn = pV.progress(context, this.client, width, height, this.reload.method_18229(), var16, var10);
      if (this.loadingTextDrawn) {
         this.loadingTextFrames++;
      } else if (!var9 && var16 > 0.01F) {
         this.withheldFontFrames++;
      }

      if (var17) {
         float var18 = var15.elapsedSeconds();
         float var19 = pV.smooth((var18 - this.presentsAt) / 0.45F) * pV.smooth((this.creditAt - var18) / 0.35F);
         float var20 = pV.smooth((var18 - this.creditAt) / 0.45F);
         if (pV.title(context, this.client, width, height, "bonfie.startup.presents", "Bonfie and Girls presents", var19 * var16 * var10)) {
            this.presentsFrames++;
         }

         if (pV.title(context, this.client, width, height, "bonfie.startup.credit", "by Dragodast", var20 * var16 * var10)) {
            this.creditFrames++;
         }
      }
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         if (this.audio != null) {
            this.audio.close();
         }

         if (this.head != null) {
            this.head.close();
         }
      }
   }

   pT(class_4071 owner, class_310 client, class_4011 reload, boolean scene) {
      this.createdAt = class_156.method_658();
      this.duration = 8.8F;
      this.presentsAt = 2.3F;
      this.creditAt = 4.9F;
      this.owner = ownerx;
      this.client = clientx;
      this.reload = reloadx;
      this.scene = scenex;
      this.flow = new pF(scenex);
   }
}
