package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1786;
import net.minecraft.class_1787;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1811;
import net.minecraft.class_1819;
import net.minecraft.class_1820;
import net.minecraft.class_1831;
import net.minecraft.class_1835;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3489;
import net.minecraft.class_8162;

public class tm extends class_1277 {
   public static final int SIDE_SLOTS_LARGE = 12;
   public static final int STORAGE_SIZE = 72;
   private static final String NBT_WATER = "BonfieWaterLitres";
   public static final int TOOL_SLOTS = 5;
   private static final String NBT_LAVA = "BonfieLavaLitres";
   public static final int WATER_CAPACITY = 15;
   public static final int SIDE_SLOTS_SMALL = 6;
   public static final int LAVA_CAPACITY = 15;
   private static final String NBT_ORES = "BonfieOreItems";
   private static final Set<class_1792> MINERALS = Set.of(
      class_1802.field_8713,
      class_1802.field_8665,
      class_1802.field_33401,
      class_1802.field_33400,
      class_1802.field_33402,
      class_1802.field_27022,
      class_1802.field_8620,
      class_1802.field_8695,
      class_1802.field_8397,
      class_1802.field_8675,
      class_1802.field_8477,
      class_1802.field_8687,
      class_1802.field_8759,
      class_1802.field_8725,
      class_1802.field_8155,
      class_1802.field_27063,
      class_1802.field_8145
   );
   private final tl ores;
   private static final Set<class_2248> EXTRA_STONE = Set.of(
      class_2246.field_10445,
      class_2246.field_9989,
      class_2246.field_29031,
      class_2246.field_27165,
      class_2246.field_27114,
      class_2246.field_28049,
      class_2246.field_28048,
      class_2246.field_9979,
      class_2246.field_10344,
      class_2246.field_10471,
      class_2246.field_23869,
      class_2246.field_22091,
      class_2246.field_29032,
      class_2246.field_10540,
      class_2246.field_22423,
      class_2246.field_10135,
      class_2246.field_10297,
      class_2246.field_10515
   );
   private final tl tools;
   private boolean expanded;
   private int waterLitres;
   private int lavaLitres;
   private static final Set<class_2248> MINERAL_BLOCKS = Set.of(
      class_2246.field_10381,
      class_2246.field_33509,
      class_2246.field_33508,
      class_2246.field_33510,
      class_2246.field_27119,
      class_2246.field_10085,
      class_2246.field_10205,
      class_2246.field_10201,
      class_2246.field_10234,
      class_2246.field_10441,
      class_2246.field_10002,
      class_2246.field_10153,
      class_2246.field_27159
   );
   private static final String NBT_TOOLS = "BonfieToolItems";
   public static final int SIZE_SMALL = 27;
   public static final int SIZE_LARGE = 54;
   private final tl materials;
   private final GirlEntity bonfie;
   private static final String NBT_MATERIALS = "BonfieMaterialItems";

   public class_1263 ores() {
      return this.ores;
   }

   public static boolean isToolOrWeapon(class_1799 stack) {
      if (stack.method_7960()) {
         return false;
      } else {
         class_1792 var1 = stack.method_7909();
         return var1 instanceof class_1831
            || var1 instanceof class_1811
            || var1 instanceof class_1753
            || var1 instanceof class_1764
            || var1 instanceof class_1835
            || var1 instanceof class_1787
            || var1 instanceof class_1820
            || var1 instanceof class_1786
            || var1 instanceof class_8162
            || var1 instanceof class_1819;
      }
   }

   public class_1263 tools() {
      return this.tools;
   }

   private static class_2499 writeInventory(class_1263 inventory, int length) {
      class_2499 var2 = new class_2499();

      for (int var3 = 0; var3 < length; var3++) {
         class_1799 var4 = inventory.method_5438(var3);
         if (!var4.method_7960()) {
            class_2487 var5 = new class_2487();
            var5.method_10567("Slot", (byte)var3);
            var4.method_7953(var5);
            var2.add(var5);
         }
      }

      return var2;
   }

