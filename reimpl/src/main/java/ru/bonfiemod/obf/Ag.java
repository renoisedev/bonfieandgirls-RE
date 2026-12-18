package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class Ag {
   public static List<class_1799> list(BonfieCareTask task, CompanionVariant variant) {
      ArrayList<net.minecraft.class_1799> var2 = new ArrayList();
      switch (task) {
         case BREW:
            for (class_1842 var14 : uI.potions()) {
               var2.add(class_1844.method_8061(new class_1799(class_1802.field_8574), var14));
            }
            break;
         case COOKFOOD:
            for (class_1792 var13 : uX.dishItems(variant)) {
               var2.add(new class_1799(var13));
            }
            break;
         case MASON:
            for (class_1792 var6 : xd.products()) {
               var2.add(new class_1799(var6));
            }
      }

      return var2;
   }

   Ag() {
   }

   public static int count(BonfieCareTask task, CompanionVariant variant) {
      return list(task, variant).size() + 1;
   }
}
