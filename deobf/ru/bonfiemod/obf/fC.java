package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_5481;

@Environment(EnvType.CLIENT)
public abstract class fC<T> extends class_437 {
   protected static final int ROW_H = 28;
   protected final class_437 parent;
   protected int listW;
   protected List<T> rows = List.of();
   protected int listX;
   protected int listH;
   protected int listY;
   protected int scroll;

   protected fC(class_2561 title, class_437 parent) {
      super(title);
      this.parent = parentx;
   }

   protected abstract List<T> load();

   protected abstract void renderRow(class_332 var1, T var2, int var3, int var4, int var5, boolean var6);

   public boolean method_25402(double mx, double my, int button) {
      if (super.method_25402(mx, my, button)) {
         return true;
      } else {
         if (mx >= this.listX && mx < this.listX + this.listW && my >= this.listY && my < this.listY + this.listH) {
            int var6 = this.scroll + (int)((my - this.listY) / 28.0);
            if (var6 >= 0 && var6 < this.rows.size()) {
               this.clicked(this.rows.get(var6), button, mx, this.listX + 7, this.listW - 14);
               return true;
            }
         }

         return false;
      }
   }

   public boolean method_25421() {
      return false;
   }

   protected void method_25426() {
      this.rows = this.load();
      this.listW = Math.min(this.field_22789 - 28, 460);
      this.listX = (this.field_22789 - this.listW) / 2;
      this.listY = this.subtitle() == null ? 26 : 36;
      this.listH = this.field_22790 - this.listY - this.footer() - 4;
      this.initButtons();
   }

   protected class_2561 subtitle() {
      return null;
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      ctx.method_25294(0, 0, this.field_22789, this.field_22790, -804254183);
      fW.text(ctx, this.field_22785, (this.field_22789 - Math.min(this.listW, this.field_22793.method_27525(this.field_22785))) / 2, 9, this.listW, -28220);
      class_2561 var5 = this.subtitle();
      if (var5 != null) {
         fW.text(ctx, var5, (this.field_22789 - Math.min(this.listW, this.field_22793.method_27525(var5))) / 2, 22, this.listW, -4806203);
      }

      fW.panel(ctx, this.listX - 3, this.listY - 3, this.listW + 6, this.listH + 6);
      if (this.rows.isEmpty()) {
         int var6 = this.listY + 10;

         for (class_5481 var8 : this.field_22793.method_1728(this.emptyText(), this.listW - 20)) {
            ctx.method_35719(this.field_22793, var8, this.field_22789 / 2, var6, -3161133);
            var6 += 10;
         }
      }

      this.scroll = class_3532.method_15340(this.scroll, 0, Math.max(0, this.rows.size() - this.perPage()));
      ctx.method_44379(this.listX, this.listY, this.listX + this.listW, this.listY + this.listH);
      int var9 = this.listY;

      for (int var10 = this.scroll; var10 < this.rows.size() && var9 < this.listY + this.listH; var10++) {
         boolean var12 = mouseX >= this.listX && mouseX < this.listX + this.listW && mouseY >= var9 && mouseY < var9 + 28 && mouseY < this.listY + this.listH;
         ctx.method_25294(this.listX + 1, var9 + 1, this.listX + this.listW - 1, var9 + 28 - 2, var12 ? -12833469 : -14409680);
         if (var12) {
            ctx.method_25294(this.listX + 1, var9 + 2, this.listX + 3, var9 + 28 - 3, -28220);
         }

         this.renderRow(ctx, this.rows.get(var10), this.listX + 7, var9 + 3, this.listW - 14, var12);
         var9 += 28;
      }

      ctx.method_44380();
      if (this.rows.size() > this.perPage()) {
         int var11 = Math.max(9, this.listH * this.perPage() / this.rows.size());
         int var13 = this.listY + (this.listH - var11) * this.scroll / Math.max(1, this.rows.size() - this.perPage());
         ctx.method_25294(this.listX + this.listW + 2, var13, this.listX + this.listW + 4, var13 + var11, -28220);
      }

      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   protected int footer() {
      return 26;
   }

   public boolean method_25401(double mx, double my, double amount) {
      this.scroll = this.scroll - (int)Math.signum(amount);
      return true;
   }

   private int perPage() {
      return Math.max(1, this.listH / 28);
   }

   protected abstract class_2561 emptyText();

   protected abstract void initButtons();

   protected abstract void clicked(T var1, int var2, double var3, int var5, int var6);
}
