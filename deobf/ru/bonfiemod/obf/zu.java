package ru.bonfiemod.obf;

import net.minecraft.class_2487;

public final class zu {
   private int tier;
   static final float UP2 = 35.0F;
   private float value = 45.0F;
   static final float DOWN2 = 28.0F;
   static final float UP3 = 70.0F;
   static final float START = 45.0F;
   static final float DOWN3 = 62.0F;
   static final float MAX = 100.0F;
   public static final int TIERS = 3;

   public void write(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      var2.method_10548("Value", this.value);
      var2.method_10569("Tier", this.tier);
      nbt.method_10566("SisterScale", var2);
   }

   public int tier() {
      return this.tier;
   }

   int add(float delta) {
      this.value = Math.max(0.0F, Math.min(100.0F, this.value + delta));
      int var2 = this.tier;
      if (this.tier < 3 && this.value >= 70.0F) {
         this.tier = 3;
      } else if (this.tier < 2 && this.value >= 35.0F) {
         this.tier = 2;
      }

      if (this.tier == 3 && this.value < 62.0F) {
         this.tier = this.value < 28.0F ? 1 : 2;
      } else if (this.tier == 2 && this.value < 28.0F) {
         this.tier = 1;
      }

      return Integer.compare(this.tier, var2);
   }

   public float value() {
      return this.value;
   }

   public zu() {
      this.tier = 2;
   }

   public void read(class_2487 nbt) {
      if (nbt.method_10545("SisterScale")) {
         class_2487 var2 = nbt.method_10562("SisterScale");
         this.value = Math.max(0.0F, Math.min(100.0F, var2.method_10583("Value")));
         this.tier = Math.max(1, Math.min(3, var2.method_10550("Tier")));
      }
   }
}
