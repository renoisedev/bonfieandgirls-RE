package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_490;
import ru.bonfiemod.client.model.CompanionGirlModel;
import ru.bonfiemod.entity.companion.GirlStyle;

public class jM extends iX {
   private int scroll;
   private int columns;
   private static final int CARD_H = 139;
   private static final int GAP = 7;
   private final List<jL> choices = new ArrayList<>();
   private int listBottom;
   private int listTop;
   private int cardW;

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(ju.appearance(this.entityId));
      }
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   @Override
   public boolean method_25401(double mouseX, double mouseY, double amount) {
      double var7 = this.viewX(mouseX);
      double var9 = this.viewY(mouseY);
      if (var7 >= this.panelLeft && var7 < this.panelLeft + this.panelW && var9 >= this.listTop && var9 < this.listBottom) {
         this.scroll = Math.max(0, Math.min(this.maxScroll(), this.scroll - (int)Math.signum(amount) * 42));
         return true;
      } else {
         return super.method_25401(mouseX, mouseY, amount);
      }
   }

   @Override
   public void method_25393() {
      super.method_25393();

      for (jL var2 : this.choices) {
         if (var2.preview() != null) {
            var2.preview().field_6012++;
         }
      }
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      super.renderScaled(ctx, mouseX, mouseY, delta);
      iV var5 = this.pal();
      GirlEntity var6 = this.girl();
      this.scissor(ctx, this.panelLeft + 8, this.listTop, this.panelLeft + this.panelW - 8, this.listBottom);

      for (int var7 = 0; var7 < this.choices.size(); var7++) {
         int var8 = this.panelLeft + 10 + var7 % this.columns * (this.cardW + 7);
         int var9 = this.listTop + var7 / this.columns * 146 - this.scroll;
         if (var9 + 139 > this.listTop && var9 < this.listBottom) {
            jL var10 = this.choices.get(var7);
            boolean var11 = var6 != null && var6.getStyle() == var10.style() && var6.getStyleVariant() == var10.variant();
            boolean var12 = mouseX >= var8
               && mouseX < var8 + this.cardW
               && mouseY >= var9
               && mouseY < var9 + 139
               && mouseY >= this.listTop
               && mouseY < this.listBottom;
            kN.surface(ctx, var8, var9, this.cardW, 139, var5, var12 ? 1.0F : 0.15F, false);
            if (var11) {
               this.drawBorder(ctx, var8, var9, this.cardW, 139, var5.accent());
            }

            kN.text(ctx, this.field_22793, var10.style().getDisplayName(), var8 + 6, var9 + 5, this.cardW - 12, var11 ? var5.title() : var5.label());
            if (var10.preview() != null) {
               int var13 = var9 + 139 - 19;
               int var14 = Math.max(18, Math.min(43, Math.round(95.0F / (Math.max(1.0F, var10.preview().method_17682()) * 1.16F))));
               ctx.method_51452();
               this.scissor(ctx, var8 + 2, Math.max(var9 + 17, this.listTop), var8 + this.cardW - 2, Math.min(var9 + 139 - 15, this.listBottom));

               try {
                  class_490.method_2486(ctx, var8 + this.cardW / 2, var13, var14, 0.0F, 0.0F, var10.preview());
               } finally {
                  ctx.method_44380();
               }
            }

            Object var21 = var11
               ? class_2561.method_43471("bonfie.ui.style_picker_selected")
               : (var10.style().hasVariants() ? var10.style().getVariantDisplayName(var10.variant()) : class_2561.method_43473());
            kN.text(ctx, this.field_22793, (class_2561)var21, var8 + 6, var9 + 139 - 13, this.cardW - 12, var11 ? var5.accent() : var5.subtitle());
         }
      }

      ctx.method_44380();
      if (this.maxScroll() > 0) {
         int var18 = Math.max(18, (this.listBottom - this.listTop) * (this.listBottom - this.listTop) / (this.listBottom - this.listTop + this.maxScroll()));
         int var19 = this.listBottom - this.listTop - var18;
         int var20 = this.listTop + this.scroll * var19 / this.maxScroll();
         ctx.method_25294(this.panelLeft + this.panelW - 6, var20, this.panelLeft + this.panelW - 4, var20 + var18, var5.accent());
      }
   }

   protected void method_25426() {
      this.uiScale = this.fitScale(560, 365);
      this.panelW = Math.min(552, this.viewWidth() - 8);
      this.panelH = Math.min(357, this.viewHeight() - 8);
      this.panelLeft = (this.viewWidth() - this.panelW) / 2;
      this.panelTop = (this.viewHeight() - this.panelH) / 2;
      this.headerH = 46;
      this.listTop = this.panelTop + this.headerH + 2;
      this.listBottom = this.panelTop + this.panelH - 32;
      int var1 = this.panelW - 20;
      this.columns = Math.max(1, Math.min(4, (var1 + 7) / 124));
      this.cardW = (var1 - (this.columns - 1) * 7) / this.columns;
      if (this.choices.isEmpty()) {
         GirlEntity var2 = this.girl();
         if (var2 != null) {
            for (GirlStyle var4 : GirlStyle.forGirl(var2.girlAssetId())) {
               for (int var5 = 0; var5 < var4.getVariants(); var5++) {
                  if (CompanionGirlModel.hasStyleAssets(var2.girlAssetId(), var4, var5)) {
                     GirlEntity var6 = var2.method_5864().method_5883(this.field_22787.field_1687) instanceof GirlEntity var7 ? var7 : null;
                     if (var6 != null) {
                        var6.setStyleIndex(var4.ordinal());
                        var6.setStyleVariant(var5);
                     }

                     this.choices.add(new jL(var4, var5, var6));
                  }
               }
            }
         }
      }

      this.scroll = Math.min(this.scroll, this.maxScroll());
      this.method_37063(
         new iU(
            this.field_22793,
            this.panelLeft + this.panelW / 2 - 52,
            this.panelTop + this.panelH - 27,
            104,
            20,
            class_2561.method_43471("bonfie.settings_screen.14"),
            button -> this.method_25419(),
            new class_1799(class_1802.field_8107),
            this.pal()
         )
      );
   }

   @Override
   public boolean method_25402(double mouseX, double mouseY, int button) {
      double var6 = this.viewX(mouseX);
      double var8 = this.viewY(mouseY);
      if (button == 0 && var6 >= this.panelLeft + 10 && var6 < this.panelLeft + this.panelW - 10 && var8 >= this.listTop && var8 < this.listBottom) {
         int var10 = (int)(var6 - this.panelLeft - 10.0) / (this.cardW + 7);
         int var11 = (int)(var8 - this.listTop + this.scroll) / 146;
         int var12 = this.panelLeft + 10 + var10 * (this.cardW + 7);
         int var13 = this.listTop + var11 * 146 - this.scroll;
         int var14 = var11 * this.columns + var10;
         if (var10 < this.columns && var6 < var12 + this.cardW && var8 < var13 + 139 && var14 >= 0 && var14 < this.choices.size()) {
            this.select(this.choices.get(var14));
         }

         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   private void select(jL choice) {
      GirlEntity var2 = this.girl();
      if (var2 != null && this.field_22787 != null && this.field_22787.field_1724 != null) {
         if (var2.getStyle() != choice.style() || var2.getStyleVariant() != choice.variant()) {
            class_2540 var3 = PacketByteBufs.create();
            var3.writeInt(this.entityId);
            var3.writeByte(choice.style().ordinal());
            var3.writeByte(choice.variant());
            ClientPlayNetworking.send(Ev.SELECT_STYLE, var3);
         }
      }
   }

   public jM(int entityId) {
      super("bonfie.ui.style_picker_title", "bonfie.ui.style_picker_title", "bonfie.ui.style_picker_hint", entityId);
   }

   private int maxScroll() {
      int var1 = (this.choices.size() + this.columns - 1) / this.columns;
      return Math.max(0, var1 * 146 - 7 - (this.listBottom - this.listTop));
   }
}
