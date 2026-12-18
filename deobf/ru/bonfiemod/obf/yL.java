package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3222;

final class yL {
   boolean hit;
   final yM kind;
   long nextPulse;
   final long until;
   boolean lifted;
   final UUID target;
   final xY girl;
   final long start;
   final class_243 direction;
   final UUID owner;

   yL(xY girl, class_3222 owner, class_1309 target, yM kind, class_243 direction, long now, int length) {
      this.girl = girlx;
      this.owner = ownerx.method_5667();
      this.target = targetx == null ? null : targetx.method_5667();
      this.kind = kindx;
      this.direction = directionx;
      this.start = now;
      this.until = now + length;
      this.nextPulse = now + 12L;
   }
}
