package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;

public enum Ak {
   COAL,
   WOOD,
   ANY;
   // $VF: synthetic field
   private static final Ak[] $VALUES = $values();

   public static Ak byId(int id) {
      Ak[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : ANY;
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.care.fuel.">(this.name().toLowerCase(Locale.ROOT));
   }

   public boolean accepts(class_1799 s) {
      return switch (this) {
         case ANY -> true;
         case COAL -> s.method_31573(class_3489.field_17487) || s.method_31574(class_1802.field_8797);
         case WOOD -> Ax.WOOD.matches(s);
      };
   }
}
