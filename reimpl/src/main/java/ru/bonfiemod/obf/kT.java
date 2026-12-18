package ru.bonfiemod.obf;

import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;

final class kT extends class_4185 {
   public final kU this$0;
   final boolean dismantle;

   kT(kU var1, int var2, int var3, int var4, int var5, boolean var6) {
      super(var2, var3, var4, var5, class_2561.method_43471(var6 ? "bonfie.dismantle.last_chance.confirm" : "bonfie.dismantle.last_chance.cancel"), button -> {
         if (var6) {
            oM.confirmDismantle(kU.access$100(var1));
         } else {
            oM.cancelDismantle(kU.access$200(var1));
         }
      }, field_40754);
      this.this$0 = var1;
      this.dismantle = var6;
   }

   protected void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      double var5 = class_156.method_658() / 1000.0;
      context.method_51448().method_22903();
      if (!this.dismantle) {
         context.method_51448().method_22904(Math.sin(var5 * 38.0) * 1.7, Math.cos(var5 * 31.0) * 0.7, 0.0);
      }

      int var7 = this.method_46426();
      int var8 = this.method_46427();
      int var9 = this.method_25368();
      int var10 = this.method_25364();
      boolean var11 = this.method_49606() || this.method_25370();
      if (this.dismantle) {
         for (int var12 = 0; var12 < var9; var12 += 4) {
            int var13 = 4 + (int)(4.0 * (1.0 + Math.sin(var5 * 9.0 + var12 * 0.63)));
            context.method_25294(var7 + var12, var8 - var13, var7 + var12 + 4, var8 + var10, 1727023639);
            context.method_25294(var7 + var12 + 1, var8 - var13 / 2, var7 + var12 + 3, var8 + var10, -1711291818);
         }
      }

      context.method_25296(var7, var8, var7 + var9, var8 + var10, this.dismantle ? -1064096742 : -1205316789, this.dismantle ? -1070002153 : -1206899670);
      context.method_49601(var7, var8, var9, var10, var11 ? -6979 : (this.dismantle ? -755147 : -8141140));
      context.method_27534(kU.access$000(this.this$0), this.method_25369(), var7 + var9 / 2, var8 + (var10 - 8) / 2, this.dismantle ? -10079 : -2490391);
      context.method_51448().method_22909();
   }
}
