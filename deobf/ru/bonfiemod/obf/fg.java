package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;

final class fg {
   private final int x;
   private static final int ITEM_H = 11;
   private final int h;
   private final int y;
   private final List<ff> items;
   private final int w;

   void click(double mx, double my) {
      int var5 = this.indexAt(mx, my);
      if (var5 >= 0 && var5 < this.items.size() && this.items.get(var5).enabled()) {
         this.items.get(var5).run().run();
      }
   }

   fg(fh var1, int var2, int var3) {
      this.this$0 = var1;
      this.items = new ArrayList<>();
      boolean var4 = !var1.ed.selection.isEmpty();
      boolean var5 = var1.ed.selectedMoments() >= 2;
      this.items.add(new ff("bonfie.director.km.copy", "Ctrl+C", fp.K_COPY, var4, var1::copy));
      this.items.add(new ff("bonfie.director.km.paste", "Ctrl+V", fp.K_PASTE, var1.ed.hasKeyClip(), () -> {
         this.this$0.toast(class_2561.method_43469("bonfie.director.msg.keys_pasted", new Object[]{this.this$0.ed.pasteKeys(this.this$0.ed.time)}));
         fh.access$1100(this.this$0);
      }));
      this.items.add(new ff("bonfie.director.km.duplicate", "Ctrl+D", fp.K_DUPLICATE, var4, var1::duplicate));
      this.items.add(new ff("bonfie.director.km.delete", "Del", fp.K_DELETE, var4, var1::deleteKeys));
      this.items.add(new ff("bonfie.director.km.select_all", "Ctrl+A", fp.K_SELECT_ALL, true, () -> {
         this.this$0.ed.selectAll();
         fh.access$1000(this.this$0);
      }));
      this.items.add(new ff("bonfie.director.km.deselect", "", fp.K_DESELECT, var4, () -> {
         this.this$0.ed.selection.clear();
         fh.access$900(this.this$0);
      }));
      this.items.add(new ff("bonfie.director.km.ease", "", fp.K_EASE, var4, var1::cycleEase));
      this.items.add(new ff("bonfie.director.km.reverse", "", fp.K_REVERSE, var5, () -> {
         this.this$0.ed.reverseSelected();
         fh.access$800(this.this$0);
      }));
      this.items.add(new ff("bonfie.director.km.stretch", "", fp.K_STRETCH, var5, () -> {
         this.this$0.ed.scaleSelected(2.0F);
         fh.access$700(this.this$0);
      }));
      this.items.add(new ff("bonfie.director.km.shrink", "", fp.K_SHRINK, var5, () -> {
         this.this$0.ed.scaleSelected(0.5F);
         fh.access$600(this.this$0);
      }));
      this.items.add(new ff("bonfie.director.km.fit", "", fp.K_FIT, true, () -> {
         this.this$0.ed.fitLength();
         fh.access$500(this.this$0);
      }));
      int var6 = 0;

      for (ff var8 : this.items) {
         var6 = Math.max(var6, fh.access$000(var1).method_27525(class_2561.method_43471(var8.labelKey())) + 14 + fh.access$100(var1).method_1727(var8.hotkey()));
      }

      this.w = var6 + 10;
      this.h = this.items.size() * 11 + 4;
      this.x = class_3532.method_15340(var2, 0, var1.field_22789 - this.w);
      this.y = class_3532.method_15340(var3 - this.h, 0, var1.field_22790 - this.h);
   }

   void render(class_332 ctx, int mx, int my) {
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(0.0F, 0.0F, 400.0F);
      ctx.method_25294(this.x, this.y, this.x + this.w, this.y + this.h, -267120616);
      ctx.method_49601(this.x, this.y, this.w, this.h, -12569009);
      int var4 = this.indexAt(mx, my);

      for (int var5 = 0; var5 < this.items.size(); var5++) {
         ff var6 = this.items.get(var5);
         int var7 = this.y + 2 + var5 * 11;
         if (var5 == var4 && var6.enabled()) {
            ctx.method_25294(this.x + 1, var7, this.x + this.w - 1, var7 + 11, -2132255334);
         }

         int var8 = var6.enabled() ? -726025 : -4806203;
         ctx.method_51439(fh.access$200(this.this$0), class_2561.method_43471(var6.labelKey()), this.x + 5, var7 + 2, var8, false);
         if (!var6.hotkey().isEmpty()) {
            ctx.method_51439(
               fh.access$300(this.this$0),
               class_2561.method_43470(var6.hotkey()),
               this.x + this.w - 5 - fh.access$400(this.this$0).method_1727(var6.hotkey()),
               var7 + 2,
               -4806203,
               false
            );
         }
      }

      ctx.method_51448().method_22909();
   }

   private int indexAt(double mx, double my) {
      return !(mx < this.x) && !(mx >= this.x + this.w) && !(my < this.y + 2) && !(my >= this.y + this.h - 2) ? (int)((my - this.y - 2.0) / 11.0) : -1;
   }

   fn helpAt(double mx, double my) {
      int var5 = this.indexAt(mx, my);
      return var5 >= 0 && var5 < this.items.size() ? this.items.get(var5).help() : null;
   }
}
