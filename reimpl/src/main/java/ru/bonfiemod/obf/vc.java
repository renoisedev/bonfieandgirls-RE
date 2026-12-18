package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.minecraft.class_1263;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_3417;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class vc extends class_1352 {
   int putTimer;
   class_2338 chestPos;
   final GirlEntity bonfie;
   final Map<class_2338, BD> rules;
   static final int PUT_TICKS = 16;
   static final int APPROACH_TIMEOUT = 400;
   static final int COOLDOWN = 100;
   int cooldown;
   int bagToMove;
   int approachTicks;
   int slotToMove;
   static final int BAGS = 3;
   static final int CHEST_SEARCH_RADIUS = 24;
   static final double REACH_SQ = 6.0;
   int deposited;
   final Az stand = new Az();

   class_2338 chooseChest(List<class_2338> containers, class_1799 stack) {
      ItemVariant var3 = ItemVariant.of(stack);
      class_2338 var4 = null;
      int var5 = Integer.MAX_VALUE;
      class_2338 var6 = null;
      class_2338 var7 = null;

      for (class_2338 var9 : containers) {
         Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var10 = Ap.storage(this.bonfie.method_37908(), var9);
         if (var10 != null) {
            BD var11 = this.rules.get(var9);
            if (var11 != null) {
               int var12 = var11.score(stack);
               if (var12 >= 0 && var12 < var5 && Ap.hasRoomFor(var10, var3)) {
                  var4 = var9;
                  var5 = var12;
               }
            } else if (var6 == null && Ap.hasRoomFor(var10, var3)) {
               if (contains(var10, var3)) {
                  var6 = var9;
               } else if (var7 == null) {
                  var7 = var9;
               }
            }
         }
      }

      if (var4 != null) {
         return var4;
      } else {
         return var6 != null ? var6 : var7;
      }
   }

   public void method_6268() {
      if (this.chestPos != null && this.slotToMove >= 0) {
         this.approachTicks++;
         this.bonfie.method_5988().method_20248(this.chestPos.method_10263() + 0.5, this.chestPos.method_10264() + 0.5, this.chestPos.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.chestPos.method_10263() + 0.5, this.chestPos.method_10264() + 0.5, this.chestPos.method_10260() + 0.5) > 6.0) {
            this.stand.idle(this.bonfie);
            if (this.bonfie.method_5942().method_6357()) {
               this.bonfie.method_5942().method_6337(this.chestPos.method_10263() + 0.5, this.chestPos.method_10264(), this.chestPos.method_10260() + 0.5, 0.9);
            }
         } else if (this.stand.arrive(this.bonfie, this.chestPos)) {
            this.stand.work(this.bonfie, 7, this.bag(this.bagToMove).method_5438(this.slotToMove));
            if (++this.putTimer >= 16) {
               this.putTimer = 0;
               Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var1 = Ap.storage(this.bonfie.method_37908(), this.chestPos);
               if (var1 == null) {
                  this.chestPos = null;
                  this.slotToMove = -1;
               } else {
                  class_1263 var2 = this.bag(this.bagToMove);
                  class_1799 var3 = var2.method_5438(this.slotToMove);
                  if (!var3.method_7960()) {
                     int var4 = Ap.insert(var1, var3.method_7972());
                     class_1799 var5 = var4 <= 0 ? class_1799.field_8037 : var3.method_46651(var4);
                     var2.method_5447(this.slotToMove, var5);
                     if (var5.method_7960() || var5.method_7947() < var3.method_7947()) {
                        this.deposited++;
                        this.bonfie.method_5783(class_3417.field_17603, 0.5F, 1.2F);
                     }
                  }

                  if (!this.planDeposit()) {
                     this.chestPos = null;
                     this.slotToMove = -1;
                  }
               }
            }
         }
      }
   }

   boolean planDeposit() {
      boolean var1 = false;

      for (int var2 = 0; var2 < 3 && !var1; var2++) {
         class_1263 var3 = this.bag(var2);

         for (int var4 = 0; var4 < var3.method_5439(); var4++) {
            if (!var3.method_5438(var4).method_7960()) {
               var1 = true;
               break;
            }
         }
      }

      if (!var1) {
         if (this.gatherTrip()) {
            this.bonfie.getGatherSettings().setDepositPending(false);
         }

         return false;
      } else {
         List var8 = this.findContainers();
         if (var8.isEmpty()) {
            this.cooldown = xq.cooldownUntil(this.bonfie, 300);
            if (this.gatherTrip() && this.bonfie.getGatherSettings().depositPending()) {
               this.bonfie.getGatherSettings().setDepositPending(false);
               this.bonfie.getGatherSettings().setStatus(Au.BAG_FULL, 0);
               this.bonfie.speakToOwner("bonfie.gather.no_chests", 1800);
            }

            return false;
         } else {
            for (int var9 = 0; var9 < 3; var9++) {
               class_1263 var10 = this.bag(var9);

               for (int var5 = 0; var5 < var10.method_5439(); var5++) {
                  class_1799 var6 = var10.method_5438(var5);
                  if (!var6.method_7960()) {
                     class_2338 var7 = this.chooseChest(var8, var6);
                     if (var7 != null) {
                        this.chestPos = var7;
                        this.bagToMove = var9;
                        this.slotToMove = var5;
                        this.approachTicks = 0;
                        return true;
                     }
                  }
               }
            }

            this.cooldown = xq.cooldownUntil(this.bonfie, 300);
            if (this.gatherTrip() && this.bonfie.getGatherSettings().depositPending()) {
               this.bonfie.getGatherSettings().setDepositPending(false);
               if (vJ.bagFull(this.bonfie)) {
                  this.bonfie.getGatherSettings().setStatus(Au.BAG_FULL, 0);
                  this.bonfie.speakToOwner("bonfie.gather.chests_full", 1800);
               }
            }

            return false;
         }
      }
   }

   List<class_2338> findContainers() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.PANTRY, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      this.rules.clear();
      LinkedHashSet<net.minecraft.class_2338> var2 = new LinkedHashSet();
      HashSet<net.minecraft.class_2338> var3 = new HashSet();
      BE var4 = BE.of(this.bonfie.method_37908());
      if (var4 != null) {
         String var5 = this.bonfie.girlAssetId();

         for (Entry var7 : var4.rulesWithin(this.bonfie.method_37908().method_27983(), var1.method_10069(-24, -6, -24), var1.method_10069(24, 6, 24))
            .entrySet()) {
            if (!((BD)var7.getValue()).servedBy(var5)) {
               var3.add((class_2338)var7.getKey());
            } else if (Ap.isConfigurable(this.bonfie.method_37908(), (class_2338)var7.getKey())) {
               var2.add((class_2338)var7.getKey());
               this.rules.put((class_2338)var7.getKey(), (BD)var7.getValue());
            }
         }
      }

      for (class_2338 var9 : xq.blockEntities(this.bonfie.method_37908(), var1, 24, 6, Ap::isPlainStorage)) {
         class_2338 var10 = Ap.canonical(this.bonfie.method_37908(), var9);
         if (!var3.contains(var10)) {
            var2.add(var10);
         }
      }

      return new ArrayList<>(var2);
   }

   public boolean method_6266() {
      return this.isActive() && this.chestPos != null && this.slotToMove >= 0 && this.approachTicks < 400;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.putTimer = 0;
      this.deposited = 0;
   }

   public boolean method_6264() {
      if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         return !this.isActive() ? false : this.planDeposit();
      }
   }

   boolean gatherTrip() {
      return this.bonfie.getMode() == BonfieMode.GATHER;
   }

   public boolean method_38846() {
      return true;
   }

   static boolean contains(Storage<ItemVariant> storage, ItemVariant variant) {
      for (StorageView<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var3 : storage) {
         if (!var3.isResourceBlank() && ((ItemVariant)var3.getResource()).equals(variant)) {
            return true;
         }
      }

      return false;
   }

   boolean isActive() {
      if (!this.bonfie.isLyingInBed() && !this.bonfie.method_24345() && this.bonfie.method_5968() == null) {
         return this.bonfie.getMode() == BonfieMode.CARETAKER
            ? true
            : this.bonfie.getMode() == BonfieMode.GATHER && this.bonfie.getGatherSettings().depositPending();
      } else {
         return false;
      }
   }

   class_1263 bag(int index) {
      tm var2 = this.bonfie.getBonfieInventory();

      return (class_1263)(switch (index) {
         case 1 -> var2.ores();
         case 2 -> var2.materials();
         default -> var2;
      });
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.chestPos = null;
      this.slotToMove = -1;
      this.cooldown = xq.cooldownUntil(this.bonfie, 100);
      if (this.deposited > 0) {
         this.bonfie.speakToOwner("bonfie.deposit_items_goal.1", 1200);
      }

      if (this.gatherTrip() && this.bonfie.getGatherSettings().depositPending()) {
         this.bonfie.getGatherSettings().setDepositPending(false);
         if (vJ.bagFull(this.bonfie)) {
            this.bonfie.getGatherSettings().setStatus(Au.BAG_FULL, 0);
            this.bonfie.speakToOwner("bonfie.gather.chests_full", 1800);
         }
      }
   }

   public vc(GirlEntity bonfie) {
      this.slotToMove = -1;
      this.rules = new HashMap<>();
      this.bonfie = bonfie;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
