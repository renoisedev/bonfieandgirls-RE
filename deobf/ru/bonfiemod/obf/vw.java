package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;

public class vw extends class_1352 {
   private final GirlEntity girl;
   private int repathTimer;
   private static final int REPATH_INTERVAL = 10;
   private int ticks;
   private static final double ARRIVE_SQ = 9.0;
   private class_2338 home;
   private static final int TIMEOUT = 800;

   public void method_6269() {
      this.ticks = 0;
      this.repathTimer = 0;
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.girl.getFreeWill().stopWalkingHome();
      this.home = null;
   }

   public boolean method_6266() {
      return this.girl.getFreeWill().isWalkingHome()
         && this.home != null
         && this.ticks < 800
         && this.girl.method_5968() == null
         && !this.girl.isHeldStill()
         && !this.girl.hasRider();
   }

   public vw(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      if (this.home != null) {
         this.ticks++;
         this.girl.method_5988().method_20248(this.home.method_10263() + 0.5, this.home.method_10264() + 1.0, this.home.method_10260() + 0.5);
         if (this.girl.method_5649(this.home.method_10263() + 0.5, this.home.method_10264(), this.home.method_10260() + 0.5) > 9.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.girl.method_5942().method_6337(this.home.method_10263() + 0.5, this.home.method_10264(), this.home.method_10260() + 0.5, 0.85);
            }
         } else {
            this.girl.method_5942().method_6340();
            this.girl.requestAction("stretch");
            this.girl.getFreeWill().stopWalkingHome();
         }
      }
   }

   public boolean method_6264() {
      if (!this.girl.getFreeWill().isWalkingHome()) {
         return false;
      } else if (this.girl.method_24345() || this.girl.isLyingInBed() || this.girl.hasRider() || this.girl.isHeldStill() || this.girl.method_5968() != null) {
         return false;
      } else if (!this.girl.isHomeInThisWorld()) {
         this.girl.getFreeWill().stopWalkingHome();
         return false;
      } else {
         this.home = this.girl.getHomePos().orElse(null);
         if (this.home == null) {
            this.girl.getFreeWill().stopWalkingHome();
            return false;
         } else {
            return true;
         }
      }
   }
}
