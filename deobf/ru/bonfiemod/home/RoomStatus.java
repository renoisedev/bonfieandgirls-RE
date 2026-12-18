package ru.bonfiemod.home;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieCareTask;

public enum RoomStatus {
   UNSET("unset", 5922928, RoomStatus.Priority.NONE) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8077);
      }
   },
   BEDROOM("bedroom", 4877280, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8789);
      }
   },
   KITCHEN("kitchen", 3978315, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_16309);
      }
   },
   WORKSHOP("workshop", 15917642, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8465);
      }
   },
   PANTRY("pantry", 9132587, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8106);
      }
   },
   FARM("farm", 9425994, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8861);
      }
   },
   ENCHANTING("enchanting", 10177504, RoomStatus.Priority.MEDIUM) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8657);
      }
   },
   SMELTERY("smeltery", 14699068, RoomStatus.Priority.MEDIUM) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_16306);
      }
   },
   LIBRARY("library", 2768011, RoomStatus.Priority.LOW) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8536);
      }
   },
   BREWERY("brewery", 15231912, RoomStatus.Priority.MEDIUM) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8740);
      }
   },
   THRONE("throne", 13938487, RoomStatus.Priority.LOW) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8494);
      }
   },
   BATHROOM("bathroom", 7066848, RoomStatus.Priority.LOW) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8705);
      }
   },
   LIVING("living", 15237146, RoomStatus.Priority.LOW) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8482);
      }
   },
   ARMORY("armory", 9120298, RoomStatus.Priority.MEDIUM) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8694);
      }
   },
   GARAGE("garage", 9079434, RoomStatus.Priority.LOW) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8175);
      }
   },
   GARDEN("garden", 2783804, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_17535);
      }
   },
   WAREHOUSE("warehouse", 5210024, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_16307);
      }
   },
   VEGETABLE("vegetable", 7244586, RoomStatus.Priority.HIGH) {
      @Override
      public class_1799 icon() {
         return new class_1799(class_1802.field_8317);
      }
   };

   private final String id;
   private final int color;
   private final RoomStatus.Priority priority;

   public boolean isWork() {
      return this.careTask() != null;
   }

   public BonfieCareTask careTask() {
      return switch (this) {
         case KITCHEN -> BonfieCareTask.COOKFOOD;
         case WORKSHOP -> BonfieCareTask.MASON;
         case PANTRY -> BonfieCareTask.ALL;
         case WAREHOUSE -> BonfieCareTask.SORT;
         case VEGETABLE -> BonfieCareTask.CROPS;
         case FARM -> BonfieCareTask.BREED;
         case GARDEN -> BonfieCareTask.PAINT;
         case SMELTERY -> BonfieCareTask.COOK;
         case BREWERY -> BonfieCareTask.BREW;
         case LIBRARY -> BonfieCareTask.BOOKS;
         case ARMORY -> BonfieCareTask.SMITH;
         case ENCHANTING -> BonfieCareTask.WARDS;
         case BEDROOM -> BonfieCareTask.HEARTH;
         default -> null;
      };
   }

   public static RoomStatus forTask(BonfieCareTask task) {
      if (task != null && task != BonfieCareTask.NONE) {
         for (RoomStatus var4 : values()) {
            if (var4.careTask() == task) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public class_2561 kindLabel() {
      return class_2561.method_43471(this.isWork() ? "bonfie.home.kind.work" : "bonfie.home.kind.decor");
   }

   private RoomStatus(String var3, int var4, RoomStatus.Priority var5) {
      this.id = var3;
      this.color = var4;
      this.priority = var5;
   }

   public String id() {
      return this.id;
   }

   public int color() {
      return this.color;
   }

   public RoomStatus.Priority priority() {
      return this.priority;
   }

   public abstract class_1799 icon();

   public String nameKey() {
      return "bonfie.home.status." + this.id;
   }

   public class_2561 displayName() {
      return class_2561.method_43471(this.nameKey());
   }

   public static RoomStatus byId(String id) {
      for (RoomStatus var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return UNSET;
   }

   public static RoomStatus byIdOrNull(String id) {
      for (RoomStatus var4 : values()) {
         if (var4 != UNSET && var4.id.equals(idx)) {
            return var4;
         }
      }

      return null;
   }

   public static RoomStatus byIndex(int index) {
      RoomStatus[] var1 = values();
      return index >= 0 && index < var1.length ? var1[index] : UNSET;
   }

   public static enum Priority {
      NONE,
      LOW,
      MEDIUM,
      HIGH;
   }
}
