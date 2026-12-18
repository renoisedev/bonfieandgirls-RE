package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Predicate;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3913;
import net.minecraft.class_3919;
import net.minecraft.class_7923;

public final class Hc extends class_1703 {
   public static final int BUTTON_LAVA_TAKE = 8;
   private final int materialEnd;
   public static final int RIGHT_X = 282;
   public static final int BUTTON_COLLECT = 5;
   private final int mainEnd;
   private final int playerStart;
   public static final int BUTTON_TOGGLE_ORES = 10;
   private final tm liveInventory;
   private final class_1263 tools;
   public static final int TOOL_X = 120;
   public static final int BUTTON_SORT = 2;
   private final int materialStart;
   private final int oreEnd;
   private final int toolEnd;
   private final GirlEntity girl;
   private final int sideSlots;
   private final class_3913 properties;
   public static final int BUTTON_BACK = 12;
   private boolean oresOpen;
   public static final int MAIN_X = 89;
   private final int oreStart;
   public static final int LEFT_X = 8;
   public static final int BUTTON_WATER_FILL = 0;
   private final int mainRows;
   public static final int BUTTON_STASH_SPECIAL = 3;
   public static final int SIDE_Y = 74;
   public static final int BUTTON_TOP_UP = 6;
   public static final int BUTTON_WATER_TAKE = 1;
   private final class_1263 materials;
   private boolean materialsOpen;
   public static final int BUTTON_DEPOSIT = 4;
   private final int toolStart;
   public static final int BUTTON_TOGGLE_MATERIALS = 11;
   public static final int MAIN_Y = 94;
   private final class_1263 ores;
   public static final int TOOL_Y = 58;
   private final class_1263 main;
   public static final int BUTTON_LAVA_FILL = 7;
   private final int entityId;

   private Hc(int syncId, class_1661 playerInventory, Ha data) {
      this(
         syncId,
         playerInventory,
         new class_1277(data.mainRows * 9),
         new class_1277(5),
         new class_1277(data.sideSlots),
         new class_1277(data.sideSlots),
         data.entityId,
         data.mainRows,
         data.sideSlots,
         null,
         null,
         new class_3919(2)
      );
   }

   private boolean collectAll(class_1657 player) {
      boolean var2 = moveToPlayer(player, this.main, this.mainRows * 9);
      var2 |= moveToPlayer(player, this.tools, 5);
      var2 |= moveToPlayer(player, this.ores, this.sideSlots);
      var2 |= moveToPlayer(player, this.materials, this.sideSlots);
      notify(player, var2 ? "bonfie.inventory.collected" : "bonfie.inventory.nothing_to_collect");
      return var2;
   }

   private boolean depositBackpack(class_1657 player) {
      boolean var2 = this.movePlayerRange(player.method_31548(), 9, 36, stack -> true, false);
      notify(player, var2 ? "bonfie.inventory.deposited" : "bonfie.inventory.no_room");
      return var2;
   }

   public int getOreEnd() {
      return this.oreEnd;
   }

   private boolean routeMainToSpecial() {
      boolean var1 = false;

      for (int var2 = 0; var2 < this.mainRows * 9; var2++) {
         class_1799 var3 = this.main.method_5438(var2);
         if (!var3.method_7960()) {
            int var4 = var3.method_7947();
            this.insertPreferred(var3);
            if (var3.method_7947() != var4) {
               var1 = true;
               this.main.method_5447(var2, var3.method_7960() ? class_1799.field_8037 : var3);
            }
         }
      }

      return var1;
   }

   public boolean method_7597(class_1657 player) {
      return this.girl == null || this.liveInventory != null && this.liveInventory.method_5443(player) && !this.girl.isInNovelScene();
   }

   private boolean topUpStacks(class_1657 player) {
      boolean var2 = false;
      class_1661 var3 = player.method_31548();

      for (int var4 = 9; var4 < 36; var4++) {
         class_1799 var5 = var3.method_5438(var4);
         if (!var5.method_7960()) {
            int var6 = var5.method_7947();
            insertExisting(this.main, this.mainRows * 9, var5);
            insertExisting(this.tools, 5, var5);
            insertExisting(this.ores, this.sideSlots, var5);
            insertExisting(this.materials, this.sideSlots, var5);
            if (var5.method_7947() != var6) {
               var2 = true;
               var3.method_5447(var4, var5.method_7960() ? class_1799.field_8037 : var5);
            }
         }
      }

      notify(player, var2 ? "bonfie.inventory.topped_up" : "bonfie.inventory.nothing_to_top_up");
      return var2;
   }

