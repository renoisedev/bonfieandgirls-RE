package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

public final class pv extends class_1101 {
   private static int restartDelay;
   private static pv current;

   private pv() {
      super(cI.touchMusicSound(), class_3419.field_15247, class_1113.method_43221());
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_18936 = true;
      this.field_5440 = class_1114.field_5478;
      this.field_5442 = cI.getTouchMusicVolume() / 100.0F;
   }

   public static void start(class_310 client) {
      stop(client);
      if (cI.isTouchMusic()) {
         current = new pv();
         restartDelay = 10;
         client.method_1483().method_4873(current);
      }
   }

   public void method_16896() {
      if (!dH.isActive()) {
         this.method_24876();
      } else {
         this.field_5442 = cI.getTouchMusicVolume() / 100.0F;
      }
   }

   public static void stop(class_310 client) {
      if (current != null) {
         current.method_24876();
         client.method_1483().method_4870(current);
      }

      current = null;
      restartDelay = 0;
   }

   public static void keepPlaying(class_310 client) {
      if (!cI.isTouchMusic()) {
         stop(client);
      } else if (restartDelay > 0) {
         restartDelay--;
      } else if (current == null || !client.method_1483().method_4877(current)) {
         current = new pv();
         restartDelay = 10;
         client.method_1483().method_4873(current);
      }
   }
}
