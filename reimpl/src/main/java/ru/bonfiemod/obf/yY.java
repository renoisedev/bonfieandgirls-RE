package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1308;
import net.minecraft.class_243;
import net.minecraft.class_3222;

final class yY {
   long nextPulse;
   class_243 direction;
   final long emitAt;
   final long start;
   long nextCloud;
   final boolean held;
   final xY girl;
   long lastInput;
   final UUID owner;
   final UUID target;
   final long until;

   yY(xY girl, class_3222 owner, class_1308 target, class_243 direction, boolean held, long now, int duration) {
      this.girl = girl;
      this.owner = owner.method_5667();
      this.target = target == null ? null : target.method_5667();
      this.direction = direction.method_1029();
      this.held = held;
      this.start = now;
      this.emitAt = now + (held ? 0 : 12);
      this.until = this.emitAt + duration;
      this.lastInput = now;
      this.nextPulse = this.emitAt;
      this.nextCloud = this.emitAt + 10L;
   }
}