   public boolean isOresOpen() {
      return this.oresOpen;
   }

   private Hc(
      int syncId,
      class_1661 playerInventory,
      class_1263 main,
      class_1263 tools,
      class_1263 ores,
      class_1263 materials,
      int entityId,
      int mainRows,
      int sideSlots,
      tm liveInventory,
      GirlEntity girl,
      class_3913 properties
   ) {
      super(Hf.GIRL_INVENTORY, syncId);
      this.main = mainx;
      this.tools = toolsx;
      this.ores = oresx;
      this.materials = materialsx;
      this.liveInventory = liveInventoryx;
      this.girl = girlx;
      this.entityId = entityIdx;
      this.mainRows = mainRowsx;
      this.sideSlots = sideSlotsx;
      this.properties = propertiesx;
      method_17359(mainx, mainRowsx * 9);
      method_17359(toolsx, 5);
      method_17359(oresx, sideSlotsx);
      method_17359(materialsx, sideSlotsx);
      method_17361(propertiesx, 2);
      this.method_17360(propertiesx);
      mainx.method_5435(playerInventory.field_7546);
      toolsx.method_5435(playerInventory.field_7546);
      oresx.method_5435(playerInventory.field_7546);
      materialsx.method_5435(playerInventory.field_7546);

      for (int var13 = 0; var13 < mainRowsx; var13++) {
         for (int var14 = 0; var14 < 9; var14++) {
            this.method_7621(new class_1735(mainx, var14 + var13 * 9, 89 + var14 * 18, 94 + var13 * 18));
         }
      }

      this.mainEnd = mainRowsx * 9;
      this.toolStart = this.mainEnd;

      for (int var16 = 0; var16 < 5; var16++) {
         this.method_7621(new Hb(toolsx, var16, 120 + var16 * 18, 58, tm::isToolOrWeapon, () -> true));
      }

      this.toolEnd = this.toolStart + 5;
      this.oreStart = this.toolEnd;

      for (int var17 = 0; var17 < sideSlotsx; var17++) {
         this.method_7621(new Hb(oresx, var17, 8 + var17 % 3 * 18, 74 + var17 / 3 * 18, tm::isOreOrMineral, () -> this.oresOpen));
      }

      this.oreEnd = this.oreStart + sideSlotsx;
      this.materialStart = this.oreEnd;

      for (int var18 = 0; var18 < sideSlotsx; var18++) {
         this.method_7621(new Hb(materialsx, var18, 282 + var18 % 3 * 18, 74 + var18 / 3 * 18, tm::isWoodOrStone, () -> this.materialsOpen));
      }

      this.materialEnd = this.materialStart + sideSlotsx;
      this.playerStart = this.materialEnd;
      int var19 = this.getPlayerInventoryY();

      for (int var20 = 0; var20 < 3; var20++) {
         for (int var15 = 0; var15 < 9; var15++) {
            this.method_7621(new class_1735(playerInventory, var15 + var20 * 9 + 9, 89 + var15 * 18, var19 + var20 * 18));
         }
      }

      for (int var21 = 0; var21 < 9; var21++) {
         this.method_7621(new class_1735(playerInventory, var21, 89 + var21 * 18, var19 + 58));
      }
   }

   private static boolean insertInto(class_1263 target, int length, class_1799 stack, boolean useEmptySlots) {
      int var4 = stack.method_7947();
      insertExisting(target, length, stack);
      if (useEmptySlots) {
         for (int var5 = 0; var5 < length && !stack.method_7960(); var5++) {
            if (target.method_5438(var5).method_7960() && target.method_5437(var5, stack)) {
               int var6 = Math.min(stack.method_7947(), stack.method_7914());
               target.method_5447(var5, stack.method_7971(var6));
            }
         }
      }

      if (stack.method_7947() != var4) {
         target.method_5431();
      }

      return stack.method_7947() != var4;
   }

