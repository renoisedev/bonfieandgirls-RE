package ru.bonfiemod.obf;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.ByteBuffer;
import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3419;

public final class mA implements AutoCloseable {
   private Clip clip;
   private boolean playing;
   private final byte[] audio;
   private final int frameMs;
   private long shownUs;
   private class_1043 texture;
   private final int width;
   private final int height;
   private long anchorNano;
   private int shown = -1;
   private class_2960 textureId;
   private final byte[][] frames;

   private mA(int width, int height, int fps, byte[][] frames, byte[] audio) {
      this.width = widthx;
      this.height = heightx;
      this.frameMs = Math.max(1, 1000 / Math.max(1, fps));
      this.frames = framesx;
      this.audio = audiox;
   }

   private int frameAt(long us) {
      return (int)Math.min((long)this.frames.length, us / 1000L / this.frameMs);
   }

   private void play(class_310 client) {
      try {
         if (this.clip == null) {
            AudioInputStream var2 = AudioSystem.getAudioInputStream(new ByteArrayInputStream(this.audio));
            this.clip = AudioSystem.getClip();
            this.clip.open(var2);
            this.applyVolume(client);
         }

         this.clip.setMicrosecondPosition(this.shownUs);
         this.clip.start();
         this.playing = true;
         this.anchorNano = System.nanoTime();
      } catch (Exception var3) {
         this.playing = true;
         this.anchorNano = System.nanoTime();
      }
   }

   public float progress() {
      long var1 = this.positionUs();
      long var3 = (long)this.frames.length * this.frameMs * 1000L;
      return var3 <= 0L ? 0.0F : Math.min(1.0F, (float)var1 / (float)var3);
   }

   private void pause() {
      this.shownUs = this.positionUs();
      this.playing = false;
      if (this.clip != null && this.clip.isRunning()) {
         this.clip.stop();
      }
   }

   public class_2960 texture() {
      return this.textureId;
   }

   private void show(class_310 client, int frame) {
      if (frame >= 0 && frame < this.frames.length) {
         try {
            BufferedImage var3 = ImageIO.read(new ByteArrayInputStream(this.frames[frame]));
            if (var3 == null) {
               return;
            }

            class_1011 var4 = new class_1011(var3.getWidth(), var3.getHeight(), false);

            for (int var5 = 0; var5 < var3.getHeight(); var5++) {
               for (int var6 = 0; var6 < var3.getWidth(); var6++) {
                  int var7 = var3.getRGB(var6, var5);
                  int var8 = var7 >> 16 & 0xFF;
                  int var9 = var7 >> 8 & 0xFF;
                  int var10 = var7 & 0xFF;
                  var4.method_4305(var6, var5, 0xFF000000 | var10 << 16 | var9 << 8 | var8);
               }
            }

            if (this.texture == null) {
               this.texture = new class_1043(var4);
               this.textureId = client.method_1531().method_4617("youhube", this.texture);
            } else {
               this.texture.method_4526(var4);
               this.texture.method_4524();
            }

            this.shown = frame;
         } catch (Exception var11) {
         }
      }
   }

   public void seek(class_310 client, float fraction) {
      fraction = Math.max(0.0F, Math.min(0.999F, fraction));
      long var3 = (long)this.frames.length * this.frameMs * 1000L;
      this.shownUs = (long)((float)var3 * fraction);
      if (this.clip != null) {
         this.clip.setMicrosecondPosition(this.shownUs);
      }

      this.anchorNano = System.nanoTime();
      this.show(client, this.frameAt(this.shownUs));
      if (this.playing && this.clip != null && !this.clip.isRunning()) {
         this.clip.start();
      }
   }

   private long positionUs() {
      if (this.clip != null && this.playing) {
         return this.clip.getMicrosecondPosition();
      } else {
         return !this.playing ? this.shownUs : this.shownUs + (System.nanoTime() - this.anchorNano) / 1000L;
      }
   }

   public void toggle(class_310 client) {
      if (this.playing) {
         this.pause();
      } else {
         this.play(client);
      }
   }

   public void silence() {
      this.pause();
   }

   public int width() {
      return this.width;
   }

   public int height() {
      return this.height;
   }

   private void applyVolume(class_310 client) {
      if (this.clip != null && this.clip.isControlSupported(Type.MASTER_GAIN)) {
         float var2 = client.field_1690.method_1630(class_3419.field_15250);
         float var3 = var2 <= 0.001F ? -80.0F : (float)(Math.log10(var2) * 20.0);
         FloatControl var4 = (FloatControl)this.clip.getControl(Type.MASTER_GAIN);
         var4.setValue(Math.max(var4.getMinimum(), Math.min(var4.getMaximum(), var3)));
      }
   }

   public static mA load(class_310 client, String id) {
      class_2960 var2 = new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","browser/youhube/",".reel">(id)
      );
      class_2960 var3 = new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","browser/youhube/",".wav">(id)
      );

      try {
         Object var8;
         try (InputStream var4 = ((class_3298)client.method_1478().method_14486(var2).orElseThrow()).method_14482()) {
            byte[] var5 = var4.readAllBytes();
            ByteBuffer var6 = ByteBuffer.wrap(var5);
            byte[] var7 = new byte[4];
            var6.get(var7);
            if (var7[0] == 66 && var7[1] == 70 && var7[2] == 82 && var7[3] == 49) {
               int var22 = Short.toUnsignedInt(var6.getShort());
               int var9 = Short.toUnsignedInt(var6.getShort());
               int var10 = Short.toUnsignedInt(var6.getShort());
               int var11 = var6.getInt();
               byte[][] var12 = new byte[var11][];

               for (int var13 = 0; var13 < var11; var13++) {
                  int var14 = var6.getInt();
                  byte[] var15 = new byte[var14];
                  var6.get(var15);
                  var12[var13] = var15;
               }

               byte[] var23;
               try (InputStream var24 = ((class_3298)client.method_1478().method_14486(var3).orElseThrow()).method_14482()) {
                  var23 = var24.readAllBytes();
               }

               mA var25 = new mA(var22, var9, var10, var12, var23);
               var25.show(client, 0);
               return var25;
            }

            var8 = null;
         }

         return (mA)var8;
      } catch (Exception var21) {
         return null;
      }
   }

   public void tick(class_310 client) {
      if (this.playing) {
         long var2 = this.positionUs();
         int var4 = this.frameAt(var2);
         if (var4 >= this.frames.length) {
            this.pause();
            this.shownUs = 0L;
            this.show(client, 0);
         } else {
            if (var4 != this.shown) {
               this.show(client, var4);
            }
         }
      }
   }

   @Override
   public void close() {
      this.pause();
      if (this.clip != null) {
         this.clip.close();
         this.clip = null;
      }

      if (this.texture != null) {
         this.texture.close();
         this.texture = null;
      }

      if (this.textureId != null) {
         class_310.method_1551().method_1531().method_4615(this.textureId);
         this.textureId = null;
      }
   }

   public boolean playing() {
      return this.playing;
   }
}
