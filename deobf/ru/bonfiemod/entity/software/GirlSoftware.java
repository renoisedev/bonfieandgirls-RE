package ru.bonfiemod.entity.software;

import net.minecraft.class_2561;

public enum GirlSoftware {
   BASE(1, 3, 1.0F, 0.0, 1.0F),
   UPDATE_2(2, 5, 0.8F, 12.5, 1.25F);

   private final int version;
   private final int batteryDays;
   private final float wearFactor;
   private final double bonusHealth;
   private final float workFactor;

   private GirlSoftware(int var3, int var4, float var5, double var6, float var8) {
      this.version = var3;
      this.batteryDays = var4;
      this.wearFactor = var5;
      this.bonusHealth = var6;
      this.workFactor = var8;
   }

   public int version() {
      return this.version;
   }

   public int batteryDays() {
      return this.batteryDays;
   }

   public float wearFactor() {
      return this.wearFactor;
   }

   public double bonusHealth() {
      return this.bonusHealth;
   }

   public float workFactor() {
      return this.workFactor;
   }

   public static GirlSoftware latest() {
      GirlSoftware[] var0 = values();
      return var0[var0.length - 1];
   }

   public static GirlSoftware byVersion(int value) {
      for (GirlSoftware var4 : values()) {
         if (var4.version == value) {
            return var4;
         }
      }

      return BASE;
   }

   public String display() {
      return this.version + ".0";
   }

   public static class_2561 systemName(class_2561 girlName, GirlSoftware software) {
      return class_2561.method_43469("bonfie.software.system_name", new Object[]{girlName, software.display()});
   }
}