   private boolean takeFromTank(class_1657 player) {
      if (this.liveInventory.getWaterLitres() <= 0) {
         notify(player, "bonfie.inventory.water_empty");
         return false;
      } else {
         int var2 = find(player.method_31548(), class_1802.field_8550);
         if (var2 < 0) {
            notify(player, "bonfie.inventory.water_need_empty");
            return false;
         } else {
            player.method_31548().method_5434(var2, 1);
            give(player, new class_1799(class_1802.field_8705));
            this.liveInventory.consumeWaterLitre();
            player.method_37908().method_8396(null, player.method_24515(), class_3417.field_15126, class_3419.field_15248, 0.65F, 1.1F);
            notify(player, "bonfie.inventory.water_taken");
            return true;
         }
      }
   }

   public int getMaterialEnd() {
      return this.materialEnd;
   }

   private static void insertExisting(class_1263 target, int length, class_1799 stack) {
      for (int var3 = 0; var3 < length && !stack.method_7960(); var3++) {
         class_1799 var4 = target.method_5438(var3);
         if (!var4.method_7960() && class_1799.method_31577(var4, stack)) {
            int var5 = Math.min(var4.method_7914(), target.method_5444()) - var4.method_7947();
            if (var5 > 0) {
               int var6 = Math.min(var5, stack.method_7947());
               var4.method_7933(var6);
               stack.method_7934(var6);
               target.method_5431();
            }
         }
      }
   }

   public class_1799 method_7601(class_1657 player, int index) {
      if (index >= 0 && index < this.field_7761.size()) {
         class_1735 var3 = (class_1735)this.field_7761.get(index);
         if (!var3.method_7681()) {
            return class_1799.field_8037;
         } else {
            class_1799 var4 = var3.method_7677();
            class_1799 var5 = var4.method_7972();
            boolean var6;
            if (index < this.playerStart) {
               var6 = this.method_7616(var4, this.playerStart, this.field_7761.size(), true);
            } else {
               var6 = false;
               if (tm.isToolOrWeapon(var4)) {
                  var6 = this.method_7616(var4, this.toolStart, this.toolEnd, false);
               } else if (tm.isOreOrMineral(var4)) {
                  var6 = this.method_7616(var4, this.oreStart, this.oreEnd, false);
               } else if (tm.isWoodOrStone(var4)) {
                  var6 = this.method_7616(var4, this.materialStart, this.materialEnd, false);
               }

               if (!var4.method_7960()) {
                  var6 |= this.method_7616(var4, 0, this.mainEnd, false);
               }
            }

            if (!var6) {
               return class_1799.field_8037;
            } else {
               if (var4.method_7960()) {
                  var3.method_48931(class_1799.field_8037);
               } else {
                  var3.method_7668();
               }

               return var5;
            }
         }
      } else {
         return class_1799.field_8037;
      }
   }

   private boolean movePlayerRange(class_1263 source, int from, int to, Predicate<class_1799> predicate, boolean specialOnly) {
      boolean var6 = false;

      for (int var7 = from; var7 < to; var7++) {
         class_1799 var8 = source.method_5438(var7);
         if (!var8.method_7960() && predicate.test(var8)) {
            int var9 = var8.method_7947();
            if (specialOnly) {
               this.insertPreferred(var8);
            } else {
               insertInto(this.main, this.mainRows * 9, var8, true);
            }

            if (var8.method_7947() != var9) {
               var6 = true;
               source.method_5447(var7, var8.method_7960() ? class_1799.field_8037 : var8);
            }
         }
      }

      return var6;
   }

   public Hc(int syncId, class_1661 playerInventory, GirlEntity girl) {
      this(
         syncId,
         playerInventory,
         girlx.getBonfieInventory(),
         girlx.getBonfieInventory().tools(),
         girlx.getBonfieInventory().ores(),
         girlx.getBonfieInventory().materials(),
         girlx.method_5628(),
         girlx.getBonfieInventory().method_5439() / 9,
         girlx.getBonfieInventory().sideSlots(),
         girlx.getBonfieInventory(),
         girlx,
         fluidProperties(girlx.getBonfieInventory())
      );
   }

   public int getSideSlots() {
      return this.sideSlots;
   }

   private boolean smartSort(class_1657 player) {
      boolean var2 = this.routeMainToSpecial();
      var2 |= compactAndSort(this.main, this.mainRows * 9);
      var2 |= compactAndSort(this.tools, 5);
      var2 |= compactAndSort(this.ores, this.sideSlots);
      var2 |= compactAndSort(this.materials, this.sideSlots);
      notify(player, "bonfie.inventory.sorted");
      return var2;
   }

