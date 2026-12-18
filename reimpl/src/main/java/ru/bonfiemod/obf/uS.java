package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.minecraft.class_1352;
import net.minecraft.class_1533;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class uS extends class_1352 {
   static final int RESCAN_INTERVAL = 600;
   final Map<class_2338, Ax> framed;
   int approachTicks;
   class_2338 sourcePos;
   static final int NOTHING_COOLDOWN = 240;
   final Map<class_2338, Integer> fruitless;
   final GirlEntity bonfie;
   static final int NOT_HOME = Integer.MAX_VALUE;
   static final int REPATH_INTERVAL = 10;
   int cooldown;
   static final int MAX_PER_VISIT = 8;
   static final int AFTER_MOVE_COOLDOWN = 10;
   static final int FEW_CONTAINERS_COOLDOWN = 400;
   static final int FRUITLESS_PAUSE = 1200;
   static final int APPROACH_TIMEOUT = 300;
   final Az stand;
   int repathTimer;
   final Map<class_2338, BD> rules;
   final AH voice = new AH("sort");
   int nextRescanTick;
   final List<class_2338> cachedContainers;

   public boolean method_6266() {
      return !this.bonfie.isLyingInBed() && this.bonfie.getMode() == BonfieMode.CARETAKER && this.sourcePos != null;
   }

   boolean planTransfer() {
      this.rescanIfNeeded();
      if (this.cachedContainers.size() < 2) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 400);
         this.voice.missing(this.bonfie, xq.roomKeyFor(this.bonfie, RoomStatus.WAREHOUSE));
         return false;
      } else {
         EnumMap<Ax, net.minecraft.class_2338> var1 = this.autoHomes();
         this.fruitless.values().removeIf(until -> until <= this.bonfie.field_6012);

         for (class_2338 var3 : this.cachedContainers) {
            if (!this.fruitless.containsKey(var3)) {
               Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var4 = Ap.storage(this.bonfie.method_37908(), var3);
               if (var4 != null) {
                  for (ItemVariant var6 : variantsIn(var4)) {
                     if (this.pickDestination(var1, var3, var6.toStack(), var6) != null) {
                        this.sourcePos = var3;
                        this.approachTicks = 0;
                        this.repathTimer = 0;
                        return true;
                     }
                  }
               }
            }
         }

         this.cooldown = xq.cooldownUntil(this.bonfie, 240);
         this.voice.newPause();
         return false;
      }
   }

   static long count(Map<class_2338, EnumMap<Ax, Long>> counts, class_2338 chest, Ax c) {
      EnumMap<Ax, java.lang.Long> var3 = (EnumMap)counts.get(chest);
      return var3 == null ? 0L : var3.getOrDefault(c, 0L);
   }

   public boolean method_6264() {
      if (this.bonfie.isLyingInBed()) {
         return false;
      } else if (this.bonfie.getMode() != BonfieMode.CARETAKER) {
         return false;
      } else if (!this.bonfie.getCareTask().includes(BonfieCareTask.SORT)) {
         return false;
      } else {
         int var1 = xq.cooldownLeft(this.bonfie, this.cooldown);
         if (var1 > 0) {
            this.voice.pause(this.bonfie, var1);
            return false;
         } else {
            return this.planTransfer();
         }
      }
   }

   static class_2338 chestWithMost(List<class_2338> containers, Map<class_2338, EnumMap<Ax, Long>> counts, Ax c) {
      class_2338 var3 = null;
      long var4 = -1L;

      for (class_2338 var7 : containers) {
         long var8 = count(counts, var7, c);
         if (var8 > var4 || var8 == var4 && var3 != null && var7.method_10063() < var3.method_10063()) {
            var3 = var7;
            var4 = var8;
         }
      }

      return var3;
   }

   public void method_6268() {
      if (this.sourcePos != null) {
         double var1 = this.bonfie.method_5649(this.sourcePos.method_10263() + 0.5, this.sourcePos.method_10264(), this.sourcePos.method_10260() + 0.5);
         if (var1 > 4.0) {
            if (++this.approachTicks > 300) {
               this.fruitless.put(this.sourcePos, this.bonfie.field_6012 + 1200);
               this.sourcePos = null;
               this.cooldown = xq.cooldownUntil(this.bonfie, xq.workTicks(this.bonfie, 10));
            } else {
               if (--this.repathTimer <= 0) {
                  this.repathTimer = 10;
                  double var3 = 0.7 * Ed.getWorkEfficiencyMultiplier(this.bonfie);
                  class_2338 var5 = this.walkableNeighbour(this.sourcePos);
                  this.bonfie.method_5942().method_6337(var5.method_10263() + 0.5, var5.method_10264(), var5.method_10260() + 0.5, var3);
               }
            }
         } else {
            this.approachTicks = 0;
            if (this.stand.arrive(this.bonfie, this.sourcePos)) {
               this.stand.work(this.bonfie, 7, Ap.firstStack(Ap.storage(this.bonfie.method_37908(), this.sourcePos)));
               if (this.stand.loopTicks(this.bonfie) >= Ay.TICKS[7]) {
                  this.stand.idle(this.bonfie);
                  this.stand.reset();
                  if (this.sortOut(this.sourcePos) == 0) {
                     this.fruitless.put(this.sourcePos, this.bonfie.field_6012 + 1200);
                  }

                  this.sourcePos = null;
                  this.cooldown = xq.cooldownUntil(this.bonfie, xq.workTicks(this.bonfie, 10));
               }
            }
         }
      }
   }

   static Set<ItemVariant> variantsIn(Storage<ItemVariant> storage) {
      LinkedHashSet<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var1 = new LinkedHashSet();

      for (StorageView<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var3 : storage) {
         if (!var3.isResourceBlank() && var3.getAmount() > 0L) {
            var1.add((ItemVariant)var3.getResource());
         }
      }

      return var1;
   }

   public uS(GirlEntity bonfie) {
      this.stand = new Az();
      this.cachedContainers = new ArrayList<>();
      this.rules = new HashMap<>();
      this.framed = new HashMap<>();
      this.nextRescanTick = Integer.MIN_VALUE;
      this.fruitless = new HashMap<>();
      this.bonfie = bonfie;
      this.method_6265(EnumSet.of(class_4134.field_18405));
   }

   static boolean preferChest(class_2338 cand, class_2338 cur, Map<class_2338, Long> totals) {
      long var3 = totals.getOrDefault(cand, 0L);
      long var5 = totals.getOrDefault(cur, 0L);
      return var3 != var5 ? var3 < var5 : cand.method_10063() < cur.method_10063();
   }

   public void method_6270() {
      this.stand.idle(this.bonfie);
      this.stand.reset();
   }

   class_2338 pickDestination(EnumMap<Ax, class_2338> auto, class_2338 from, class_1799 stack, ItemVariant variant) {
      int var5 = this.score(from, stack, auto);
      class_2338 var6 = null;
      int var7 = var5;

      for (class_2338 var9 : this.cachedContainers) {
         if (!var9.equals(from)) {
            int var10 = this.score(var9, stack, auto);
            if (var10 < var7 && Ap.hasRoomFor(Ap.storage(this.bonfie.method_37908(), var9), variant)) {
               var6 = var9;
               var7 = var10;
            }
         }
      }

      return var6;
   }

   EnumMap<Ax, class_2338> autoHomes() {
      if (!this.bonfie.getCareSettings().flag(BonfieCareTask.SORT, 1)) {
         return null;
      } else {
         ArrayList<net.minecraft.class_2338> var1 = new ArrayList();

         for (class_2338 var3 : this.cachedContainers) {
            if (!this.rules.containsKey(var3) && !this.framed.containsKey(var3)) {
               var1.add(var3);
            }
         }

         EnumMap var17 = new EnumMap<>(Ax.class);
         if (var1.isEmpty()) {
            return var17;
         } else {
            HashMap var18 = new HashMap();
            HashMap<net.minecraft.class_2338, java.lang.Long> var4 = new HashMap();
            EnumMap<Ax, java.lang.Long> var5 = new EnumMap<>(Ax.class);

            for (class_2338 var7 : var1) {
               Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var8 = Ap.storage(this.bonfie.method_37908(), var7);
               if (var8 != null) {
                  EnumMap<Ax, Long> var9 = new EnumMap<>(Ax.class);
                  long var10 = 0L;

                  for (StorageView<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var13 : var8) {
                     if (!var13.isResourceBlank() && var13.getAmount() > 0L) {
                        Ax var14 = Ax.primary(((ItemVariant)var13.getResource()).toStack());
                        var9.merge(var14, var13.getAmount(), Long::sum);
                        var5.merge(var14, var13.getAmount(), Long::sum);
                        var10 += var13.getAmount();
                     }
                  }

                  var18.put(var7, var9);
                  var4.put(var7, var10);
               }
            }

            var5.keySet().removeIf(c -> {
               if (this.framed.containsValue(c)) {
                  return true;
               } else {
                  for (BD var3x : this.rules.values()) {
                     if (var3x.hasCategory(c)) {
                        return true;
                     }
                  }

                  return false;
               }
            });
            ArrayList<Ax> var19 = new ArrayList<>(var5.keySet());
            var19.sort((a, b) -> {
               int var3x = Long.compare(var5.getOrDefault(b, 0L), var5.getOrDefault(a, 0L));
               return var3x != 0 ? var3x : Integer.compare(a.ordinal(), b.ordinal());
            });
            HashSet var20 = new HashSet();

            for (Ax var22 : (Iterable<Ax>)(var19)) {
               class_2338 var23 = null;
               long var11 = -1L;

               for (class_2338 var25 : var1) {
                  if (!var20.contains(var25)) {
                     long var15 = count(var18, var25, var22);
                     if (var23 == null || var15 > var11 || var15 == var11 && preferChest(var25, var23, var4)) {
                        var23 = var25;
                        var11 = var15;
                     }
                  }
               }

               if (var23 == null) {
                  var23 = chestWithMost(var1, var18, var22);
               }

               if (var23 != null) {
                  var17.put(var22, var23);
                  var20.add(var23);
               }
            }

            return var17;
         }
      }
   }

   int score(class_2338 pos, class_1799 stack, EnumMap<Ax, class_2338> auto) {
      BD var4 = this.rules.get(pos);
      if (var4 != null) {
         int var6 = var4.score(stack);
         return var6 < 0 ? Integer.MAX_VALUE : var6;
      } else {
         Ax var5 = this.framed.get(pos);
         if (var5 != null) {
            return Ax.primary(stack) == var5 ? 3 : Integer.MAX_VALUE;
         } else {
            return auto != null && pos.equals(auto.get(Ax.primary(stack))) ? 4 : Integer.MAX_VALUE;
         }
      }
   }

   int sortOut(class_2338 source) {
      Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var2 = Ap.storage(this.bonfie.method_37908(), source);
      if (var2 == null) {
         return 0;
      } else {
         EnumMap<Ax, net.minecraft.class_2338> var3 = this.autoHomes();
         int var4 = 0;

         for (ItemVariant var6 : variantsIn(var2)) {
            if (var4 >= 8) {
               break;
            }

            class_1799 var7 = var6.toStack();
            class_2338 var8 = this.pickDestination(var3, source, var7, var6);
            if (var8 != null) {
               Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var9 = Ap.storage(this.bonfie.method_37908(), var8);
               long var10 = Ap.move(var2, var9, v -> v.equals(var6), Long.MAX_VALUE);
               if (var10 > 0L) {
                  var4 += (int)Math.max(1L, (var10 + var7.method_7914() - 1L) / var7.method_7914());
               }
            }
         }

         return var4;
      }
   }

   class_2338 walkableNeighbour(class_2338 container) {
      class_2338 var2 = xq.standingSpotNear(this.bonfie, container);
      return var2 != null ? var2 : container;
   }

   void rescanIfNeeded() {
      if (this.bonfie.field_6012 >= this.nextRescanTick || this.cachedContainers.isEmpty()) {
         this.nextRescanTick = this.bonfie.field_6012 + 600;
         class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.WAREHOUSE, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
         int var2 = Math.min(this.bonfie.getHomeRadius(), 24);
         int var3 = Math.min(var2, xq.stationReach(this.bonfie, RoomStatus.WAREHOUSE));
         int var4 = xq.stationHeight(this.bonfie, RoomStatus.WAREHOUSE);
         this.cachedContainers.clear();
         this.rules.clear();
         this.framed.clear();
         String var5 = this.bonfie.girlAssetId();
         HashSet<net.minecraft.class_2338> var6 = new HashSet();
         LinkedHashMap<net.minecraft.class_2338, BD> var7 = new LinkedHashMap();
         BE var8 = BE.of(this.bonfie.method_37908());
         if (var8 != null) {
            var7.putAll(
               var8.rulesWithin(this.bonfie.method_37908().method_27983(), var1.method_10069(-var3, -var4, -var3), var1.method_10069(var3, var4, var3))
            );
         }

         LinkedHashSet<net.minecraft.class_2338> var9 = new LinkedHashSet();

         for (Entry var11 : var7.entrySet()) {
            if (!((BD)var11.getValue()).servedBy(var5)) {
               var6.add((class_2338)var11.getKey());
            } else if (Ap.isConfigurable(this.bonfie.method_37908(), (class_2338)var11.getKey())) {
               var9.add((class_2338)var11.getKey());
               this.rules.put((class_2338)var11.getKey(), (BD)var11.getValue());
            }
         }

         for (class_2338 var23 : xq.blockEntities(this.bonfie.method_37908(), var1, var3, var4, Ap::isPlainStorage)) {
            class_2338 var12 = Ap.canonical(this.bonfie.method_37908(), var23);
            if (!var6.contains(var12)) {
               var9.add(var12);
            }
         }

         this.cachedContainers.addAll(var9);
         if (!this.cachedContainers.isEmpty()) {
            if (this.bonfie.getCareSettings().flag(BonfieCareTask.SORT, 2)) {
               HashSet var22 = new HashSet<>(this.cachedContainers);
               class_238 var24 = new class_238(var1.method_10069(-var2 - 1, -7, -var2 - 1), var1.method_10069(var2 + 1, 7, var2 + 1));

               for (class_1533 var13 : this.bonfie.method_37908().method_8390(class_1533.class, var24, f -> !f.method_6940().method_7960())) {
                  Ax var14 = Ax.primary(var13.method_6940());
                  class_2338 var15 = var13.method_6896();

                  for (class_2350 var19 : class_2350.values()) {
                     class_2338 var20 = Ap.canonical(this.bonfie.method_37908(), var15.method_10093(var19));
                     if (var22.contains(var20) && !this.rules.containsKey(var20)) {
                        this.framed.put(var20, var14);
                        break;
                     }
                  }
               }
            }
         }
      }
   }
}
