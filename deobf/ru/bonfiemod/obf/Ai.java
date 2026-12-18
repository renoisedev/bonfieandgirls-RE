package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1802;

public enum Ai {
   CHICKEN,
   COW,
   GOAT,
   SHEEP,
   RABBIT,
   PIG,
   ALL;
   // $VF: synthetic field
   private static final Ai[] $VALUES = $values();

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.care.animal.">(this.name().toLowerCase(Locale.ROOT));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean accepts(class_1299<?> type) {
      return switch (Ah.$SwitchMap$ru$bonfiemod$entity$work$CareSettings$Animal[this.ordinal()]) {
         case 1 -> true;
         case 2 -> type == class_1299.field_6085 || type == class_1299.field_6143;
         case 3 -> type == class_1299.field_6115;
         case 4 -> type == class_1299.field_6093;
         case 5 -> type == class_1299.field_6132;
         case 6 -> type == class_1299.field_6140;
         case 7 -> type == class_1299.field_30052;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public class_1792 icon() {
      return switch (this) {
         case ALL -> class_1802.field_8071;
         case COW -> class_1802.field_8745;
         case SHEEP -> class_1802.field_19044;
         case PIG -> class_1802.field_8389;
         case CHICKEN -> class_1802.field_8153;
         case RABBIT -> class_1802.field_8245;
         case GOAT -> class_1802.field_39057;
      };
   }

   public static Ai byId(int id) {
      Ai[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : ALL;
   }
}
