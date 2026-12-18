package ru.bonfiemod.obf;

import java.util.function.Supplier;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;

final class mi extends class_4185 {
   public final mk this$0;
   final String flag;
   final int localX;
   final int localY;

   mi(mk var1, int var2, int var3, int var4, int var5, class_2561 var6, Runnable var7, String var8) {
      super(var2, var3, var4, var5, var6, ignored -> var7.run(), Supplier::get);
      this.this$0 = var1;
      this.localX = var2;
      this.localY = var3;
      this.flag = var8;
      this.place();
   }

   void place() {
      mh var1 = this.this$0.layout();
      this.method_46421(var1.x + this.localX);
      this.method_46419(var1.y + this.localY);
      this.field_22763 = !this.this$0.closing && !this.this$0.changingLanguage && this.this$0.progress() > 0.15F;
   }

   public void method_48579(class_332 context, int mx, int my, float delta) {
      this.place();
      float var5 = this.this$0.progress();
      if (!(var5 < 0.02F)) {
         boolean var6 = this.flag != null && this.flag.equals(class_310.method_1551().method_1526().method_4669());
         int var7 = var6 ? -10871 : (!this.method_49606() && !this.method_25370() ? -8365970 : -25925);
         context.method_25296(
            this.method_46426(),
            this.method_46427(),
            this.method_46426() + this.method_25368(),
            this.method_46427() + this.method_25364(),
            mk.color(var6 ? -263442112 : -433053645, var5),
            mk.color(-433907412, var5)
         );
         kN.outline(context, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), mk.color(var7, var5));
         class_327 var8 = class_310.method_1551().field_1772;
         int var9 = this.method_46426() + this.method_25368() / 2;
         int var10 = this.method_46427() + (this.method_25364() - 9) / 2;
         if (this.flag != null) {
            mk.flag(context, this.method_46426() + 10, this.method_46427() + (this.method_25364() - 16) / 2, this.flag, var5);
            int var11 = this.method_25368() - 50;
            context.method_25303(var8, var8.method_27523(this.method_25369().getString(), var11), this.method_46426() + 43, var10, mk.color(-660749, var5));
         } else {
            context.method_27534(var8, this.method_25369(), var9, var10, mk.color(-660749, var5));
         }
      }
   }
}
