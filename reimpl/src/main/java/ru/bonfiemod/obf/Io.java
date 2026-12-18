package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7924;

public class Io {
   public final class_5321<class_1937> world;
   public final class_243 pos;
   public Io(class_5321<class_1937> world, class_243 pos) { this.world = world; this.pos = pos; }
   public class_5321<class_1937> world() { return this.world; }
   public class_243 pos() { return this.pos; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Io)) return false; Io o = (Io) other; return java.util.Objects.equals(world, o.world) && java.util.Objects.equals(pos, o.pos); }
   @Override public int hashCode() { return java.util.Objects.hash(world, pos); }
   @Override public String toString() { return "Io[" + "world=" + world + ", " + "pos=" + pos + "]"; }

   static Io read(class_2487 tag) {
      try {
         return new Io(
            class_5321.method_29179(class_7924.field_41223, new class_2960(tag.method_10558("World"))),
            new class_243(tag.method_10574("X"), tag.method_10574("Y"), tag.method_10574("Z"))
         );
      } catch (Exception var2) {
         return null;
      }
   }

   class_2487 write() {
      class_2487 var1 = new class_2487();
      var1.method_10582("World", this.world.method_29177().toString());
      var1.method_10549("X", this.pos.field_1352);
      var1.method_10549("Y", this.pos.field_1351);
      var1.method_10549("Z", this.pos.field_1350);
      return var1;
   }
}
