package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_5481;

@Environment(EnvType.CLIENT)
public final class fq extends class_437 implements fL {
   private int bottom;
   private List<class_5481> lines = new ArrayList<>();
   private int scroll;
   private int textX;
   private int textW;
   private int top;
   private fn entry;
   private int topicScroll;
   private final class_437 parent;
   private fo topic;
   private int listW;
   private static final int TOPIC_ROW = 15;

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      ctx.method_25294(0, 0, this.field_22789, this.field_22790, -267317220);
      ctx.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 8, -28220);
      int var5 = this.top;
      fo[] var6 = fo.values();
      int var7 = Math.max(1, (this.bottom - this.top) / 15);
      this.topicScroll = class_3532.method_15340(this.topicScroll, 0, Math.max(0, var6.length - var7));
      ctx.method_44379(5, this.top, this.listW + 1, this.bottom);

      for (int var8 = this.topicScroll; var8 < Math.min(var6.length, this.topicScroll + var7); var8++) {
         fo var9 = var6[var8];
         boolean var10 = var9 == this.topic && this.entry == null;
         boolean var11 = mouseX >= 6 && mouseX < this.listW && mouseY >= var5 && mouseY < var5 + 15;
         if (var10 || var11) {
            ctx.method_25294(6, var5, this.listW, var5 + 15 - 1, var10 ? -12242875 : -13686469);
         }

         if (var10) {
            ctx.method_25294(6, var5 + 1, 8, var5 + 15 - 2, -28220);
         }

         fW.text(ctx, var9.title(), 11, var5 + 3, this.listW - 18, var9 == this.topic ? -726025 : -4806203);
         var5 += 15;
      }

      ctx.method_44380();
      if (var6.length > var7) {
         int var12 = Math.max(8, (this.bottom - this.top) * var7 / var6.length);
         int var14 = this.top + (this.bottom - this.top - var12) * this.topicScroll / Math.max(1, var6.length - var7);
         ctx.method_25294(this.listW, var14, this.listW + 2, var14 + var12, -28220);
      }

      ctx.method_25294(this.listW + 5, this.top, this.listW + 6, this.bottom, -12569009);
      int var13 = (this.bottom - this.top) / 10;
      this.scroll = class_3532.method_15340(this.scroll, 0, Math.max(0, this.lines.size() - var13));
      ctx.method_44379(this.textX, this.top, this.textX + this.textW, this.bottom);
      int var15 = this.top;

      for (int var16 = this.scroll; var16 < this.lines.size() && var15 < this.bottom; var16++) {
         ctx.method_51430(this.field_22793, this.lines.get(var16), this.textX, var15, -1186834, false);
         var15 += 10;
      }

      ctx.method_44380();
      if (this.lines.size() > var13) {
         ctx.method_51439(
            this.field_22793,
            class_2561.method_43471("bonfie.director.help_scroll").method_27692(class_124.field_1080),
            this.textX,
            this.bottom + 2,
            -6516829,
            false
         );
      }

      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   public boolean method_25401(double mx, double my, double amount) {
      if (mx < this.listW + 5) {
         this.topicScroll = this.topicScroll - (int)Math.signum(amount) * 3;
         return true;
      } else {
         this.scroll = this.scroll - (int)Math.signum(amount) * 3;
         return true;
      }
   }

   private void layout() {
      this.lines = new ArrayList<>();
      if (this.entry != null) {
         this.lines
            .addAll(
               this.field_22793
                  .method_1728(this.entry.tip().method_27661().method_27695(new class_124[]{class_124.field_1067, class_124.field_1076}), this.textW)
            );
         this.lines.add(class_5481.field_26385);
         this.addParagraphs(this.entry.body());
         this.lines.add(class_5481.field_26385);
         this.lines
            .addAll(
               this.field_22793
                  .method_1728(
                     class_2561.method_43469("bonfie.director.help_section", new Object[]{this.topic.title()}).method_27692(class_124.field_1065), this.textW
                  )
            );
         this.lines.add(class_5481.field_26385);
      } else {
         this.lines
            .addAll(
               this.field_22793
                  .method_1728(this.topic.title().method_27661().method_27695(new class_124[]{class_124.field_1067, class_124.field_1076}), this.textW)
            );
         this.lines.add(class_5481.field_26385);
      }

      this.addParagraphs(this.topic.body());
      this.scroll = 0;
   }

   public boolean method_25402(double mx, double my, int button) {
      if (button == 0 && mx >= 6.0 && mx < this.listW && my >= this.top && my < this.bottom) {
         int var6 = this.topicScroll + (int)((my - this.top) / 15.0);
         fo[] var7 = fo.values();
         if (var6 >= 0 && var6 < var7.length) {
            this.topic = var7[var6];
            this.entry = null;
            this.layout();
            return true;
         }
      }

      return super.method_25402(mx, my, button);
   }

   private void addParagraphs(class_2561 body) {
      for (String var5 : body.getString().split("\n", -1)) {
         if (var5.isEmpty()) {
            this.lines.add(class_5481.field_26385);
         } else {
            this.lines.addAll(this.field_22793.method_1728(class_2561.method_43470(var5), this.textW));
         }
      }
   }

   public boolean method_25404(int key, int scan, int mods) {
      if (key == 290) {
         this.method_25419();
         return true;
      } else if (key == 264 || key == 267) {
         this.scroll += key == 264 ? 1 : 10;
         return true;
      } else if (key != 265 && key != 266) {
         return super.method_25404(key, scan, mods);
      } else {
         this.scroll -= key == 265 ? 1 : 10;
         return true;
      }
   }

   protected void method_25426() {
      this.listW = class_3532.method_15340(this.field_22789 / 4, 110, 170);
      this.top = 24;
      this.bottom = this.field_22790 - 26;
      int var1 = Math.max(1, (this.bottom - this.top) / 15);
      this.topicScroll = class_3532.method_15340(this.topic.ordinal() - var1 / 2, 0, Math.max(0, fo.values().length - var1));
      this.textX = this.listW + 12;
      this.textW = this.field_22789 - this.textX - 12;
      this.method_37063(
         fW.builder(class_2561.method_43471("bonfie.director.btn.back"), b -> this.method_25419())
            .dimensions(this.field_22789 / 2 - 50, this.field_22790 - 22, 100, 18)
            .build()
      );
      this.layout();
   }

   public fq(class_437 parent, fn entry, fo topic) {
      super(class_2561.method_43471("bonfie.director.help_title"));
      this.parent = parentx;
      this.entry = entryx;
      this.topic = topicx == null ? fo.OVERVIEW : topicx;
   }
}
