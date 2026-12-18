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

public final class pC implements AutoCloseable {
   private static final int CHANNELS = 2;
   private static final AudioFormat FORMAT = new AudioFormat(48000.0F, 16, 2, true, false);
   private volatile boolean failed;
   private volatile boolean closed;
   private float laughDuration;
   private volatile SourceDataLine line;
   private volatile float fallbackTime;
   private volatile boolean started;
   private volatile pB laughEnvelope;
   private float presentsAt;
   private volatile float volume;
   private static final int RATE = 48000;
   private final class_310 client;
   private volatile boolean ready;
   private float creditAt;
   private volatile List<pA> cues = List.of();
   private float duration;

   private pz read(String name) throws Exception {
      Optional var2 = this.client
         .method_1478()
         .method_14486(
            new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","sounds/intro/",".ogg">(name))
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

   private static float sample(byte[] pcm, int at, boolean bigEndian) {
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
      this.client = clientx;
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

   private static void add(List<pA> mix, pz clip, float at, float gain) {
      if (clip != null) {
         mix.add(new pA(clip, Math.round(at * 48000.0F), gain));
      }
   }

   private void pump() {
      SourceDataLine var1 = null;

      try {
         var1 = AudioSystem.getSourceDataLine(FORMAT);
         synchronized (this) {
            if (this.closed) {
               var1.close();
               return;
            }

            var1.open(FORMAT, 8192);
            this.line = var1;
            var1.start();
         }

         int var2 = Math.round(this.duration * 48000.0F);
         byte[] var3 = new byte[4096];

         for (short var4 = 0; var4 < var2 && !this.closed; var4 += 1024) {
            int var5 = Math.min(1024, var2 - var4);
            float var6 = this.volume;

            for (int var7 = 0; var7 < var5; var7++) {
               float var8 = (var4 + var7) / 48000.0F;
               float var9 = Math.min(1.0F, var8 / 0.12F) * Math.min(1.0F, Math.max(0.0F, (this.duration - var8) / 0.65F));

               for (int var10 = 0; var10 < 2; var10++) {
                  float var11 = 0.0F;

                  for (pA var13 : this.cues) {
                     int var14 = (var4 + var7 - var13.firstFrame()) * 2 + var10;
                     if (var14 >= 0 && var14 < var13.clip().samples().length) {
                        var11 += var13.clip().samples()[var14] * var13.gain();
                     }
                  }

                  int var31 = Math.round(Math.max(-0.98F, Math.min(0.98F, var11 * var6 * var9)) * 32767.0F);
                  int var32 = (var7 * 2 + var10) * 2;
                  var3[var32] = (byte)var31;
                  var3[var32 + 1] = (byte)(var31 >> 8);
               }
            }

            var1.write(var3, 0, var5 * 2 * 2);
         }

         while (!this.closed && var1.available() < var1.getBufferSize()) {
            Thread.sleep(10L);
         }
      } catch (Exception var29) {
         if (!this.closed) {
            this.failed = true;
            System.err.println(var29 + "");
         }
      } finally {
         synchronized (this) {
            if (this.line == var1) {
               this.line = null;
            }

            if (var1 != null) {
               var1.close();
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

   private void load() {
      try {
         pz var1 = this.readSafe("startup_bed");
         pz var2 = this.readSafe("startup_laugh");
         pz var3 = this.readSafe("startup_presents_chime");
         pz var4 = this.readSafe("startup_credit_chime");
         pz var5 = this.readSafe("startup_presents_ru");
         pz var6 = this.readSafe("startup_credit_ru");
         if (var2 != null) {
            this.laughDuration = var2.seconds();
            this.laughEnvelope = pB.fromPcm(var2.samples(), 48000, 2);
         }

         this.presentsAt = Math.max(2.3F, 0.12F + this.laughDuration + 0.5F);
         this.creditAt = Math.max(this.presentsAt + 2.6F, this.presentsAt + (var5 == null ? 0.0F : var5.seconds()) + 0.4F);
         this.duration = Math.max(8.8F, this.creditAt + (var6 == null ? 1.6F : var6.seconds()) + 1.5F);
         ArrayList var7 = new ArrayList();
         add(var7, var1, 0.0F, 0.55F);
         add(var7, var2, 0.12F, 0.85F);
         add(var7, var3, this.presentsAt, 0.65F);
         add(var7, var4, this.creditAt, 0.65F);
         add(var7, var5, this.presentsAt, 1.0F);
         add(var7, var6, this.creditAt, 1.0F);
         this.cues = List.copyOf(var7);
      } catch (Exception var11) {
         System.err.println(var11 + "");
      } finally {
         this.ready = true;
      }
   }

   private pz readSafe(String name) {
      try {
         return this.read((String)name);
      } catch (Exception var3) {
         System.err.println(name + var3);
         return null;
      }
   }
}
