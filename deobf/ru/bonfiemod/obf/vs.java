package ru.bonfiemod.obf;

import net.minecraft.class_1309;
import net.minecraft.class_1350;
import net.minecraft.class_14;
import net.minecraft.class_2338;
import net.minecraft.class_7;
import ru.bonfiemod.entity.BonfieMode;

public class vs extends class_1350 {
   private static final double CLOSE_SPEED = 0.45;
   private static final double STUCK_MIN_DIST_SQ = 16.0;
   private int closeUpdate;
   private static final int RUN_HOLD_TICKS = 12;
   private final GirlEntity bonfie;
   public static final float START_DISTANCE = 7.0F;
   private int runHold;
   private static final double CLOSE_TP_SQ = 144.0;
   private static final double WALK_SPEED = 0.81;
   private static final double RUN_SPEED = 1.035;
   private static final float CLOSE_START = 3.0F;
   private static final double VANILLA_TP_DIST_SQ = 144.0;
   private static final int STUCK_GRACE_TICKS = 60;
   private int stuckTicks;
   public static final float STOP_DISTANCE = 2.0F;
   private static final float CLOSE_STOP = 1.8F;

   private void teleportNearOwner(class_1309 owner) {
      class_2338 var2 = owner.method_24515();

      for (int var3 = 0; var3 < 10; var3++) {
         int var4 = var2.method_10263() + this.randomInt(-3, 3);
         int var5 = var2.method_10264() + this.randomInt(-1, 1);
         int var6 = var2.method_10260() + this.randomInt(-3, 3);
         if (this.tryTeleportTo(owner, var4, var5, var6)) {
            return;
         }
      }
   }

   public vs(GirlEntity bonfie) {
      super(bonfiex, 0.81, 7.0F, 2.0F, false);
      this.bonfie = bonfiex;
   }

   public boolean method_6266() {
      if (this.bonfie.isLyingInBed() || this.bonfie.getMode() != BonfieMode.FOLLOW) {
         return false;
      } else if (!this.bonfie.isCloseFollow()) {
         return super.method_6266();
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         return var1 != null && this.bonfie.method_5858(var1) > 3.2399998F;
      }
   }

   private void tickClose(class_1309 owner) {
      this.bonfie.method_5988().method_6226(owner, 10.0F, this.bonfie.method_5978());
      double var2 = this.bonfie.method_5858(owner);
      if (--this.closeUpdate <= 0) {
         this.closeUpdate = 10;
         if (owner.method_37908() == this.bonfie.method_37908() && !(var2 >= 144.0)) {
            this.bonfie.method_5942().method_6335(owner, 0.45);
         } else {
            this.teleportNearOwner(owner);
         }
      }

      this.bonfie.method_5942().method_6344(0.45);
   }

   private int randomInt(int min, int max) {
      return this.bonfie.method_6051().method_43048(max - min + 1) + min;
   }

   private void maybeCatchUpTeleport(class_1309 owner) {
      double var2 = this.bonfie.method_5858(owner);
      if (owner.method_37908() == this.bonfie.method_37908() && var2 > 16.0 && var2 < 144.0 && this.bonfie.method_5942().method_6357()) {
         if (++this.stuckTicks >= 60) {
            this.teleportNearOwner(owner);
            this.stuckTicks = 0;
         }
      } else {
         this.stuckTicks = 0;
      }
   }

   public boolean method_6264() {
      if (this.bonfie.isLyingInBed() || this.bonfie.getMode() != BonfieMode.FOLLOW) {
         return false;
      } else if (!this.bonfie.isCloseFollow()) {
         return super.method_6264();
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         return var1 != null && !var1.method_7325() && var1.method_37908() == this.bonfie.method_37908() && this.bonfie.method_5858(var1) > 9.0;
      }
   }

   private boolean canTeleportTo(class_2338 pos) {
      class_7 var2 = class_14.method_23476(this.bonfie.method_37908(), pos.method_25503());
      if (var2 != class_7.field_12) {
         return false;
      } else {
         class_2338 var3 = pos.method_10059(this.bonfie.method_24515());
         return this.bonfie.method_37908().method_8587(this.bonfie, this.bonfie.method_5829().method_996(var3));
      }
   }

   private boolean tryTeleportTo(class_1309 owner, int x, int y, int z) {
      if (Math.abs(x - owner.method_23317()) < 2.0 && Math.abs(z - owner.method_23321()) < 2.0) {
         return false;
      } else if (!this.canTeleportTo(new class_2338(x, y, z))) {
         return false;
      } else {
         this.bonfie.method_5808(x + 0.5, y, z + 0.5, this.bonfie.method_36454(), this.bonfie.method_36455());
         this.bonfie.method_5942().method_6340();
         return true;
      }
   }

   public void method_6269() {
      super.method_6269();
      this.runHold = 0;
      this.stuckTicks = 0;
      this.closeUpdate = 0;
   }

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_35057();
      if (this.bonfie.isCloseFollow()) {
         if (var1 != null) {
            this.tickClose(var1);
         }
      } else {
         super.method_6268();
         if (var1 != null) {
            if (var1.method_5624()) {
               this.runHold = 12;
            } else if (this.runHold > 0) {
               this.runHold--;
            }

            this.bonfie.method_5942().method_6344(this.runHold > 0 ? 1.035 : 0.81);
            this.maybeCatchUpTeleport(var1);
         }
      }
   }
}
