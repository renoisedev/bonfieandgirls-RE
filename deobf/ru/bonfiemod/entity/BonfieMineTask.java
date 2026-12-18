package ru.bonfiemod.entity;

import net.minecraft.class_2561;

public enum BonfieMineTask {
   NONE(0, "bonfie.mine_task.1"),
   TUNNEL(1, "bonfie.mine_task.2"),
   ORES(2, "bonfie.mine_task.3");

   private final int id;
   private final String nameKey;

   private BonfieMineTask(int var3, String var4) {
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

   public static BonfieMineTask byId(int id) {
      for (BonfieMineTask var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return NONE;
   }
}
