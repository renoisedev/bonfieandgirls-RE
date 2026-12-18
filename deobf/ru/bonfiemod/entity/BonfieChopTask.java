package ru.bonfiemod.entity;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2561;

public enum BonfieChopTask {
   ALL(0, "bonfie.chop_task.1"),
   OAK(1, "bonfie.chop_task.2"),
   SPRUCE(2, "bonfie.chop_task.3"),
   BIRCH(3, "bonfie.chop_task.4"),
   JUNGLE(4, "bonfie.chop_task.5"),
   DARK_OAK(5, "bonfie.chop_task.6"),
   ACACIA(6, "bonfie.chop_task.7"),
   CHERRY(7, "bonfie.chop_task.8"),
   MANGROVE(8, "bonfie.chop_task.9");

   private final int id;
   private final String nameKey;

   private BonfieChopTask(int var3, String var4) {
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

   public static BonfieChopTask byId(int id) {
      for (BonfieChopTask var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return ALL;
   }

   public boolean matches(class_2248 b) {
      return switch (this) {
         case ALL -> true;
         case OAK -> b == class_2246.field_10431 || b == class_2246.field_10126 || b == class_2246.field_10519 || b == class_2246.field_10250;
         case SPRUCE -> b == class_2246.field_10037 || b == class_2246.field_10155 || b == class_2246.field_10436 || b == class_2246.field_10558;
         case BIRCH -> b == class_2246.field_10511 || b == class_2246.field_10307 || b == class_2246.field_10366 || b == class_2246.field_10204;
         case JUNGLE -> b == class_2246.field_10306 || b == class_2246.field_10303 || b == class_2246.field_10254 || b == class_2246.field_10084;
         case DARK_OAK -> b == class_2246.field_10010 || b == class_2246.field_10178 || b == class_2246.field_10244 || b == class_2246.field_10374;
         case ACACIA -> b == class_2246.field_10533 || b == class_2246.field_9999 || b == class_2246.field_10622 || b == class_2246.field_10103;
         case CHERRY -> b == class_2246.field_42729 || b == class_2246.field_42733 || b == class_2246.field_42732 || b == class_2246.field_42730;
         case MANGROVE -> b == class_2246.field_37545 || b == class_2246.field_37549 || b == class_2246.field_37548 || b == class_2246.field_37550;
      };
   }
}