   private boolean takeFromLavaTank(class_1657 player) {
      if (this.liveInventory.getLavaLitres() <= 0) {
         notify(player, "bonfie.inventory.lava_empty");
         return false;
      } else {
         int var2 = find(player.method_31548(), class_1802.field_8550);
         if (var2 < 0) {
            notify(player, "bonfie.inventory.lava_need_empty");
            return false;
         } else {
            player.method_31548().method_5434(var2, 1);
            give(player, new class_1799(class_1802.field_8187));
            this.liveInventory.consumeLavaLitre();
            player.method_37908().method_8396(null, player.method_24515(), class_3417.field_15202, class_3419.field_15248, 0.7F, 0.95F);
            notify(player, "bonfie.inventory.lava_taken");
            return true;
         }
      }
   }

   public int getMaterialStart() {
      return this.materialStart;
   }

   public int getToolStart() {
      return this.toolStart;
   }

   public void toggleOresLocal() {
      this.oresOpen = !this.oresOpen;
   }

   public int getWaterLitres() {
      return this.properties.method_17390(0);
   }

   public int getLavaLitres() {
      return this.properties.method_17390(1);
   }

   public int getEntityId() {
      return this.entityId;
   }

   public Hc(int syncId, class_1661 playerInventory, class_2540 buf) {
      this(syncId, playerInventory, Ha.read(buf));
   }

   private boolean fillTank(class_1657 player) {
      if (this.liveInventory.getWaterLitres() >= 15) {
         notify(player, "bonfie.inventory.water_full");
         return false;
      } else {
         int var2 = find(player.method_31548(), class_1802.field_8705);
         if (var2 < 0) {
            notify(player, "bonfie.inventory.water_need_bucket");
            return false;
         } else {
            player.method_31548().method_5434(var2, 1);
            give(player, new class_1799(class_1802.field_8550));
            this.liveInventory.addWaterLitre();
            player.method_37908().method_8396(null, player.method_24515(), class_3417.field_14834, class_3419.field_15248, 0.65F, 1.15F);
            notify(player, "bonfie.inventory.water_added");
            return true;
         }
      }
   }

   private static class_3913 fluidProperties(tm inventory) {
      return new GZ(inventory);
   }

   public void method_7595(class_1657 player) {
      super.method_7595(player);
      this.main.method_5432(player);
      this.tools.method_5432(player);
      this.ores.method_5432(player);
      this.materials.method_5432(player);
   }

   public int getOreStart() {
      return this.oreStart;
   }

   public void toggleMaterialsLocal() {
      this.materialsOpen = !this.materialsOpen;
   }

   public int getMainRows() {
      return this.mainRows;
   }

   public int getPlayerInventoryY() {
      return 94 + this.mainRows * 18 + 22;
   }

   public int getBackgroundHeight() {
      return this.getPlayerInventoryY() + 86;
   }

   public int getToolEnd() {
      return this.toolEnd;
   }

   private static boolean moveToPlayer(class_1657 player, class_1263 source, int length) {
      boolean var3 = false;

      for (int var4 = 0; var4 < length; var4++) {
         class_1799 var5 = source.method_5438(var4);
         if (!var5.method_7960()) {
            int var6 = var5.method_7947();
            player.method_31548().method_7394(var5);
            if (var5.method_7947() != var6) {
               var3 = true;
               source.method_5447(var4, var5.method_7960() ? class_1799.field_8037 : var5);
            }
         }
      }

      return var3;
   }

