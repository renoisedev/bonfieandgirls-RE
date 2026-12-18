package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1263;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3830;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.home.RoomStatus;

public class vZ extends class_1352 {
   private int approachTicks;
   private static final int CARRY_LIMIT = 16;
   private final GirlEntity girl;
   private boolean storing;
   private final Az stand = new Az();
   private boolean saidNoStore;
   private static final String[] NO_STORE_LINES = new String[]{"bonfie.larder_goal.7", "bonfie.larder_goal.8"};
   private int lineIndex;
   private int rescanCooldown;
   private static final String[] STORED_LINES = new String[]{"bonfie.larder_goal.5", "bonfie.larder_goal.6"};
   private int pickTimer;
   private static final int STORE_RADIUS = 10;
   private static final int RESCAN_COOLDOWN = 160;
   private static final int RESUME_COOLDOWN = 60;
   private static final int SEARCH_RADIUS = 12;
   private static final int PICK_INTERVAL = 60;
   private class_2338 target;
   private static final double REACH_SQ = 6.0;
   private static final String[] PICK_LINES = new String[]{"bonfie.larder_goal.1", "bonfie.larder_goal.2", "bonfie.larder_goal.3", "bonfie.larder_goal.4"};
   private static final int APPROACH_TIMEOUT = 300;
   private static final int SEARCH_HEIGHT = 4;

   public boolean method_6266() {
      if (!this.isActive() || this.target == null) {
         return false;
      } else if (this.approachTicks > 300) {
         return false;
      } else {
         return this.storing ? this.isStore(this.target) : this.isHarvestable(this.girl.method_37908().method_8320(this.target));
      }
   }

   private static class_1799 insert(class_1263 store, class_1799 stack) {
      class_1799 var2 = stack.method_7972();

      for (int var3 = 0; var3 < store.method_5439() && !var2.method_7960(); var3++) {
         class_1799 var4 = store.method_5438(var3);
         if (var4.method_7960()) {
            store.method_5447(var3, var2.method_7972());
            var2.method_7939(0);
            break;
         }

         if (class_1799.method_31577(var4, var2)) {
            int var5 = Math.min(var4.method_7914(), store.method_5444()) - var4.method_7947();
            if (var5 > 0) {
               int var6 = Math.min(var5, var2.method_7947());
               var4.method_7933(var6);
               var2.method_7934(var6);
            }
         }
      }

      store.method_5431();
      return var2;
   }

   private void storeFood() {
      if (this.girl.method_37908().method_8321(this.target) instanceof class_1263 var1) {
         tm var7 = this.girl.getBonfieInventory();
         int var3 = 0;

         for (int var4 = 0; var4 < var7.method_5439(); var4++) {
            class_1799 var5 = var7.method_5438(var4);
            if (!var5.method_7960() && var5.method_19267()) {
               class_1799 var6 = insert(var1, var5);
               var3 += var5.method_7947() - var6.method_7947();
               var7.method_5447(var4, var6);
            }
         }

         var7.method_5431();
         if (var3 > 0) {
            this.girl.method_37908().method_8396(null, this.target, class_3417.field_17603, class_3419.field_15245, 0.7F, 1.0F);
            this.girl.speakToOwner(STORED_LINES[this.girl.method_6051().method_43048(STORED_LINES.length)], 1200);
         }
      }
   }

