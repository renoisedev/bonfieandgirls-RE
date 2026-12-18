package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;

public enum Aj {
   OTHER,
   CARROTS,
   ALL,
   BEETROOTS,
   WHEAT,
   POTATOES;
   // $VF: synthetic field
   private static final Aj[] $VALUES = $values();

   public static Aj byId(int id) {
      Aj[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : ALL;
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.care.crop.">(this.name().toLowerCase(Locale.ROOT));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public class_1792 icon() {
      return switch (Ah.$SwitchMap$ru$bonfiemod$entity$work$CareSettings$Crop[this.ordinal()]) {
         case 1 -> class_1802.field_8317;
         case 2 -> class_1802.field_8861;
         case 3 -> class_1802.field_8179;
         case 4 -> class_1802.field_8567;
         case 5 -> class_1802.field_8186;
         case 6 -> class_1802.field_8188;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean accepts(class_2248 b) {
      return switch (Ah.$SwitchMap$ru$bonfiemod$entity$work$CareSettings$Crop[this.ordinal()]) {
         case 1 -> true;
         case 2 -> b == class_2246.field_10293;
         case 3 -> b == class_2246.field_10609;
         case 4 -> b == class_2246.field_10247;
         case 5 -> b == class_2246.field_10341;
         case 6 -> b != class_2246.field_10293 && b != class_2246.field_10609 && b != class_2246.field_10247 && b != class_2246.field_10341;
         default -> throw new IncompatibleClassChangeError();
      };
   }
}
