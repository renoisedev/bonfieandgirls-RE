package ru.bonfiemod.obf;

import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.kT;
import ru.bonfiemod.obf.oM;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5481;

public final class kU extends class_437 {
   int panelHeight(int panelW) {
      return 35 + this.messageLines(panelW).size() * 11 + 58;
   }

   protected void method_25426() {
      int var1 = this.panelWidth();
      int var2 = var1 - 20;
      int var3 = (this.field_22789 - var2) / 2;
      int var4 = (this.field_22790 - this.panelHeight(var1)) / 2;
      int var5 = var4 + 35 + this.messageLines(var1).size() * 11;
      kT var6 = (kT)this.method_37063(new kT(this, var3, var5, var2, 20, false));
      this.method_37063(new kT(this, var3, var5 + 26, var2, 20, true));
      this.method_48265(var6);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      context.method_25294(0, 0, this.field_22789, this.field_22790, 604967188);
      int var5 = this.panelWidth();
      int var6 = this.panelHeight(var5);
      int var7 = (this.field_22789 - var5) / 2;
      int var8 = (this.field_22790 - var6) / 2;
      context.method_25296(var7, var8, var7 + var5, var8 + var6, 1511331610, 1881746481);
      context.method_49601(var7, var8, var5, var6, -2005172604);
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var8 + 9, -921102);
      List<net.minecraft.class_5481> var9 = this.messageLines(var5);

      for (int var10 = 0; var10 < var9.size(); var10++) {
         context.method_35719(this.field_22793, (class_5481)var9.get(var10), this.field_22789 / 2, var8 + 23 + var10 * 11, -2828584);
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   public kU() {
      super(class_2561.method_43471("bonfie.dismantle.last_chance.title"));
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         oM.cancelDismantle(this.field_22787);
      }
   }

   public void method_25393() {
      if (!oM.awaitingDismantleDecision() && this.field_22787 != null) {
         this.field_22787.method_1507(null);
      }
   }

   List<class_5481> messageLines(int panelW) {
      return this.field_22793.method_1728(class_2561.method_43471("bonfie.dismantle.last_chance.message"), panelW - 20);
   }

   int panelWidth() {
      return Math.min(236, this.field_22789 - 28);
   }

    static /* synthetic */ class_310 access$200(kU kU2) {
        return kU2.field_22787;
    }

    static /* synthetic */ class_310 access$100(kU kU2) {
        return kU2.field_22787;
    }

    static /* synthetic */ class_327 access$000(kU kU2) {
        return kU2.field_22793;
    }

}
