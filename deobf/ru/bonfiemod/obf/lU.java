package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class lU extends class_437 {
   private int panelTop;
   private static final int PANEL_W = 240;
   private int panelLeft;
   private final int entityId;
   private static final int PAD = 8;
   private int panelH;
   private static final int ROW_H = 16;
   private boolean answered;

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      iV var5 = iX.paletteFor(CompanionVariant.VILMA);
      iX.drawPanel(context, this.panelLeft, this.panelTop, 240, this.panelH, var5);
      int var6 = this.field_22789 / 2;
      context.method_25300(this.field_22793, String.format(var5.deco(), this.field_22785.getString()), var6, this.panelTop + 6, var5.title());
      context.method_27534(this.field_22793, class_2561.method_43471("bonfie.springy_ask.question"), var6, this.panelTop + 21, var5.label());
      super.method_25394(context, mouseX, mouseY, delta);
   }

   protected void method_25426() {
      this.panelH = 80;
      this.panelLeft = this.field_22789 / 2 - 120;
      this.panelTop = this.field_22790 - this.panelH - 40;
      int var1 = this.panelTop + 36;
      short var2 = 224;
      iV var3 = iX.paletteFor(CompanionVariant.VILMA);
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 8,
            var1,
            var2,
            16,
            class_2561.method_43471("bonfie.springy_ask.yes"),
            b -> this.answer(true),
            new class_1799(class_1802.field_8475),
            var3
         )
      );
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 8,
            var1 + 16 + 4,
            var2,
            16,
            class_2561.method_43471("bonfie.springy_ask.no"),
            b -> this.answer(false),
            new class_1799(class_1802.field_17515),
            var3
         )
      );
   }

   public lU(int entityId) {
      super(class_2561.method_43471("bonfie.springy_ask.title"));
      this.entityId = entityIdx;
   }

   public boolean method_25421() {
      return false;
   }

   public boolean method_25422() {
      return false;
   }

   private void answer(boolean yes) {
      if (!this.answered) {
         this.answered = true;
         class_2540 var2 = PacketByteBufs.create();
         var2.writeBoolean(yes);
         ClientPlayNetworking.send(zy.ANSWER, var2);
         this.field_22787.method_1507(null);
      }
   }
}
