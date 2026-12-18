package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.Map;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import software.bernie.geckolib.cache.object.GeoBone;

final class dL {
   long wiggleStart;
   long lastNanos;
   final Map<GeoBone, dM> cleanTransforms;
   int wiggleWaves;
   boolean wasLying;
   final EnumMap<DirectTouchPart, dK> joints = new EnumMap<>(DirectTouchPart.class);

   dL() {
      this.cleanTransforms = new IdentityHashMap<>();
      this.lastNanos = System.nanoTime();

      for (DirectTouchPart var4 : DirectTouchPart.values()) {
         this.joints.put(var4, new dK(dN.isLimb(var4)));
      }
   }
}
