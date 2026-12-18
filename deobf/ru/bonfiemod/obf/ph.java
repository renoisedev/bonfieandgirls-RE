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

public final class ph {
   private static long manualUntil;
   private static pg playingMood;
   private static final long MOOD_HOLD_MILLIS = 30000L;
   private static long nextStateSaveAt;
   private static final int CHUNK_SAMPLES = 8192;
   private static boolean playbackStateLoaded;
   private static long moodHoldUntil;
   private static volatile boolean playing;
   private static boolean manuallyPaused;
   private static volatile int trackIndex;
   private static final class_2960[] TRACKS = new class_2960[]{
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
   private static final long STATE_SAVE_INTERVAL_MILLIS = 5000L;
   private static volatile boolean stopped = true;
   private static volatile long trackFrames;
   private static Thread thread;
   private static SourceDataLine line;
   private static pg wantedMood = pg.CALM;
   private static final long MANUAL_RESPECT_MILLIS = 120000L;
   private static final int[][] MOOD_TRACKS = new int[][]{{0, 6, 8, 13}, {2, 5, 9, 14}, {7, 4, 11, 12}, {3, 1, 10, 11}};
   private static int generation;

   private static void ensurePlaybackState() {
      if (!playbackStateLoaded) {
         trackIndex = cI.getNovelMusicTrack();
         trackFrames = cI.getNovelMusicPositionFrames();
         playbackStateLoaded = true;
      }
   }

   private static void pump(int my) {
      class_310 var1 = class_310.method_1551();

      while (alive(my)) {
         class_2960 var2 = TRACKS[trackIndex];
         long var3 = trackFrames;
         boolean var5 = var3 > 0L;
         boolean var6 = false;

         try (InputStream var7 = openTrack(var1, var2)) {
            label159: {
               class_4228 var8 = new class_4228(var7);

               label160: {
                  label120: {
                     try {
                        AudioFormat var9 = var8.method_19719();
                        if (!alive(my)) {
                           break label160;
                        }

                        ByteBuffer var10 = skipToPosition(var8, var3, var9, my);
                        if (line == null) {
                           line = AudioSystem.getSourceDataLine(var9);
                           line.open(var9);
                        }

                        if (playing) {
                           line.start();
                        }

                        while (alive(my)) {
                           if (!playing) {
                              Thread.sleep(50L);
                           } else {
                              ByteBuffer var11 = var10 == null ? var8.method_19720(8192) : var10;
                              var10 = null;
                              if (var11 == null || var11.remaining() == 0) {
                                 break;
                              }

                              var6 = true;
                              byte[] var12 = new byte[var11.remaining()];
                              var11.get(var12);
                              applyVolume(var12, var1);
                              line.write(var12, 0, var12.length);
                              if (!alive(my)) {
                                 break label120;
                              }

                              trackFrames = trackFrames + var12.length / Math.max(1, var9.getFrameSize());
                           }
                        }
                     } catch (Throwable var15) {
                        try {
                           var8.close();
                        } catch (Throwable var14) {
                           var15.addSuppressed(var14);
                        }

                        throw var15;
                     }

                     var8.close();
                     break label159;
                  }

                  var8.close();
                  return;
               }

               var8.close();
               return;
            }
         } catch (InterruptedException var17) {
            return;
         } catch (Exception var18) {
            System.err.println(var18 + "");
            stopped = true;
            return;
         }

         if (!var6) {
            if (!var5) {
               return;
            }

            trackFrames = 0L;
         } else {
            trackIndex = (trackIndex + 1) % TRACKS.length;
            trackFrames = 0L;
         }
      }
   }

   private static void playIndex(int index) {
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

   private static ByteBuffer skipToPosition(class_4228 stream, long frames, AudioFormat format, int my) throws IOException {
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

   private static InputStream openTrack(class_310 client, class_2960 track) throws IOException {
      return pw.open(client, track);
   }

   private static void resume() {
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

   private static synchronized void closeLine() {
      SourceDataLine var0 = line;
      line = null;
      if (var0 != null) {
         var0.stop();
         var0.flush();
         var0.close();
      }
   }

   private static boolean alive(int my) {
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

   private static void stop() {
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

   private ph() {
   }

   private static void applyVolume(byte[] data, class_310 client) {
      float var2 = cI.getNovelMusicVolume() / 100.0F * client.field_1690.method_1630(class_3419.field_15250);
      if (!(var2 >= 0.999F)) {
         for (byte var3 = 0; var3 + 1 < data.length; var3 += 2) {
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

   private static void start() {
      stop();
      stopped = false;
      playing = true;
      int var0 = generation;
      thread = new Thread(() -> pump(var0), "bonfie-novel-music");
      thread.setDaemon(true);
      thread.start();
   }

   private static void savePlayback(boolean force) {
      if (playbackStateLoaded) {
         long var1 = System.currentTimeMillis();
         if (force || var1 >= nextStateSaveAt) {
            cI.setNovelMusicPlayback(trackIndex, trackFrames);
            nextStateSaveAt = var1 + 5000L;
         }
      }
   }

   private static boolean isNovelScreen(class_437 screen) {
      return screen instanceof iP || screen instanceof iK || screen instanceof iD;
   }

   private static void applyMood() {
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
