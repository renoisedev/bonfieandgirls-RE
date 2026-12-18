package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2199;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class ut extends xc {
   private static final class_1792[][] ORDER = new class_1792[][]{
      {class_1802.field_8743, class_1802.field_8523, class_1802.field_8396, class_1802.field_8660},
      {class_1802.field_8283, class_1802.field_8873, class_1802.field_8218, class_1802.field_8313},
      {class_1802.field_8862, class_1802.field_8678, class_1802.field_8416, class_1802.field_8753},
      {class_1802.field_8805, class_1802.field_8058, class_1802.field_8348, class_1802.field_8285}
   };
   private static final int TOTAL_WEIGHT;
   private static final us[] PIECES = new us[]{
      new us(class_1802.field_8743, 16),
      new us(class_1802.field_8523, 14),
      new us(class_1802.field_8396, 15),
      new us(class_1802.field_8660, 16),
      new us(class_1802.field_8283, 5),
      new us(class_1802.field_8873, 4),
      new us(class_1802.field_8218, 4),
      new us(class_1802.field_8313, 5),
      new us(class_1802.field_8862, 4),
      new us(class_1802.field_8678, 3),
      new us(class_1802.field_8416, 3),
      new us(class_1802.field_8753, 4),
      new us(class_1802.field_8805, 5),
      new us(class_1802.field_8058, 3),
      new us(class_1802.field_8348, 3),
      new us(class_1802.field_8285, 5),
      new us(class_1802.field_22027, 1),
      new us(class_1802.field_22030, 1)
   };

   @Override
   protected class_3414 workSound() {
      return class_3417.field_14559;
   }

   @Override
   protected boolean allowedFor(GirlEntity bonfie) {
      return bonfie instanceof xY var2 && var2.getVariant() == CompanionVariant.FEXA;
   }

   static {
      int var0 = 0;

      for (us var4 : PIECES) {
         var0 += var4.weight();
      }

      TOTAL_WEIGHT = var0;
   }

   @Override
   protected boolean isStation(class_2248 block) {
      return block instanceof class_2199;
   }

   public ut(GirlEntity bonfie) {
      super(bonfie, BonfieCareTask.ARMORER, 600);
   }

   @Override
   protected int stationKind() {
      return 3;
   }

   @Override
   protected void craftOne() {
      int var1 = this.bonfie.method_6051().method_43048(TOTAL_WEIGHT);
      class_1792 var2 = PIECES[0].item();

      for (us var6 : PIECES) {
         var1 -= var6.weight();
         if (var1 < 0) {
            var2 = var6.item();
            break;
         }
      }

      An var8 = this.bonfie.getCareSettings();
      int var9 = var8.get(BonfieCareTask.ARMORER, 12);
      int var10 = var8.get(BonfieCareTask.ARMORER, 13);
      if (var9 > 0 || var10 > 0) {
         int var11 = var9 > 0 ? var9 - 1 : this.bonfie.method_6051().method_43048(ORDER.length);
         int var7 = var10 > 0 ? var10 - 1 : this.bonfie.method_6051().method_43048(4);
         var2 = ORDER[Math.min(var11, ORDER.length - 1)][Math.min(var7, 3)];
      }

      class_1799 var12 = new class_1799(var2);
      this.produce(var12, class_2561.method_43469("bonfie.msg.armorer_made", new Object[]{var12.method_7964()}));
   }
}