   private boolean canOwnerUse(class_1657 player) {
      return this.bonfie == null || this.bonfie.method_5805() && this.bonfie.method_6171(player) && this.bonfie.method_5858(player) < 64.0;
   }

   public boolean addWaterLitre() {
      if (this.waterLitres >= 15) {
         return false;
      } else {
         this.waterLitres++;
         return true;
      }
   }

   public class_2499 writeNbt() {
      return writeInventory(this, 72);
   }

   private static void drain(class_1263 inventory, int length, List<class_1799> target) {
      for (int var3 = 0; var3 < length; var3++) {
         class_1799 var4 = inventory.method_5441(var3);
         if (!var4.method_7960()) {
            target.add(var4);
         }
      }
   }

   public boolean method_5443(class_1657 player) {
      return this.canOwnerUse(player);
   }

   public tm(GirlEntity bonfie) {
      super(72);
      this.bonfie = bonfiex;
      this.tools = new tl((int)this, 5, tm::isToolOrWeapon);
      this.ores = new tl((int)this, 12, tm::isOreOrMineral);
      this.materials = new tl((int)this, 12, tm::isWoodOrStone);
   }

   public void setLavaLitres(int value) {
      this.lavaLitres = Math.max(0, Math.min(15, value));
   }

   private static void readInventory(class_1263 inventory, class_2499 list, int length) {
      inventory.method_5448();

      for (int var3 = 0; var3 < list.size(); var3++) {
         class_2487 var4 = list.method_10602(var3);
         int var5 = var4.method_10571("Slot") & 255;
         if (var5 < length) {
            inventory.method_5447(var5, class_1799.method_7915(var4));
         }
      }
   }

   public static boolean isWoodOrStone(class_1799 stack) {
      if (stack.method_7960()) {
         return false;
      } else if (!stack.method_31573(class_3489.field_15539) && !stack.method_31573(class_3489.field_15537)) {
         if (!(stack.method_7909() instanceof class_1747 var1)) {
            return false;
         } else {
            class_2248 var4 = var1.method_7711();
            class_2680 var3 = var4.method_9564();
            return var3.method_26164(class_3481.field_15475)
               || var3.method_26164(class_3481.field_15471)
               || var3.method_26164(class_3481.field_25806)
               || var3.method_26164(class_3481.field_25807)
               || var3.method_26164(class_3481.field_15465)
               || EXTRA_STONE.contains(var4);
         }
      } else {
         return true;
      }
   }

   public int getWaterLitres() {
      return this.waterLitres;
   }

   public void setWaterLitres(int value) {
      this.waterLitres = Math.max(0, Math.min(15, value));
   }

   public int sideSlots() {
      return this.expanded && this.bonfie != null && "bonfie".equals(this.bonfie.girlAssetId()) ? 12 : 6;
   }

   public int totalItemCount() {
      int var1 = count(this, this.method_5439()) + count(this.tools, 5);
      return var1 + count(this.ores, 12) + count(this.materials, 12);
   }

   public List<class_1799> removeAllStoredItems() {
      ArrayList var1 = new ArrayList();
      drain(this, 72, var1);
      drain(this.tools, 5, var1);
      drain(this.ores, 12, var1);
      drain(this.materials, 12, var1);
      return var1;
   }

   public boolean consumeLavaLitre() {
      if (this.lavaLitres <= 0) {
         return false;
      } else {
         this.lavaLitres--;
         return true;
      }
   }

