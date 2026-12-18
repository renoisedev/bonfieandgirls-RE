package ru.bonfiemod.entity;

import net.minecraft.class_2561;
import ru.bonfiemod.entity.companion.CompanionVariant;

public enum BonfieGatherTask {
   CHOP(0, "bonfie.gather_task.1"),
   MINE(1, "bonfie.gather_task.2"),
   HUNT(2, "bonfie.gather_task.3"),
   FISH(3, "bonfie.gather_task.4"),
   SHEAR(4, "bonfie.gather_task.5"),
   DIG(5, "bonfie.gather_task.6"),
   FLOWERS(6, "bonfie.gather_task.7"),
   HONEY(7, "bonfie.gather_task.8"),
   NONE(8, "bonfie.gather_task.9"),
   SNOW_ICE(9, "bonfie.gather_task.10"),
   SEEDS(10, "bonfie.gather_task.11"),
   DIG_TREASURE(11, "bonfie.gather_task.12"),
   APPLES(12, "bonfie.gather_task.13"),
   UNDEAD_HUNT(13, "bonfie.gather_task.14"),
   LARDER(14, "bonfie.gather_task.15"),
   MINE_BLOCK(15, "bonfie.gather_task.16");

   private final int id;
   private final String nameKey;

   private BonfieGatherTask(int var3, String var4) {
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
         case SNOW_ICE -> variant == CompanionVariant.FEXA;
         case SEEDS, APPLES -> variant == CompanionVariant.CHIKU;
         case UNDEAD_HUNT -> variant == CompanionVariant.LUCIA;
         case LARDER -> variant == CompanionVariant.RUBIE;
         case DIG_TREASURE, FLOWERS -> variant == null;
         default -> true;
      };
   }

   public static BonfieGatherTask byId(int id) {
      for (BonfieGatherTask var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return CHOP;
   }
}
