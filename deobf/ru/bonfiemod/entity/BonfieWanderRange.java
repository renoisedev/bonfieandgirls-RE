package ru.bonfiemod.entity;

import net.minecraft.class_2561;

public enum BonfieWanderRange {
   NEAR(0, "bonfie.wander_range.1", 30),
   FAR(1, "bonfie.wander_range.2", 60);

   private final int id;
   private final String nameKey;
   private final int radius;

   private BonfieWanderRange(int var3, String var4, int var5) {
      this.id = var3;
      this.nameKey = var4;
      this.radius = var5;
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

   public int getRadius() {
      return this.radius;
   }

   public static BonfieWanderRange byId(int id) {
      for (BonfieWanderRange var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return FAR;
   }
}
