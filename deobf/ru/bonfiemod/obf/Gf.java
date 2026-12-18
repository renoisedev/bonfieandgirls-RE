package ru.bonfiemod.obf;

import java.util.Map;
import net.minecraft.class_243;

public record Gf(
   Map<String, String> girlClips,
   Map<String, String> playerClips,
   String playerGeo,
   String playerGeoSlim,
   String playerAnimation,
   class_243 playerOrigin,
   String eyeBone,
   class_243 eyeOffset,
   float standingYaw,
   double[] bounds,
   class_243 restCentre
) {
}
