package ru.bonfiemod.entity;

import net.minecraft.class_2561;
import ru.bonfiemod.entity.companion.CompanionVariant;

public enum BonfieCareTask {
   ALL(0, "bonfie.care_task.1"),
   SORT(1, "bonfie.care_task.2"),
   COOK(2, "bonfie.care_task.3"),
   CROPS(3, "bonfie.care_task.4"),
   BREW(4, "bonfie.care_task.5"),
   COOKFOOD(5, "bonfie.care_task.6"),
   MASON(6, "bonfie.care_task.7"),
   BOOKS(7, "bonfie.care_task.8"),
   SMITH(8, "bonfie.care_task.9"),
   NONE(9, "bonfie.care_task.10"),
   BREED(10, "bonfie.care_task.11"),
   ARMORER(11, "bonfie.care_task.12"),
   SEWING(12, "bonfie.care_task.13"),
   PAINT(13, "bonfie.care_task.14"),
   WARDS(14, "bonfie.care_task.15"),
   HEARTH(15, "bonfie.care_task.16");

   private final int id;
   private final String nameKey;

   private BonfieCareTask(int var3, String var4) {
      this.id = var3;
      this.nameKey = var4;
   }

   public int getId() {
      return this.id;
   }

   public String getNameKey() {
      return this.nameKey;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.nameKey);
   }

   public boolean availableFor(CompanionVariant variant) {
      return switch (this) {
         case BREED, PAINT -> variant == CompanionVariant.FRENNI;
         case ARMORER -> variant == CompanionVariant.FEXA;
         case WARDS -> variant == CompanionVariant.LUCIA;
         case HEARTH -> variant == CompanionVariant.RUBIE;
         case SEWING, BOOKS -> variant == null;
         default -> true;
      };
   }

   public boolean includes(BonfieCareTask task) {
      return this == ALL || this == task;
   }

   public static BonfieCareTask byId(int id) {
      for (BonfieCareTask var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return ALL;
   }
}
