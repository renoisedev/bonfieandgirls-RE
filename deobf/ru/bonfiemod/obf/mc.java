package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class mc extends class_4185 {
   private long pressedAt;
   private boolean locked;
   private final boolean selected;

   public void method_25306() {
      if (this.field_22763 && lv.press(this, () -> super.method_25306())) {
         this.pressedAt = class_156.method_658();
      }
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      int var5 = this.method_46426();
      int var6 = this.method_46427();
      int var7 = this.method_25368();
      int var8 = this.method_25364();
      boolean var9 = this.field_22763 && (this.method_49606() || this.method_25370());
      int var10 = !this.field_22763 ? -11320495 : (this.selected ? -5643041 : (var9 ? -28227 : -7777153));
      context.method_51448().method_22903();
      context.method_51448().method_46416(0.0F, lv.pressAmount(this.pressedAt), 0.0F);
      context.method_25294(var5, var6, var5 + var7, var6 + var8, this.selected ? -416073653 : (var9 ? -295423153 : -802349518));
      context.method_25294(var5, var6, var5 + var7, var6 + 1, var10);
      context.method_25294(var5, var6 + var8 - 1, var5 + var7, var6 + var8, this.selected ? var10 : -11259057);
      if (this.selected || var9) {
         context.method_25294(var5, var6 + 1, var5 + 2, var6 + var8 - 1, var10);
      }

      class_327 var11 = class_310.method_1551().field_1772;
      int var12 = this.locked ? 22 : 12;
      String var13 = mg.fit(var11, this.method_25369().getString(), var7 - var12);
      if (this.locked) {
         int var14 = var5 + 5;
         int var15 = var6 + (var8 - 9) / 2;
         context.method_25294(var14 + 1, var15 + 4, var14 + 9, var15 + 10, -5076316);
         context.method_25294(var14 + 2, var15, var14 + 8, var15 + 1, -5076316);
         context.method_25294(var14 + 1, var15 + 1, var14 + 3, var15 + 5, -5076316);
         context.method_25294(var14 + 7, var15 + 1, var14 + 9, var15 + 5, -5076316);
         context.method_25294(var14 + 4, var15 + 6, var14 + 6, var15 + 8, -12177087);
      }

      context.method_25300(
         var11,
         var13,
         var5 + (var7 + (this.locked ? 10 : 0)) / 2,
         var6 + (var8 - 8) / 2,
         !this.field_22763 ? -6518888 : (this.selected ? -2621447 : (var9 ? -1 : -3849))
      );
      context.method_51448().method_22909();
   }

   mc(int x, int y, int w, int h, class_2561 text, boolean selected, class_4241 action) {
      super(x, y, w, h, text, action, field_40754);
      this.selected = selectedx;
   }

   public void method_25354(class_1144 manager) {
      kJ.play(manager, false);
   }
}
