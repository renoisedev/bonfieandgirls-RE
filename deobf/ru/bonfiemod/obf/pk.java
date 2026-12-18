package ru.bonfiemod.obf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_4228;

public final class pk {
   private static final int CHUNK_SAMPLES = 8192;
   private static volatile boolean stopped = true;
   private static volatile int generation;
   private static Thread worker;
   private static SourceDataLine line;
   private static volatile pj current;

   private static void applyVolume(byte[] data, class_310 client, pj track) {
      float var3 = track == pj.MENU ? 2.2F : 1.2F;
      float var4 = Math.min(5.0F, client.field_1690.method_1630(class_3419.field_15250) * var3 * cI.getRunnerMusicVolume() / 100.0F);
      if (var4 != 1.0F) {
         for (byte var5 = 0; var5 + 1 < data.length; var5 += 2) {
            short var6 = (short)(data[var5] & 255 | data[var5 + 1] << 8);
            int var7 = Math.round(var6 * var4);
            var7 = Math.max(-32768, Math.min(32767, var7));
            data[var5] = (byte)var7;
            data[var5 + 1] = (byte)(var7 >>> 8);
         }
      }
   }

   private static synchronized boolean switchToRunLoop(int token) {
      if (!alive(pj.RUN_OPENING, token)) {
         return false;
      } else {
         current = pj.RUN_LOOP;
         return true;
      }
   }

   private static void pump(pj track, int token) {
      class_310 var2 = class_310.method_1551();
      pj var3 = track;

      while (alive(var3, token)) {
         boolean var4 = false;
         SourceDataLine var5 = null;

         try (InputStream var6 = openTrack(var2, var3)) {
            label206: {
               class_4228 var7 = new class_4228(var6);

               label167: {
                  try {
                     AudioFormat var8 = var7.method_19719();
                     var5 = AudioSystem.getSourceDataLine(var8);
                     var5.open(var8);
                     if (!claimLine(var5, var3, token)) {
                        close(var5);
                        break label167;
                     }

                     var5.start();

                     while (alive(var3, token)) {
                        ByteBuffer var9 = var7.method_19720(8192);
                        if (var9 == null || !var9.hasRemaining()) {
                           break;
                        }

                        var4 = true;
                        byte[] var10 = new byte[var9.remaining()];
                        var9.get(var10);
                        applyVolume(var10, var2, var3);
                        var5.write(var10, 0, var10.length);
                     }
                  } catch (Throwable var20) {
                     try {
                        var7.close();
                     } catch (Throwable var19) {
                        var20.addSuppressed(var19);
                     }

                     throw var20;
                  }

                  var7.close();
                  break label206;
               }

               var7.close();
               return;
            }
         } catch (Exception var22) {
            if (alive(track, token)) {
               System.err.println(var22 + "");
            }

            return;
         } finally {
            releaseLine(var5);
         }

         if (!var4) {
            return;
         }

         if (var3 == pj.RUN_OPENING) {
            if (!switchToRunLoop(token)) {
               return;
            }

            var3 = pj.RUN_LOOP;
         }
      }
   }

   private static synchronized void releaseLine(SourceDataLine candidate) {
      if (line == candidate) {
         line = null;
      }

      close(candidate);
   }

   private pk() {
   }

   private static void close(SourceDataLine target) {
      if (target != null) {
         try {
            target.stop();
            target.flush();
            target.close();
         } catch (Exception var2) {
         }
      }
   }

   private static boolean alive(pj track, int token) {
      return !stopped && current == track && generation == token;
   }

   public static void tick(class_310 client) {
      if (!(client.field_1755 instanceof jr)) {
         if (!stopped || line != null) {
            stop();
         }
      }
   }

   public static void playMenu() {
      play(pj.MENU);
   }

   public static void playRun() {
      synchronized (pk.class) {
         if (stopped || current != pj.RUN_OPENING && current != pj.RUN_LOOP) {
            play(pj.RUN_OPENING);
         }
      }
   }

   private static synchronized InputStream openTrack(class_310 client, pj track) throws IOException {
      return pw.open(client, track.id);
   }

   private static synchronized void play(pj wanted) {
      if (stopped || current != wanted) {
         stop();
         current = wanted;
         stopped = false;
         int var1 = generation;
         worker = new Thread(() -> pump(wanted, var1), "bonfie-runner-music");
         worker.setDaemon(true);
         worker.start();
      }
   }

   public static synchronized void stop() {
      if (!stopped) {
         generation++;
         stopped = true;
         current = null;
         worker = null;
         SourceDataLine var0 = line;
         line = null;
         close(var0);
      }
   }

   private static synchronized boolean claimLine(SourceDataLine candidate, pj track, int token) {
      if (!alive(track, token)) {
         return false;
      } else {
         line = candidate;
         return true;
      }
   }
}
