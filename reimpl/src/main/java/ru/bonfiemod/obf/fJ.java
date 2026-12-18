package ru.bonfiemod.obf;

import net.minecraft.class_2960;
import software.bernie.geckolib.core.animation.Animation;

public class fJ {
   public final class_2960 file;
   public final String name;
   public final Animation anim;
   public final int bones;
   public final float seconds;
   public fJ(class_2960 file, String name, Animation anim, int bones, float seconds) { this.file = file; this.name = name; this.anim = anim; this.bones = bones; this.seconds = seconds; }
   public class_2960 file() { return this.file; }
   public String name() { return this.name; }
   public Animation anim() { return this.anim; }
   public int bones() { return this.bones; }
   public float seconds() { return this.seconds; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fJ)) return false; fJ o = (fJ) other; return java.util.Objects.equals(file, o.file) && java.util.Objects.equals(name, o.name) && java.util.Objects.equals(anim, o.anim) && bones == o.bones && seconds == o.seconds; }
   @Override public int hashCode() { return java.util.Objects.hash(file, name, anim, bones, seconds); }
   @Override public String toString() { return "fJ[" + "file=" + file + ", " + "name=" + name + ", " + "anim=" + anim + ", " + "bones=" + bones + ", " + "seconds=" + seconds + "]"; }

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
