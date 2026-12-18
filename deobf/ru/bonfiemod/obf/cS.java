package ru.bonfiemod.obf;

import net.minecraft.class_310;
import net.minecraft.class_744;
import net.minecraft.class_746;

final class cS extends class_744 {
   boolean walking;
   boolean frozen;
   boolean moving;
   int turn;
   final class_744 inner;

   cS(class_744 inner) {
      this.inner = innerx;
   }

   public void method_3129(boolean slowDown, float f) {
      this.inner.method_3129(slowDown, f);
      this.field_3910 = this.inner.field_3910;
      this.field_3909 = this.inner.field_3909;
      this.field_3908 = this.inner.field_3908;
      this.field_3906 = this.inner.field_3906;
      this.field_3903 = this.inner.field_3903;
      this.field_3904 = this.frozen ? false : this.inner.field_3904;
      float var3 = this.inner.field_3905;
      this.turn = this.inner.field_3908 == this.inner.field_3906 ? 0 : (this.inner.field_3908 ? -1 : 1);
      float var4 = 0.0F;
      this.walking = var3 != 0.0F;
      this.moving = var3 != 0.0F || this.turn != 0;
      class_746 var5 = class_310.method_1551().field_1724;
      if (!this.frozen && var5 != null) {
         double var6 = Math.toRadians(cT.pair);
         double var8 = Math.toRadians(var5.method_36454());
         double var10 = var4 * Math.cos(var6) - var3 * Math.sin(var6);
         double var12 = var3 * Math.cos(var6) + var4 * Math.sin(var6);
         this.field_3907 = (float)(var10 * Math.cos(var8) + var12 * Math.sin(var8));
         this.field_3905 = (float)(-var10 * Math.sin(var8) + var12 * Math.cos(var8));
      } else {
         this.field_3905 = 0.0F;
         this.field_3907 = 0.0F;
      }
   }
}
