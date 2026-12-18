package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_5819;
import ru.bonfiemod.entity.BonfieCareTask;

public class wJ extends xc {
   private static final class_1792[] DYES = new class_1792[]{
      class_1802.field_8446,
      class_1802.field_8264,
      class_1802.field_8492,
      class_1802.field_8192,
      class_1802.field_8131,
      class_1802.field_8408,
      class_1802.field_8632,
      class_1802.field_8273,
      class_1802.field_8345,
      class_1802.field_8296,
      class_1802.field_8669,
      class_1802.field_8330,
      class_1802.field_8099,
      class_1802.field_8226,
      class_1802.field_8298,
      class_1802.field_8851
   };
   private static final class_1792[] BANNERS = new class_1792[]{
      class_1802.field_8539,
      class_1802.field_8586,
      class_1802.field_8824,
      class_1802.field_8049,
      class_1802.field_8778,
      class_1802.field_8629,
      class_1802.field_8379,
      class_1802.field_8128,
      class_1802.field_8405,
      class_1802.field_8329,
      class_1802.field_8572
   };
   private static final class_1792[] WOOLS = new class_1792[]{
      class_1802.field_19044,
      class_1802.field_19052,
      class_1802.field_19051,
      class_1802.field_19059,
      class_1802.field_19058,
      class_1802.field_19045,
      class_1802.field_19048,
      class_1802.field_19049,
      class_1802.field_19057,
      class_1802.field_19053,
      class_1802.field_19047,
      class_1802.field_19055,
      class_1802.field_19054,
      class_1802.field_19046,
      class_1802.field_19050,
      class_1802.field_19056
   };

   @Override
   protected boolean allowedFor(GirlEntity bonfie) {
      return !(bonfie instanceof xY);
   }

   @Override
   protected void craftOne() {
      class_5819 var1 = this.bonfie.method_6051();
      int var2 = var1.method_43048(100);
      int var3 = this.bonfie.getCareSettings().get(BonfieCareTask.SEWING, 19);
      if (var3 == 1) {
         var2 = 0;
      } else if (var3 == 2) {
         var2 = 40;
      } else if (var3 == 3) {
         var2 = 70;
      } else if (var3 == 4) {
         var2 = 90;
      }

      class_1799 var4;
      if (var2 < 35) {
         var4 = new class_1799(WOOLS[var1.method_43048(WOOLS.length)], 2 + var1.method_43048(3));
      } else if (var2 < 65) {
         var4 = new class_1799(DYES[var1.method_43048(DYES.length)], 2 + var1.method_43048(4));
      } else if (var2 < 85) {
         var4 = new class_1799(class_1802.field_8745, 1 + var1.method_43048(3));
      } else {
         var4 = new class_1799(BANNERS[var1.method_43048(BANNERS.length)]);
      }

      this.produce(var4, class_2561.method_43469("bonfie.msg.sewn", new Object[]{var4.method_7964()}));
   }

   @Override
   protected boolean isStation(class_2248 block) {
      return block == class_2246.field_10083;
   }

   public wJ(GirlEntity bonfie) {
      super(bonfie, BonfieCareTask.SEWING, 300);
   }

   @Override
   protected int stationKind() {
      return 8;
   }

   @Override
   protected class_3414 workSound() {
      return class_3417.field_15096;
   }
}
