package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.CodeSource;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_407;
import net.minecraft.class_4228;
import net.minecraft.class_437;

public final class pc {
   private static final class_2960 MENU_TRACK_HARMONY = new class_2960("bonfie", "sounds/songs/menu_music_harmony.ogg");
   private static boolean externalLink;
   private static final class_2960 MENU_TRACK = new class_2960("bonfie", "sounds/songs/menu_music.ogg");
   private static volatile boolean playing;
   private static final class_2960 MENU_TRACK_SECOND = new class_2960("bonfie", "sounds/songs/menu_music_second.ogg");
   private static class_2960 pendingTrack;
   private static final long PLAYLIST_FADE_MILLIS = 220L;
   private static volatile boolean stopped = true;
   private static Thread thread;
   private static long fadeInStartedAt = -1L;
   private static volatile int generation;
   private static volatile class_2960 current = MENU_TRACK;
   private static final class_2960 MENU_TRACK_BREEZE = new class_2960("bonfie", "sounds/songs/menu_music_breeze.ogg");
   private static final int CHUNK_SAMPLES = 8192;
   private static volatile SourceDataLine line;
   private static boolean hushed;
   private static long fadeOutStartedAt = -1L;
   private static volatile float fadeGain = 1.0F;
   private static volatile pe beatTimeline;
   private static final class_2960 TITLE_TRACK = new class_2960("bonfie", "sounds/songs/title_music.ogg");

   private static boolean advancePlaylistSwitch(class_2960 want) {
      long var1 = System.currentTimeMillis();
      if (pendingTrack != null && !pendingTrack.equals(want)) {
         if (want.equals(current)) {
            pendingTrack = null;
            fadeOutStartedAt = -1L;
            fadeGain = 1.0F;
            return false;
         }

         pendingTrack = want;
         fadeOutStartedAt = var1;
      }

      if (pendingTrack != null) {
         float var4 = Math.min(1.0F, (float)(var1 - fadeOutStartedAt) / 220.0F);
         fadeGain = 1.0F - var4;
         if (var4 < 1.0F) {
            return true;
         } else {
            stopCurrent();
            current = pendingTrack;
            pendingTrack = null;
            fadeOutStartedAt = -1L;
            fadeInStartedAt = var1;
            fadeGain = 0.0F;
            return true;
         }
      } else if (!want.equals(current)) {
         pendingTrack = want;
         fadeOutStartedAt = var1;
         fadeGain = 1.0F;
         return true;
      } else {
         if (fadeInStartedAt >= 0L) {
            float var3 = Math.min(1.0F, (float)(var1 - fadeInStartedAt) / 220.0F);
            fadeGain = var3;
            if (var3 >= 1.0F) {
               fadeInStartedAt = -1L;
            }
         } else {
            fadeGain = 1.0F;
         }

         return false;
      }
   }

   public static void pause() {
      playing = false;
      if (line != null) {
         line.stop();
      }
   }

   private static class_2960 selectedMenuTrack() {
      return switch (cI.getMenuMusicTrack()) {
         case 1 -> MENU_TRACK_SECOND;
         case 2 -> MENU_TRACK_HARMONY;
         case 3 -> MENU_TRACK_BREEZE;
         default -> MENU_TRACK;
      };
   }

   private static void pump(int my) {
      class_310 var1 = class_310.method_1551();

      while (alive(my)) {
         boolean var2 = false;

         try (InputStream var3 = openTrack(var1)) {
            class_4228 var4 = new class_4228(var3);

            label141: {
               label142: {
                  try {
                     AudioFormat var5 = var4.method_19719();
                     if (!alive(my)) {
                        break label142;
                     }

                     SourceDataLine var6 = line;
                     if (var6 == null) {
                        var6 = AudioSystem.getSourceDataLine(var5);
                        var6.open(var5);
                        beatTimeline = new pe(var5.getSampleRate(), var5.getChannels());
                        line = var6;
                     }

                     pe var7 = beatTimeline;
                     if (playing) {
                        var6.start();
                        if (!playing) {
                           var6.stop();
                        }
                     }

                     while (alive(my)) {
                        if (!playing) {
                           Thread.sleep(50L);
                        } else {
                           ByteBuffer var8 = var4.method_19720(8192);
                           if (var8 == null || var8.remaining() == 0) {
                              break;
                           }

                           var2 = true;
                           byte[] var9 = new byte[var8.remaining()];
                           var8.get(var9);
                           var7.append(var9);
                           applyVolume(var9, var1);
                           var6.write(var9, 0, var9.length);
                           var7.level(var6.getLongFramePosition());
                        }
                     }

                     if (var2) {
                        break label141;
                     }
                  } catch (Throwable var12) {
                     try {
                        var4.close();
                     } catch (Throwable var11) {
                        var12.addSuppressed(var11);
                     }

                     throw var12;
                  }

                  var4.close();
                  return;
               }

               var4.close();
               return;
            }

            var4.close();
         } catch (InterruptedException var14) {
            return;
         } catch (Exception var15) {
            if (!alive(my)) {
               return;
            }

            System.err.println(var15 + "");
            stopped = true;
            return;
         }
      }
   }