   public static boolean isOreOrMineral(class_1799 stack) {
      if (stack.method_7960()) {
         return false;
      } else if (!MINERALS.contains(stack.method_7909()) && !stack.method_31573(class_3489.field_17487)) {
         if (!(stack.method_7909() instanceof class_1747 var1)) {
            return false;
         } else {
            class_2248 var4 = var1.method_7711();
            class_2680 var3 = var4.method_9564();
            return MINERAL_BLOCKS.contains(var4)
               || var3.method_26164(class_3481.field_29193)
               || var3.method_26164(class_3481.field_29195)
               || var3.method_26164(class_3481.field_28988)
               || var3.method_26164(class_3481.field_23062)
               || var3.method_26164(class_3481.field_28990)
               || var3.method_26164(class_3481.field_28991)
               || var3.method_26164(class_3481.field_28989)
               || var3.method_26164(class_3481.field_29194);
         }
      } else {
         return true;
      }
   }

   public class_1263 materials() {
      return this.materials;
   }

   public class_1799 method_5491(class_1799 stack) {
      class_1799 var2 = stack.method_7972();

      for (int var3 = 0; var3 < this.method_5439() && !var2.method_7960(); var3++) {
         class_1799 var4 = this.method_5438(var3);
         if (!var4.method_7960() && class_1799.method_31577(var4, var2)) {
            int var5 = Math.min(var2.method_7947(), Math.min(this.method_5444(), var4.method_7914()) - var4.method_7947());
            if (var5 > 0) {
               var4.method_7933(var5);
               var2.method_7934(var5);
            }
         }
      }

      for (int var6 = 0; var6 < this.method_5439() && !var2.method_7960(); var6++) {
         if (this.method_5438(var6).method_7960()) {
            int var7 = Math.min(var2.method_7947(), Math.min(this.method_5444(), var2.method_7914()));
            this.method_5447(var6, var2.method_7971(var7));
         }
      }

      this.method_5431();
      return var2;
   }

   public int method_5439() {
      return (this.expanded ? 54 : 27) + (this.bonfie != null && this.bonfie.isLegendary() ? 18 : 0);
   }

   public boolean addLavaLitre() {
      if (this.lavaLitres >= 15) {
         return false;
      } else {
         this.lavaLitres++;
         return true;
      }
   }

   public boolean consumeWaterLitre() {
      if (this.waterLitres <= 0) {
         return false;
      } else {
         this.waterLitres--;
         return true;
      }
   }

   public int getLavaLitres() {
      return this.lavaLitres;
   }

   public void setExpanded(boolean value) {
      this.expanded = value;
   }

   private static int count(class_1263 inventory, int length) {
      int var2 = 0;

      for (int var3 = 0; var3 < length; var3++) {
         var2 += inventory.method_5438(var3).method_7947();
      }

      return var2;
   }

   public void writeExtraNbt(class_2487 nbt) {
      nbt.method_10566("BonfieToolItems", writeInventory(this.tools, 5));
      nbt.method_10566("BonfieOreItems", writeInventory(this.ores, 12));
      nbt.method_10566("BonfieMaterialItems", writeInventory(this.materials, 12));
      nbt.method_10569("BonfieWaterLitres", this.waterLitres);
      nbt.method_10569("BonfieLavaLitres", this.lavaLitres);
   }

   public void readExtraNbt(class_2487 nbt) {
      if (nbt.method_10573("BonfieToolItems", 9)) {
         readInventory(this.tools, nbt.method_10554("BonfieToolItems", 10), 5);
      }

      if (nbt.method_10573("BonfieOreItems", 9)) {
         readInventory(this.ores, nbt.method_10554("BonfieOreItems", 10), 12);
      }

      if (nbt.method_10573("BonfieMaterialItems", 9)) {
         readInventory(this.materials, nbt.method_10554("BonfieMaterialItems", 10), 12);
      }

      this.setWaterLitres(nbt.method_10550("BonfieWaterLitres"));
      this.setLavaLitres(nbt.method_10550("BonfieLavaLitres"));
   }

   public void readNbt(class_2499 list) {
      readInventory(this, list, 72);
   }

   public boolean isExpanded() {
      return this.expanded;
   }
}
