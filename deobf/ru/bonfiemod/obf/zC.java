package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_243;
import net.minecraft.class_3218;

final class zC {
   final float yaw;
   int ticks;
   final boolean admin;
   final class_243 lock;
   int phaseTicks;
   zB phase = zB.STALK;
   final UUID girl;
   final class_3218 world;

   zC(UUID girl, class_3218 world, class_243 lock, float yaw, boolean admin) {
      this.girl = girlx;
      this.world = worldx;
      this.lock = lockx;
      this.yaw = yawx;
      this.admin = adminx;
   }
}