   public static float level() {
      SourceDataLine var0 = line;
      pe var1 = beatTimeline;
      return playing && var0 != null && var1 != null ? var1.level(var0.getLongFramePosition()) : 0.0F;
   }

   private static void applyVolume(byte[] data, class_310 client) {
      float var2 = cI.getMenuMusicVolume() / 100.0F * client.field_1690.method_1630(class_3419.field_15250) * fadeGain;
      if (!(var2 >= 0.999F)) {
         for (byte var3 = 0; var3 + 1 < data.length; var3 += 2) {
            short var4 = (short)(data[var3] & 255 | data[var3 + 1] << 8);
            int var5 = (int)(var4 * var2);
            data[var3] = (byte)(var5 & 0xFF);
            data[var3 + 1] = (byte)(var5 >> 8 & 0xFF);
         }
      }
   }

   private static void stopCurrent() {
      generation++;
      stopped = true;
      playing = false;
      thread = null;
      closeLine();
   }

   private static boolean alive(int my) {
      return !stopped && my == generation && !Thread.currentThread().isInterrupted();
   }

   private static boolean isMenuScreen(class_437 screen) {
      if (screen == null) {
         return false;
      } else {
         CodeSource var1 = screen.getClass().getProtectionDomain().getCodeSource();
         CodeSource var2 = pc.class.getProtectionDomain().getCodeSource();
         return var1 != null && var2 != null && var1.getLocation().equals(var2.getLocation());
      }
   }

   public static void resume() {
      if (cI.isMenuMusic()) {
         if (!stopped && line != null) {
            playing = true;
            line.start();
         } else {
            start();
         }
      }
   }

   public static void tick(class_310 client) {
      if (pV.isActive()) {
         pause();
      } else if (oM.active()) {
         pause();
      } else if (dH.isActive() || du.active()) {
         pause();
      } else if (client.field_1755 instanceof kb || client.field_1755 instanceof jj) {
         pause();
      } else if (client.field_1687 != null && In.isVirtual(client.field_1687)) {
         pause();
      } else if (client.field_1755 instanceof jr) {
         if (!stopped || line != null) {
            stop();
         }
      } else if (!(client.field_1755 instanceof iP) && !(client.field_1755 instanceof iK) && !(client.field_1755 instanceof iD)) {
         if (externalLink) {
            if (client.field_1755 instanceof class_407) {
               resume();
               return;
            }

            externalLink = false;
         }

         boolean var1 = isMenuScreen(client.field_1755);
         if (!var1) {
            hushed = false;
            pause();
         } else if (!hushed) {
            class_2960 var2 = !(client.field_1755 instanceof kp) && !(client.field_1755 instanceof jP) ? selectedMenuTrack() : TITLE_TRACK;
            if (!advancePlaylistSwitch(var2)) {
               resume();
            }
         }
      } else {
         pause();
      }
   }

   public static void holdForExternalLink() {
      externalLink = true;
   }

   private static InputStream openTrack(class_310 client) throws IOException {
      return pw.open(client, current);
   }

   private static void start() {
      stopCurrent();
      stopped = false;
      playing = true;
      int var0 = generation;
      thread = new Thread(() -> pump(var0), "bonfie-menu-music");
      thread.setDaemon(true);
      thread.start();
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

   public static void hush() {
      hushed = true;
   }

   public static void stop() {
      pendingTrack = null;
      fadeOutStartedAt = -1L;
      fadeInStartedAt = -1L;
      fadeGain = 1.0F;
      stopCurrent();
   }

   private pc() {
   }
}
