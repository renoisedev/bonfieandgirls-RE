package ru.bonfiemod.obf;

import net.minecraft.class_1703;
import net.minecraft.class_327;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.Hc;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.lf;
import ru.bonfiemod.obf.lg;
import java.lang.invoke.StringConcatFactory;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_465;
import net.minecraft.class_7919;

public final class lh extends class_465<Hc> {
   static final class_2960 STASH = icon("stash_special");
   static final class_2960 COLLECT = icon("collect");
   static final int WIDTH = 340;
   static final class_2960 LAVA_TAKE = icon("lava_take");
   static final class_2960 MATERIALS = icon("materials");
   static final class_2960 SORT = icon("sort");
   static final int BUTTON_SIZE = 18;
   static final class_2960 WATER_FILL = icon("water_fill");
   static final class_2960 WATER_TAKE = icon("water_take");
   static final class_2960 ORES = icon("ores");
   static final class_2960 DEPOSIT = icon("deposit");
   iV palette;
   static final class_2960 TOP_UP = icon("top_up");
   static final class_2960 LAVA_FILL = icon("lava_fill");
   float inventoryScale = 1.0F;

   void addIconButton(int localX, int localY, class_2960 texture, String tooltip, int id, BooleanSupplier selected) {
      lg var7 = new lg(this, this.field_2776 + localX, this.field_2800 + localY, texture, class_2561.method_43471(tooltip), ignored -> {
         if (id == 10) {
            ((Hc)this.field_2797).toggleOresLocal();
         }

         if (id == 11) {
            ((Hc)this.field_2797).toggleMaterialsLocal();
         }

         if (this.field_22787 != null && this.field_22787.field_1761 != null) {
            this.field_22787.field_1761.method_2900(((Hc)this.field_2797).field_7763, id);
         }
      }, selected == null ? () -> false : selected);
      var7.method_47400(class_7919.method_47407(class_2561.method_43471(tooltip)));
      this.method_37063(var7);
   }

   void drawSlot(class_332 context, class_1735 slot, int color) {
      int var4 = this.field_2776 + slot.field_7873 - 1;
      int var5 = this.field_2800 + slot.field_7872 - 1;
      context.method_25294(var4, var5, var4 + 18, var5 + 18, -1307899631);
      context.method_25294(var4, var5, var4 + 18, var5 + 1, color);
      context.method_25294(var4, var5 + 17, var4 + 18, var5 + 18, -1728053248 | color & 16777215);
      context.method_25294(var4, var5, var4 + 1, var5 + 18, -1728053248 | color & 16777215);
      context.method_25294(var4 + 17, var5, var4 + 18, var5 + 18, -1728053248 | color & 16777215);
   }

   protected void method_2389(class_332 context, float delta, int mouseX, int mouseY) {
      iV var5 = this.pal();
      this.drawPanel(context, this.field_2776 + 66, this.field_2800, this.field_2776 + 274, this.field_2800 + this.field_2779, var5);
      if (((Hc)this.field_2797).isOresOpen()) {
         this.drawSidePanel(
            context,
            this.field_2776 + 4,
            this.field_2800 + 17,
            this.field_2776 + 64,
            this.field_2800 + Math.max(128, 82 + ((Hc)this.field_2797).getSideSlots() / 3 * 18),
            var5,
            true
         );
      } else {
         this.drawCollapsedRail(context, this.field_2776 + 32, this.field_2800 + 17, this.field_2776 + 60, this.field_2800 + 47, var5);
      }

      if (((Hc)this.field_2797).isMaterialsOpen()) {
         this.drawSidePanel(
            context,
            this.field_2776 + 276,
            this.field_2800 + 17,
            this.field_2776 + 336,
            this.field_2800 + Math.max(128, 82 + ((Hc)this.field_2797).getSideSlots() / 3 * 18),
            var5,
            false
         );
      } else {
         this.drawCollapsedRail(context, this.field_2776 + 280, this.field_2800 + 17, this.field_2776 + 308, this.field_2800 + 47, var5);
      }

      this.drawFluidTank(context, this.field_2776 + 72, this.field_2800 + 23, ((Hc)this.field_2797).getWaterLitres(), 15, false, var5);
      this.drawFluidTank(context, this.field_2776 + 250, this.field_2800 + 23, ((Hc)this.field_2797).getLavaLitres(), 15, true, var5);

      for (int var6 = 0; var6 < ((Hc)this.field_2797).field_7761.size(); var6++) {
         class_1735 var7 = (class_1735)((Hc)this.field_2797).field_7761.get(var6);
         if (var7.method_7682()) {
            this.drawSlot(context, var7, this.slotColor(var6, var5));
         }
      }
   }

   iV pal() {
      if (this.palette == null) {
         this.palette = iX.paletteFor(iX.companionVariant(((Hc)this.field_2797).getEntityId()));
      }

      return this.palette;
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      return super.method_25402(mouseX / this.inventoryScale, mouseY / this.inventoryScale, button);
   }

