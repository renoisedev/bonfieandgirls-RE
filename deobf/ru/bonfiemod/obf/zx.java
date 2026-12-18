package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_243;
import net.minecraft.class_3218;

final class zx {
   final float yaw;
   final UUID girl;
   final class_3218 world;
   final class_243 lock;
   zw phase = zw.APPROACH;
   int ticks;
   Boolean answer;
   int phaseTicks;

   zx(UUID girl, class_3218 world, class_243 lock, float yaw) {
      this.girl = girlx;
      this.world = worldx;
      this.lock = lockx;
      this.yaw = yawx;
   }

   void go(zw next) {
      this.phase = next;
      this.phaseTicks = 0;
   }
}
