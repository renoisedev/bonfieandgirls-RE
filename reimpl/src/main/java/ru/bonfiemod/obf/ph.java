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
import net.minecraft.class_437;
import ru.bonfiemod.novel.NovelPose;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.iD;
import ru.bonfiemod.obf.iK;
import ru.bonfiemod.obf.iP;
import ru.bonfiemod.obf.pg;
import ru.bonfiemod.obf.pw;

public final class ph {
   static long manualUntil;
   static pg playingMood;
   static final long MOOD_HOLD_MILLIS = 30000L;
   static long nextStateSaveAt;
   static final int CHUNK_SAMPLES = 8192;
   static boolean playbackStateLoaded;
   static long moodHoldUntil;
   static volatile boolean playing;
   static boolean manuallyPaused;
   static volatile int trackIndex;
   static final class_2960[] TRACKS = new class_2960[]{
      new class_2960("bonfie", "sounds/songs/novel_1.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_2.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_3.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_4.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_5.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_6.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_7.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_8.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_9.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_10.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_11.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_12.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_13.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_14.ogg"),
      new class_2960("bonfie", "sounds/songs/novel_15.ogg")
   };
   static final long STATE_SAVE_INTERVAL_MILLIS = 5000L;
   static volatile boolean stopped = true;
   static volatile long trackFrames;
   static Thread thread;
   static SourceDataLine line;
   static pg wantedMood = pg.CALM;
   static final long MANUAL_RESPECT_MILLIS = 120000L;
   static final int[][] MOOD_TRACKS = new int[][]{{0, 6, 8, 13}, {2, 5, 9, 14}, {7, 4, 11, 12}, {3, 1, 10, 11}};
   static int generation;

   static void ensurePlaybackState() {
      if (!playbackStateLoaded) {
         trackIndex = cI.getNovelMusicTrack();
         trackFrames = cI.getNovelMusicPositionFrames();
         playbackStateLoaded = true;
      }
   }

