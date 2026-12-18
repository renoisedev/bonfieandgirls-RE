package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2388;
import net.minecraft.class_2397;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieGatherTask;
import net.minecraft.class_1937;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2769;
import ru.bonfiemod.obf.Au;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.tm;
import ru.bonfiemod.obf.uK;
import ru.bonfiemod.obf.vC;
import ru.bonfiemod.obf.vD;
import ru.bonfiemod.obf.vF;
import ru.bonfiemod.obf.vH;
import ru.bonfiemod.obf.vJ;
import ru.bonfiemod.obf.vx;
import ru.bonfiemod.obf.xq;

public class uL extends class_1352 {
   static final int SEARCH_DY_FROM = -6;
   static final int SCAN_BUDGET_PER_TICK = 12000;
   final vC approach;
   static final int LEAF_LOOKUP = 40;
   boolean quit;
   static final int APPROACH_TIMEOUT = 500;
   final List<class_2338> treeLogs;
   final Deque<class_2338> leaves;
   final vD blacklist;
   int rescanCooldown;
   final vF scan = new vF();
   int homeTreesSeen;
   static final int SEARCH_DY_TO = 10;
   static final int MAX_LEAVES = 160;
   static final int FALLBACK_BEAT = 10;
   static final String[] TREE_DONE_LINES = new String[]{
      "bonfie.chop_trees_goal.1", "bonfie.chop_trees_goal.2", "bonfie.chop_trees_goal.3", "bonfie.chop_trees_goal.4", "bonfie.chop_trees_goal.5"
   };
   final vH standOff;
   int blows;
   class_2248 sapling;
   static final int MAX_TREE_LOGS = 512;
   static final int RESCAN_COOLDOWN = 160;
   uK phase;
   class_2338 base;
   final GirlEntity bonfie;
   static final int MAX_CHOP_HEIGHT = 64;
   final vx anim;
   int blowsNeeded;
   static final double REACH = 3.2;
   int logsThisTree;

   void collectLeaves() {
      this.leaves.clear();
      if (this.base != null) {
         class_2339 var1 = new class_2339();
         byte var2 = 3;

         for (int var3 = 0; var3 <= 34 && this.leaves.size() < 160; var3++) {
            for (int var4 = -var2; var4 <= var2; var4++) {
               for (int var5 = -var2; var5 <= var2; var5++) {
                  var1.method_10103(this.base.method_10263() + var4, this.base.method_10264() + var3, this.base.method_10260() + var5);
                  class_2680 var6 = this.bonfie.method_37908().method_8320(var1);
                  if (var6.method_26164(class_3481.field_15503)
                     && (!var6.method_28498(class_2397.field_11200) || !(Boolean)var6.method_11654(class_2397.field_11200))) {
                     this.leaves.add(var1.method_10062());
                  }
               }
            }
         }
      }
   }

   public boolean method_6266() {
      return this.isActive() && !this.quit;
   }

   boolean isActive() {
      return vJ.canWork(this.bonfie, BonfieGatherTask.CHOP);
   }

   void tickChop() {
      class_2680 var1 = this.bonfie.method_37908().method_8320(this.base);
      if (!var1.method_26164(class_3481.field_15475)) {
         this.clearCrack();
         this.phase = uK.SEARCH;
         this.startScan();
      } else if (!vJ.canReach(this.bonfie, this.base, 3.8000000000000003)) {
         this.anim.pause(this.bonfie);
         this.approach.begin(this.bonfie, this.base, 3.2);
         this.phase = uK.APPROACH;
      } else {
         this.bonfie.method_5942().method_6340();
         if (!vJ.face(this.bonfie, this.base, vJ.faceTolerance(this.anim))) {
            this.anim.pause(this.bonfie);
         } else if (!this.standOff.tick(this.bonfie, this.base, 0)) {
            this.anim.pause(this.bonfie);
         } else {
            this.anim.play(this.bonfie, 0);
            if (this.anim.beat(this.bonfie, 10)) {
               this.blows++;
               this.hitEffects(this.base, var1);
               if (this.blows >= this.blowsNeeded) {
                  this.clearCrack();
                  this.treeLogs.sort((a, b) -> Integer.compare(b.method_10264(), a.method_10264()));
                  this.phase = uK.FELL;
               }
            }
         }
      }
   }

