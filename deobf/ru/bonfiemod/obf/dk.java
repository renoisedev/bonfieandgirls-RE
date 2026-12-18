package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;

public enum dk {
   FACE_DETAILS,
   SHADOWS,
   PREVIEWS,
   LEGENDARY_EFFECTS,
   HIP_DYNAMICS,
   ELECTRIC_OVERLAY,
   SCENE_BLUR,
   HAIR_DYNAMICS,
   GUITAR_COMBOS,
   HEART_GLOW,
   SPECIAL_PARTICLES,
   UI_ANIMATIONS,
   UI_DAMAGE,
   SCENE_FOG,
   SECONDARY_GUITAR;
   // $VF: synthetic field
   private static final dk[] $VALUES = $values();

   public String id() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   public String titleKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.performance.">(this.id());
   }
}
