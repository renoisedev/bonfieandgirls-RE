package ru.bonfiemod.obf;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1352;
import net.minecraft.class_1548;
import net.minecraft.class_238;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieMode;

public final class wX extends class_1352 {
   private class_1309 target;
   private static final double RANGE_SQ = 22500.0;
   private final GirlEntity girl;
   private static final int SHOT_INTERVAL = 120;
   private int scanCooldown;
   public static final double RANGE = 150.0;
   private static final int SCAN_INTERVAL = 20;
   private int shotCooldown;

   private class_1309 findTarget() {
      class_1309 var1 = this.girl.method_5968();
      if (this.validTarget(var1)) {
         return var1;
      } else {
         class_238 var2 = this.girl.method_5829().method_1014(150.0);
         List var3 = this.girl.method_37908().method_8390(class_1308.class, var2, this::validTarget);
         var3.sort(Comparator.comparingDouble(this.girl::method_5858));
         return var3.isEmpty() ? null : (class_1309)var3.get(0);
      }
   }

   public boolean method_6264() {
      return this.active();
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.target = null;
   }

   private boolean active() {
      return this.girl.isSniperMode()
         && this.girl.getMode() == BonfieMode.FOLLOW
         && this.girl.getFollowPolicy() != BonfieFollowPolicy.PASSIVE
         && !this.girl.isInNovelScene()
         && !this.girl.isAaMode()
         && this.girl.prepareCombatPose();
   }

   private boolean validTarget(class_1309 candidate) {
      if (!(candidate instanceof class_1308 var2 && var2.method_5805())) {
         return false;
      } else if (var2 instanceof class_1548 || var2 instanceof GirlEntity || GirlEntity.isAquatic(var2)) {
         return false;
      } else if (this.girl.method_5858(var2) > 22500.0 || !this.girl.method_6057(var2)) {
         return false;
      } else if (var2 instanceof class_1321 var3 && var3.method_35057() != null && var3.method_35057().equals(this.girl.method_35057())) {
         return false;
      } else {
         return switch (this.girl.getFollowPolicy()) {
            case PASSIVE -> false;
            case HOSTILE_ONLY -> this.girl.isTrulyAggressive(var2);
            case ALL -> true;
         };
      }
   }

   public void method_6269() {
      this.scanCooldown = 0;
      this.shotCooldown = 0;
      this.target = null;
      this.girl.method_5942().method_6340();
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6266() {
      return this.active();
   }

   public wX(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      if (this.girl.prepareCombatPose()) {
         this.girl.method_5942().method_6340();
         if (this.shotCooldown > 0) {
            this.shotCooldown--;
         }

         if (--this.scanCooldown <= 0 || !this.validTarget(this.target)) {
            this.scanCooldown = 20;
            this.target = this.findTarget();
         }

         if (this.target != null) {
            this.girl.setGazeEntity(this.target);
            this.girl.method_5988().method_6226(this.target, 30.0F, 30.0F);
            this.girl.faceBodyToward(this.target.method_23317(), this.target.method_23321(), 15.0F);
            if (this.shotCooldown <= 0 && this.validTarget(this.target)) {
               this.girl.fireSniperShot(this.target);
               this.shotCooldown = 120;
            }
         }
      }
   }
}
