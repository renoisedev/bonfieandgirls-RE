package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

public final class pq extends class_1101 {
   private static int handOffTicks;
   private static pq current;
   private final boolean farewell;
   private static int restartDelay;

   public static void stop(class_310 client) {
      if (current != null) {
         current.method_24876();
         client.method_1483().method_4870(current);
      }

      current = null;
      restartDelay = 0;
      handOffTicks = 0;
   }

   private pq(boolean farewell) {
      super(farewellx ? Hn.DISMANTLE_GOODBYE : cI.touchMusicSound(), class_3419.field_15247, class_1113.method_43221());
      this.farewell = farewellx;
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_18936 = true;
      this.field_5440 = class_1114.field_5478;
      this.field_5442 = cI.getTouchMusicVolume() / 100.0F;
   }

   public static void keepPlaying(class_310 client) {
      if (!cI.isSceneMusic()) {
         stop(client);
      } else {
         boolean var1 = oM.dismantling();
         class_3414 var2 = var1 ? Hn.DISMANTLE_GOODBYE : cI.touchMusicSound();
         if (current != null && (current.farewell != var1 || !current.method_4775().equals(var2.method_14833()))) {
            stop(client);
         }

         if (restartDelay > 0) {
            restartDelay--;
         } else if (current == null || !client.method_1483().method_4877(current)) {
            current = new pq(var1);
            restartDelay = 10;
            client.method_1483().method_4873(current);
         }
      }
   }

   public static void startDismantle(class_310 client) {
      start(client, true);
   }

   private static void start(class_310 client, boolean farewell) {
      handOffTicks = 0;
      class_3414 var2 = farewellx ? Hn.DISMANTLE_GOODBYE : cI.touchMusicSound();
      if (current != null && !current.method_4793() && current.farewell == farewellx && current.method_4775().equals(var2.method_14833()) && cI.isSceneMusic()) {
         restartDelay = 10;
      } else {
         stop(client);
         if (cI.isSceneMusic()) {
            current = new pq(farewellx);
            restartDelay = 10;
            client.method_1483().method_4873(current);
         }
      }
   }

   public static void start(class_310 client) {
      start(client, false);
   }

   public static void handOff() {
      if (current != null) {
         handOffTicks = 120;
      }
   }

   public void method_16896() {
      boolean var1 = this.farewell ? oM.dismantling() : oP.active() || oM.active();
      if (!var1) {
         if (handOffTicks <= 0) {
            this.method_24876();
            return;
         }

         handOffTicks--;
      }

      this.field_5442 = cI.getTouchMusicVolume() / 100.0F;
   }
}
