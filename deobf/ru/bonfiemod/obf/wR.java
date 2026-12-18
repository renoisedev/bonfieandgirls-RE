package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1874;
import net.minecraft.class_2338;
import net.minecraft.class_2595;
import net.minecraft.class_2609;
import net.minecraft.class_3218;
import net.minecraft.class_3719;
import net.minecraft.class_3720;
import net.minecraft.class_3723;
import net.minecraft.class_3956;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class wR extends class_1352 {
   private class_2338 furnacePos;
   private class_2338 chestPos;
   private static final int NOTHING_COOLDOWN = 240;
   private class_1799 carrying;
   private int chestSlot;
   private int approachTicks;
   private int cooldown;
   private String workAnim;
   private static final int APPROACH_TIMEOUT = 400;
   private final AH voice = new AH("smelt");
   private wQ phase;
   private final GirlEntity bonfie;
   private final Az stand = new Az();
   private boolean carryingIsFuel;

   public void method_6268() {
      double var1 = 0.75 * Ed.getWorkEfficiencyMultiplier(this.bonfie);
      if (isApproach(this.phase) && ++this.approachTicks > 400) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 240);
         this.method_6270();
      } else {
         switch (this.phase) {
            case MOVE_TO_SOURCE:
               if (this.chestPos == null) {
                  this.phase = wQ.IDLE;
                  return;
               }

               if (this.bonfie.method_24515().method_10262(this.chestPos) > 2.5) {
                  this.bonfie
                     .method_5942()
                     .method_6337(this.chestPos.method_10263() + 0.5, this.chestPos.method_10264(), this.chestPos.method_10260() + 0.5, var1);
               } else {
                  this.phase = wQ.TAKE_FROM_CHEST;
                  this.approachTicks = 0;
               }
               break;
            case TAKE_FROM_CHEST:
               class_1263 var9 = this.getInventory(this.chestPos);
               if (var9 == null || this.chestSlot < 0 || this.chestSlot >= var9.method_5439()) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 60);
                  return;
               }

               class_1799 var11 = var9.method_5438(this.chestSlot);
               if (var11.method_7960()) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 40);
                  return;
               }

               int var13 = Math.min(var11.method_7947(), 8);
               this.carrying = var11.method_7972();
               this.carrying.method_7939(var13);
               var11.method_7934(var13);
               var9.method_5447(this.chestSlot, var11);
               var9.method_5431();
               this.bonfie.requestAction(this.workAnim);
               this.phase = wQ.MOVE_TO_FURNACE;
               break;
            case MOVE_TO_FURNACE:
               if (this.furnacePos == null) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 40);
                  return;
               }

               if (this.bonfie.method_24515().method_10262(this.furnacePos) > 2.5) {
                  this.bonfie
                     .method_5942()
                     .method_6337(this.furnacePos.method_10263() + 0.5, this.furnacePos.method_10264(), this.furnacePos.method_10260() + 0.5, var1);
               } else {
                  this.phase = wQ.LOAD_FURNACE;
                  this.approachTicks = 0;
               }
               break;
            case LOAD_FURNACE:
               class_2609 var8 = this.getFurnace(this.furnacePos);
               if (var8 == null || this.carrying.method_7960()) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 40);
                  return;
               }

               if (!this.stand.arrive(this.bonfie, this.furnacePos)) {
                  return;
               }

               this.stand.work(this.bonfie, 0, this.carrying);
               if (this.stand.loopTicks(this.bonfie) < Ay.TICKS[0]) {
                  return;
               }

               int var10 = this.carryingIsFuel ? 1 : 0;
               class_1799 var12 = var8.method_5438(var10);
               if (var12.method_7960()) {
                  var8.method_5447(var10, this.carrying.method_7972());
                  this.carrying = class_1799.field_8037;
               } else if (class_1799.method_31577(var12, this.carrying)) {
                  int var14 = var12.method_7914() - var12.method_7947();
                  int var7 = Math.min(var14, this.carrying.method_7947());
                  var12.method_7933(var7);
                  this.carrying.method_7934(var7);
                  var8.method_5447(var10, var12);
               }

               var8.method_5431();
               if (!this.carrying.method_7960() && this.chestPos != null) {
                  class_1263 var15 = this.getInventory(this.chestPos);
                  if (var15 != null) {
                     this.tryInsert(var15, this.carrying);
                  }

                  this.carrying = class_1799.field_8037;
               }

               this.cooldown = xq.cooldownUntil(this.bonfie, xq.workTicks(this.bonfie, 60));
               this.method_6270();
               break;
            case MOVE_TO_OUTPUT:
               if (this.furnacePos == null) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 40);
                  return;
               }

               if (this.bonfie.method_24515().method_10262(this.furnacePos) > 2.5) {
                  this.bonfie
                     .method_5942()
                     .method_6337(this.furnacePos.method_10263() + 0.5, this.furnacePos.method_10264(), this.furnacePos.method_10260() + 0.5, var1);
               } else {
                  this.phase = wQ.TAKE_OUTPUT;
                  this.approachTicks = 0;
               }
               break;
            case TAKE_OUTPUT:
               class_2609 var3 = this.getFurnace(this.furnacePos);
               if (var3 == null) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 40);
                  return;
               }

               class_1799 var4 = var3.method_5438(2);
               if (var4.method_7960()) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 60);
                  return;
               }

               class_1263 var5 = this.getInventory(this.chestPos);
               if (var5 == null) {
                  this.method_6270();
                  this.cooldown = xq.cooldownUntil(this.bonfie, 40);
                  return;
               }

               class_1799 var6 = var4.method_7972();
               var3.method_5447(2, class_1799.field_8037);
               var3.method_5431();
               this.tryInsert(var5, var6);
               Ao.produced(this.bonfie, BonfieCareTask.COOK, var6.method_7947());
               this.bonfie.requestAction(this.workAnim);
               this.cooldown = xq.cooldownUntil(this.bonfie, xq.workTicks(this.bonfie, 60));
               this.method_6270();
            case IDLE:
         }
      }
   }

   public void method_6270() {
      if (!this.carrying.method_7960() && this.chestPos != null) {
         class_1263 var1 = this.getInventory(this.chestPos);
         if (var1 != null) {
            this.tryInsert(var1, this.carrying);
         }

         this.carrying = class_1799.field_8037;
         this.carryingIsFuel = false;
      }

      this.phase = wQ.IDLE;
      this.stand.idle(this.bonfie);
      this.stand.reset();
      this.furnacePos = null;
      this.chestPos = null;
      this.chestSlot = -1;
      this.approachTicks = 0;
      this.voice.newPause();
   }

   private static boolean isApproach(wQ phase) {
      return phasex == wQ.MOVE_TO_SOURCE || phasex == wQ.MOVE_TO_FURNACE || phasex == wQ.MOVE_TO_OUTPUT;
   }

   private boolean hasRecipe(class_3956<? extends class_1874> type, class_1799 stack) {
      if (this.bonfie.method_37908() instanceof class_3218 var3) {
         class_1277 var6 = new class_1277(1);
         var6.method_5447(0, stack);
         Optional var5 = var3.method_8433().method_8132(type, var6, var3);
         return var5.isPresent();
      } else {
         return false;
      }
   }

   private class_2338 findContainerWithSpace(List<class_2338> containers, class_1799 stack) {
      for (class_2338 var4 : containers) {
         class_1263 var5 = this.getInventory(var4);
         if (var5 != null) {
            for (int var6 = 0; var6 < var5.method_5439(); var6++) {
               class_1799 var7 = var5.method_5438(var6);
               if (var7.method_7960()) {
                  return var4;
               }

               if (class_1799.method_31577(var7, stack) && var7.method_7947() < var7.method_7914()) {
                  return var4;
               }
            }
         }
      }

      return null;
   }

   private class_2609 getFurnace(class_2338 pos) {
      if (pos == null) {
         return null;
      } else {
         return this.bonfie.method_37908().method_8321(pos) instanceof class_2609 var3 ? var3 : null;
      }
   }

   private boolean planNextJob() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.SMELTERY, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      List var2 = xq.blockEntities(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.SMELTERY),
         xq.stationHeight(this.bonfie, RoomStatus.SMELTERY),
         be -> be instanceof class_2595 || be instanceof class_3719
      );
      List var3 = xq.blockEntities(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.SMELTERY),
         xq.stationHeight(this.bonfie, RoomStatus.SMELTERY),
         be -> be instanceof class_2609
      );
      if (!var3.isEmpty() && !var2.isEmpty()) {
         for (class_2338 var5 : var3) {
            class_2609 var6 = this.getFurnace(var5);
            if (var6 != null) {
               class_1799 var7 = var6.method_5438(2);
               if (!var7.method_7960()) {
                  class_2338 var8 = this.findContainerWithSpace(var2, var7);
                  if (var8 != null) {
                     this.furnacePos = var5;
                     this.chestPos = var8;
                     this.workAnim = var6 instanceof class_3723 ? "cook" : "smelt";
                     this.phase = wQ.MOVE_TO_OUTPUT;
                     return true;
                  }
               }
            }
         }

         for (class_2338 var20 : var3) {
            class_2609 var21 = this.getFurnace(var20);
            if (var21 != null) {
               boolean var22 = var21 instanceof class_3723;
               boolean var23 = var21 instanceof class_3720;
               class_3956 var9 = var22 ? class_3956.field_17548 : (var23 ? class_3956.field_17547 : class_3956.field_17546);
               class_1799 var10 = var21.method_5438(0);
               class_1799 var11 = var21.method_5438(1);
               if (var11.method_7960() && !var21.method_5438(0).method_7960()) {
                  boolean var30 = false;
               } else {
                  boolean var10000 = true;
               }

               boolean var13 = !var11.method_7960();
               if (var11.method_7960()) {
                  for (class_2338 var15 : var2) {
                     class_1263 var16 = this.getInventory(var15);
                     if (var16 != null) {
                        for (int var17 = 0; var17 < var16.method_5439(); var17++) {
                           class_1799 var18 = var16.method_5438(var17);
                           if (!var18.method_7960() && class_2609.method_11195(var18) && this.bonfie.getCareSettings().fuel().accepts(var18)) {
                              var13 = true;
                              this.furnacePos = var20;
                              this.chestPos = var15;
                              this.chestSlot = var17;
                              this.carryingIsFuel = true;
                              this.workAnim = var22 ? "cook" : "smelt";
                              this.phase = wQ.MOVE_TO_SOURCE;
                              return true;
                           }
                        }
                     }
                  }
               }

               if (var13) {
                  for (class_2338 var26 : var2) {
                     class_1263 var27 = this.getInventory(var26);
                     if (var27 != null) {
                        for (int var28 = 0; var28 < var27.method_5439(); var28++) {
                           class_1799 var29 = var27.method_5438(var28);
                           if (!var29.method_7960()
                              && (var10.method_7960() || class_1799.method_31577(var10, var29))
                              && this.isAllowedSmeltInput(var29)
                              && this.hasRecipe(var9, var29)) {
                              this.furnacePos = var20;
                              this.chestPos = var26;
                              this.chestSlot = var28;
                              this.carryingIsFuel = false;
                              this.workAnim = var22 ? "cook" : "smelt";
                              this.phase = wQ.MOVE_TO_SOURCE;
                              return true;
                           }
                        }
                     }
                  }
               }
            }
         }

         return false;
      } else {
         this.cooldown = xq.cooldownUntil(this.bonfie, 240);
         this.voice.missing(this.bonfie, xq.roomKeyFor(this.bonfie, RoomStatus.SMELTERY));
         return false;
      }
   }

   public boolean method_6266() {
      return !this.bonfie.isLyingInBed() && this.bonfie.getMode() == BonfieMode.CARETAKER && this.phase != wQ.IDLE;
   }

   public boolean method_6264() {
      if (this.bonfie.isLyingInBed()) {
         return false;
      } else if (this.bonfie.getMode() != BonfieMode.CARETAKER) {
         return false;
      } else if (!this.bonfie.getCareTask().includes(BonfieCareTask.COOK)) {
         return false;
      } else if (!Ao.allowed(this.bonfie, BonfieCareTask.COOK)) {
         return false;
      } else {
         return xq.cooldownLeft(this.bonfie, this.cooldown) > 0 ? false : this.planNextJob();
      }
   }

   private class_1263 getInventory(class_2338 pos) {
      if (pos == null) {
         return null;
      } else {
         return this.bonfie.method_37908().method_8321(pos) instanceof class_1263 var3 ? var3 : null;
      }
   }

   private void tryInsert(class_1263 inv, class_1799 stack) {
      for (int var3 = 0; var3 < inv.method_5439(); var3++) {
         class_1799 var4 = inv.method_5438(var3);
         if (var4.method_7960()) {
            inv.method_5447(var3, stack.method_7972());
            inv.method_5431();
            return;
         }

         if (class_1799.method_31577(var4, stack) && var4.method_7947() < var4.method_7914()) {
            int var5 = var4.method_7914() - var4.method_7947();
            int var6 = Math.min(var5, stack.method_7947());
            var4.method_7933(var6);
            stack.method_7934(var6);
            inv.method_5431();
            if (stack.method_7960()) {
               return;
            }
         }
      }
   }

   public wR(GirlEntity bonfie) {
      this.phase = wQ.IDLE;
      this.chestSlot = -1;
      this.carrying = class_1799.field_8037;
      this.carryingIsFuel = false;
      this.workAnim = "smelt";
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405));
   }

   private boolean isAllowedSmeltInput(class_1799 s) {
      return this.bonfie.getCareSettings().smeltWhat().accepts(s);
   }
}
