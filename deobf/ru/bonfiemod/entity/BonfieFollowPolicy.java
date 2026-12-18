package ru.bonfiemod.entity;

import net.minecraft.class_2561;

public enum BonfieFollowPolicy {
   PASSIVE(0, "bonfie.follow_policy.1"),
   HOSTILE_ONLY(1, "bonfie.follow_policy.2"),
   ALL(2, "bonfie.follow_policy.3");

   private final int id;
   private final String nameKey;

   private BonfieFollowPolicy(int var3, String var4) {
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

   public static BonfieFollowPolicy byId(int id) {
      for (BonfieFollowPolicy var4 : values()) {
         if (var4.id == idx) {
            return var4;
         }
      }

      return HOSTILE_ONLY;
   }
}