   public lh(Hc handler, class_1661 inventory, class_2561 title) {
      super(handler, inventory, title);
      this.field_2792 = 340;
      this.field_2779 = handler.getBackgroundHeight();
      this.field_25269 = 89;
      this.field_25270 = handler.getPlayerInventoryY() - 11;
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      return super.method_25406(mouseX / this.inventoryScale, mouseY / this.inventoryScale, button);
   }

   void drawSidePanel(class_332 context, int left, int top, int right, int bottom, iV p, boolean leftSide) {
      context.method_25296(left, top, right, bottom, p.panelTop(), p.panelBot());
      border(context, left, top, right, bottom, p.accentDim());
      int var8 = leftSide ? right - 3 : left;
      context.method_25294(var8, top + 3, var8 + 3, bottom - 3, p.accentDim());
   }

   void drawCollapsedRail(class_332 context, int left, int top, int right, int bottom, iV p) {
      context.method_25296(left, top, right, bottom, p.panelTop(), p.panelBot());
      border(context, left, top, right, bottom, p.accentDim());
   }

   static void border(class_332 context, int left, int top, int right, int bottom, int color) {
      context.method_25294(left, top, right, top + 1, color);
      context.method_25294(left, bottom - 1, right, bottom, color);
      context.method_25294(left, top, left + 1, bottom, color);
      context.method_25294(right - 1, top, right, bottom, color);
   }

