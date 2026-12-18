package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_243;

final class Hl {
   class_243 from;
   final class_2338 girlSide;
   final class_243 girlApproach;
   final class_243 playerApproach;
   final GirlEntity girl;
   float fromYaw;
   int ticks;
   final class_243 playerStand;
   final Hg bed;
   Hj girlStep;
   final class_2338 playerSide;
   Hk phase = Hk.WALK;
   int walkLimit;
   int playerSatAt;
   int girlTicks;

   class_243 girlSeat() {
      return this.bed.sitSpot(this.girlSide, this.girl.seatedHipDrop());
   }

   class_243 girlLie() {
      return this.bed.lieSpot(this.girlSide, this.girl.lyingLift());
   }

   Hl(GirlEntity girl, Hg bed) {
      this.girlStep = Hj.WALKING;
      this.playerSatAt = -1;
      this.from = class_243.field_1353;
      this.girl = girlx;
      this.bed = bedx;
      this.girlSide = bedx.girlSide();
      this.playerSide = bedx.playerSide();
      this.girlApproach = bedx.approachSpot(this.girlSide);
      this.playerStand = bedx.approachSpot(this.playerSide).method_1019(class_243.method_24954(bedx.facing().method_10153().method_10163()).method_1021(0.3));
      this.playerApproach = bedx.playerSitSpot(this.playerSide);
   }
}
