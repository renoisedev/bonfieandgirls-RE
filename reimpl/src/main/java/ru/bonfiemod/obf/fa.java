package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_357;
import ru.bonfiemod.obf.fW;
import ru.bonfiemod.obf.fh;
import ru.bonfiemod.obf.sh;

final class fa extends class_357 {
   public final fh this$0;
   boolean dragging;
   final int axis;

   void sync(float v) {
      this.field_22753 = class_3532.method_15350((v - this.this$0.rangeMin()) / (this.this$0.rangeMax() - this.this$0.rangeMin()), 0.0, 1.0);
      this.method_25346();
   }

   protected void method_25346() {
        String string = this.axis == 0 ? "X" : (this.axis == 1 ? "Y" : "Z");
        float f = this.this$0.ed.value()[this.axis];
        String string2 = this.this$0.ed.channel == sh.ROTATION ? "\u00b0" : (this.this$0.ed.channel == sh.SCALE ? "\u00d7" : "");
        this.method_25355((class_2561)class_2561.method_43470((String)((Object)(((String)string) + "  " + (fh.fmt(f)) + (string2)))));
    }

   fa(fh var1, int var2, int var3, int var4, int var5, int var6) {
      super(var2, var3, var4, var5, class_2561.method_43473(), 0.5);
      this.this$0 = var1;
      this.axis = var6;
      this.method_25346();
   }

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      int var5 = this.axis == 0 ? -25444 : (this.axis == 1 ? -6363717 : -6895105);
      fW.slider(
         ctx,
         this.method_25369(),
         this.method_46426(),
         this.method_46427(),
         this.method_25368(),
         this.method_25364(),
         this.field_22753,
         var5,
         this.method_49606() || this.method_25370()
      );
   }

   protected void method_25344() {
      this.this$0.ed.setAxis(this.axis, this.this$0.snapValue(this.toValue(this.field_22753)));
      this.this$0.syncValues();
   }

   float toValue(double s) {
      return (float)(this.this$0.rangeMin() + s * (this.this$0.rangeMax() - this.this$0.rangeMin()));
   }

   public void method_25357(double mouseX, double mouseY) {
      this.dragging = false;
      super.method_25357(mouseX, mouseY);
   }

   public void method_25348(double mouseX, double mouseY) {
      this.this$0.ed.pushUndo();
      this.dragging = true;
      super.method_25348(mouseX, mouseY);
   }

   public void method_25354(class_1144 manager) {
      fW.click(manager, false);
   }
}