   public vZ(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6270() {
      this.girl.clearWorkState();
      this.girl.method_5942().method_6340();
      this.target = null;
      this.storing = false;
      this.rescanCooldown = xq.cooldownUntil(this.girl, 60);
   }

   public void method_6268() {
      if (this.target != null) {
         this.approachTicks++;
         double var1 = this.target.method_10263() + 0.5;
         double var3 = this.target.method_10264() + 0.5;
         double var5 = this.target.method_10260() + 0.5;
         this.girl.method_5988().method_20248(var1, var3, var5);
         if (!(this.girl.method_5649(var1, var3, var5) > 6.0)) {
            if (this.storing) {
               if (!this.stand.arrive(this.girl, this.target)) {
                  return;
               }

               this.stand.work(this.girl, 10, class_1799.field_8037);
               if (this.stand.loopTicks(this.girl) < Ay.TICKS[10]) {
                  return;
               }
            }

            if (--this.pickTimer <= 0) {
               this.pickTimer = 60;
               if (this.storing) {
                  this.storeFood();
               } else {
                  this.harvest();
               }

               this.target = null;
            }
         } else {
            this.girl.clearWorkState();
            this.stand.idle(this.girl);
            if (this.girl.method_5942().method_6357()) {
               class_2338 var7 = xq.standingSpotNear(this.girl, this.target);
               if (var7 == null || !this.girl.method_5942().method_6337(var7.method_10263() + 0.5, var7.method_10264(), var7.method_10260() + 0.5, 0.9)) {
                  this.target = null;
               }
            }
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.pickTimer = 20;
   }

   private int carriedFood() {
      tm var1 = this.girl.getBonfieInventory();
      int var2 = 0;

      for (int var3 = 0; var3 < var1.method_5439(); var3++) {
         class_1799 var4 = var1.method_5438(var3);
         if (var4.method_19267()) {
            var2 += var4.method_7947();
         }
      }

      return var2;
   }

   private boolean isHarvestable(class_2680 state) {
      return state.method_26204() instanceof class_3830
         ? (Integer)state.method_11654(class_3830.field_17000) >= 2
         : state.method_27852(class_2246.field_10559) || state.method_27852(class_2246.field_10251);
   }

   private void harvest() {
      class_2680 var1 = this.girl.method_37908().method_8320(this.target);
      class_1799 var2;
      if (var1.method_26204() instanceof class_3830) {
         int var3 = (Integer)var1.method_11654(class_3830.field_17000);
         var2 = new class_1799(class_1802.field_16998, var3 >= 3 ? 2 + this.girl.method_6051().method_43048(2) : 1);
         this.girl.method_37908().method_8652(this.target, (class_2680)var1.method_11657(class_3830.field_17000, 1), 3);
      } else {
         if (!var1.method_27852(class_2246.field_10559) && !var1.method_27852(class_2246.field_10251)) {
            return;
         }

         var2 = new class_1799(var1.method_27852(class_2246.field_10559) ? class_1802.field_17517 : class_1802.field_17516);
         this.girl.method_37908().method_8650(this.target, false);
      }

      this.girl.addToInventoryOrDrop(var2);
      if (this.girl.method_37908() instanceof class_3218 var5) {
         var5.method_14199(
            EW.CONTACT_HEART, this.target.method_10263() + 0.5, this.target.method_10264() + 0.5, this.target.method_10260() + 0.5, 5, 0.3, 0.3, 0.3, 0.01
         );
         var5.method_8396(null, this.target, class_3417.field_17617, class_3419.field_15245, 0.6F, 1.2F);
      }

      this.girl.speakToOwner(PICK_LINES[this.lineIndex++ % PICK_LINES.length], 600);
   }

   private class_2338 findStore() {
      class_2338 var1 = xq.searchCentre(this.girl, RoomStatus.PANTRY, this.girl.getHomePos().orElse(this.girl.method_24515()));
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();

      for (int var6 = -10; var6 <= 10; var6++) {
         for (int var7 = -10; var7 <= 10; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
               var5.method_10103(var1.method_10263() + var6, var1.method_10264() + var8, var1.method_10260() + var7);
               if (this.isStore(var5)) {
                  double var9 = this.girl.method_5649(var5.method_10263() + 0.5, var5.method_10264(), var5.method_10260() + 0.5);
                  if (var9 < var3) {
                     var3 = var9;
                     var2 = var5.method_10062();
                  }
               }
            }
         }
      }

      return var2;
   }

   private boolean isActive() {
      if (this.girl instanceof xY var1) {
         return var1.getVariant() != CompanionVariant.RUBIE
            ? false
            : !this.girl.isLyingInBed()
               && !this.girl.method_24345()
               && this.girl.method_5968() == null
               && this.girl.getMode() == BonfieMode.GATHER
               && this.girl.getGatherTask() == BonfieGatherTask.LARDER;
      } else {
         return false;
      }
   }

   private class_2338 findHarvest() {
      class_2338 var1 = this.girl.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();

      for (int var6 = -12; var6 <= 12; var6++) {
         for (int var7 = -12; var7 <= 12; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
               var5.method_10103(var1.method_10263() + var6, var1.method_10264() + var8, var1.method_10260() + var7);
               if (this.isHarvestable(this.girl.method_37908().method_8320(var5))) {
                  double var9 = this.girl.method_5649(var5.method_10263() + 0.5, var5.method_10264(), var5.method_10260() + 0.5);
                  if (var9 < var3) {
                     var3 = var9;
                     var2 = var5.method_10062();
                  }
               }
            }
         }
      }

      return var2;
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.girl, this.rescanCooldown) > 0) {
         return false;
      } else {
         if (this.carriedFood() >= 16) {
            this.target = this.findStore();
            if (this.target != null) {
               this.storing = true;
               this.saidNoStore = false;
               return true;
            }

            if (!this.saidNoStore) {
               this.saidNoStore = true;
               this.girl.speakToOwner(NO_STORE_LINES[this.girl.method_6051().method_43048(NO_STORE_LINES.length)], 2400);
            }
         }

         this.target = this.findHarvest();
         if (this.target == null) {
            this.rescanCooldown = xq.cooldownUntil(this.girl, 160);
            return false;
         } else {
            this.storing = false;
            return true;
         }
      }
   }

   private boolean isStore(class_2338 pos) {
      class_2680 var2 = this.girl.method_37908().method_8320(pos);
      return var2.method_27852(class_2246.field_16328) || var2.method_27852(class_2246.field_10034) || var2.method_27852(class_2246.field_10380);
   }
}
