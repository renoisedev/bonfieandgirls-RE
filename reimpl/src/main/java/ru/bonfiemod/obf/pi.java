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
import java.nio.Buffer;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.lP;

public final class pi implements AutoCloseable {
   final class_310 client;
   volatile boolean paused;
   volatile boolean closed;
   volatile boolean failed;
   volatile SourceDataLine line;
   final class_2960 track;
   boolean started;
   public static final class_2960 TRACK = new class_2960(
      "bonfie",
      "sounds/voice/welcome_" + (lP.VERSION.replace('.', '_')) + "_ru.ogg"
   );
   final boolean available;
   public static final class_2960 FALLBACK_TRACK = new class_2960("bonfie", "sounds/voice/welcome_3_3_ru.ogg");
   volatile boolean finished;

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

   static void applyVolume(byte[] samples, float gain) {
      if (!(gain >= 0.999F)) {
         for (int var2 = 0; var2 + 1 < samples.length; var2 += 2) {
            short var3 = (short)(samples[var2] & 255 | samples[var2 + 1] << 8);
            int var4 = Math.round(var3 * gain);
            samples[var2] = (byte)var4;
            samples[var2 + 1] = (byte)(var4 >> 8);
         }
      }
   }

   public pi(class_310 client) {
      this.client = client;
      class_3300 var2 = client.method_1478();
      this.track = var2.method_14486(TRACK).isPresent() ? TRACK : FALLBACK_TRACK;
      this.available = var2.method_14486(this.track).isPresent();
   }

   void pump() {
        block39: {
            try (InputStream inputStream = ((class_3298)this.client.method_1478().method_14486(this.track).orElseThrow()).method_14482();
                 class_4228 class_42282 = new class_4228(inputStream);){
                AudioFormat audioFormat = class_42282.method_19719();
                SourceDataLine sourceDataLine = AudioSystem.getSourceDataLine(audioFormat);
                try {
                    Object object = this;
                    synchronized (object) {
                        block38: {
                            if (!this.closed) break block38;
                            return;
                        }
                        sourceDataLine.open(audioFormat, Math.max(4096, (int)(audioFormat.getSampleRate() / 5.0f) * audioFormat.getFrameSize()));
                        this.line = sourceDataLine;
                        if (!this.paused) {
                            sourceDataLine.start();
                        }
                    }
                    while (!this.closed) {
                        if (this.paused) {
                            Thread.sleep(20L);
                            continue;
                        }
                        object = class_42282.method_19720(4096);
                        if (object == null || !((Buffer)object).hasRemaining()) break;
                        byte[] byArray = new byte[((Buffer)object).remaining()];
                        ((ByteBuffer)object).get(byArray);
                        pi.applyVolume(byArray, (float)cI.getIntroductionVolume() / 100.0f * this.client.field_1690.method_1630(class_3419.field_15250));
                        sourceDataLine.write(byArray, 0, byArray.length);
                    }
                    while (!this.closed && sourceDataLine.available() < sourceDataLine.getBufferSize()) {
                        Thread.sleep(20L);
                    }
                    if (!this.closed) {
                        this.finished = true;
                    }
                }
                finally {
                    pi pi2 = this;
                    synchronized (pi2) {
                        if (this.line == sourceDataLine) {
                            this.line = null;
                        }
                        sourceDataLine.close();
                    }
                }
            }
            catch (Exception exception) {
                if (this.closed) break block39;
                this.failed = true;
                System.err.println((String)((Object)("[Bonfie] Не удалось воспроизвести приветствие: " + ((Exception)exception))));
            }
        }
    }
}
