package ru.bonfiemod.entity;

import net.minecraft.class_2561;

public enum BonfieMode {
   FOLLOW(0, "bonfie.mode.1"),
   GUARD(1, "bonfie.mode.2"),
   WANDER(2, "bonfie.mode.3"),
   CARETAKER(3, "bonfie.mode.4"),
   GATHER(4, "bonfie.mode.5"),
   TREASURE(5, "bonfie.mode.6"),
   RIDE(6, "bonfie.mode.7"),
   REST(7, "bonfie.mode.8");

   private final int id;
   private final String nameKey;

   private BonfieMode(int var3, String var4) {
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

   public static BonfieMode byId(int id) {
      for (BonfieMode var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return FOLLOW;
   }

   public BonfieMode next() {
      return byId((this.id + 1) % values().length);
   }
}
