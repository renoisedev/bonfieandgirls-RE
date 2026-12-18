package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2960;

record la(String id, String name, String description, String image, sE pack) {
   boolean installed() {
      return this.pack != null;
   }

   class_2960 picture() {
      return this.image == null
         ? (this.pack == null ? null : cO.iconOf(this.pack))
         : new class_2960(
            "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/gui/dlc/",".png">(this.image)
         );
   }
}
