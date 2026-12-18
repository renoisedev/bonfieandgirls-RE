package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

final class jb extends class_4185 {
   public final jc this$0;
   final boolean simple;

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.method_49606() || this.method_25370();
      boolean var6 = ov.isKnown() && ov.isSimple() == this.simple;
      int var7 = this.simple ? -7350092 : -11380;
      ctx.method_25296(
         this.method_46426(),
         this.method_46427(),
         this.method_46426() + this.field_22758,
         this.method_46427() + this.field_22759,
         var5 ? -533714888 : -1071506390,
         var5 ? -534503892 : -1072163808
      );
      kN.outline(ctx, this.method_46426(), this.method_46427(), this.field_22758, this.field_22759, !var5 && !var6 ? kN.alpha(var7, 110) : var7);
      ctx.method_25294(
         this.method_46426() + 1,
         this.method_46427() + 1,
         this.method_46426() + this.field_22758 - 1,
         this.method_46427() + 2,
         kN.alpha(var7, var5 ? 255 : 150)
      );
      ctx.method_27535(
         jc.access$000(this.this$0),
         this.method_25369().method_27661().method_27694(s -> s.method_10982(true)),
         this.method_46426() + 8,
         this.method_46427() + 8,
         var7
      );
      if (var6) {
         class_5250 var8 = class_2561.method_43471("bonfie.play_style.current");
         ctx.method_27535(
            jc.access$100(this.this$0),
            var8,
            this.method_46426() + this.field_22758 - 8 - jc.access$200(this.this$0).method_27525(var8),
            this.method_46427() + 8,
            -4740922
         );
      }

      String var14 = this.simple ? "bonfie.play_style.simple_desc" : "bonfie.play_style.extended_desc";
      int var9 = this.method_46427() + 24;

      for (class_5481 var11 : jc.access$300(this.this$0).method_1728(class_2561.method_43471(var14), this.field_22758 - 16)) {
         if (var9 > this.method_46427() + this.field_22759 - 24) {
            break;
         }

         ctx.method_35720(jc.access$400(this.this$0), var11, this.method_46426() + 8, var9, -1778964);
         var9 += 10;
      }

      class_5250 var15 = class_2561.method_43471("bonfie.play_style.choose");
      int var16 = jc.access$500(this.this$0).method_27525(var15) + 16;
      int var12 = this.method_46426() + (this.field_22758 - var16) / 2;
      int var13 = this.method_46427() + this.field_22759 - 20;
      ctx.method_25294(var12, var13, var12 + var16, var13 + 14, var5 ? kN.alpha(var7, 210) : kN.alpha(var7, 70));
      ctx.method_27534(jc.access$600(this.this$0), var15, var12 + var16 / 2, var13 + 3, var5 ? -15068128 : -1);
   }

   jb(jc var1, int var2, int var3, int var4, int var5, boolean var6) {
      super(
         var2, var3, var4, var5, class_2561.method_43471(var6 ? "bonfie.play_style.simple" : "bonfie.play_style.extended"), b -> var1.pick(var6), field_40754
      );
      this.this$0 = var1;
      this.simple = var6;
   }
}
