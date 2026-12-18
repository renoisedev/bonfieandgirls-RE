package ru.bonfiemod.obf;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3419;
import net.minecraft.class_4228;
import java.io.OutputStream;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.pA;
import ru.bonfiemod.obf.pB;
import ru.bonfiemod.obf.pz;

public final class pC implements AutoCloseable {
   static final int CHANNELS = 2;
   static final AudioFormat FORMAT = new AudioFormat(48000.0F, 16, 2, true, false);
   volatile boolean failed;
   volatile boolean closed;
   float laughDuration;
   volatile SourceDataLine line;
   volatile float fallbackTime;
   volatile boolean started;
   volatile pB laughEnvelope;
   float presentsAt;
   volatile float volume;
   static final int RATE = 48000;
   final class_310 client;
   volatile boolean ready;
   float creditAt;
   volatile List<pA> cues = List.of();
   float duration;

   pz read(String name) throws Exception {
      Optional<net.minecraft.class_3298> var2 = this.client
         .method_1478()
         .method_14486(
            new class_2960("bonfie", "sounds/intro/" + (name) + ".ogg")
         );
      return !var2.isEmpty() && !this.closed ? decode(((class_3298)var2.get()).method_14482(), () -> this.closed) : null;
   }

   public boolean isReady() {
      return this.ready;
   }

   @Override
   public synchronized void close() {
      this.closed = true;
      SourceDataLine var1 = this.line;
      this.line = null;
      if (var1 != null) {
         var1.stop();
         var1.flush();
         var1.close();
      }
   }

   public float presentsAtSeconds() {
      return this.presentsAt;
   }

   public float durationSeconds() {
      return this.duration;
   }

   public void stop() {
      this.close();
   }

   static float sample(byte[] pcm, int at, boolean bigEndian) {
      int var3 = pcm[at + (bigEndian ? 1 : 0)] & 255;
      byte var4 = pcm[at + (bigEndian ? 0 : 1)];
      return (short)(var4 << 8 | var3) / 32768.0F;
   }

   public void tick(float elapsedSeconds) {
      this.fallbackTime = Math.max(0.0F, elapsedSeconds);
      this.volume = this.client.field_1690.method_1630(class_3419.field_15250) * cI.getIntroductionVolume() / 100.0F;
   }

   public pC(class_310 client) {
      this.laughEnvelope = pB.SILENT;
      this.duration = 8.8F;
      this.presentsAt = 2.3F;
      this.creditAt = 4.9F;
      this.laughDuration = 1.25F;
      this.client = client;
      Thread var2 = new Thread(this::load, "bonfie-startup-audio-load");
      var2.setDaemon(true);
      var2.setPriority(2);
      var2.start();
   }

   public void start() {
      if (this.ready && !this.started && !this.closed) {
         this.started = true;
         this.tick(0.0F);
         if (this.cues.isEmpty()) {
            this.failed = true;
         } else {
            Thread var1 = new Thread(this::pump, "bonfie-startup-audio-play");
            var1.setDaemon(true);
            var1.start();
         }
      }
   }

   public float mouthAmount(float playedSeconds) {
      return this.laughEnvelope.at(playedSeconds - 0.12F);
   }

   static void add(List<pA> mix, pz clip, float at, float gain) {
      if (clip != null) {
         mix.add(new pA(clip, Math.round(at * 48000.0F), gain));
      }
   }

   void pump() {
        SourceDataLine sourceDataLine = null;
        try {
            sourceDataLine = AudioSystem.getSourceDataLine(FORMAT);
            pC pC2 = this;
            synchronized (pC2) {
                block30: {
                    if (!this.closed) break block30;
                    sourceDataLine.close();
                    return;
                }
                sourceDataLine.open(FORMAT, 8192);
                this.line = sourceDataLine;
                sourceDataLine.start();
            }
            int n = Math.round(this.duration * 48000.0f);
            byte[] byArray = new byte[4096];
            for (int i = 0; i < n && !this.closed; i += 1024) {
                int n2 = Math.min(1024, n - i);
                float f = this.volume;
                for (int j = 0; j < n2; ++j) {
                    float f2 = (float)(i + j) / 48000.0f;
                    float f3 = Math.min(1.0f, f2 / 0.12f) * Math.min(1.0f, Math.max(0.0f, (this.duration - f2) / 0.65f));
                    for (int k = 0; k < 2; ++k) {
                        float f4 = 0.0f;
                        for (pA pA2 : this.cues) {
                            int n3 = (i + j - pA2.firstFrame()) * 2 + k;
                            if (n3 < 0 || n3 >= pA2.clip().samples().length) continue;
                            f4 += pA2.clip().samples()[n3] * pA2.gain();
                        }
                        int n4 = Math.round(Math.max(-0.98f, Math.min(0.98f, f4 * f * f3)) * 32767.0f);
                        int n5 = (j * 2 + k) * 2;
                        byArray[n5] = (byte)n4;
                        byArray[n5 + 1] = (byte)(n4 >> 8);
                    }
                }
                sourceDataLine.write(byArray, 0, n2 * 2 * 2);
            }
            while (!this.closed && sourceDataLine.available() < sourceDataLine.getBufferSize()) {
                Thread.sleep(10L);
            }
        }
        catch (Exception exception) {
            if (!this.closed) {
                this.failed = true;
                System.err.println((String)((Object)("[Bonfie] Не удалось воспроизвести звук интро: " + ((Exception)exception))));
            }
        }
        finally {
            pC pC3 = this;
            synchronized (pC3) {
                if (this.line == sourceDataLine) {
                    this.line = null;
                }
                if (sourceDataLine != null) {
                    sourceDataLine.close();
                }
            }
        }
    }

