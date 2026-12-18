package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ho extends class_437 {
   private static final int PANEL_W = 268;
   private static final int ROW_H = 16;
   private int panelH;
   private int panelLeft;
   private static final int PAD = 8;
   private final List<class_2561> lines;
   private final class_437 parent;
   private int panelTop;
   private final Runnable onConfirm;

   protected void method_25426() {
      byte var1 = 11;
      this.panelH = 24 + this.lines.size() * var1 + 10 + 32 + 4 + 8;
      this.panelLeft = this.field_22789 / 2 - 134;
      this.panelTop = this.field_22790 / 2 - this.panelH / 2;
      int var2 = this.panelTop + 24 + this.lines.size() * var1 + 10;
      short var3 = 252;
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 8,
            var2,
            var3,
            16,
            class_2561.method_43471("bonfie.confirm_screen.1"),
            b -> this.onConfirm.run(),
            new class_1799(class_1802.field_8131),
            this.palette()
         )
      );
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 8,
            var2 + 16 + 4,
            var3,
            16,
            class_2561.method_43471("bonfie.confirm_screen.2"),
            b -> this.field_22787.method_1507(this.parent),
            new class_1799(class_1802.field_8077),
            this.palette()
         )
      );
   }

   public ho(class_2561 title, class_437 parent, List<class_2561> lines, Runnable onConfirm) {
      super(title);
      this.parent = parentx;
      this.lines = linesx;
      this.onConfirm = onConfirmx;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      iV var5 = this.palette();
      iX.drawPanel(context, this.panelLeft, this.panelTop, 268, this.panelH, var5);
      int var6 = this.field_22789 / 2;
      context.method_25300(this.field_22793, String.format(var5.deco(), this.field_22785.getString()), var6, this.panelTop + 6, var5.title());
      int var7 = this.panelTop + 24;

      for (class_2561 var9 : this.lines) {
         context.method_27534(this.field_22793, var9, var6, var7, var5.label());
         var7 += 11;
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   public boolean method_25421() {
      return false;
   }

   private iV palette() {
      return this.parent instanceof iX var1 ? var1.pal() : iX.BONFIE_PALETTE;
   }

   public class_437 parent() {
      return this.parent;
   }
}
