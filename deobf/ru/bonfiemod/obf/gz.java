package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_7919;

public final class gz extends class_437 {
   private boolean remember;
   private int panelW;
   private int panelTop;
   private static final int PANEL_W = 440;
   private static final int PAD = 14;
   private static final int BUTTON_H = 20;
   private final class_437 parent;
   private final Runnable onConfirm;
   private List<class_5481> warningLines = List.of();
   private static final int BUTTON_GAP = 4;
   private int panelH;

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      this.reject();
   }

   private void accept() {
      cI.setRememberAgeConfirmation(this.remember);
      cI.flush();
      this.onConfirm.run();
      if (this.field_22787.field_1755 == this) {
         this.field_22787.method_1507(this.parent);
      }
   }

   protected void method_25426() {
      this.panelW = Math.min(440, this.field_22789 - 24);
      int var1 = this.panelW - 28;
      this.warningLines = this.field_22793.method_1728(class_2561.method_43471("bonfie.age_warning.text"), var1);
      byte var2 = 11;
      class_5250 var3 = class_2561.method_43471("bonfie.age_warning.accept");
      int var4 = this.field_22793.method_27525(var3) + 24;
      boolean var5 = var4 + this.field_22793.method_27525(this.rememberText()) + 24 + 4 <= var1;
      int var6 = var5 ? 2 : 3;
      this.panelH = 38 + this.warningLines.size() * var2 + 14 + 20 * var6 + 4 * (var6 - 1) + 14;
      this.panelTop = this.field_22790 / 2 - this.panelH / 2;
      int var7 = this.panelTop + 38 + this.warningLines.size() * var2 + 14;
      int var8 = this.field_22789 / 2 - this.panelW / 2 + 14;
      this.method_37063(lC.of(var3, button -> this.accept()).dimensions(var8, var7, var5 ? var4 : var1, 20).build());
      this.method_37063(
         lC.of(this.rememberText(), button -> {
               this.remember = !this.remember;
               button.method_25355(this.rememberText());
            })
            .dimensions(var5 ? var8 + var4 + 4 : var8, var5 ? var7 : var7 + 20 + 4, var5 ? var1 - var4 - 4 : var1, 20)
            .tooltip(class_7919.method_47407(class_2561.method_43471("bonfie.age_warning.remember_hint")))
            .build()
      );
      this.method_37063(
         lC.of(class_2561.method_43471("bonfie.age_warning.decline"), button -> this.reject()).dimensions(var8, var7 + (var6 - 1) * 24, var1, 20).build()
      );
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 / 2 - this.panelW / 2;
      iX.drawPanel(context, var5, this.panelTop, this.panelW, this.panelH, iX.paletteFor(null));
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, this.panelTop + 10, -1);
      int var6 = this.panelTop + 28;

      for (class_5481 var8 : this.warningLines) {
         context.method_35720(this.field_22793, var8, var5 + 14, var6, -2565928);
         var6 += 11;
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   private class_2561 rememberText() {
      return class_2561.method_43469("bonfie.age_warning.remember", new Object[]{class_2561.method_43471(this.remember ? "options.on" : "options.off")});
   }

   private void reject() {
      this.field_22787.method_1592();
   }

   public gz(class_437 parent, Runnable onConfirm) {
      super(class_2561.method_43471("bonfie.age_warning.title"));
      this.parent = parentx;
      this.onConfirm = onConfirmx;
   }
}
