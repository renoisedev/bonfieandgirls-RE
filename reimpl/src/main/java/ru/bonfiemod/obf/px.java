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
import java.nio.Buffer;
import net.minecraft.class_1937;
import ru.bonfiemod.obf.HX;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.In;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.pw;

public final class px {
   static final class_2960[] FILES = new class_2960[15];
   static boolean loaded;
   static SourceDataLine line;
   static final int TRACKS = 15;
   static final float[] VOLUME;
   static final long STATE_SAVE_INTERVAL_MILLIS = 5000L;
   static volatile float volume;
   static long nextSaveAt;
   static Thread thread;
   static int generation;
   static volatile int trackIndex;
   static volatile boolean stopped;
   static volatile boolean playing;
   static final int CHUNK_SAMPLES = 8192;
   static volatile long trackFrames;

   static boolean alive(int my) {
      return !stopped && my == generation && !Thread.currentThread().isInterrupted();
   }

   static void resume() {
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

   px() {
   }

   static void stop() {
      generation++;
      stopped = true;
      playing = false;
      thread = null;
      closeLine();
   }

   static void ensureLoaded() {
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

   static void pump(int n) {
        class_310 class_3102 = class_310.method_1551();
        while (px.alive(n)) {
            class_2960 class_29602 = FILES[trackIndex];
            long l = trackFrames;
            boolean bl = l > 0L;
            boolean bl2 = false;
            try (InputStream inputStream = px.open(class_3102, class_29602);
                 class_4228 class_42282 = new class_4228(inputStream);){
                AudioFormat audioFormat = class_42282.method_19719();
                ByteBuffer byteBuffer = px.skip(class_42282, l, audioFormat, n);
                Object object = px.class;
                // MONITORENTER : ru.bonfiemod.obf.px.class
                if (!px.alive(n)) {
                    // MONITOREXIT : object
                    return;
                }
                if (line == null || !line.getFormat().matches(audioFormat)) {
                    px.closeLine();
                    line = AudioSystem.getSourceDataLine(audioFormat);
                    line.open(audioFormat);
                }
                // MONITOREXIT : object
                if (playing) {
                    line.start();
                    if (!playing) {
                        line.stop();
                    }
                }
                while (px.alive(n)) {
                    if (!playing) {
                        Thread.sleep(50L);
                        continue;
                    }
                    object = byteBuffer == null ? class_42282.method_19720(8192) : byteBuffer;
                    byteBuffer = null;
                    if (object != null && ((Buffer)object).remaining() != 0) {
                        bl2 = true;
                        byte[] byArray = new byte[((Buffer)object).remaining()];
                        ((ByteBuffer)object).get(byArray);
                        px.scale(byArray, class_3102);
                        SourceDataLine sourceDataLine = line;
                        if (sourceDataLine == null) {
                            return;
                        }
                        sourceDataLine.write(byArray, 0, byArray.length);
                        if (!px.alive(n)) {
                            return;
                        }
                        trackFrames += (long)(byArray.length / Math.max(1, audioFormat.getFrameSize()));
                        continue;
                    }
                    break;
                }
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            catch (Exception exception) {
                System.err.println((String)((Object)("[Bonfie] Музыка пространства: " + ((Exception)exception))));
                stopped = true;
                playing = false;
                return;
            }
            if (!bl2 && !bl) {
                return;
            }
            if (!bl2) {
                trackFrames = 0L;
                continue;
            }
            trackIndex = (trackIndex + 1) % 15;
            trackFrames = 0L;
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

   static InputStream open(class_310 client, class_2960 track) throws IOException {
      return pw.open(client, track);
   }

   static synchronized void closeLine() {
      SourceDataLine var0 = line;
      line = null;
      if (var0 != null) {
         var0.stop();
         var0.flush();
         var0.close();
      }
   }

   static ByteBuffer skip(class_4228 stream, long frames, AudioFormat format, int my) throws IOException {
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

   static void scale(byte[] data, class_310 client) {
      float var2 = volume * client.field_1690.method_1630(class_3419.field_15253) * client.field_1690.method_1630(class_3419.field_15250);

      for (int var3 = 0; var3 + 1 < data.length; var3 += 2) {
         short var4 = (short)(data[var3] & 255 | data[var3 + 1] << 8);
         int var5 = (int)(var4 * var2);
         data[var3] = (byte)(var5 & 0xFF);
         data[var3 + 1] = (byte)(var5 >> 8 & 0xFF);
      }
   }

   static void save(boolean force) {
      if (loaded) {
         long var1 = System.currentTimeMillis();
         if (force || var1 >= nextSaveAt) {
            cI.setVirtualMusicPlayback(trackIndex, trackFrames);
            nextSaveAt = var1 + 5000L;
         }
      }
   }
}
