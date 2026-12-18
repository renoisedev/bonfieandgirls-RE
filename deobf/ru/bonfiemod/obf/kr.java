package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_357;
import net.minecraft.class_437;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

public final class kr extends class_437 {
   private static final int SCROLLBAR_WIDTH = 4;
   private static final int LIST_BOTTOM_GAP = 36;
   private static final class_2960 TOUCH_FONT = new class_2960("bonfie", "touch");
   private double scroll;
   private final int entityId;
   private static final int LIST_TOP = 44;
   private static final int PANEL_WIDTH = 280;
   private static final int ROW_HEIGHT = 22;
   private final List<class_357> rows = new ArrayList<>();

   private static class_2561 touchText(class_2561 text, int color) {
      return text.method_27661().method_27694(style -> style.method_27704(TOUCH_FONT).method_36139(color & 16777215));
   }

   private int contentHeight() {
      return DirectTouchPart.values().length * 22;
   }

   public kr(int entityId) {
      super(class_2561.method_43471("bonfie.touch.parts.title"));
      this.entityId = entityIdx;
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      this.scroll -= amount * 22.0;
      this.layout();
      return true;
   }

   private int listBottom() {
      return this.field_22790 - 36;
   }

   private void drawScrollbar(class_332 context) {
      int var2 = this.maxScroll();
      if (var2 > 0) {
         int var3 = (this.field_22789 - 280) / 2 + 280 - 4 + 2;
         byte var4 = 44;
         int var5 = this.listBottom();
         int var6 = var5 - var4;
         int var7 = Math.max(16, var6 * var6 / this.contentHeight());
         int var8 = var4 + (int)((var6 - var7) * (this.scroll / var2));
         iV var9 = this.palette();
         context.method_25294(var3, var4, var3 + 4, var5, 1610612736 | var9.panelBot() & 16777215);
         context.method_25294(var3, var8, var3 + 4, var8 + var7, var9.accent());
      }
   }

   public boolean method_25421() {
      return false;
   }

   private int maxScroll() {
      return Math.max(0, this.contentHeight() - (this.listBottom() - 44));
   }

   protected void method_25426() {
      this.rows.clear();
      int var1 = (this.field_22789 - 280) / 2;
      iV var2 = this.palette();

      for (DirectTouchPart var6 : DirectTouchPart.values()) {
         kq var7 = new kq(var1, 0, 270, 20, var6, var2);
         this.rows.add(var7);
         this.method_37063(var7);
      }

      this.method_37063(lC.of(touchText(class_2561.method_43471("bonfie.touch.parts.reset"), var2.label()), button -> {
         for (DirectTouchPart var5 : DirectTouchPart.values()) {
            cI.setTouchPart(var5.name(), 100);
         }

         this.method_41843();
      }).dimensions(var1, this.field_22790 - 28, 136, 20).build());
      this.method_37063(
         lC.of(touchText(class_2561.method_43471("bonfie.settings_screen.14"), var2.label()), button -> this.field_22787.method_1507(new ks(this.entityId)))
            .dimensions(var1 + 140 + 4, this.field_22790 - 28, 136, 20)
            .build()
      );
      this.layout();
   }

   private iV palette() {
      return iX.paletteFor(iX.companionVariant(this.entityId));
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      iV var5 = this.palette();
      context.method_27534(this.field_22793, touchText(this.field_22785, var5.title()), this.field_22789 / 2, 16, var5.title());
      context.method_27534(
         this.field_22793, touchText(class_2561.method_43471("bonfie.touch.parts.hint"), var5.subtitle()), this.field_22789 / 2, 29, var5.subtitle()
      );
      super.method_25394(context, mouseX, mouseY, delta);
      this.drawScrollbar(context);
   }

   private void layout() {
      this.scroll = Math.max(0.0, Math.min(this.scroll, (double)this.maxScroll()));

      for (int var1 = 0; var1 < this.rows.size(); var1++) {
         class_357 var2 = this.rows.get(var1);
         int var3 = 44 + var1 * 22 - (int)this.scroll;
         var2.method_46419(var3);
         var2.field_22764 = var3 >= 22 && var3 <= this.listBottom();
         var2.field_22763 = var2.field_22764;
      }
   }
}
