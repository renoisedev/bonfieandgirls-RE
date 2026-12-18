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
import net.minecraft.class_2960;
import ru.bonfiemod.obf.EE;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.iJ;
import ru.bonfiemod.obf.iP;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.th;

public final class iK extends class_437 {
   final List<iJ> gifts = new ArrayList<>();
   int page;
   final iP parent;
   static final int MAX_ROWS_PER_PAGE = 6;

   int pageCount() {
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

   void returnToNovel() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   static void addGift(Map<class_1792, iJ> grouped, class_1661 inventory, int slot) {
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

   void select(iJ gift) {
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
      this.parent = parent;
      this.rebuildGifts();
   }

   int rowsPerPage() {
      return Math.max(2, Math.min(6, Math.max(2, (this.field_22790 - 108) / 26)));
   }

   void rebuildGifts() {
      this.gifts.clear();
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null) {
         class_1661 var2 = var1.field_1724.method_31548();
         HashMap<net.minecraft.class_1792, iJ> var3 = new HashMap();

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

   public void method_25394(class_332 class_3322, int n, int n2, float f) {
        int n3;
        this.parent.method_25394(class_3322, n, n2, f);
        class_3322.method_25294(0, 0, this.field_22789, this.field_22790, -1476395008);
        iV iV2 = iX.paletteFor(iX.companionVariant(this.parent.entityId()));
        int n4 = this.rowsPerPage();
        int n5 = this.pageCount();
        this.page = Math.min(this.page, n5 - 1);
        int n6 = this.page * n4;
        int n7 = Math.max(1, Math.min(n4, this.gifts.size() - n6));
        int n8 = Math.min(360, Math.max(190, this.field_22789 - 28));
        int n9 = 68 + n7 * 26;
        int n10 = (this.field_22789 - n8) / 2;
        int n11 = Math.max(10, (this.field_22790 - n9) / 2);
        iX.drawPanel(class_3322, n10, n11, n8, n9, iV2);
        class_3322.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, n11 + 10, iV2.title());
        if (this.gifts.isEmpty()) {
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.novel.gift_empty"), this.field_22789 / 2, n11 + 39, iV2.subtitle());
        } else {
            n3 = n10 + 8;
            int n12 = n8 - 16;
            for (int i = n6; i < Math.min(n6 + n4, this.gifts.size()); ++i) {
                int n13 = n11 + 30 + (i - n6) * 26;
                iJ iJ2 = this.gifts.get(i);
                boolean bl = n >= n3 && n < n3 + n12 && n2 >= n13 && n2 < n13 + 22;
                class_3322.method_25294(n3, n13, n3 + n12, n13 + 22, bl ? iV2.rowBgHover() : iV2.rowBg());
                class_3322.method_51427(iJ2.stack(), n3 + 3, n13 + 3);
                class_5250 class_52502 = class_2561.method_43470((String)((Object)(((String)iJ2.stack().method_7964().getString()) + " ×" + ((int)iJ2.count()))));
                class_3322.method_27535(this.field_22793, (class_2561)class_52502, n3 + 24, n13 + 7, iV2.label());
            }
        }
        n3 = n11 + n9 - 20;
        class_5250 class_52503 = class_2561.method_43471((String)"bonfie.novel.gift_back");
        class_3322.method_27534(this.field_22793, (class_2561)class_52503, this.field_22789 / 2, n3, iV2.subtitle());
        if (n5 > 1) {
            class_3322.method_27535(this.field_22793, (class_2561)class_2561.method_43470((String)"\u2039"), n10 + 12, n3, this.page > 0 ? iV2.title() : iV2.subtitle());
            class_3322.method_27535(this.field_22793, (class_2561)class_2561.method_43470((String)"\u203a"), n10 + n8 - 16, n3, this.page + 1 < n5 ? iV2.title() : iV2.subtitle());
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((int)(this.page + 1)) + "/" + ((int)n5)))), this.field_22789 / 2, n3 - 11, iV2.subtitle());
        }
    }
}
