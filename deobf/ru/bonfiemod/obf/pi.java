package ru.bonfiemod.obf;

import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.ByteBuffer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_3419;
import net.minecraft.class_4228;

public final class pi implements AutoCloseable {
   private final class_310 client;
   private volatile boolean paused;
   private volatile boolean closed;
   private volatile boolean failed;
   private volatile SourceDataLine line;
   private final class_2960 track;
   private boolean started;
   public static final class_2960 TRACK = new class_2960(
      "bonfie",
      StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","sounds/voice/welcome_","_ru.ogg">(
         lP.VERSION.replace('.', '_')
      )
   );
   private final boolean available;
   public static final class_2960 FALLBACK_TRACK = new class_2960("bonfie", "sounds/voice/welcome_3_3_ru.ogg");
   private volatile boolean finished;

   public boolean isPaused() {
      return this.paused;
   }

   public boolean isFailed() {
      return this.failed;
   }

   public void start() {
      if (!this.started && !this.closed && this.available) {
         this.started = true;
         Thread var1 = new Thread(this::pump, "bonfie-release-narration");
         var1.setDaemon(true);
         var1.start();
      }
   }

   public boolean isAvailable() {
      return this.available;
   }

   public boolean isFinished() {
      return this.finished;
   }

   @Override
   public synchronized void close() {
      this.closed = true;
      if (this.line != null) {
         this.line.stop();
         this.line.flush();
         this.line.close();
         this.line = null;
      }
   }

   public synchronized void togglePause() {
      if (!this.closed && !this.finished && !this.failed) {
         this.paused = !this.paused;
         if (this.line != null) {
            if (this.paused) {
               this.line.stop();
            } else {
               this.line.start();
            }
         }
      }
   }

   private static void applyVolume(byte[] samples, float gain) {
      if (!(gain >= 0.999F)) {
         for (byte var2 = 0; var2 + 1 < samples.length; var2 += 2) {
            short var3 = (short)(samples[var2] & 255 | samples[var2 + 1] << 8);
            int var4 = Math.round(var3 * gain);
            samples[var2] = (byte)var4;
            samples[var2 + 1] = (byte)(var4 >> 8);
         }
      }
   }

   public pi(class_310 client) {
      this.client = clientx;
      class_3300 var2 = clientx.method_1478();
      this.track = var2.method_14486(TRACK).isPresent() ? TRACK : FALLBACK_TRACK;
      this.available = var2.method_14486(this.track).isPresent();
   }

   private void pump() {
      try (InputStream var1 = ((class_3298)this.client.method_1478().method_14486(this.track).orElseThrow()).method_14482()) {
         class_4228 var2;
         label271: {
            var2 = new class_4228(var1);

            try {
               AudioFormat var3 = var2.method_19719();
               SourceDataLine var4 = AudioSystem.getSourceDataLine(var3);

               try {
                  label253: {
                     synchronized (this) {
                        if (this.closed) {
                           break label253;
                        }

                        var4.open(var3, Math.max(4096, (int)(var3.getSampleRate() / 5.0F) * var3.getFrameSize()));
                        this.line = var4;
                        if (!this.paused) {
                           var4.start();
                        }
                     }

                     while (!this.closed) {
                        if (this.paused) {
                           Thread.sleep(20L);
                        } else {
                           ByteBuffer var5 = var2.method_19720(4096);
                           if (var5 == null || !var5.hasRemaining()) {
                              break;
                           }

                           byte[] var6 = new byte[var5.remaining()];
                           var5.get(var6);
                           applyVolume(var6, cI.getIntroductionVolume() / 100.0F * this.client.field_1690.method_1630(class_3419.field_15250));
                           var4.write(var6, 0, var6.length);
                        }
                     }

                     while (!this.closed && var4.available() < var4.getBufferSize()) {
                        Thread.sleep(20L);
                     }

                     if (!this.closed) {
                        this.finished = true;
                     }
                     break label271;
                  }
               } finally {
                  synchronized (this) {
                     if (this.line == var4) {
                        this.line = null;
                     }

                     var4.close();
                  }
               }
            } catch (Throwable var28) {
               try {
                  var2.close();
               } catch (Throwable var24) {
                  var28.addSuppressed(var24);
               }

               throw var28;
            }

            var2.close();
            return;
         }

         var2.close();
         return;
      } catch (Exception var30) {
         if (!this.closed) {
            this.failed = true;
            System.err.println(var30 + "");
         }
      }
   }
}
