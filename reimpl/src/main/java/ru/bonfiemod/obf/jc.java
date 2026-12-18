package ru.bonfiemod.obf;

import net.minecraft.class_327;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.jb;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.lC;
import ru.bonfiemod.obf.ov;
import java.util.List;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5481;

public final class jc extends class_437 {
   int y;
   static final int GOLD = -11380;
   int h;
   static final int MINT = -7350092;
   final long openedAt = class_156.method_658();
   static final int PINK = -1470539;
   int cardH;
   final class_437 parent;
   int cardY;
   int w;
   int cardW;
   int x;
   final boolean firstChoice;

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      float var5 = Math.min(1.0F, (float)(class_156.method_658() - this.openedAt) / 400.0F);
      ctx.method_25296(this.x, this.y, this.x + this.w, this.y + this.h, kN.alpha(2104108, (int)(245.0F * var5)), kN.alpha(1512480, (int)(248.0F * var5)));
      kN.outline(ctx, this.x, this.y, this.w, this.h, kN.alpha(-1470539, 70));
      ctx.method_25296(this.x + 1, this.y + 1, this.x + this.w - 1, this.y + 3, -11380, -1470539);
      ctx.method_27534(this.field_22793, this.field_22785.method_27661().method_27694(s -> s.method_10982(true)), this.x + this.w / 2, this.y + 14, -1);
      List<net.minecraft.class_5481> var6 = this.field_22793.method_1728(class_2561.method_43471("bonfie.play_style.subtitle"), this.w - 30);

      for (int var7 = 0; var7 < Math.min(2, var6.size()); var7++) {
         ctx.method_35719(this.field_22793, (class_5481)var6.get(var7), this.x + this.w / 2, this.y + 28 + var7 * 10, -3556906);
      }

      super.method_25394(ctx, mouseX, mouseY, delta);
      int var10 = this.firstChoice ? this.y + this.h - 22 : this.y + this.h - 46;
      List<net.minecraft.class_5481> var8 = this.field_22793.method_1728(class_2561.method_43471("bonfie.play_style.footer"), this.w - 30);

      for (int var9 = 0; var9 < Math.min(2, var8.size()); var9++) {
         ctx.method_35719(this.field_22793, (class_5481)var8.get(var9), this.x + this.w / 2, var10 + var9 * 10, -6385746);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public jc(class_437 parent, boolean firstChoice) {
      super(class_2561.method_43471("bonfie.play_style.title"));
      this.parent = parent;
      this.firstChoice = firstChoice;
   }

   void pick(boolean simple) {
      ov.choose(simple);
      if (this.field_22787 != null) {
         if (this.field_22787.field_1724 != null) {
            this.field_22787
               .field_1724
               .method_7353(class_2561.method_43471(simple ? "bonfie.play_style.chosen_simple" : "bonfie.play_style.chosen_extended"), false);
         }

         this.field_22787.method_1507(this.firstChoice ? null : this.parent);
      }
   }

   protected void method_25426() {
      this.w = Math.min(520, this.field_22789 - 24);
      this.h = Math.min(300, this.field_22790 - 20);
      this.x = (this.field_22789 - this.w) / 2;
      this.y = (this.field_22790 - this.h) / 2;
      this.cardW = (this.w - 36) / 2;
      this.cardY = this.y + 52;
      this.cardH = this.h - 52 - (this.firstChoice ? 30 : 56);
      this.method_37063(new jb(this, this.x + 12, this.cardY, this.cardW, this.cardH, false));
      this.method_37063(new jb(this, this.x + 24 + this.cardW, this.cardY, this.cardW, this.cardH, true));
      if (!this.firstChoice) {
         this.method_37063(
            lC.of(class_2561.method_43471("bonfie.play_style.back"), b -> this.method_25419())
               .dimensions(this.x + this.w / 2 - 60, this.y + this.h - 30, 120, 20)
               .build()
         );
      }
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   public boolean method_25422() {
      return !this.firstChoice;
   }

    static /* synthetic */ class_327 access$000(jc jc2) {
        return jc2.field_22793;
    }

    static /* synthetic */ class_327 access$300(jc jc2) {
        return jc2.field_22793;
    }

    static /* synthetic */ class_327 access$600(jc jc2) {
        return jc2.field_22793;
    }

    static /* synthetic */ class_327 access$400(jc jc2) {
        return jc2.field_22793;
    }

    static /* synthetic */ class_327 access$500(jc jc2) {
        return jc2.field_22793;
    }

    static /* synthetic */ class_327 access$200(jc jc2) {
        return jc2.field_22793;
    }

    static /* synthetic */ class_327 access$100(jc jc2) {
        return jc2.field_22793;
    }

}
