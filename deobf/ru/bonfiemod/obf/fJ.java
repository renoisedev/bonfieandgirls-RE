package ru.bonfiemod.obf;

import net.minecraft.class_2960;
import software.bernie.geckolib.core.animation.Animation;

public record fJ(class_2960 file, String name, Animation anim, int bones, float seconds) {
   String shortFile() {
      String var1 = this.file.method_12832();
      int var2 = var1.lastIndexOf(47);
      if (var2 >= 0) {
         var1 = var1.substring(var2 + 1);
      }

      return var1.replace(".animation.json", "").replace(".json", "");
   }

   String shortName() {
      String var1 = this.name.startsWith("animation.") ? this.name.substring("animation.".length()) : this.name;
      return var1.startsWith("bonfie.") ? var1.substring("bonfie.".length()) : var1;
   }
}
