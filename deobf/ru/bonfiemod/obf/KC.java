package ru.bonfiemod.obf;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_2248;
import net.minecraft.class_2591;

public final class KC {
   static final Set<class_2248> HANGING_SIGNS = new HashSet<>();
   static final Set<class_2248> SIGNS = new HashSet<>();

   public static boolean supports(class_2591<?> type, class_2248 block) {
      if (type == class_2591.field_11911) {
         return SIGNS.contains(block);
      } else {
         return type == class_2591.field_40330 ? HANGING_SIGNS.contains(block) : false;
      }
   }

   private KC() {
   }
}
