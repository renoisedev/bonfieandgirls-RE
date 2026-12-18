package ru.bonfiemod.obf;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.EnumSet;
import net.minecraft.class_1303;
import net.minecraft.class_1352;
import net.minecraft.class_173;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_181;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_39;
import net.minecraft.class_52;
import net.minecraft.class_8567;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_8567.class_8568;
import ru.bonfiemod.entity.BonfieGatherTask;

public class vr extends class_1352 {
   private final vx anim;
   private int nibbleAt;
   private static final int LURE_TICKS = 40;
   private static final int CAST_TICKS_MAX = 40;
   private int cooldown;
   private boolean quit;
   private int nibble2At;
   private static final int SCAN_BUDGET_PER_TICK = 9000;
   private class_2338 water;
   private static final String[] CATCH_LINES = new String[]{"bonfie.fishing_goal.4", "bonfie.fishing_goal.5", "bonfie.fishing_goal.6"};
   private class_2338 bobber;
   private final vF scan = new vF();
   private int releasedAt;
   private final vC approach = new vC();
   private static final vq[] TREASURE_POOL = new vq[]{
      new vq(new class_1799(class_1802.field_8675, 4), 22),
      new vq(new class_1799(class_1802.field_8397, 3), 18),
      new vq(new class_1799(class_1802.field_8620, 2), 14),
      new vq(new class_1799(class_1802.field_8759, 3), 12),
      new vq(new class_1799(class_1802.field_8695), 9),
      new vq(new class_1799(class_1802.field_8448), 7),
      new vq(new class_1799(class_1802.field_8175), 6),
      new vq(new class_1799(class_1802.field_8687), 5),
      new vq(new class_1799(class_1802.field_8864), 4),
      new vq(new class_1799(class_1802.field_8477), 2),
      new vq(new class_1799(class_1802.field_8367), 1)
   };
   private int timer;
   private static final int NIBBLE_TICKS = 6;
   public static final int REEL_TICKS = 48;
   private static final int WAIT_MIN = 100;
   public static final int LANDED_TICKS = 16;
   private static final String[] TREASURE_LINES = new String[]{"bonfie.fishing_goal.8", "bonfie.fishing_goal.9", "bonfie.fishing_goal.10"};
   private int catches;
   private final vD blacklist = new vD();
   private static final int RESCAN_COOLDOWN = 300;
   public static final int FLY_TICKS = 14;
   private static final int WAIT_MAX = 360;
   private class_1799 pending;
   private static final String[] CAST_LINES = new String[]{"bonfie.fishing_goal.1", "bonfie.fishing_goal.2", "bonfie.fishing_goal.3"};
   private boolean castOver;
   private vp phase;
   private String pendingLine;
   private int waitTotal;
   private static final double REACH = 3.2;
   private final GirlEntity bonfie;
   private static final int APPROACH_TIMEOUT = 500;

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else if (vJ.blockedByBag(this.bonfie)) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 40);
         return false;
      } else {
         return this.bonfie.method_24828() || this.bonfie.method_5799();
      }
   }

   public void method_6269() {
      this.quit = false;
      if (this.water != null && this.bobber != null && this.isPond(this.water) && vJ.canReach(this.bonfie, this.water, 4.0)) {
         this.phase = vp.CAST;
         this.timer = 0;
      } else {
         this.phase = vp.SEARCH;
         this.startScan();
      }
   }

   public boolean method_6266() {
      return this.isActive() && !this.quit;
   }

   private void tickCast() {
      this.bonfie.method_5942().method_6340();
      if (this.timer == 0 && !vJ.face(this.bonfie, this.bobber, vJ.faceTolerance(this.anim))) {
         this.anim.pause(this.bonfie);
         this.anim.carry(this.bonfie, 4);
         this.bonfie.setFishState((byte)0, null);
      } else {
         vJ.face(this.bonfie, this.bobber);
         if (this.timer == 0) {
            if (this.catches == 0) {
               this.bonfie.speakToOwner(CAST_LINES[this.bonfie.method_6051().method_43048(CAST_LINES.length)], 800);
            }

            vJ.status(this.bonfie, Au.WORKING, this.catches);
            this.releasedAt = -1;
            this.castOver = false;
            this.bonfie.setFishState((byte)0, null);
         }

         this.timer++;
         if (this.releasedAt >= 0) {
            this.playAfterCast();
            if (this.timer - this.releasedAt >= 14) {
               this.splash(4);
               this.bonfie.method_5783(class_3417.field_14737, 0.25F, 1.6F);
               this.bonfie.setFishState((byte)2, this.bobber);
               this.phase = vp.WAIT;
               int var1 = xq.workTicks(this.bonfie, 100);
               int var2 = xq.workTicks(this.bonfie, 360);
               this.waitTotal = var1 + this.bonfie.method_6051().method_43048(Math.max(1, var2 - var1));
               if (this.bonfie.method_37908().method_8520(this.bobber.method_10084())) {
                  this.waitTotal = this.waitTotal * 3 / 4;
               }

               this.nibbleAt = this.waitTotal / 3 + this.bonfie.method_6051().method_43048(Math.max(1, this.waitTotal / 3));
               this.nibble2At = this.bonfie.method_6051().method_43056() ? this.waitTotal - 40 - 12 : -1;
               this.timer = 0;
            }
         } else {
            this.anim.play(this.bonfie, 5);
            if (this.anim.beat(this.bonfie, 24) || this.timer > 40) {
               this.releasedAt = this.timer;
               this.bonfie.method_5783(class_3417.field_14596, 0.8F, 0.9F + this.bonfie.method_6051().method_43057() * 0.2F);
               this.bonfie.setFishState((byte)1, this.bobber);
            }
         }
      }
   }

   private void tickApproach() {
      this.anim.carry(this.bonfie, 4);
      switch (this.approach.tick(this.bonfie, 3.2, 500, 0.95)) {
         case ARRIVED:
            if (!this.bonfie.method_37908().method_8316(this.bonfie.method_24515()).method_15769()) {
               this.blacklist.add(this.bonfie, this.water);
               this.phase = vp.SEARCH;
               this.startScan();
               return;
            }

            this.bobber = this.pickBobber();
            this.phase = vp.CAST;
            this.timer = 0;
            break;
         case FAILED:
            this.blacklist.add(this.bonfie, this.water);

            for (class_2350 var2 : class_2353.field_11062) {
               this.blacklist.add(this.bonfie, this.water.method_10093(var2));
            }

            this.phase = vp.SEARCH;
            this.startScan();
         case MOVING:
      }
   }

   private void tickHook() {
      this.bonfie.method_5942().method_6340();
      vJ.face(this.bonfie, this.bobber);
      this.anim.play(this.bonfie, 8);
      if (this.anim.beat(this.bonfie, 0)) {
         this.splash(6);
      }

      if (++this.timer >= this.hookLength()) {
         this.bonfie.method_5783(class_3417.field_15093, 0.7F, 1.0F);
         this.bonfie.setFishState((byte)5, this.bobber);
         this.phase = vp.REEL;
         this.timer = 0;
      }
   }

   private void tickReel() {
      this.bonfie.method_5942().method_6340();
      vJ.face(this.bonfie, this.bobber);
      this.anim.play(this.bonfie, 9);
      this.timer++;
      if (this.timer % 4 == 0) {
         this.bonfie.method_5783(class_3417.field_14674, 0.18F, 1.7F + this.bonfie.method_6051().method_43057() * 0.2F);
      }

      if (this.timer % 10 == 0 && this.bonfie.method_37908() instanceof class_3218 var1) {
         class_243 var3 = reelPoint(this.bobber, this.bonfie.method_19538(), this.timer / 48.0);
         var1.method_14199(class_2398.field_11202, var3.field_1352, this.bobber.method_10264() + 1.0, var3.field_1350, 4, 0.15, 0.0, 0.15, 0.0);
      }

      if (this.timer >= 48) {
         this.bonfie.setFishState((byte)6, this.bobber);
         this.bonfie.method_5783(class_3417.field_15197, 0.5F, 0.8F);
         this.phase = vp.LAND;
         this.timer = 0;
      }
   }

   private void tickLand() {
      this.bonfie.method_5942().method_6340();
      this.anim.play(this.bonfie, 4);
      if (++this.timer >= 16) {
         this.deliverCatch();
         this.bonfie.setFishCatch(class_1799.field_8037);
         this.bonfie.setFishState((byte)0, null);
         if (this.isActive()) {
            if (vJ.blockedByBag(this.bonfie)) {
               this.quit = true;
            } else {
               this.phase = vp.CAST;
               this.timer = 0;
            }
         }
      }
   }

   private static boolean isTreasure(class_1799 stack) {
      return stack.method_31574(class_1802.field_8448)
         || stack.method_31574(class_1802.field_8175)
         || stack.method_31574(class_1802.field_8864)
         || stack.method_31574(class_1802.field_8598)
         || stack.method_31574(class_1802.field_8102)
         || stack.method_31574(class_1802.field_8378);
   }

   private class_2338 pickBobber() {
      class_243 var1 = class_243.method_24953(this.water).method_1020(this.bonfie.method_19538()).method_18805(1.0, 0.0, 1.0);
      if (var1.method_1027() < 1.0E-4) {
         return this.water;
      } else {
         var1 = var1.method_1029();
         class_2338 var2 = this.water;

         for (int var3 = 2; var3 <= 5; var3++) {
            class_2338 var4 = class_2338.method_49637(
               this.bonfie.method_23317() + var1.field_1352 * var3, this.water.method_10264(), this.bonfie.method_23321() + var1.field_1350 * var3
            );
            if (this.isOpenWater(var4)) {
               var2 = var4;
            } else if (var3 > 2) {
               break;
            }
         }

         return var2;
      }
   }

   public static class_243 reelPoint(class_2338 bobber, class_243 girl, double k) {
      class_243 var4 = new class_243(bobberx.method_10263() + 0.5, bobberx.method_10264() + 0.88, bobberx.method_10260() + 0.5);
      class_243 var5 = new class_243(girl.field_1352, bobberx.method_10264() + 0.88, girl.field_1350);
      double var6 = var4.method_1022(var5);
      double var8 = var6 <= 1.5 ? 0.0 : (var6 - 1.5) / var6;
      return var4.method_35590(var5, Math.min(1.0, k) * var8);
   }

   private void splash(int count) {
      if (this.bonfie.method_37908() instanceof class_3218 var2 && this.bobber != null) {
         var2.method_14199(
            class_2398.field_11202,
            this.bobber.method_10263() + 0.5,
            this.bobber.method_10264() + 1.0,
            this.bobber.method_10260() + 0.5,
            count,
            0.2,
            0.0,
            0.2,
            0.0
         );
         var2.method_14199(
            class_2398.field_11244,
            this.bobber.method_10263() + 0.5,
            this.bobber.method_10264() + 1.0,
            this.bobber.method_10260() + 0.5,
            count / 2,
            0.1,
            0.0,
            0.1,
            0.02
         );
      }
   }

   private class_1799 rollVanilla(class_3218 world) {
      try {
         boolean var2 = this.isWideOpenWater(this.bobber);
         class_2960 var3 = var2 && this.bonfie.method_6051().method_43048(100) < 5 ? class_39.field_854 : class_39.field_353;
         class_52 var4 = world.method_8503().method_3857().getLootTable(var3);
         class_8567 var5 = new class_8568(world)
            .method_51874(class_181.field_24424, class_243.method_24953(this.bobber))
            .method_51874(class_181.field_1229, new class_1799(class_1802.field_8378))
            .method_51871(this.bonfie.hasLootModule() ? 2.0F : 0.0F)
            .method_51875(class_173.field_1176);
         ObjectArrayList var6 = var4.method_51878(var5);
         return var6.isEmpty() ? class_1799.field_8037 : (class_1799)var6.get(0);
      } catch (RuntimeException var7) {
         return class_1799.field_8037;
      }
   }

   private void playAfterCast() {
      if (!this.castOver && this.anim.loopTicks(this.bonfie) >= this.castLength()) {
         this.castOver = true;
      }

      this.anim.play(this.bonfie, this.castOver ? 4 : 5);
   }

   private boolean isPond(class_2338 p) {
      if (!this.isOpenWater(p)) {
         return false;
      } else {
         int var2 = 0;

         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               if ((var3 != 0 || var4 != 0) && this.isOpenWater(p.method_10069(var3, 0, var4))) {
                  var2++;
               }
            }
         }

         if (var2 < 4) {
            return false;
         } else {
            for (class_2350 var10 : class_2353.field_11062) {
               for (int var5 = 1; var5 <= 2; var5++) {
                  class_2338 var6 = p.method_10079(var10, var5);

                  for (int var7 = 0; var7 <= 1; var7++) {
                     class_2338 var8 = var6.method_10086(var7);
                     if (this.bonfie.method_37908().method_8316(var8).method_15769()
                        && this.bonfie
                           .method_37908()
                           .method_8320(var8.method_10074())
                           .method_26206(this.bonfie.method_37908(), var8.method_10074(), class_2350.field_11036)
                        && xq.canStandAt(this.bonfie, var8)) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      }
   }

   private boolean isOpenWater(class_2338 p) {
      return this.bonfie.method_37908().method_8316(p).method_15767(class_3486.field_15517)
         && this.bonfie.method_37908().method_8316(p.method_10084()).method_15769()
         && this.bonfie.method_37908().method_8320(p.method_10084()).method_26220(this.bonfie.method_37908(), p.method_10084()).method_1110();
   }

   private void rollCatch() {
      this.pending = class_1799.field_8037;
      if (this.bonfie.method_37908() instanceof class_3218 var1) {
         if (this.bonfie.fishingTreasureMode()) {
            int var9 = 0;

            for (vq var6 : TREASURE_POOL) {
               var9 += var6.weight();
            }

            int var10 = this.bonfie.method_6051().method_43048(var9);
            class_1799 var11 = TREASURE_POOL[0].stack();

            for (vq var8 : TREASURE_POOL) {
               var10 -= var8.weight();
               if (var10 < 0) {
                  var11 = var8.stack();
                  break;
               }
            }

            this.pending = var11.method_7972();
            this.pendingLine = TREASURE_LINES[this.bonfie.method_6051().method_43048(TREASURE_LINES.length)];
         } else {
            this.pending = this.rollVanilla(var1);
            if (this.pending.method_7960()) {
               this.pending = new class_1799(class_1802.field_8429);
            }

            this.pendingLine = CATCH_LINES[this.bonfie.method_6051().method_43048(CATCH_LINES.length)];
         }
      }
   }

   public void method_6270() {
      this.anim.stop(this.bonfie);
      if (this.phase == vp.REEL || this.phase == vp.LAND) {
         this.deliverCatch();
      }

      this.pending = class_1799.field_8037;
      this.bonfie.setFishCatch(class_1799.field_8037);
      this.bonfie.setFishState((byte)0, null);
      this.bonfie.method_5942().method_6340();
      this.scan.reset();
      this.approach.clear();
      if (xq.cooldownLeft(this.bonfie, this.cooldown) <= 0) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 20);
      }
   }

   private boolean isActive() {
      return vJ.canWork(this.bonfie, BonfieGatherTask.FISH);
   }

   private void startScan() {
      int var1 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.FISH);
      this.scan.start(this.bonfie.method_24515(), var1, -5, 2, p -> !this.blacklist.has(this.bonfie, p) && this.isPond(p));
      vJ.status(this.bonfie, Au.SEARCHING, var1);
   }

   private int castLength() {
      return vz.code(this.bonfie, 5) != 0 ? Ar.TICKS[5] : 28;
   }

   private void tickWait() {
      this.bonfie.method_5942().method_6340();
      vJ.face(this.bonfie, this.bobber);
      this.playAfterCast();
      this.timer++;
      if (this.timer == this.nibbleAt || this.timer == this.nibble2At) {
         this.bonfie.setFishState((byte)3, this.bobber);
         this.bonfie.method_5783(class_3417.field_14660, 0.25F, 1.5F);
         this.splash(2);
      } else if (this.timer == this.nibbleAt + 6 || this.timer == this.nibble2At + 6) {
         this.bonfie.setFishState((byte)2, this.bobber);
      }

      if (this.bonfie.method_37908() instanceof class_3218 var1) {
         if (this.timer % 20 == 0) {
            var1.method_14199(
               class_2398.field_11244,
               this.bobber.method_10263() + 0.5,
               this.bobber.method_10264() + 1.0,
               this.bobber.method_10260() + 0.5,
               2,
               0.05,
               0.0,
               0.05,
               0.0
            );
         }

         int var7 = this.waitTotal - this.timer;
         if (var7 > 0 && var7 <= 40 && this.timer % 2 == 0) {
            double var3 = var7 / 40.0 * 2.5;
            double var5 = this.bonfie.method_5628() * 1.7;
            var1.method_14199(
               class_2398.field_11247,
               this.bobber.method_10263() + 0.5 + Math.cos(var5) * var3,
               this.bobber.method_10264() + 0.9,
               this.bobber.method_10260() + 0.5 + Math.sin(var5) * var3,
               1,
               0.0,
               0.0,
               0.0,
               0.0
            );
         }
      }

      if (this.timer >= this.waitTotal) {
         this.splash(10);
         this.bonfie.method_5783(class_3417.field_14660, 0.8F, 1.0F);
         this.rollCatch();
         this.bonfie.setFishCatch(this.pending);
         this.bonfie.setFishState((byte)4, this.bobber);
         this.phase = vp.HOOK;
         this.timer = 0;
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
         case CAST:
            this.tickCast();
            break;
         case WAIT:
            this.tickWait();
            break;
         case HOOK:
            this.tickHook();
            break;
         case REEL:
            this.tickReel();
            break;
         case LAND:
            this.tickLand();
      }
   }

   public vr(GirlEntity bonfie) {
      this.anim = new vx();
      this.phase = vp.SEARCH;
      this.releasedAt = -1;
      this.nibbleAt = -1;
      this.nibble2At = -1;
      this.pending = class_1799.field_8037;
      this.pendingLine = CATCH_LINES[0];
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private int hookLength() {
      return vz.code(this.bonfie, 8) != 0 ? Ar.TICKS[8] : 10;
   }

   public boolean method_38846() {
      return true;
   }

   private void tickSearch() {
      this.anim.carry(this.bonfie, 4);
      if (!this.scan.running() && !this.scan.finished()) {
         this.startScan();
      }

      if (this.scan.step(9000)) {
         this.water = this.scan.result();
         this.scan.reset();
         if (this.water == null) {
            int var1 = vJ.cfg(this.bonfie).radius(BonfieGatherTask.FISH);
            vJ.status(this.bonfie, Au.NOTHING_FOUND, var1);
            this.bonfie.speakToOwner(class_2561.method_43469("bonfie.gather.fish_none", new Object[]{var1}), 2400);
            this.cooldown = xq.cooldownUntil(this.bonfie, 300);
            this.anim.stop(this.bonfie);
            this.quit = true;
         } else {
            this.approach.begin(this.bonfie, this.water, 3.2);
            this.phase = vp.APPROACH;
            vJ.status(this.bonfie, Au.WALKING, 0);
         }
      }
   }

   private void deliverCatch() {
      if (this.bonfie.method_37908() instanceof class_3218 var1 && !this.pending.method_7960()) {
         class_1799 var4 = this.pending;
         this.pending = class_1799.field_8037;
         this.bonfie.method_5783(class_3417.field_15093, 0.9F, 1.0F);
         boolean var3 = var4.method_31573(class_3489.field_15527);
         if (!var3 && !this.bonfie.fishingTreasureMode() && !vJ.cfg(this.bonfie).keepJunk() && !isTreasure(var4)) {
            this.bonfie.speakToOwner(class_2561.method_43469("bonfie.gather.fish_junk", new Object[]{var4.method_7964()}), 1200);
         } else {
            this.bonfie.addToInventoryOrDrop(var4);
            this.bonfie.requestAction("pickup_item");
            var1.method_8649(
               new class_1303(
                  var1, this.bonfie.method_23317(), this.bonfie.method_23318() + 0.5, this.bonfie.method_23321(), 1 + this.bonfie.method_6051().method_43048(3)
               )
            );
            this.catches++;
            this.bonfie.speakToOwner(class_2561.method_43469(this.pendingLine, new Object[]{var4.method_7964()}), 400);
            vJ.count(this.bonfie, BonfieGatherTask.FISH, 1);
         }
      }
   }

   private boolean isWideOpenWater(class_2338 p) {
      for (int var2 = -2; var2 <= 2; var2++) {
         for (int var3 = -2; var3 <= 2; var3++) {
            if (!this.isOpenWater(p.method_10069(var2, 0, var3))) {
               return false;
            }
         }
      }

      return true;
   }
}
