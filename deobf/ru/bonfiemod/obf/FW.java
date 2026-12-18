package ru.bonfiemod.obf;

import java.util.Set;

public final class FW {
   private static final Set<Ge> ALL = Set.of(Ge.values());
   private static final Set<String> LIMITED_MODELS = Set.of("femmi", "makima", "makima_field_uniform", "makima_nude", "marie_teacher");
   private static final Set<String> LIMITED_DIALOGUE = Set.of("femmi", "makima");
   private static final Set<Ge> ROMANTIC = Set.of(Ge.BACK_HUG, Ge.SIDE_KISS);

   private FW() {
   }

   public static Set<Ge> modelKinds(String model) {
      if (model == null) {
         return Set.of();
      } else {
         return LIMITED_MODELS.contains(model) ? ROMANTIC : ALL;
      }
   }

   public static Set<Ge> dialogueKinds(String girl) {
      if (girl == null) {
         return Set.of();
      } else {
         return LIMITED_DIALOGUE.contains(girl) ? ROMANTIC : ALL;
      }
   }
}