   static void pump(int n) {
        class_310 class_3102 = class_310.method_1551();
        while (ph.alive(n)) {
            class_2960 class_29602 = TRACKS[trackIndex];
            long l = trackFrames;
            boolean bl = l > 0L;
            boolean bl2 = false;
            try (InputStream inputStream = ph.openTrack(class_3102, class_29602);
                 class_4228 class_42282 = new class_4228(inputStream);){
                AudioFormat audioFormat = class_42282.method_19719();
                if (!ph.alive(n)) {
                    return;
                }
                ByteBuffer byteBuffer = ph.skipToPosition(class_42282, l, audioFormat, n);
                if (line == null) {
                    line = AudioSystem.getSourceDataLine(audioFormat);
                    line.open(audioFormat);
                }
                if (playing) {
                    line.start();
                }
                while (ph.alive(n)) {
                    if (!playing) {
                        Thread.sleep(50L);
                        continue;
                    }
                    ByteBuffer byteBuffer2 = byteBuffer == null ? class_42282.method_19720(8192) : byteBuffer;
                    byteBuffer = null;
                    if (byteBuffer2 != null && byteBuffer2.remaining() != 0) {
                        bl2 = true;
                        byte[] byArray = new byte[byteBuffer2.remaining()];
                        byteBuffer2.get(byArray);
                        ph.applyVolume(byArray, class_3102);
                        line.write(byArray, 0, byArray.length);
                        if (!ph.alive(n)) {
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
                System.err.println((String)((Object)("[Bonfie] Музыка новеллы: " + ((Exception)exception))));
                stopped = true;
                return;
            }
            if (!bl2) {
                if (!bl) {
                    return;
                }
                trackFrames = 0L;
                continue;
            }
            trackIndex = (trackIndex + 1) % TRACKS.length;
            trackFrames = 0L;
        }
    }

   static void playIndex(int index) {
      ensurePlaybackState();
      savePlayback(true);
      trackIndex = (index % TRACKS.length + TRACKS.length) % TRACKS.length;
      trackFrames = 0L;
      manuallyPaused = false;
      stop();
      savePlayback(true);
      class_310 var1 = class_310.method_1551();
      if (isNovelScreen(var1.field_1755) && cI.isNovelMusic()) {
         resume();
      }
   }

   public static int trackCount() {
      return TRACKS.length;
   }

   public static void setPose(NovelPose pose) {
      wantedMood = switch (pose) {
         case CUTE, SHY, FLIRT -> pg.TENDER;
         case HAPPY, SURPRISED -> pg.BRIGHT;
         case PASSIONATE, ANGRY -> pg.INTENSE;
         default -> pg.CALM;
      };
   }

   static ByteBuffer skipToPosition(class_4228 stream, long frames, AudioFormat format, int my) throws IOException {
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

   public static void next() {
      ensurePlaybackState();
      manualUntil = System.currentTimeMillis() + 120000L;
      playIndex((trackIndex + 1) % TRACKS.length);
   }

   static InputStream openTrack(class_310 client, class_2960 track) throws IOException {
      return pw.open(client, track);
   }

   static void resume() {
      if (cI.isNovelMusic()) {
         ensurePlaybackState();
         if (!stopped) {
            playing = true;
            SourceDataLine var0 = line;
            if (var0 != null) {
               var0.start();
            }
         } else {
            start();
         }
      }
   }

   public static boolean isPlaying() {
      return playing;
   }

   public static void tick(class_310 client) {
      boolean var1 = isNovelScreen(client.field_1755);
      if (var1 && cI.isNovelMusic()) {
         ensurePlaybackState();
         savePlayback(false);
         if (!manuallyPaused) {
            resume();
         }

         applyMood();
      } else {
         pause();
      }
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

   static boolean alive(int my) {
      return !stopped && my == generation && !Thread.currentThread().isInterrupted();
   }

   public static void toggle() {
      ensurePlaybackState();
      if (playing) {
         manuallyPaused = true;
         pause();
      } else {
         manuallyPaused = false;
         resume();
      }
   }

   static void stop() {
      generation++;
      stopped = true;
      playing = false;
      thread = null;
      closeLine();
   }

   public static void pause() {
      if (playing) {
         savePlayback(true);
      }

      playing = false;
      SourceDataLine var0 = line;
      if (var0 != null) {
         var0.stop();
      }
   }

   ph() {
   }

   static void applyVolume(byte[] data, class_310 client) {
      float var2 = cI.getNovelMusicVolume() / 100.0F * client.field_1690.method_1630(class_3419.field_15250);
      if (!(var2 >= 0.999F)) {
         for (int var3 = 0; var3 + 1 < data.length; var3 += 2) {
            short var4 = (short)(data[var3] & 255 | data[var3 + 1] << 8);
            int var5 = (int)(var4 * var2);
            data[var3] = (byte)(var5 & 0xFF);
            data[var3 + 1] = (byte)(var5 >> 8 & 0xFF);
         }
      }
   }

   public static int trackNumber() {
      ensurePlaybackState();
      return trackIndex + 1;
   }

   static void start() {
      stop();
      stopped = false;
      playing = true;
      int var0 = generation;
      thread = new Thread(() -> pump(var0), "bonfie-novel-music");
      thread.setDaemon(true);
      thread.start();
   }

   static void savePlayback(boolean force) {
      if (playbackStateLoaded) {
         long var1 = System.currentTimeMillis();
         if (force || var1 >= nextStateSaveAt) {
            cI.setNovelMusicPlayback(trackIndex, trackFrames);
            nextStateSaveAt = var1 + 5000L;
         }
      }
   }

   static boolean isNovelScreen(class_437 screen) {
      return screen instanceof iP || screen instanceof iK || screen instanceof iD;
   }

   static void applyMood() {
      long var0 = System.currentTimeMillis();
      if (wantedMood != playingMood) {
         if (var0 >= moodHoldUntil && var0 >= manualUntil) {
            int[] var2 = MOOD_TRACKS[wantedMood.ordinal()];
            int var3 = var2[0] == trackIndex ? var2[1] : var2[0];
            playingMood = wantedMood;
            moodHoldUntil = var0 + 30000L;
            playIndex(var3);
         }
      }
   }
}