   void clearCrack() {
      if (this.base != null && this.bonfie.method_37908() instanceof class_3218 var1) {
         var1.method_8517(this.bonfie.method_5628(), this.base, -1);
      }
   }

   void treeDone() {
      if (vJ.cfg(this.bonfie).replant()) {
         this.plantSapling();
      }

      int var1 = this.logsThisTree;
      this.logsThisTree = 0;
      if (var1 <= 0 || !vJ.count(this.bonfie, BonfieGatherTask.CHOP, var1)) {
         if (var1 > 0) {
            String var2 = TREE_DONE_LINES[this.bonfie.method_6051().method_43048(TREE_DONE_LINES.length)];
            this.bonfie.speakToOwner(class_2561.method_43469(var2, new Object[]{this.bonfie.countInventoryItems()}), 500);
         }

         this.phase = uK.SEARCH;
         if (vJ.blockedByBag(this.bonfie)) {
            this.scan.reset();
            this.quit = true;
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 40);
         } else {
            this.startScan();
         }
      }
   }

   public void method_6270() {
      this.anim.stop(this.bonfie);
      this.bonfie.method_5942().method_6340();
      this.clearCrack();
      this.treeLogs.clear();
      this.leaves.clear();
      this.phase = uK.SEARCH;
      this.scan.reset();
      this.approach.clear();
      if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) <= 0) {
         this.rescanCooldown = xq.cooldownUntil(this.bonfie, 20);
      }
   }

   void hitEffects(class_2338 pos, class_2680 st) {
      if (this.bonfie.method_37908() instanceof class_3218 var3) {
         var3.method_8396(null, pos, st.method_26231().method_10596(), class_3419.field_15245, 0.9F, 0.8F + this.bonfie.method_6051().method_43057() * 0.2F);
         var3.method_14199(
            new class_2388(class_2398.field_11217, st), pos.method_10263() + 0.5, pos.method_10264() + 0.6, pos.method_10260() + 0.5, 8, 0.3, 0.3, 0.3, 0.05
         );
         var3.method_8517(this.bonfie.method_5628(), pos, Math.min(9, this.blows * 10 / Math.max(1, this.blowsNeeded)));
      }
   }

   void plantSapling() {
      if (this.base != null && this.sapling != null) {
         class_2680 var1 = this.bonfie.method_37908().method_8320(this.base);
         if (var1.method_26215() || var1.method_45474()) {
            if (this.bonfie.method_37908().method_8320(this.base.method_10074()).method_26164(class_3481.field_29822)) {
               tm var2 = this.bonfie.getBonfieInventory();

               for (int var3 = 0; var3 < var2.method_5439(); var3++) {
                  class_1799 var4 = var2.method_5438(var3);
                  if (var4.method_31574(this.sapling.method_8389())) {
                     var4.method_7934(1);
                     break;
                  }
               }

               this.bonfie.method_37908().method_8501(this.base, this.sapling.method_9564());
            }
         }
      }
   }

   void tickApproach() {
      if (!this.bonfie.method_37908().method_8320(this.base).method_26164(class_3481.field_15475)) {
         this.phase = uK.SEARCH;
         this.startScan();
      } else {
         this.anim.carry(this.bonfie, 0);
         switch (this.approach.tick(this.bonfie, 3.2, 500, 1.0)) {
            case ARRIVED:
               int var3 = 3 + this.treeLogs.size() / 6;
               this.blowsNeeded = Math.max(2, Math.min(9, Math.round(var3 * xq.workTicks(this.bonfie, 20) / 20.0F)));
               this.blows = 0;
               this.phase = uK.CHOP;
               this.standOff.reset();
               vJ.status(this.bonfie, Au.WORKING, this.treeLogs.size());
               break;
            case FAILED:
               for (class_2338 var2 : this.treeLogs) {
                  this.blacklist.add(this.bonfie, var2);
               }

               this.bonfie.speakToOwner("bonfie.gather.chop_unreachable", 1200);
               vJ.status(this.bonfie, Au.UNREACHABLE, 0);
               this.treeLogs.clear();
               this.phase = uK.SEARCH;
               this.startScan();
            case MOVING:
         }
      }
   }

   void tickSearch() {
      this.anim.carry(this.bonfie, 0);
      if (!this.scan.running() && !this.scan.finished()) {
         this.startScan();
      }

      if (this.scan.step(12000)) {
         class_2338 var1 = this.scan.result();
         this.scan.reset();
         if (var1 == null) {
            int var2 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.CHOP);
            if (this.homeTreesSeen > 0) {
               vJ.status(this.bonfie, Au.ONLY_HOME, var2);
               this.bonfie.speakToOwner("bonfie.gather.chop_only_home", 2400);
            } else {
               vJ.status(this.bonfie, Au.NOTHING_FOUND, var2);
               this.bonfie.speakToOwner(class_2561.method_43469("bonfie.gather.chop_none", new Object[]{var2}), 2400);
            }

            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 160);
            this.anim.stop(this.bonfie);
            this.phase = uK.SEARCH;
            this.quit = true;
         } else {
            this.beginTree(var1);
         }
      }
   }

   void tickFell() {
      this.anim.stop(this.bonfie);
      int var1 = this.treeLogs.size() > 30 ? 3 : 2;

      for (int var2 = 0; var2 < var1 && !this.treeLogs.isEmpty(); var2++) {
         class_2338 var3 = this.treeLogs.remove(0);
         if (this.bonfie.method_37908().method_8320(var3).method_26164(class_3481.field_15475)) {
            xq.breakIntoInventory(this.bonfie, var3, xq.AXE);
            this.logsThisTree++;
         }
      }

      if (this.treeLogs.isEmpty()) {
         if (vJ.cfg(this.bonfie).takeLeaves()) {
            this.collectLeaves();
            this.phase = uK.LEAVES;
         } else {
            this.treeDone();
         }
      }
   }

   public uL(GirlEntity bonfie) {
      this.approach = new vC();
      this.blacklist = new vD();
      this.anim = new vx();
      this.standOff = new vH();
      this.phase = uK.SEARCH;
      this.treeLogs = new ArrayList<>();
      this.leaves = new ArrayDeque<>();
      this.bonfie = bonfie;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   void collectTree(class_2338 start) {
      this.treeLogs.clear();
      HashSet<net.minecraft.class_2338> var2 = new HashSet();
      ArrayDeque<net.minecraft.class_2338> var3 = new ArrayDeque();
      var3.add(start);
      var2.add(start);
      class_2248 var4 = this.bonfie.method_37908().method_8320(start).method_26204();

      while (!var3.isEmpty() && this.treeLogs.size() < 512) {
         class_2338 var5 = (class_2338)var3.poll();
         this.treeLogs.add(var5);

         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               for (int var8 = -1; var8 <= 1; var8++) {
                  if (var6 != 0 || var7 != 0 || var8 != 0) {
                     class_2338 var9 = var5.method_10069(var6, var7, var8);
                     if (!var2.contains(var9) && var9.method_10264() >= start.method_10264()) {
                        class_2680 var10 = this.bonfie.method_37908().method_8320(var9);
                        if (var10.method_27852(var4)) {
                           var2.add(var9);
                           var3.add(var9.method_10062());
                        }
                     }
                  }
               }
            }
         }
      }

      int var11 = start.method_10264();
      this.treeLogs.removeIf(p -> p.method_10264() - var11 >= 64);
      this.treeLogs.sort((a, b) -> Integer.compare(a.method_10264(), b.method_10264()));
   }

   static class_2248 saplingFor(class_2680 log) {
      class_2248 var1 = log.method_26204();
      if (var1 == class_2246.field_10037 || var1 == class_2246.field_10155) {
         return class_2246.field_10217;
      } else if (var1 == class_2246.field_10511 || var1 == class_2246.field_10307) {
         return class_2246.field_10575;
      } else if (var1 == class_2246.field_10306 || var1 == class_2246.field_10303) {
         return class_2246.field_10276;
      } else if (var1 == class_2246.field_10533 || var1 == class_2246.field_9999) {
         return class_2246.field_10385;
      } else if (var1 == class_2246.field_10010 || var1 == class_2246.field_10178) {
         return class_2246.field_10160;
      } else if (var1 == class_2246.field_42729 || var1 == class_2246.field_42733) {
         return class_2246.field_42727;
      } else {
         return var1 != class_2246.field_37545 && var1 != class_2246.field_37549 ? class_2246.field_10394 : class_2246.field_37544;
      }
   }

   void startScan() {
      this.homeTreesSeen = 0;
      int var1 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.CHOP);
      this.scan.start(this.bonfie.method_24515(), var1, -6, 10, this::isTreeBase);
      vJ.status(this.bonfie, Au.SEARCHING, var1);
   }

   public String debugState() {
        return ("фаза " + ((uK)this.phase) + ", основание " + ((class_2338)this.base) + ", брёвен " + (this.treeLogs.size()) + ", удары " + (this.blows) + "/" + (this.blowsNeeded) + ", quit " + (this.quit));
    }

   public void method_6269() {
      this.quit = false;
      this.phase = uK.SEARCH;
      this.startScan();
   }

   boolean hasTreeLeaves(class_2338 logBase) {
      class_2339 var2 = new class_2339();

      for (int var3 = 1; var3 <= 40; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            for (int var5 = -1; var5 <= 1; var5++) {
               var2.method_10103(logBase.method_10263() + var4, logBase.method_10264() + var3, logBase.method_10260() + var5);
               class_2680 var6 = this.bonfie.method_37908().method_8320(var2);
               if (var6.method_26164(class_3481.field_15503)) {
                  return !var6.method_28498(class_2397.field_11200) || !(Boolean)var6.method_11654(class_2397.field_11200);
               }
            }
         }
      }

      return false;
   }

   void beginTree(class_2338 start) {
      this.collectTree(start);
      if (this.treeLogs.isEmpty()) {
         this.phase = uK.SEARCH;
      } else {
         int var2 = this.treeLogs.get(0).method_10264();
         class_2338 var3 = this.treeLogs.get(0);

         for (class_2338 var5 : this.treeLogs) {
            if (var5.method_10264() != var2) {
               break;
            }

            if (var5.method_10262(this.bonfie.method_24515()) < var3.method_10262(this.bonfie.method_24515())) {
               var3 = var5;
            }
         }

         this.base = var3;
         this.sapling = saplingFor(this.bonfie.method_37908().method_8320(this.base));
         this.approach.begin(this.bonfie, this.base, 3.2);
         this.phase = uK.APPROACH;
         this.logsThisTree = 0;
         vJ.status(this.bonfie, Au.WALKING, (int)Math.sqrt(this.base.method_10262(this.bonfie.method_24515())));
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else if (vJ.blockedByBag(this.bonfie)) {
         this.rescanCooldown = xq.cooldownUntil(this.bonfie, 40);
         return false;
      } else {
         return true;
      }
   }

   public void method_6268() {
      switch (this.phase) {
         case SEARCH:
            this.tickSearch();
            break;
         case APPROACH:
            this.tickApproach();
            break;
         case CHOP:
            this.tickChop();
            break;
         case FELL:
            this.tickFell();
            break;
         case LEAVES:
            this.tickLeaves();
      }
   }

   void tickLeaves() {
      for (int var1 = 0; var1 < 6 && !this.leaves.isEmpty(); var1++) {
         class_2338 var2 = this.leaves.poll();
         class_2680 var3 = this.bonfie.method_37908().method_8320(var2);
         if (var3.method_26164(class_3481.field_15503)) {
            xq.breakIntoInventory(this.bonfie, var2, xq.AXE);
         }
      }

      if (this.leaves.isEmpty()) {
         this.treeDone();
      }
   }

   boolean isTreeBase(class_2338 p) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(p);
      if (!var2.method_26164(class_3481.field_15475) || !this.bonfie.getChopTask().matches(var2.method_26204())) {
         return false;
      } else if (this.bonfie.method_37908().method_8320(p.method_10074()).method_26164(class_3481.field_15475)) {
         return false;
      } else if (this.blacklist.has(this.bonfie, p)) {
         return false;
      } else if (!this.hasTreeLeaves(p)) {
         return false;
      } else if (vJ.protectedByHome(this.bonfie, p)) {
         this.homeTreesSeen++;
         return false;
      } else {
         return true;
      }
   }

   public boolean method_38846() {
      return true;
   }
}
