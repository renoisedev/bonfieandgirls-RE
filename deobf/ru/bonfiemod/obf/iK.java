package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;

public final class iK extends class_437 {
   private final List<iJ> gifts = new ArrayList<>();
   private int page;
   private final iP parent;
   private static final int MAX_ROWS_PER_PAGE = 6;

   private int pageCount() {
      return Math.max(1, (this.gifts.size() + this.rowsPerPage() - 1) / this.rowsPerPage());
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return true;
      } else {
         int var6 = this.rowsPerPage();
         int var7 = this.page * var6;
         int var8 = Math.max(1, Math.min(var6, this.gifts.size() - var7));
         int var9 = Math.min(360, Math.max(190, this.field_22789 - 28));
         int var10 = 68 + var8 * 26;
         int var11 = (this.field_22789 - var9) / 2;
         int var12 = Math.max(10, (this.field_22790 - var10) / 2);
         int var13 = var11 + 8;
         int var14 = var9 - 16;

         for (int var15 = var7; var15 < Math.min(var7 + var6, this.gifts.size()); var15++) {
            int var16 = var12 + 30 + (var15 - var7) * 26;
            if (mouseX >= var13 && mouseX < var13 + var14 && mouseY >= var16 && mouseY < var16 + 22) {
               this.select(this.gifts.get(var15));
               return true;
            }
         }

         int var17 = var12 + var10 - 24;
         if (mouseY >= var17 && mouseX >= var11 && mouseX < var11 + var9) {
            int var18 = this.pageCount();
            if (var18 > 1 && mouseX < var11 + 40 && this.page > 0) {
               this.page--;
            } else if (var18 > 1 && mouseX >= var11 + var9 - 40 && this.page + 1 < var18) {
               this.page++;
            } else {
               this.returnToNovel();
            }

            return true;
         } else {
            if (mouseX < var11 || mouseX >= var11 + var9 || mouseY < var12 || mouseY >= var12 + var10) {
               this.returnToNovel();
            }

            return true;
         }
      }
   }

   private void returnToNovel() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   private static void addGift(Map<class_1792, iJ> grouped, class_1661 inventory, int slot) {
      class_1799 var3 = inventory.method_5438(slot);
      th var4 = GirlEntity.getGiftTier(var3);
      if (var4 != null) {
         iJ var5 = (iJ)grouped.get(var3.method_7909());
         if (var5 == null) {
            grouped.put(var3.method_7909(), new iJ(slot, var3.method_7972(), var3.method_7947(), var4));
         } else {
            grouped.put(var3.method_7909(), new iJ(var5.slot(), var5.stack(), var5.count() + var3.method_7947(), var4));
         }
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      this.returnToNovel();
   }

   private void select(iJ gift) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.parent.entityId());
      var2.writeByte(gift.slot());
      ClientPlayNetworking.send(EE.SELECT_GIFT, var2);
      this.returnToNovel();
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         this.returnToNovel();
         return true;
      } else if (keyCode == 263 && this.page > 0) {
         this.page--;
         return true;
      } else if (keyCode == 262 && this.page + 1 < this.pageCount()) {
         this.page++;
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   public iK(iP parent) {
      super(class_2561.method_43471("bonfie.novel.gift_select"));
      this.parent = parentx;
      this.rebuildGifts();
   }

   private int rowsPerPage() {
      return Math.max(2, Math.min(6, Math.max(2, (this.field_22790 - 108) / 26)));
   }

   private void rebuildGifts() {
      this.gifts.clear();
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null) {
         class_1661 var2 = var1.field_1724.method_31548();
         HashMap var3 = new HashMap();

         for (int var4 = 0; var4 < 36; var4++) {
            addGift(var3, var2, var4);
         }

         addGift(var3, var2, 40);
         this.gifts.addAll(var3.values());
         this.gifts
            .sort(Comparator.<iJ>comparingInt(entry -> entry.tier().ordinal()).reversed().thenComparing(entry -> entry.stack().method_7964().getString()));
         this.page = Math.min(this.page, this.pageCount() - 1);
      }
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.parent.method_25394(context, mouseX, mouseY, delta);
      context.method_25294(0, 0, this.field_22789, this.field_22790, -1476395008);
      iV var5 = iX.paletteFor(iX.companionVariant(this.parent.entityId()));
      int var6 = this.rowsPerPage();
      int var7 = this.pageCount();
      this.page = Math.min(this.page, var7 - 1);
      int var8 = this.page * var6;
      int var9 = Math.max(1, Math.min(var6, this.gifts.size() - var8));
      int var10 = Math.min(360, Math.max(190, this.field_22789 - 28));
      int var11 = 68 + var9 * 26;
      int var12 = (this.field_22789 - var10) / 2;
      int var13 = Math.max(10, (this.field_22790 - var11) / 2);
      iX.drawPanel(context, var12, var13, var10, var11, var5);
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var13 + 10, var5.title());
      if (this.gifts.isEmpty()) {
         context.method_27534(this.field_22793, class_2561.method_43471("bonfie.novel.gift_empty"), this.field_22789 / 2, var13 + 39, var5.subtitle());
      } else {
         int var14 = var12 + 8;
         int var15 = var10 - 16;

         for (int var16 = var8; var16 < Math.min(var8 + var6, this.gifts.size()); var16++) {
            int var17 = var13 + 30 + (var16 - var8) * 26;
            iJ var18 = this.gifts.get(var16);
            boolean var19 = mouseX >= var14 && mouseX < var14 + var15 && mouseY >= var17 && mouseY < var17 + 22;
            context.method_25294(var14, var17, var14 + var15, var17 + 22, var19 ? var5.rowBgHover() : var5.rowBg());
            context.method_51427(var18.stack(), var14 + 3, var17 + 3);
            class_5250 var20 = class_2561.method_43470(var18.stack().method_7964().getString() + var18.count());
            context.method_27535(this.field_22793, var20, var14 + 24, var17 + 7, var5.label());
         }
      }

      int var21 = var13 + var11 - 20;
      class_5250 var22 = class_2561.method_43471("bonfie.novel.gift_back");
      context.method_27534(this.field_22793, var22, this.field_22789 / 2, var21, var5.subtitle());
      if (var7 > 1) {
         context.method_27535(this.field_22793, class_2561.method_43470("‹"), var12 + 12, var21, this.page > 0 ? var5.title() : var5.subtitle());
         context.method_27535(this.field_22793, class_2561.method_43470("›"), var12 + var10 - 16, var21, this.page + 1 < var7 ? var5.title() : var5.subtitle());
         context.method_27534(this.field_22793, class_2561.method_43470("" + (this.page + 1) + var7), this.field_22789 / 2, var21 - 11, var5.subtitle());
      }
   }
}
