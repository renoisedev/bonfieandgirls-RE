package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7924;

public record Io(class_5321<class_1937> world, class_243 pos) {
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
