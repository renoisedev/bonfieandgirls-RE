package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class hH extends class_437 {
   private static final int ROW_H = 16;
   private int panelLeft;
   private static final int PANEL_W = 288;
   private final int entityId;
   private final List<class_2561> lines;
   private iU yesButton;
   private final class_437 parent;
   private int panelH;
   private int panelTop;
   private int ticks;
   private static final int DELAY_TICKS = 100;
   private static final int PAD = 8;

   protected void method_25426() {
      byte var1 = 11;
      this.panelH = 24 + this.lines.size() * var1 + 10 + 32 + 4 + 8;
      this.panelLeft = this.field_22789 / 2 - 144;
      this.panelTop = this.field_22790 / 2 - this.panelH / 2;
      int var2 = this.panelTop + 24 + this.lines.size() * var1 + 10;
      short var3 = 272;
      iV var4 = iX.paletteFor(iX.companionVariant(this.entityId));
      this.yesButton = new iU(
         this.field_22793,
         this.panelLeft + 8,
         var2,
         var3,
         16,
         class_2561.method_43471("bonfie.disassemble_screen.6"),
         b -> this.confirm(),
         new class_1799(class_1802.field_8077),
         var4
      );
      this.yesButton.field_22763 = false;
      this.method_37063(this.yesButton);
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + 8,
            var2 + 16 + 4,
            var3,
            16,
            class_2561.method_43471("bonfie.disassemble_screen.7"),
            b -> this.field_22787.method_1507(this.parent),
            new class_1799(class_1802.field_8131),
            var4
         )
      );
   }

   public hH(int entityId, class_437 parent) {
      super(class_2561.method_43471("bonfie.disassemble_screen.1"));
      this.entityId = entityIdx;
      this.parent = parentx;
      CompanionVariant var3 = iX.companionVariant(entityIdx);
      String var4 = var3 == null ? "bonfie.disassemble_screen.2" : var3.getNameKey();
      this.lines = List.of(
         class_2561.method_43469("bonfie.ui.disassemble_confirm", new Object[]{class_2561.method_43471(var4)}),
         class_2561.method_43471("bonfie.disassemble_screen.3"),
         class_2561.method_43471("bonfie.disassemble_screen.4"),
         class_2561.method_43471("bonfie.disassemble_screen.5")
      );
   }

   private void confirm() {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(this.entityId);
      ClientPlayNetworking.send(Ev.DISMANTLE, var1);
      this.field_22787.method_1507(null);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      iV var5 = iX.paletteFor(iX.companionVariant(this.entityId));
      iX.drawPanel(context, this.panelLeft, this.panelTop, 288, this.panelH, var5);
      int var6 = this.field_22789 / 2;
      context.method_25300(this.field_22793, String.format(var5.deco(), this.field_22785.getString()), var6, this.panelTop + 6, var5.title());
      int var7 = this.panelTop + 24;

      for (class_2561 var9 : this.lines) {
         context.method_27534(this.field_22793, var9, var6, var7, var5.label());
         var7 += 11;
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   public void method_25393() {
      this.ticks++;
      if (this.ticks >= 100) {
         this.yesButton.field_22763 = true;
         this.yesButton.method_25355(class_2561.method_43471("bonfie.disassemble_screen.8"));
      } else {
         int var1 = (100 - this.ticks + 19) / 20;
         this.yesButton.method_25355(class_2561.method_43469("bonfie.ui.wait_seconds", new Object[]{var1}));
      }
   }

   public boolean method_25421() {
      return false;
   }
}
