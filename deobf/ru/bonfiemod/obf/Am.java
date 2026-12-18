package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3489;

public enum Am {
   CLAY,
   ANYTHING,
   LOGS,
   ORES_FOOD,
   ORES,
   FOOD,
   STONE,
   SAND;
   // $VF: synthetic field
   private static final Am[] $VALUES = $values();

   public static Am byId(int id) {
      Am[] var1 = values();
      return id >= 0 && id < var1.length ? var1[id] : ORES_FOOD;
   }

   private static boolean isFood(class_1799 s) {
      return s.method_7909().method_19264() != null;
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.care.smelt.">(this.name().toLowerCase(Locale.ROOT));
   }

   public static boolean isOre(class_1799 s) {
      if (!s.method_31574(class_1802.field_33400)
         && !s.method_31574(class_1802.field_33401)
         && !s.method_31574(class_1802.field_33402)
         && !s.method_31574(class_1802.field_22019)) {
         class_2248 var1 = class_2248.method_9503(s.method_7909());
         if (var1 == class_2246.field_10124) {
            return false;
         } else {
            class_2680 var2 = var1.method_9564();
            return var2.method_26164(class_3481.field_29193)
               || var2.method_26164(class_3481.field_28988)
               || var2.method_26164(class_3481.field_23062)
               || var2.method_26164(class_3481.field_28989)
               || var2.method_26164(class_3481.field_28990)
               || var2.method_26164(class_3481.field_28991)
               || var2.method_26164(class_3481.field_29195)
               || var2.method_26164(class_3481.field_29194);
         }
      } else {
         return true;
      }
   }

   public boolean accepts(class_1799 s) {
      return switch (this) {
         case ORES_FOOD -> isFood(s) || isOre(s);
         case ORES -> isOre(s);
         case FOOD -> isFood(s);
         case SAND -> s.method_31573(class_3489.field_15532) || s.method_31574(class_1802.field_8200);
         case LOGS -> s.method_31573(class_3489.field_15539);
         case STONE -> !isOre(s) && Ax.STONE.matches(s);
         case CLAY -> s.method_31574(class_1802.field_8696)
            || s.method_31574(class_1802.field_19060)
            || s.method_31574(class_1802.field_17520)
            || s.method_31574(class_1802.field_17532)
            || s.method_31574(class_1802.field_17498)
            || s.method_31574(class_1802.field_8554)
            || s.method_31574(class_1802.field_8233);
         case ANYTHING -> true;
      };
   }
}
