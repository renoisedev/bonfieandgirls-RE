package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_243;
import net.minecraft.class_3222;

final class xG {
   final long until;
   long nextSample;
   final xY girl;
   final UUID owner;
   class_243 marker;
   final xF kind;
   class_243[] steps;
   final List<class_243> points = new ArrayList<>();
   final Map<UUID, Long> alarmReady = new HashMap<>();
   int step;

   xG(xY girl, class_3222 owner, xF kind, long now, int seconds) {
      this.girl = girlx;
      this.owner = ownerx.method_5667();
      this.kind = kindx;
      this.until = now + seconds * 20L;
      this.nextSample = now;
   }
}