   protected void method_2388(class_332 class_3322, int n, int n2) {
        iV iV2 = this.pal();
        class_3322.method_51439(this.field_22793, this.field_22785, this.field_25267, this.field_25268, iV2.title(), false);
        class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.inventory.tools"), 165, 47, -1783432);
        class_3322.method_51439(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.inventory.storage"), 89, 84, iV2.label(), false);
        class_3322.method_51439(this.field_22793, this.field_29347, this.field_25269, this.field_25270, iV2.label(), false);
        if (((Hc)this.field_2797).isOresOpen()) {
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.inventory.ores"), 34, 54, -7676430);
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((int)this.occupied(((Hc)this.field_2797).getOreStart(), ((Hc)this.field_2797).getOreEnd())) + "/" + ((int)((Hc)this.field_2797).getSideSlots())))), 34, 80 + ((Hc)this.field_2797).getSideSlots() / 3 * 18, iV2.subtitle());
        }
        if (((Hc)this.field_2797).isMaterialsOpen()) {
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.inventory.materials"), 306, 54, -5645421);
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((int)this.occupied(((Hc)this.field_2797).getMaterialStart(), ((Hc)this.field_2797).getMaterialEnd())) + "/" + ((int)((Hc)this.field_2797).getSideSlots())))), 306, 80 + ((Hc)this.field_2797).getSideSlots() / 3 * 18, iV2.subtitle());
        }
    }

   void drawFluidTank(class_332 context, int left, int top, int amount, int capacity, boolean lava, iV p) {
      int var8 = left + 4;
      int var9 = left + 18;
      int var10 = top + 6;
      int var11 = top + 49;
      int var12 = Math.round((float)((var11 - var10) * amount) / capacity);
      int var13 = var11 - var12;
      context.method_25294(left + 4, top, left + 18, top + 3, -15264995);
      context.method_25294(left + 6, top - 2, left + 16, top + 1, -11844779);
      context.method_25294(left + 2, top + 3, left + 20, top + 52, -15264995);
      context.method_25294(left + 4, top + 5, left + 18, top + 50, -1257698543);
      if (var12 > 0) {
         int var14 = lava ? -289919736 : -585667684;
         int var15 = lava ? -286235637 : -584671285;
         int var16 = lava ? -15557 : -396436239;
         context.method_25294(var8, var13, var9, var11, var15);
         int var17 = Math.max(var13 + 1, var11 - Math.max(1, var12 / 3));
         context.method_25294(var8, var17, var9, var11, var14);
         int var18 = (int)(System.currentTimeMillis() / 260L & 1L);
         context.method_25294(var8, var13, var8 + 4 + var18, var13 + 1, var16);
         context.method_25294(var8 + 5 + var18, var13 + 1, var9, var13 + 2, var16);
         long var19 = System.currentTimeMillis() / (lava ? 360L : 520L);
         int var21 = var11 - 3 - (int)(var19 % Math.max(3, var12));
         if (var21 >= var13 + 2) {
            int var22 = var8 + 2 + (int)(var19 % 8L);
            context.method_25294(var22, var21, var22 + (lava ? 2 : 1), var21 + 1, lava ? -7061 : -657065217);
         }
      }

      int var23 = lava ? -4764891 : -11879971;
      context.method_25294(left + 2, top + 3, left + 20, top + 4, var23);
      context.method_25294(left + 2, top + 51, left + 20, top + 52, var23);
      context.method_25294(left + 2, top + 3, left + 3, top + 52, var23);
      context.method_25294(left + 19, top + 3, left + 20, top + 52, var23);
      context.method_25294(left + 5, top + 7, left + 7, top + 35, 1174405119);
      context.method_25294(left + 6, top + 7, left + 7, top + 19, -2130706433);
      context.method_25294(left + 4, top + 53, left + 18, top + 54, p.accentDim());
      context.method_27534(this.field_22793, class_2561.method_43470(Integer.toString(amount)), left + 11, top + 38, lava ? -7798 : -3606785);
   }

   int slotColor(int index, iV p) {
      if (index >= ((Hc)this.field_2797).getToolStart() && index < ((Hc)this.field_2797).getToolEnd()) {
         return -1787827;
      } else if (index >= ((Hc)this.field_2797).getOreStart() && index < ((Hc)this.field_2797).getOreEnd()) {
         return -10106392;
      } else if (index >= ((Hc)this.field_2797).getMaterialStart() && index < ((Hc)this.field_2797).getMaterialEnd()) {
         return -7223176;
      } else {
         return index >= ((Hc)this.field_2797).getPlayerStart() ? -2005043832 : p.accentDim();
      }
   }

   static class_2960 icon(String name) {
      return new class_2960(
         "bonfie", "textures/gui/inventory/" + (name) + ".png"
      );
   }

   int occupied(int from, int to) {
      int var3 = 0;

      for (int var4 = from; var4 < to; var4++) {
         if (((class_1735)((Hc)this.field_2797).field_7761.get(var4)).method_7681()) {
            var3++;
         }
      }

      return var3;
   }

   protected void method_25426() {
      super.method_25426();
      this.inventoryScale = Math.min(1.0F, Math.min((this.field_22789 - 12.0F) / this.field_2792, (this.field_22790 - 12.0F) / this.field_2779));
      this.field_2776 = (Math.round(this.field_22789 / this.inventoryScale) - this.field_2792) / 2;
      this.field_2800 = (Math.round(this.field_22790 / this.inventoryScale) - this.field_2779) / 2;
      this.field_25267 = (this.field_2792 - this.field_22793.method_27525(this.field_22785)) / 2;
      this.field_25268 = 7;
      this.method_37063(new lf(this, this.field_2776 + 5, this.field_2800 + this.field_2779 - 22, button -> {
         if (this.field_22787 != null && this.field_22787.field_1761 != null) {
            this.field_22787.field_1761.method_2900(((Hc)this.field_2797).field_7763, 12);
         }
      }));
      this.addIconButton(97, 23, WATER_FILL, "bonfie.inventory.tooltip.water_fill", 0, null);
      this.addIconButton(97, 45, WATER_TAKE, "bonfie.inventory.tooltip.water_take", 1, null);
      this.addIconButton(229, 23, LAVA_FILL, "bonfie.inventory.tooltip.lava_fill", 7, null);
      this.addIconButton(229, 45, LAVA_TAKE, "bonfie.inventory.tooltip.lava_take", 8, null);
      this.addIconButton(120, 23, SORT, "bonfie.inventory.tooltip.sort", 2, null);
      this.addIconButton(140, 23, STASH, "bonfie.inventory.tooltip.stash", 3, null);
      this.addIconButton(160, 23, DEPOSIT, "bonfie.inventory.tooltip.deposit", 4, null);
      this.addIconButton(180, 23, COLLECT, "bonfie.inventory.tooltip.collect", 5, null);
      this.addIconButton(200, 23, TOP_UP, "bonfie.inventory.tooltip.top_up", 6, null);
      this.addIconButton(37, 23, ORES, "bonfie.inventory.tooltip.toggle_ores", 10, () -> ((Hc)this.field_2797).isOresOpen());
      this.addIconButton(285, 23, MATERIALS, "bonfie.inventory.tooltip.toggle_materials", 11, () -> ((Hc)this.field_2797).isMaterialsOpen());
   }

   void drawPanel(class_332 context, int left, int top, int right, int bottom, iV p) {
      context.method_25296(left, top, right, bottom, p.panelTop(), p.panelBot());
      border(context, left, top, right, bottom, p.border());
      context.method_25294(left + 5, top + 18, right - 5, top + 84, 1209011222);
      context.method_25294(left + 5, top + 85, right - 5, bottom - 6, 638585878);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      context.method_51448().method_22903();
      context.method_51448().method_22905(this.inventoryScale, this.inventoryScale, 1.0F);
      int var5 = Math.round(mouseX / this.inventoryScale);
      int var6 = Math.round(mouseY / this.inventoryScale);
      super.method_25394(context, var5, var6, delta);
      this.method_2380(context, var5, var6);
      context.method_51448().method_22909();
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double dx, double dy) {
      return super.method_25403(mouseX / this.inventoryScale, mouseY / this.inventoryScale, button, dx / this.inventoryScale, dy / this.inventoryScale);
   }

   public void method_16014(double mouseX, double mouseY) {
      super.method_16014(mouseX / this.inventoryScale, mouseY / this.inventoryScale);
   }

    static /* synthetic */ class_327 access$000(lh lh2) {
        return lh2.field_22793;
    }

}
