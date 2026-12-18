package ru.bonfiemod.obf;

import java.util.Map;

public final class uc {
   public static final int EAR_TICKS = 104;
   public static final int FACE_TICKS = 64;
   private static final Map<String, ub> GIRLS = Map.ofEntries(
      Map.entry(
         "bonfie_overhaul",
         new ub(
            0.24672F,
            -10.75F,
            new float[]{0.06363F, 25.23009F, -5.45822F},
            new float[]{0.6829F, 22.18267F, 0.82073F},
            new float[]{-0.66824F, 30.62756F, -12.46341F}
         )
      ),
      Map.entry(
         "bonfie",
         new ub(
            0.01976F,
            -10.5F,
            new float[]{0.08044F, 25.16495F, -5.09582F},
            new float[]{0.73868F, 22.0667F, 1.09795F},
            new float[]{-0.70703F, 30.38244F, -12.18413F}
         )
      )
   );

   public static ub of(String rig) {
      return GIRLS.getOrDefault(rig, GIRLS.get("bonfie"));
   }

   private uc() {
   }
}
