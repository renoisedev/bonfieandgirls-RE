package ru.bonfiemod.obf;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_5321;

final class cf {
   int trackedRaidId;
   final long[] nextAllowed = new long[20];
   int listenTicks;
   boolean wasFarFromHome;
   int caveTicks;
   String lastBiome;
   boolean raidResolved;
   final Set<String> reactedGear;
   class_1792 lastDisc;
   class_5321<class_1937> lastDimension;
   int stareTicks;

   private cf() {
      this.trackedRaidId = -1;
      this.reactedGear = new HashSet<>();
   }
}
