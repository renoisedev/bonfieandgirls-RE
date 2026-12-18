package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public enum Al {
   MEAT,
   ALL,
   POTATO,
   FISH;
   // $VF: synthetic field
   private static final Al[] $VALUES = $values();

   public static Al byId(int id) {
      Al[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : ALL;
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.care.hearth.">(this.name().toLowerCase(Locale.ROOT));
   }

   public boolean accepts(class_1799 s) {
      boolean var2 = s.method_31574(class_1802.field_8046)
         || s.method_31574(class_1802.field_8389)
         || s.method_31574(class_1802.field_8726)
         || s.method_31574(class_1802.field_8748)
         || s.method_31574(class_1802.field_8504);
      boolean var3 = s.method_31574(class_1802.field_8429) || s.method_31574(class_1802.field_8209);
      boolean var4 = s.method_31574(class_1802.field_8567);

      return switch (this) {
         case ALL -> var2 || var3 || var4;
         case MEAT -> var2;
         case FISH -> var3;
         case POTATO -> var4;
      };
   }
}
