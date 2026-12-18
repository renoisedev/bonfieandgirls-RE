package ru.bonfiemod.obf;

import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_465;
import net.minecraft.class_490;

public final class lj extends class_465<He> {
   private final int entityId;
   private iV palette;

   private void drawInventorySlot(class_332 context, class_1735 slot, iV p) {
      int var4 = this.field_2776 + slot.field_7873 - 1;
      int var5 = this.field_2800 + slot.field_7872 - 1;
      context.method_25294(var4, var5, var4 + 18, var5 + 18, -1945433583);
      context.method_25294(var4, var5, var4 + 18, var5 + 1, -1610612736 | p.accentDim() & 16777215);
      context.method_25294(var4, var5 + 17, var4 + 18, var5 + 18, 1996488704);
      context.method_25294(var4, var5, var4 + 1, var5 + 18, 1996488704);
      context.method_25294(var4 + 17, var5, var4 + 18, var5 + 18, 1996488704);
   }

   protected void method_25426() {
      super.method_25426();
      this.field_25267 = (this.field_2792 - this.field_22793.method_27525(this.field_22785)) / 2;
      this.field_25268 = 7;
   }

   protected void method_2389(class_332 context, float delta, int mouseX, int mouseY) {
      iV var5 = this.pal();
      context.method_25296(
         this.field_2776, this.field_2800, this.field_2776 + this.field_2792, this.field_2800 + this.field_2779, var5.panelTop(), var5.panelBot()
      );
      context.method_25294(this.field_2776, this.field_2800, this.field_2776 + this.field_2792, this.field_2800 + 1, var5.border());
      context.method_25294(
         this.field_2776, this.field_2800 + this.field_2779 - 1, this.field_2776 + this.field_2792, this.field_2800 + this.field_2779, var5.border()
      );
      context.method_25294(this.field_2776, this.field_2800, this.field_2776 + 1, this.field_2800 + this.field_2779, var5.border());
      context.method_25294(
         this.field_2776 + this.field_2792 - 1, this.field_2800, this.field_2776 + this.field_2792, this.field_2800 + this.field_2779, var5.border()
      );
      context.method_25294(this.field_2776 + 43, this.field_2800 + 29, this.field_2776 + 133, this.field_2800 + 119, 1713381416);
      context.method_25294(this.field_2776 + 44, this.field_2800 + 30, this.field_2776 + 132, this.field_2800 + 31, var5.accentDim());

      for (int var6 = 0; var6 < 6; var6++) {
         this.drawModuleSlot(context, this.slots(var6), var5);
      }

      for (int var7 = 6; var7 < ((He)this.field_2797).field_7761.size(); var7++) {
         this.drawInventorySlot(context, this.slots(var7), var5);
      }

      context.method_27534(
         this.field_22793, class_2561.method_43471("bonfie.modules.center_label"), this.field_2776 + 88, this.field_2800 + 108, var5.subtitle()
      );
   }

   private void drawModuleSlot(class_332 context, class_1735 slot, iV p) {
      int var4 = this.field_2776 + slot.field_7873 - 1;
      int var5 = this.field_2800 + slot.field_7872 - 1;
      context.method_25294(var4, var5, var4 + 18, var5 + 18, -871363050);
      context.method_25294(var4, var5, var4 + 18, var5 + 1, p.accentDim());
      context.method_25294(var4, var5 + 17, var4 + 18, var5 + 18, p.accentDim());
      context.method_25294(var4, var5, var4 + 1, var5 + 18, p.accentDim());
      context.method_25294(var4 + 17, var5, var4 + 18, var5 + 18, p.accentDim());
   }

   private class_1735 slots(int index) {
      return (class_1735)((He)this.field_2797).field_7761.get(index);
   }

   public lj(He handler, class_1661 inventory, class_2561 title) {
      super(handler, inventory, title);
      this.entityId = handler.getEntityId();
      this.field_2792 = 176;
      this.field_2779 = 298;
      this.field_25269 = 8;
      this.field_25270 = 198;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      super.method_25394(context, mouseX, mouseY, delta);
      this.method_2380(context, mouseX, mouseY);
   }

   private void drawModuleStats(class_332 context, GirlEntity girl, iV p) {
      byte var4 = 121;

      for (Ct var8 : Ct.values()) {
         if (this.hasModule(var8)) {
            context.method_51439(this.field_22793, class_2561.method_43471(moduleStatKey(var8)), 8, var4, p.label(), false);
            var4 += 9;
         }
      }

      if (this.hasModule(Ct.FORCE_SHIELD)) {
         byte var11 = 8;
         int var12 = Math.max(170, var4 + 2);
         int var13 = var12 + 11;
         short var14 = 160;
         int var9 = Math.round(var14 * girl.getForceShieldRechargeProgress());
         int var10 = girl.getForceShieldCharges() < 8 ? -656460480 : p.accent();
         context.method_51439(
            this.field_22793, class_2561.method_43469("bonfie.modules.shield_bar", new Object[]{girl.getForceShieldCharges()}), 8, var12, p.subtitle(), false
         );
         context.method_25294(var11, var13, var11 + var14, var13 + 4, -1441656806);
         context.method_25294(var11, var13, var11 + var9, var13 + 4, var10);
         context.method_25294(var11, var13, var11 + var14, var13 + 1, p.accentDim());
      }
   }

   private boolean hasModule(Ct kind) {
      for (int var2 = 0; var2 < 6; var2++) {
         if (((class_1735)((He)this.field_2797).field_7761.get(var2)).method_7677().method_7909() instanceof Cu var3 && var3.getKind() == kind) {
            return true;
         }
      }

      return false;
   }

   private iV pal() {
      if (this.palette == null) {
         this.palette = iX.paletteFor(iX.companionVariant(this.entityId));
      }

      return this.palette;
   }

   private static String moduleStatKey(Ct kind) {
      return switch (kind) {
         case SNIPER -> "bonfie.modules.stat.sniper";
         case LOOT -> "bonfie.modules.stat.loot";
         case FLAMETHROWER -> "bonfie.modules.stat.flamethrower";
         case FAST_ROCKETS -> "bonfie.modules.stat.fast_rockets";
         case FORCE_SHIELD -> "bonfie.modules.stat.force_shield";
         case UNIVERSAL -> "bonfie.modules.stat.universal";
      };
   }

   protected void method_2388(class_332 context, int mouseX, int mouseY) {
      iV var4 = this.pal();
      context.method_51439(this.field_22793, this.field_22785, this.field_25267, this.field_25268, var4.title(), false);
      context.method_51439(this.field_22793, this.field_29347, this.field_25269, this.field_25270, var4.label(), false);
      context.method_51439(this.field_22793, class_2561.method_43471("bonfie.modules.left"), 8, 22, var4.subtitle(), false);
      context.method_51439(this.field_22793, class_2561.method_43471("bonfie.modules.right"), 127, 22, var4.subtitle(), false);
      if ((this.field_22787.field_1687 == null ? null : this.field_22787.field_1687.method_8469(this.entityId)) instanceof GirlEntity var6) {
         context.method_44379(this.field_2776 + 45, this.field_2800 + 32, this.field_2776 + 131, this.field_2800 + 106);
         class_490.method_2486(context, 88, 112, 23, 0.0F, 0.0F, var6);
         context.method_44380();
         this.drawModuleStats(context, var6, var4);
      }
   }
}
