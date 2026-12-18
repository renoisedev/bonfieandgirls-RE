package ru.bonfiemod.obf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Mixer;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.DataLine.Info;

public final class rn {
   private static final int MIN_PEAK = 1200;
   private volatile boolean live;
   private Thread thread;
   private volatile String deviceName = "";
   private rm session;
   private static final float SAMPLE_RATE = 16000.0F;
   private static final double MIN_RMS = 120.0;
   private static final AudioFormat FORMAT = new AudioFormat(16000.0F, 16, 1, true, false);
   private volatile rl frameListener;
   private static final int MAX_BYTES = 480000;
   public static final int MIN_MILLIS = 350;
   private static final int JOIN_MILLIS = 200;
   private static final int HEADER_BYTES = 44;
   private static final int BITS = 16;
   private long startedAt;
   public static final int MAX_SECONDS = 15;

   public void setDeviceName(String name) {
      this.deviceName = name == null ? "" : name.trim();
   }

   public synchronized boolean isFull() {
      rm var1 = this.session;
      return var1 != null && var1.full;
   }

   public static boolean hasSpeech(byte[] wav) {
      if (wav != null && wav.length > 45) {
         long var1 = 0L;
         int var3 = 0;
         int var4 = 0;

         for (byte var5 = 44; var5 + 1 < wav.length; var5 += 2) {
            short var6 = (short)(wav[var5] & 255 | wav[var5 + 1] << 8);
            var1 += (long)var6 * var6;
            var3 = Math.max(var3, Math.abs((int)var6));
            var4++;
         }

         if (var4 == 0) {
            return false;
         } else {
            double var7 = Math.sqrt((double)var1 / var4);
            return var7 >= 120.0 || var3 >= 1200;
         }
      } else {
         return false;
      }
   }

   public byte[] stop() {
      rm var1;
      Thread var2;
      synchronized (this) {
         var1 = this.session;
         var2 = this.thread;
         this.session = null;
         this.thread = null;
      }

      if (var1 == null) {
         return null;
      } else {
         var1.active = false;
         closeLine(var1.line);
         if (var2 != null) {
            try {
               var2.join(200L);
            } catch (InterruptedException var7) {
               Thread.currentThread().interrupt();
            }
         }

         byte[] var3;
         synchronized (var1) {
            var3 = var1.buffer.toByteArray();
         }

         return var3.length < 11200.0F ? null : wav(var3);
      }
   }

   public synchronized long elapsedMillis() {
      return this.session != null ? System.currentTimeMillis() - this.startedAt : 0L;
   }

   private static void pump(rm s) {
      byte[] var1 = new byte[4096];

      try {
         while (s.active) {
            int var2 = s.line.read(var1, 0, var1.length);
            if (var2 > 0) {
               rl var3 = s.listener;
               if (var3 != null) {
                  byte[] var4 = new byte[var2];
                  System.arraycopy(var1, 0, var4, 0, var2);

                  try {
                     var3.onFrame(var4);
                  } catch (Exception var7) {
                     System.err.println(var7 + "");
                  }
               }

               if (!s.live) {
                  synchronized (s) {
                     int var5 = 480000 - s.buffer.size();
                     if (var2 >= var5) {
                        s.buffer.write(var1, 0, Math.max(0, var5));
                        s.full = true;
                        s.active = false;
                        break;
                     }

                     s.buffer.write(var1, 0, var2);
                  }
               }
            }
         }
      } catch (Exception var9) {
         System.err.println(var9 + "");
         s.active = false;
      }
   }

   public synchronized boolean start() {
      if (this.session != null) {
         return true;
      } else {
         TargetDataLine var1;
         try {
            var1 = this.openLine();
            if (var1 == null) {
               return false;
            }

            var1.open(FORMAT);
            var1.start();
         } catch (Exception var3) {
            System.err.println(var3 + "");
            return false;
         }

         rm var2 = new rm(var1);
         var2.live = this.live;
         var2.listener = this.frameListener;
         this.session = var2;
         this.startedAt = System.currentTimeMillis();
         this.thread = new Thread(() -> pump(var2), "bonfie-mic");
         this.thread.setDaemon(true);
         this.thread.start();
         return true;
      }
   }

   public static byte[] wav(byte[] pcm) {
      byte var1 = 1;
      int var2 = 16000 * var1 * 16 / 8;
      ByteBuffer var3 = ByteBuffer.allocate(44 + pcm.length).order(ByteOrder.LITTLE_ENDIAN);
      var3.put("RIFF".getBytes());
      var3.putInt(36 + pcm.length);
      var3.put("WAVE".getBytes());
      var3.put("fmt ".getBytes());
      var3.putInt(16);
      var3.putShort((short)1);
      var3.putShort(var1);
      var3.putInt(16000);
      var3.putInt(var2);
      var3.putShort((short)(var1 * 16 / 8));
      var3.putShort((short)16);
      var3.put("data".getBytes());
      var3.putInt(pcm.length);
      var3.put(pcm);
      return var3.array();
   }

   public void setLive(boolean value) {
      this.live = value;
   }

   public static List<String> inputDevices() {
      ArrayList var0 = new ArrayList();
      Info var1 = new Info(TargetDataLine.class, FORMAT);

      for (javax.sound.sampled.Mixer.Info var5 : AudioSystem.getMixerInfo()) {
         try {
            if (AudioSystem.getMixer(var5).isLineSupported(var1)) {
               var0.add(var5.getName());
            }
         } catch (Exception var7) {
         }
      }

      return var0;
   }

   private static void closeLine(TargetDataLine line) {
      if (line != null) {
         try {
            line.stop();
            line.close();
         } catch (Exception var2) {
         }
      }
   }

   public void setFrameListener(rl listener) {
      this.frameListener = listener;
   }

   public synchronized boolean isRunning() {
      return this.session != null;
   }

   private TargetDataLine openLine() throws Exception {
      Info var1 = new Info(TargetDataLine.class, FORMAT);
      String var2 = this.deviceName;
      if (!var2.isEmpty()) {
         for (javax.sound.sampled.Mixer.Info var6 : AudioSystem.getMixerInfo()) {
            if (var6.getName().equals(var2)) {
               Mixer var7 = AudioSystem.getMixer(var6);
               if (var7.isLineSupported(var1)) {
                  return (TargetDataLine)var7.getLine(var1);
               }
            }
         }
      }

      return !AudioSystem.isLineSupported(var1) ? null : (TargetDataLine)AudioSystem.getLine(var1);
   }
}
