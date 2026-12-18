package ru.bonfiemod.entity;

import net.minecraft.class_2561;

public enum BonfieDigTask {
   NONE(0, "bonfie.dig_task.1"),
   DIRT(1, "bonfie.dig_task.2"),
   SAND(2, "bonfie.dig_task.3"),
   GRAVEL(3, "bonfie.dig_task.4");

   private final int id;
   private final String nameKey;

   private BonfieDigTask(int var3, String var4) {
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

   public static BonfieDigTask byId(int id) {
      for (BonfieDigTask var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return NONE;
   }
}
