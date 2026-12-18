package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_5250;
import ru.bonfiemod.client.render.RomanticPreviews;

final class lR extends class_4185 {
   public final lS this$0;
   final GQ activity;

   protected void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      int var6 = this.method_46426();
      int var7 = this.method_46427();
      int var8 = this.method_25368();
      int var9 = this.method_25364();
      context.method_25296(var6, var7, var6 + var8, var7 + var9, var5 ? -263379394 : -450028755, -317254880);
      context.method_49601(var6, var7, var8, var9, var5 ? -685142 : -8830379);
      int var10 = Math.max(34, var9 - 36);
      GirlEntity var11 = this.this$0.girl();
      boolean var12 = var11 != null
         && lS.access$000(this.this$0).field_1724 != null
         && RomanticPreviews.draw(context, this.activity, var11, lS.access$100(this.this$0).field_1724, var6 + 3, var7 + 3, var8 - 6, var10);
      if (!var12) {
         context.method_27534(lS.access$200(this.this$0), class_2561.method_43471("bonfie.romantic.loading"), var6 + var8 / 2, var7 + var10 / 2, -4154450);
      }

      int var13 = var7 + var9 - 28;
      String var14 = lS.access$300(this.this$0).method_27523(this.method_25369().getString(), var8 - 14);
      context.method_25303(lS.access$400(this.this$0), var14, var6 + 7, var13, this.field_22763 ? -5649 : -4941146);
      class_5250 var15 = !this.field_22763 && var11 != null && this.activity == GQ.HOT
         ? class_2561.method_43469("bonfie.romantic.affection", new Object[]{this.activity.affectionNeeded(var11)})
         : class_2561.method_43471(this.activity.description);
      context.method_25303(
         lS.access$500(this.this$0),
         lS.access$600(this.this$0).method_27523(var15.getString(), var8 - 14),
         var6 + 7,
         var13 + 14,
         !this.field_22763 ? -31853 : -2641980
      );
   }

   lR(lS var1, GQ var2, int var3, int var4) {
      super(var3, var4, var1.cardWidth, var1.cardHeight, class_2561.method_43471(var2.title), button -> var1.select(var2), field_40754);
      this.this$0 = var1;
      this.activity = var2;
   }
}
