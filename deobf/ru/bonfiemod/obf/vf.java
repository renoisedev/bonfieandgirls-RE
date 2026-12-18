package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieGatherTask;

public class vf extends class_1352 {
   private final vE breaker;
   private static final String[] DONE_LINES = new String[]{
      "bonfie.dig_sand_goal.1", "bonfie.dig_sand_goal.2", "bonfie.dig_sand_goal.3", "bonfie.dig_sand_goal.4"
   };
   private final vC approach = new vC();
   private int minedCount;
   private final GirlEntity bonfie;
   private static final double REACH = 3.4;
   private int rescanCooldown;
   private static final int RESCAN_COOLDOWN = 120;
   private static final int FALLBACK_BEAT = 8;
   private class_2338 current;
   private final vD blacklist = new vD();
   private boolean working;
   private static final int APPROACH_TIMEOUT = 300;
   private final vx anim;
   private static final int ABOVE = 3;

   private boolean isTargetMaterial(class_2680 state) {
      class_2248 var2 = state.method_26204();

      return switch (this.bonfie.getDigTask()) {
         case SAND -> var2 == class_2246.field_10102 || var2 == class_2246.field_10534;
         case GRAVEL -> var2 == class_2246.field_10255;
         case DIRT -> var2 == class_2246.field_10566
            || var2 == class_2246.field_10219
            || var2 == class_2246.field_10253
            || var2 == class_2246.field_10520
            || var2 == class_2246.field_28685
            || var2 == class_2246.field_10194
            || var2 == class_2246.field_10402
            || var2 == class_2246.field_37576;
         case NONE -> false;
      };
   }

   private class_2338 anchor() {
      Av var1 = vJ.cfg(this.bonfie);
      if (var1.digAnchor() == null) {
         var1.beginTask(this.bonfie.method_24515());
      }

      return var1.digAnchor();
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
         this.current = this.findTarget();
         if (this.current == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 120);
            vJ.status(this.bonfie, Au.NOTHING_FOUND, vJ.cfg(this.bonfie).radius(BonfieGatherTask.DIG));
            this.bonfie
               .speakToOwner(
                  class_2561.method_43469(
                     vJ.cfg(this.bonfie).gathered() > 0 ? "bonfie.gather.dig_done_here" : "bonfie.gather.dig_none",
                     new Object[]{this.bonfie.getDigTask().getDisplayName()}
                  ),
                  2400
               );
            return false;
         } else {
            return true;
         }
      }
   }

   public vf(GirlEntity bonfie) {
      this.breaker = new vE();
      this.anim = new vx();
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6269() {
      this.working = false;
      this.approach.begin(this.bonfie, this.current, 3.4, vJ.maxBelow(vJ.SHOVEL));
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6268() {
      if (this.current != null) {
         class_2680 var1 = this.bonfie.method_37908().method_8320(this.current);
         if (!this.isTargetMaterial(var1)) {
            this.breaker.cancel(this.bonfie);
            this.nextTarget();
         } else if (!this.working) {
            this.anim.carry(this.bonfie, 3);
            vJ.status(this.bonfie, Au.WALKING, this.minedCount);
            switch (this.approach.tick(this.bonfie, 3.4, 300, 1.0)) {
               case ARRIVED:
                  this.working = true;
                  this.breaker.begin(this.bonfie, this.current);
                  vJ.status(this.bonfie, Au.WORKING, this.minedCount);
                  break;
               case FAILED:
                  this.blacklist.add(this.bonfie, this.current);
                  this.nextTarget();
               case MOVING:
            }
         } else if (vJ.canReach(this.bonfie, this.current, 4.0)
            && !this.current.equals(this.bonfie.method_24515().method_10074())
            && !vJ.tooDeep(this.bonfie, this.current, vJ.SHOVEL)) {
            this.bonfie.method_5942().method_6340();
            if (this.breaker.tick(this.bonfie, this.anim, vJ.SHOVEL, 8)) {
               this.minedCount++;
               if (!vJ.count(this.bonfie, BonfieGatherTask.DIG, 1)) {
                  if (this.minedCount % 16 == 0) {
                     this.bonfie
                        .speakToOwner(
                           class_2561.method_43469(
                              DONE_LINES[this.bonfie.method_6051().method_43048(DONE_LINES.length)], new Object[]{this.bonfie.countInventoryItems()}
                           ),
                           500
                        );
                  }

                  if (vJ.blockedByBag(this.bonfie)) {
                     this.current = null;
                  } else {
                     this.nextTarget();
                  }
               }
            }
         } else {
            this.working = false;
            this.approach.begin(this.bonfie, this.current, 3.4, vJ.maxBelow(vJ.SHOVEL));
         }
      }
   }

   private class_2338 findTarget() {
      class_2338 var1 = this.anchor();
      Av var2 = vJ.cfg(this.bonfie);
      int var3 = Math.min(var2.radius(BonfieGatherTask.DIG), 32);
      int var4 = var1.method_10264() - var2.depth();
      int var5 = var1.method_10264() + 3;
      class_2338 var6 = this.bonfie.method_24515();
      class_2338 var7 = null;
      int var8 = Integer.MIN_VALUE;
      double var9 = Double.MAX_VALUE;
      class_2339 var11 = new class_2339();

      for (int var12 = -var3; var12 <= var3; var12++) {
         for (int var13 = -var3; var13 <= var3; var13++) {
            for (int var14 = var5; var14 >= var4 && var14 >= var8; var14--) {
               var11.method_10103(var1.method_10263() + var12, var14, var1.method_10260() + var13);
               class_2680 var15 = this.bonfie.method_37908().method_8320(var11);
               if (this.isTargetMaterial(var15)
                  && (var11.method_10263() != var6.method_10263() || var11.method_10260() != var6.method_10260() || var14 >= var6.method_10264())
                  && vJ.exposed(this.bonfie, var11)
                  && !this.blacklist.has(this.bonfie, var11)
                  && vJ.breakable(this.bonfie, var11, var15)
                  && !vJ.protectedByHome(this.bonfie, var11)) {
                  double var16 = var11.method_10262(this.bonfie.method_24515());
                  if (var14 > var8 || var16 < var9) {
                     var8 = var14;
                     var9 = var16;
                     var7 = var11.method_10062();
                  }
                  break;
               }
            }
         }
      }

      return var7;
   }

   public void method_6270() {
      this.anim.stop(this.bonfie);
      this.breaker.cancel(this.bonfie);
      this.bonfie.method_5942().method_6340();
      this.current = null;
      this.approach.clear();
      this.rescanCooldown = Math.max(this.rescanCooldown, xq.cooldownUntil(this.bonfie, 10));
   }

   private void nextTarget() {
      this.current = this.findTarget();
      this.working = false;
      if (this.current != null) {
         this.approach.begin(this.bonfie, this.current, 3.4, vJ.maxBelow(vJ.SHOVEL));
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.current != null;
   }

   private boolean isActive() {
      return vJ.canWork(this.bonfie, BonfieGatherTask.DIG) && this.bonfie.getDigTask() != BonfieDigTask.NONE;
   }
}
