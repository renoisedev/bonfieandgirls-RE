package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

public final class pu extends class_1101 {
   private static int restartDelay;
   private static pu current;
   private static boolean paused;
   private static class_3414 selected;
   private static float desiredVolume = 0.7F;

   public static boolean isPlaying() {
      return selected != null && !paused;
   }

   public static void resume(class_310 client) {
      if (selected != null && paused) {
         paused = false;
         current = new pu(selected);
         restartDelay = 10;
         client.method_1483().method_4873(current);
      }
   }

   public static void setVolume(float volume) {
      desiredVolume = clamp(volume);
      if (current != null) {
         current.field_5442 = desiredVolume;
      }
   }

   private static float clamp(float value) {
      return Math.max(0.0F, Math.min(1.0F, value));
   }

   public static void play(class_310 client, class_3414 sound, float volume) {
      stop(client);
      desiredVolume = clamp(volume);
      selected = sound;
      paused = false;
      current = new pu(sound);
      restartDelay = 10;
      client.method_1483().method_4873(current);
   }

   public static void togglePause(class_310 client) {
      if (selected != null) {
         if (paused) {
            resume(client);
         } else {
            pause(client);
         }
      }
   }

   public static void play(class_310 client, class_3414 sound) {
      play(client, sound, desiredVolume);
   }

   public static float volume() {
      return desiredVolume;
   }

   public static boolean isPaused() {
      return selected != null && paused;
   }

   public void method_16896() {
      if (!(class_310.method_1551().field_1755 instanceof kb)) {
         this.method_24876();
      } else {
         this.field_5442 = desiredVolume;
      }
   }

   public static void keepPlaying(class_310 client) {
      if (selected != null && !paused) {
         if (restartDelay > 0) {
            restartDelay--;
         } else if (current == null || !client.method_1483().method_4877(current)) {
            current = new pu(selected);
            restartDelay = 10;
            client.method_1483().method_4873(current);
         }
      }
   }

   public static boolean isActive() {
      return selected != null;
   }

   public static void pause(class_310 client) {
      if (selected != null && !paused) {
         paused = true;
         if (current != null) {
            current.method_24876();
            client.method_1483().method_4870(current);
            current = null;
         }
      }
   }

   public static void stop(class_310 client) {
      if (current != null) {
         current.method_24876();
         client.method_1483().method_4870(current);
      }

      current = null;
      selected = null;
      paused = false;
      restartDelay = 0;
   }

   private pu(class_3414 sound) {
      super(sound, class_3419.field_15247, class_1113.method_43221());
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_18936 = true;
      this.field_5440 = class_1114.field_5478;
      this.field_5442 = desiredVolume;
   }
}
