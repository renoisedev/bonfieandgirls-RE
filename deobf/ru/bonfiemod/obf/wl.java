package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_5250;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;

public class wl extends class_1352 {
   private final vE breaker;
   private boolean working;
   private final vx anim;
   private final vD blacklist;
   private class_2338 current;
   private static final double REACH = 3.6;
   private final vC approach;
   private int minedOres;
   private final ArrayDeque<class_2338> queue = new ArrayDeque<>();
   private int scanCooldown;
   private final GirlEntity bonfie;
   private static final int MAX_ORES = 96;
   private static final int SCAN_COOLDOWN = 160;
   private static final int APPROACH_TIMEOUT = 400;
   private static final String[] START_LINES = new String[]{"bonfie.mine_ores_goal.1", "bonfie.mine_ores_goal.2", "bonfie.mine_ores_goal.3"};
   private boolean announced;
   private static final int FALLBACK_BEAT = 9;
   private static final int SCAN_AIR_BUDGET = 9000;

   public void method_6270() {
      this.anim.stop(this.bonfie);
      this.breaker.cancel(this.bonfie);
      this.bonfie.method_5942().method_6340();
      this.queue.clear();
      this.current = null;
      this.approach.clear();
   }

   public boolean method_38846() {
      return true;
   }

   private boolean wanted(class_2338 pos, class_2680 state) {
      return vJ.cfg(this.bonfie).ore().matches(state) && this.isExposed(pos) && vJ.breakable(this.bonfie, pos, state);
   }

   public boolean method_6266() {
      return this.isActive() && (this.current != null || !this.queue.isEmpty());
   }

   private class_2338 nextOre() {
      while (!this.queue.isEmpty()) {
         class_2338 var1 = this.queue.poll();
         if (!this.blacklist.has(this.bonfie, var1) && this.wanted(var1, this.bonfie.method_37908().method_8320(var1))) {
            return var1;
         }
      }

      return null;
   }

   public void method_6268() {
      if (this.current == null) {
         this.current = this.nextOre();
         if (this.current == null) {
            return;
         }

         this.approach.begin(this.bonfie, this.current, 3.6);
         this.working = false;
         vJ.status(this.bonfie, Au.WALKING, this.queue.size() + 1);
      }

      class_2680 var1 = this.bonfie.method_37908().method_8320(this.current);
      if (!this.wanted(this.current, var1)) {
         this.breaker.cancel(this.bonfie);
         this.current = null;
      } else if (!this.working) {
         this.anim.carry(this.bonfie, 1);
         switch (this.approach.tick(this.bonfie, 3.6, 400, 0.95)) {
            case ARRIVED:
               this.working = true;
               this.breaker.begin(this.bonfie, this.current);
               vJ.status(this.bonfie, Au.WORKING, this.minedOres);
               break;
            case FAILED:
               this.blacklist.add(this.bonfie, this.current);
               this.current = null;
            case MOVING:
         }
      } else if (!vJ.canReach(this.bonfie, this.current, 4.2)) {
         this.working = false;
         this.approach.begin(this.bonfie, this.current, 3.6);
      } else {
         this.bonfie.method_5942().method_6340();
         class_5250 var2 = var1.method_26204().method_9518();
         class_2338 var3 = this.current;
         if (this.breaker.tick(this.bonfie, this.anim, xq.PICKAXE, 9)) {
            this.anim.pause(this.bonfie);
            this.enqueueExposedVein(var3);
            this.current = null;
            this.minedOres++;
            if (!vJ.count(this.bonfie, BonfieGatherTask.MINE, 1)) {
               if (this.minedOres % 5 == 1) {
                  this.bonfie.speakToOwner(class_2561.method_43469("bonfie.msg.mined_ore", new Object[]{var2, this.minedOres}), 300);
               }

               if (vJ.blockedByBag(this.bonfie)) {
                  this.queue.clear();
               }
            }
         }
      }
   }

   private void scanForOres() {
      class_2338 var1 = this.bonfie.method_24515();
      int var2 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.MINE);
      double var3 = (double)var2 * var2;
      At var5 = vJ.cfg(this.bonfie).ore();
      ArrayDeque var6 = new ArrayDeque();
      HashSet var7 = new HashSet();
      ArrayList var8 = new ArrayList();
      HashSet var9 = new HashSet();
      var6.add(var1);
      var7.add(var1.method_10063());
      int var10 = 9000;

      while (!var6.isEmpty() && var10-- > 0 && var8.size() < 96) {
         class_2338 var11 = (class_2338)var6.poll();

         for (class_2350 var15 : class_2350.values()) {
            class_2338 var16 = var11.method_10093(var15);
            long var17 = var16.method_10063();
            if (!var7.contains(var17)) {
               class_2680 var19 = this.bonfie.method_37908().method_8320(var16);
               if (At.isAnyOre(var19)) {
                  var7.add(var17);
                  if (var5.matches(var19) && !this.blacklist.has(this.bonfie, var16) && !vJ.protectedByHome(this.bonfie, var16) && var9.add(var17)) {
                     var8.add(var16.method_10062());
                  }
               } else if (!(var16.method_10262(var1) > var3) && (var19.method_26215() || !var19.method_26227().method_15769() || var19.method_45474())) {
                  var7.add(var17);
                  var6.add(var16.method_10062());
               }
            }
         }
      }

      var8.sort(Comparator.comparingDouble(p -> p.method_10262(var1)));
      this.queue.clear();
      this.queue.addAll(var8);
   }

   private boolean isExposed(class_2338 pos) {
      for (class_2350 var5 : class_2350.values()) {
         class_2680 var6 = this.bonfie.method_37908().method_8320(pos.method_10093(var5));
         if (var6.method_26215() || !var6.method_26227().method_15769()) {
            return true;
         }
      }

      return false;
   }

   private boolean isActive() {
      return vJ.canWork(this.bonfie, BonfieGatherTask.MINE) && this.bonfie.getMineTask() == BonfieMineTask.ORES;
   }

   public void method_6269() {
      this.minedOres = 0;
      this.current = null;
      if (!this.announced) {
         this.announced = true;
         this.bonfie.speakToOwner(START_LINES[this.bonfie.method_6051().method_43048(START_LINES.length)], 600);
      }
   }

   private void enqueueExposedVein(class_2338 center) {
      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               if (var2 != 0 || var3 != 0 || var4 != 0) {
                  class_2338 var5 = center.method_10069(var2, var3, var4);
                  if (!this.blacklist.has(this.bonfie, var5) && this.wanted(var5, this.bonfie.method_37908().method_8320(var5))) {
                     this.queue.addFirst(var5.method_10062());
                  }
               }
            }
         }
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         this.announced = false;
         return false;
      } else if (vJ.blockedByBag(this.bonfie)) {
         return false;
      } else {
         if (this.queue.isEmpty()) {
            if (xq.cooldownLeft(this.bonfie, this.scanCooldown) > 0) {
               return false;
            }

            this.scanForOres();
            if (this.queue.isEmpty()) {
               this.scanCooldown = xq.cooldownUntil(this.bonfie, 160);
               At var1 = vJ.cfg(this.bonfie).ore();
               int var2 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.MINE);
               vJ.status(this.bonfie, Au.NOTHING_FOUND, var2);
               this.bonfie.speakToOwner(class_2561.method_43469("bonfie.gather.ores_none", new Object[]{class_2561.method_43471(var1.key()), var2}), 2400);
               return false;
            }
         }

         return true;
      }
   }

   public wl(GirlEntity bonfie) {
      this.approach = new vC();
      this.blacklist = new vD();
      this.breaker = new vE();
      this.anim = new vx();
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
