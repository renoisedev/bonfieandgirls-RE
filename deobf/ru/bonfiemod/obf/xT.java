package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3222;

final class xT {
   long lastSent;
   int cue;
   final long end;
   float yaw;
   final xY girl;
   final UUID owner;
   final class_243 origin;
   final xS kind;
   double hintDistance;
   final long start;
   float health;
   int successes;
   long next;
   class_2338 spot;
   int secret;
   final int[][] swaps = new int[4][2];
   int phase;
   boolean sneaking;

   xT(xY girl, class_3222 player, xS kind, long now, int duration) {
      this.girl = girlx;
      this.owner = player.method_5667();
      this.kind = kindx;
      this.start = now;
      this.end = now + duration;
      this.origin = player.method_19538();
      this.yaw = player.method_36454();
      this.health = player.method_6032();
      this.sneaking = player.method_5715();
      this.secret = girlx.method_6051().method_43048(3);
      this.cue = girlx.method_6051().method_43048(3);
      this.next = now + 40L;

      for (int[] var10 : this.swaps) {
         var10[0] = girlx.method_6051().method_43048(3);
         var10[1] = (var10[0] + 1 + girlx.method_6051().method_43048(2)) % 3;
      }
   }
}
