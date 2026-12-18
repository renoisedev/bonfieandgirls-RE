package ru.bonfiemod.obf;

import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.util.RenderUtils;

public interface Cr extends GeoAnimatable {
   default double getTick(Object context) {
      return RenderUtils.getCurrentTick();
   }

   String getGirlId();
}
