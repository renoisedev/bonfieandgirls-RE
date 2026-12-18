package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1820;
import net.minecraft.class_1821;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;

public class wj extends class_1352 {
   private final vD blacklist;
   private final vC approach;
   private static final int FALLBACK_BEAT = 9;
   private final GirlEntity bonfie;
   private static final int APPROACH_TIMEOUT = 400;
   private final vF scan = new vF();
   private final ArrayDeque<class_2338> vein;
   private class_2338 current;
   private static final int SCAN_BUDGET_PER_TICK = 15000;
   private boolean quit;
   private static final int RESCAN_COOLDOWN = 600;
   private boolean working;
   private int cooldown;
   private class_2248 block;
   private final vx anim;
   private static final int DY = 12;
   private static final double REACH = 3.5;
   private final vE breaker;

   private class_2338 nextFromVein() {
      while (!this.vein.isEmpty()) {
         class_2338 var1 = this.vein.poll();
         if (this.candidate(var1)) {
            return var1;
         }
      }

      return null;
   }

   private void notSeen() {
      int var1 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.MINE_BLOCK);
      vJ.status(this.bonfie, Au.NOT_SEEN, var1);
      String var2 = vJ.cfg(this.bonfie).gathered() > 0 ? "bonfie.gather.block_all_taken" : "bonfie.gather.block_not_seen";
      this.bonfie.speakToOwner(class_2561.method_43469(var2, new Object[]{this.block.method_9518(), var1}), 2400);
      this.anim.stop(this.bonfie);
      this.cooldown = xq.cooldownUntil(this.bonfie, 600);
      this.quit = true;
   }

   public void method_6268() {
      if (this.current == null) {
         this.current = this.nextFromVein();
         if (this.current == null) {
            this.anim.carry(this.bonfie, kindFor(this.block.method_9564()));
            if (!this.scan.running() && !this.scan.finished()) {
               this.startScan();
            }

            if (!this.scan.step(15000)) {
               return;
            }

            this.current = this.scan.result();
            this.scan.reset();
            if (this.current == null) {
               this.notSeen();
               return;
            }
         }

         this.approach.begin(this.bonfie, this.current, 3.5, vJ.maxBelow(vJ.toolFor(this.block.method_9564())));
         this.working = false;
         vJ.status(this.bonfie, Au.WALKING, vJ.cfg(this.bonfie).gathered());
      }

      class_2680 var1 = this.bonfie.method_37908().method_8320(this.current);
      if (!var1.method_27852(this.block)) {
         this.breaker.cancel(this.bonfie);
         this.current = null;
      } else {
         class_1799 var2 = vJ.toolFor(var1);
         if (!this.working) {
            this.anim.carry(this.bonfie, kindFor(var1));
            switch (this.approach.tick(this.bonfie, 3.5, 400, 1.0)) {
               case ARRIVED:
                  this.working = true;
                  this.breaker.begin(this.bonfie, this.current);
                  vJ.status(this.bonfie, Au.WORKING, vJ.cfg(this.bonfie).gathered());
                  break;
               case FAILED:
                  this.blacklist.add(this.bonfie, this.current);
                  this.current = null;
               case MOVING:
            }
         } else if (vJ.canReach(this.bonfie, this.current, 4.1)
            && !this.current.equals(this.bonfie.method_24515().method_10074())
            && !vJ.tooDeep(this.bonfie, this.current, var2)) {
            this.bonfie.method_5942().method_6340();
            class_2338 var3 = this.current;
            if (this.breaker.tick(this.bonfie, this.anim, var2, 9)) {
               this.anim.pause(this.bonfie);
               this.current = null;
               if (!vJ.count(this.bonfie, BonfieGatherTask.MINE_BLOCK, 1)) {
                  this.enqueueNeighbours(var3);
                  if (vJ.blockedByBag(this.bonfie)) {
                     this.quit = true;
                  }
               }
            }
         } else {
            this.working = false;
            this.approach.begin(this.bonfie, this.current, 3.5, vJ.maxBelow(vJ.toolFor(this.block.method_9564())));
         }
      }
   }

   private void startScan() {
      int var1 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.MINE_BLOCK);
      this.scan.start(this.bonfie.method_24515(), var1, -12, 12, this::candidate);
      vJ.status(this.bonfie, Au.SEARCHING, var1);
   }

   public void method_6270() {
      this.anim.stop(this.bonfie);
      this.breaker.cancel(this.bonfie);
      this.bonfie.method_5942().method_6340();
      this.scan.reset();
      this.approach.clear();
      this.current = null;
      this.vein.clear();
      if (xq.cooldownLeft(this.bonfie, this.cooldown) <= 0) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 10);
      }
   }

   public boolean method_6266() {
      return this.isActive() && !this.quit && this.block == vJ.cfg(this.bonfie).customBlock();
   }

   public boolean method_38846() {
      return true;
   }

   public wj(GirlEntity bonfie) {
      this.approach = new vC();
      this.blacklist = new vD();
      this.breaker = new vE();
      this.anim = new vx();
      this.vein = new ArrayDeque<>();
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private boolean candidate(class_2338 p) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(p);
      return !var2.method_27852(this.block)
         ? false
         : !this.blacklist.has(this.bonfie, p) && vJ.exposed(this.bonfie, p) && vJ.breakable(this.bonfie, p, var2) && !vJ.protectedByHome(this.bonfie, p);
   }

   public void method_6269() {
      this.quit = false;
      this.current = null;
      this.vein.clear();
      this.startScan();
   }

   private boolean isActive() {
      return vJ.canWork(this.bonfie, BonfieGatherTask.MINE_BLOCK);
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else {
         class_2248 var1 = vJ.cfg(this.bonfie).customBlock();
         if (var1 != this.block) {
            this.cooldown = 0;
         }

         if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
            return false;
         } else {
            this.block = var1;
            if (this.block == null) {
               vJ.status(this.bonfie, Au.NO_BLOCK, 0);
               this.bonfie.speakToOwner("bonfie.gather.block_none", 1800);
               this.cooldown = xq.cooldownUntil(this.bonfie, 600);
               return false;
            } else if (vJ.blockedByBag(this.bonfie)) {
               this.cooldown = xq.cooldownUntil(this.bonfie, 40);
               return false;
            } else {
               return true;
            }
         }
      }
   }

   private static int kindFor(class_2680 st) {
      class_1799 var1 = vJ.toolFor(st);
      return !var1.method_31574(class_1802.field_8475) && !(var1.method_7909() instanceof class_1743)
         ? (var1.method_7909() instanceof class_1821 ? 3 : (var1.method_7909() instanceof class_1820 ? 7 : 1))
         : 0;
   }

   private void enqueueNeighbours(class_2338 center) {
      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               if (var2 != 0 || var3 != 0 || var4 != 0) {
                  class_2338 var5 = center.method_10069(var2, var3, var4);
                  if (this.candidate(var5)) {
                     this.vein.addFirst(var5.method_10062());
                  }
               }
            }
         }
      }
   }
}
