package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_4228;

public final class px {
   private static final class_2960[] FILES = new class_2960[15];
   private static boolean loaded;
   private static SourceDataLine line;
   private static final int TRACKS = 15;
   private static final float[] VOLUME;
   private static final long STATE_SAVE_INTERVAL_MILLIS = 5000L;
   private static volatile float volume;
   private static long nextSaveAt;
   private static Thread thread;
   private static int generation;
   private static volatile int trackIndex;
   private static volatile boolean stopped;
   private static volatile boolean playing;
   private static final int CHUNK_SAMPLES = 8192;
   private static volatile long trackFrames;

   private static boolean alive(int my) {
      return !stopped && my == generation && !Thread.currentThread().isInterrupted();
   }

   private static void resume() {
      if (!stopped) {
         if (!playing) {
            playing = true;
            SourceDataLine var1 = line;
            if (var1 != null) {
               var1.start();
            }
         }
      } else {
         stop();
         stopped = false;
         playing = true;
         int var0 = generation;
         thread = new Thread(() -> pump(var0), "bonfie-virtual-music");
         thread.setDaemon(true);
         thread.start();
      }
   }

   private px() {
   }

   private static void stop() {
      generation++;
      stopped = true;
      playing = false;
      thread = null;
      closeLine();
   }

   private static void ensureLoaded() {
      if (!loaded) {
         trackIndex = Math.floorMod(cI.getVirtualMusicTrack(), 15);
         trackFrames = cI.getVirtualMusicPositionFrames();
         loaded = true;
      }
   }

   public static void tick(class_310 client) {
      HX var1 = client.field_1687 == null ? null : HY.of(client.field_1687);
      boolean var2 = var1 != null && In.isVirtual(client.field_1687) && var1.settings.on(Ib.MUSIC);
      if (!var2) {
         pause();
      } else {
         volume = VOLUME[Math.min(VOLUME.length - 1, var1.settings.get(Ib.MUSIC_VOLUME))];
         ensureLoaded();
         save(false);
         resume();
      }
   }

   public static void pause() {
      if (playing) {
         save(true);
      }

      playing = false;
      SourceDataLine var0 = line;
      if (var0 != null) {
         var0.stop();
      }
   }

   private static void pump(int my) {
      class_310 var1 = class_310.method_1551();

      while (alive(my)) {
         class_2960 var2 = FILES[trackIndex];
         long var3 = trackFrames;
         boolean var5 = var3 > 0L;
         boolean var6 = false;

         try (InputStream var7 = open(var1, var2)) {
            label205: {
               class_4228 var8 = new class_4228(var7);

               label206: {
                  label207: {
                     label157: {
                        try {
                           AudioFormat var9 = var8.method_19719();
                           ByteBuffer var10 = skip(var8, var3, var9, my);
                           synchronized (px.class) {
                              if (!alive(my)) {
                                 break label206;
                              }

                              if (line == null || !line.getFormat().matches(var9)) {
                                 closeLine();
                                 line = AudioSystem.getSourceDataLine(var9);
                                 line.open(var9);
                              }
                           }

                           if (playing) {
                              line.start();
                              if (!playing) {
                                 line.stop();
                              }
                           }

                           while (alive(my)) {
                              if (!playing) {
                                 Thread.sleep(50L);
                              } else {
                                 ByteBuffer var21 = var10 == null ? var8.method_19720(8192) : var10;
                                 var10 = null;
                                 if (var21 == null || var21.remaining() == 0) {
                                    break;
                                 }

                                 var6 = true;
                                 byte[] var12 = new byte[var21.remaining()];
                                 var21.get(var12);
                                 scale(var12, var1);
                                 SourceDataLine var13 = line;
                                 if (var13 == null) {
                                    break label207;
                                 }

                                 var13.write(var12, 0, var12.length);
                                 if (!alive(my)) {
                                    break label157;
                                 }

                                 trackFrames = trackFrames + var12.length / Math.max(1, var9.getFrameSize());
                              }
                           }
                        } catch (Throwable var17) {
                           try {
                              var8.close();
                           } catch (Throwable var15) {
                              var17.addSuppressed(var15);
                           }

                           throw var17;
                        }

                        var8.close();
                        break label205;
                     }

                     var8.close();
                     return;
                  }

                  var8.close();
                  return;
               }

               var8.close();
               return;
            }
         } catch (InterruptedException var19) {
            return;
         } catch (Exception var20) {
            System.err.println(var20 + "");
            stopped = true;
            playing = false;
            return;
         }

         if (!var6 && !var5) {
            return;
         }

         if (!var6) {
            trackFrames = 0L;
         } else {
            trackIndex = (trackIndex + 1) % 15;
            trackFrames = 0L;
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 15; var0++) {
         FILES[var0] = new class_2960("bonfie", String.format("sounds/virtual/wanderer_%02d.ogg", var0));
      }

      VOLUME = new float[]{0.2F, 0.35F, 0.55F};
      stopped = true;
      volume = 0.35F;
   }

   public static boolean isPlaying() {
      return playing;
   }

   public static int trackCount() {
      return 15;
   }

   private static InputStream open(class_310 client, class_2960 track) throws IOException {
      return pw.open(client, track);
   }

   private static synchronized void closeLine() {
      SourceDataLine var0 = line;
      line = null;
      if (var0 != null) {
         var0.stop();
         var0.flush();
         var0.close();
      }
   }

   private static ByteBuffer skip(class_4228 stream, long frames, AudioFormat format, int my) throws IOException {
      long var5 = Math.max(0L, frames) * Math.max(1, format.getFrameSize());

      while (var5 > 0L && alive(my)) {
         ByteBuffer var7 = stream.method_19720(8192);
         if (var7 == null || var7.remaining() == 0) {
            return null;
         }

         int var8 = (int)Math.min((long)var7.remaining(), var5);
         var7.position(var7.position() + var8);
         var5 -= var8;
         if (var7.remaining() > 0) {
            return var7;
         }
      }

      return null;
   }

   private static void scale(byte[] data, class_310 client) {
      float var2 = volume * client.field_1690.method_1630(class_3419.field_15253) * client.field_1690.method_1630(class_3419.field_15250);

      for (byte var3 = 0; var3 + 1 < data.length; var3 += 2) {
         short var4 = (short)(data[var3] & 255 | data[var3 + 1] << 8);
         int var5 = (int)(var4 * var2);
         data[var3] = (byte)(var5 & 0xFF);
         data[var3 + 1] = (byte)(var5 >> 8 & 0xFF);
      }
   }

   private static void save(boolean force) {
      if (loaded) {
         long var1 = System.currentTimeMillis();
         if (force || var1 >= nextSaveAt) {
            cI.setVirtualMusicPlayback(trackIndex, trackFrames);
            nextSaveAt = var1 + 5000L;
         }
      }
   }
}