   private static boolean compactAndSort(class_1263 inventory, int length) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < length; var3++) {
         class_1799 var4 = inventory.method_5438(var3);
         if (!var4.method_7960()) {
            var2.add(var4.method_7972());
         }
      }

      ArrayList var10 = new ArrayList();

      for (class_1799 var5 : var2) {
         class_1799 var6 = var5.method_7972();

         for (class_1799 var8 : var10) {
            if (class_1799.method_31577(var8, var6)) {
               int var9 = Math.min(var8.method_7914() - var8.method_7947(), var6.method_7947());
               var8.method_7933(var9);
               var6.method_7934(var9);
               if (var6.method_7960()) {
                  break;
               }
            }
         }

         while (!var6.method_7960()) {
            var10.add(var6.method_7971(Math.min(var6.method_7947(), var6.method_7914())));
         }
      }

      var10.sort(
         Comparator.<class_1799, String>comparing(stack -> class_7923.field_41178.method_10221(stack.method_7909()).toString())
            .thenComparing(stack -> stack.method_7985() ? stack.method_7969().toString() : "")
      );
      boolean var12 = var2.size() != var10.size();
      if (!var12) {
         for (int var13 = 0; var13 < var2.size(); var13++) {
            if (!class_1799.method_7973((class_1799)var2.get(var13), (class_1799)var10.get(var13))) {
               var12 = true;
               break;
            }
         }
      }

      if (!var12) {
         return false;
      } else {
         for (int var14 = 0; var14 < length; var14++) {
            inventory.method_5447(var14, var14 < var10.size() ? (class_1799)var10.get(var14) : class_1799.field_8037);
         }

         inventory.method_5431();
         return true;
      }
   }

   public boolean method_7604(class_1657 player, int id) {
      if (id == 10) {
         this.toggleOresLocal();
         return true;
      } else if (id == 11) {
         this.toggleMaterialsLocal();
         return true;
      } else if (this.liveInventory == null || !this.method_7597(player)) {
         return false;
      } else if (id == 12 && player instanceof class_3222 var4) {
         var4.method_7346();
         Ev.sendOpenMenu(var4, this.girl);
         return true;
      } else {
         boolean var3 = switch (id) {
            case 0 -> this.fillTank(player);
            case 1 -> this.takeFromTank(player);
            case 2 -> this.smartSort(player);
            case 3 -> this.stashSpecial(player);
            case 4 -> this.depositBackpack(player);
            case 5 -> this.collectAll(player);
            case 6 -> this.topUpStacks(player);
            case 7 -> this.fillLavaTank(player);
            case 8 -> this.takeFromLavaTank(player);
            default -> false;
         };
         if (var3) {
            this.method_7623();
         }

         return var3;
      }
   }

   public boolean isMaterialsOpen() {
      return this.materialsOpen;
   }

   public int getMainEnd() {
      return this.mainEnd;
   }

   private boolean fillLavaTank(class_1657 player) {
      if (this.liveInventory.getLavaLitres() >= 15) {
         notify(player, "bonfie.inventory.lava_full");
         return false;
      } else {
         int var2 = find(player.method_31548(), class_1802.field_8187);
         if (var2 < 0) {
            notify(player, "bonfie.inventory.lava_need_bucket");
            return false;
         } else {
            player.method_31548().method_5434(var2, 1);
            give(player, new class_1799(class_1802.field_8550));
            this.liveInventory.addLavaLitre();
            player.method_37908().method_8396(null, player.method_24515(), class_3417.field_15010, class_3419.field_15248, 0.7F, 0.95F);
            notify(player, "bonfie.inventory.lava_added");
            return true;
         }
      }
   }

   public int getPlayerStart() {
      return this.playerStart;
   }

   private void insertPreferred(class_1799 stack) {
      if (tm.isToolOrWeapon(stack)) {
         insertInto(this.tools, 5, stack, true);
      } else if (tm.isOreOrMineral(stack)) {
         insertInto(this.ores, this.sideSlots, stack, true);
      } else if (tm.isWoodOrStone(stack)) {
         insertInto(this.materials, this.sideSlots, stack, true);
      }
   }

   private static void give(class_1657 player, class_1799 stack) {
      if (!player.method_31548().method_7394(stack)) {
         player.method_7328(stack, false);
      }
   }

   private static int find(class_1263 inventory, class_1792 item) {
      for (int var2 = 0; var2 < inventory.method_5439(); var2++) {
         if (inventory.method_5438(var2).method_31574(item)) {
            return var2;
         }
      }

      return -1;
   }

   private boolean stashSpecial(class_1657 player) {
      boolean var2 = this.movePlayerRange(
         player.method_31548(), 9, 36, stack -> tm.isToolOrWeapon(stack) || tm.isOreOrMineral(stack) || tm.isWoodOrStone(stack), true
      );
      notify(player, var2 ? "bonfie.inventory.stashed" : "bonfie.inventory.nothing_to_stash");
      return var2;
   }

   private static void notify(class_1657 player, String key) {
      player.method_7353(class_2561.method_43471(key), true);
   }
}
