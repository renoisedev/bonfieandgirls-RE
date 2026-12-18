package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_3481;

public enum At {
   EMERALD,
   COAL,
   IRON,
   LAPIS,
   REDSTONE,
   GOLD,
   DIAMOND,
   DEBRIS,
   ALL,
   QUARTZ,
   COPPER;
   // $VF: synthetic field
   private static final At[] $VALUES = $values();

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean matches(class_2680 state) {
      return switch (As.$SwitchMap$ru$bonfiemod$entity$work$GatherSettings$Ore[this.ordinal()]) {
         case 1 -> isAnyOre(state);
         case 2 -> state.method_26164(class_3481.field_29193);
         case 3 -> state.method_26164(class_3481.field_28988);
         case 4 -> state.method_26164(class_3481.field_29195);
         case 5 -> state.method_26164(class_3481.field_23062);
         case 6 -> state.method_26164(class_3481.field_28990);
         case 7 -> state.method_26164(class_3481.field_28991);
         case 8 -> state.method_26164(class_3481.field_28989);
         case 9 -> state.method_26164(class_3481.field_29194);
         case 10 -> state.method_27852(class_2246.field_10213);
         case 11 -> state.method_27852(class_2246.field_22109);
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public static boolean isAnyOre(class_2680 state) {
      return state.method_26164(class_3481.field_29193)
         || state.method_26164(class_3481.field_28988)
         || state.method_26164(class_3481.field_23062)
         || state.method_26164(class_3481.field_28989)
         || state.method_26164(class_3481.field_28990)
         || state.method_26164(class_3481.field_28991)
         || state.method_26164(class_3481.field_29195)
         || state.method_26164(class_3481.field_29194)
         || state.method_27852(class_2246.field_10213)
         || state.method_27852(class_2246.field_22109);
   }

   public static At byId(int id) {
      At[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : ALL;
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.gather.ore.">(this.name().toLowerCase(Locale.ROOT));
   }
}