   static pz decode(InputStream input, BooleanSupplier cancelled) throws Exception {
      InputStream var4 = input;

      byte[] var2;
      AudioFormat var3;
      try {
         class_4228 var5 = new class_4228(input);

         try (ByteArrayOutputStream var6 = new ByteArrayOutputStream()) {
            var3 = var5.method_19719();
            int var7 = (int)var3.getSampleRate() * var3.getFrameSize() * 30;

            while (!cancelled.getAsBoolean() && var6.size() < var7) {
               ByteBuffer var8 = var5.method_19720(4096);
               if (var8 == null || !var8.hasRemaining()) {
                  break;
               }

               byte[] var9 = new byte[Math.min(var8.remaining(), var7 - var6.size())];
               var8.get(var9);
               var6.write(var9);
            }

            var2 = var6.toByteArray();
         } catch (Throwable var21) {
            try {
               var5.close();
            } catch (Throwable var18) {
               var21.addSuppressed(var18);
            }

            throw var21;
         }

         var5.close();
      } catch (Throwable var22) {
         if (input != null) {
            try {
               var4.close();
            } catch (Throwable var17) {
               var22.addSuppressed(var17);
            }
         }

         throw var22;
      }

      if (input != null) {
         input.close();
      }

      if (!cancelled.getAsBoolean() && var2.length != 0 && var3.getSampleSizeInBits() == 16 && var3.getChannels() >= 1 && var3.getChannels() <= 2) {
         int var23 = var2.length / var3.getFrameSize();
         int var24 = Math.max(1, (int)Math.round(var23 * 48000.0 / var3.getSampleRate()));
         float[] var25 = new float[var24 * 2];

         for (int var26 = 0; var26 < var24; var26++) {
            double var27 = (double)var26 * var3.getSampleRate() / 48000.0;
            int var10 = Math.min(var23 - 1, (int)var27);
            int var11 = Math.min(var23 - 1, var10 + 1);
            float var12 = (float)(var27 - var10);

            for (int var13 = 0; var13 < 2; var13++) {
               int var14 = Math.min(var13, var3.getChannels() - 1);
               float var15 = sample(var2, var10 * var3.getFrameSize() + var14 * 2, var3.isBigEndian());
               float var16 = sample(var2, var11 * var3.getFrameSize() + var14 * 2, var3.isBigEndian());
               var25[var26 * 2 + var13] = var15 + (var16 - var15) * var12;
            }
         }

         return new pz(var25);
      } else {
         return null;
      }
   }

   public float creditAtSeconds() {
      return this.creditAt;
   }

   public float clockSeconds() {
      SourceDataLine var1 = this.line;
      if (!this.failed && var1 != null && var1.isOpen()) {
         float var2 = (float)var1.getLongFramePosition() / 48000.0F;
         if (this.fallbackTime - var2 < 0.75F) {
            return var2;
         }
      }

      return this.fallbackTime;
   }

   public float laughDurationSeconds() {
      return this.laughDuration;
   }

   void load() {
        try {
            pz pz2 = this.readSafe("startup_bed");
            pz pz3 = this.readSafe("startup_laugh");
            pz pz4 = this.readSafe("startup_presents_chime");
            pz pz5 = this.readSafe("startup_credit_chime");
            pz pz6 = this.readSafe("startup_presents_ru");
            pz pz7 = this.readSafe("startup_credit_ru");
            if (pz3 != null) {
                this.laughDuration = pz3.seconds();
                this.laughEnvelope = pB.fromPcm(pz3.samples(), 48000, 2);
            }
            this.presentsAt = Math.max(2.3f, 0.12f + this.laughDuration + 0.5f);
            this.creditAt = Math.max(this.presentsAt + 2.6f, this.presentsAt + (pz6 == null ? 0.0f : pz6.seconds()) + 0.4f);
            this.duration = Math.max(8.8f, this.creditAt + (pz7 == null ? 1.6f : pz7.seconds()) + 1.5f);
            ArrayList<pA> arrayList = new ArrayList<pA>();
            pC.add(arrayList, pz2, 0.0f, 0.55f);
            pC.add(arrayList, pz3, 0.12f, 0.85f);
            pC.add(arrayList, pz4, this.presentsAt, 0.65f);
            pC.add(arrayList, pz5, this.creditAt, 0.65f);
            pC.add(arrayList, pz6, this.presentsAt, 1.0f);
            pC.add(arrayList, pz7, this.creditAt, 1.0f);
            this.cues = List.copyOf(arrayList);
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Звуковой фон интро недоступен: " + ((Exception)exception))));
        }
        finally {
            this.ready = true;
        }
    }

   pz readSafe(String string) {
        try {
            return this.read(string);
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не прочитан звуковой фрагмент интро " + ((String)string) + ": " + ((Exception)exception))));
            return null;
        }
    }
}
