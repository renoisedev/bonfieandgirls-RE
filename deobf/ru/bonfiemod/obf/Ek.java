package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.nio.file.Path;
import net.minecraft.class_2960;

record Ek(Ei track, Path file) {
   class_2960 resourceId() {
      return new class_2960(
         "bonfie",
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","sounds/",".ogg">(this.track.soundId().method_12832())
      );
   }
}
