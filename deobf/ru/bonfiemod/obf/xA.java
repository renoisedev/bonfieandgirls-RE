package ru.bonfiemod.obf;

import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class xA {
   public static final int COOLDOWN_TICKS = 100;
   public static final float DAMAGE = 35.0F;
   public static final double RANGE = 30.0;

   static boolean canUse(GirlEntity girl, class_1657 rider) {
      return girl instanceof xY var2
         && var2.getVariant() == CompanionVariant.SKELLIGA
         && girl.method_37908() instanceof class_3218
         && rider != null
         && rider.method_5805()
         && rider.method_37908() == girl.method_37908()
         && girl.method_6171(rider)
         && rider.method_5854() == girl
         && girl.method_5642() == rider
         && girl.method_5805()
         && !girl.method_31481()
         && !girl.isDlcDormant()
         && !girl.isPoweredOff()
         && !girl.isAwaitingBoot()
         && !girl.isAwakening()
         && !girl.method_6113()
         && !girl.isHeldStill()
         && !girl.isLyingInBed()
         && !girl.isInNovelScene()
         && !girl.inContactSequence()
         && girl.getContactAction() == null
         && !girl.isCarryingInArms()
         && !girl.isComplexAnimationPlaying()
         && !girl.isInPairScene()
         && !girl.getDirectorHold().isActive();
   }

   static void emit(GirlEntity girl, class_1657 rider) {
      class_3218 var2 = (class_3218)girl.method_37908();
      class_243 var3 = rider.method_33571();
      class_243 var4 = rider.method_5828(1.0F).method_1029();
      class_243 var5 = var3.method_1019(var4.method_1021(30.0));
      class_3966 var6 = class_1675.method_18075(
         rider,
         var3,
         var5,
         rider.method_5829().method_18804(var4.method_1021(30.0)).method_1014(2.0),
         entity -> entity instanceof class_1308 var2x && xx.canDamage(girl, var2x),
         900.0
      );
      if (var6 != null) {
         var5 = var6.method_17784();
      }

      class_243 var7 = girl.method_19538().method_1031(0.0, 1.6, 0.0);
      class_243 var8 = var5.method_1020(var7);
      double var9 = var8.method_1033();
      class_243 var11 = var9 > 1.0E-4 ? var8.method_1021(1.0 / var9) : var4;
      int var12 = Math.max(1, Math.min(60, (int)Math.ceil(var9)));

      for (int var13 = 1; var13 <= var12; var13++) {
         class_243 var14 = var7.method_1019(var11.method_1021(var9 * var13 / var12));
         var2.method_14199(class_2398.field_38908, var14.field_1352, var14.field_1351, var14.field_1350, 1, 0.0, 0.0, 0.0, 0.0);
      }

      var2.method_8396(null, girl.method_24515(), class_3417.field_38830, girl.method_5634(), 1.5F, 0.9F);
      if (var6 != null && var6.method_17782() instanceof class_1308 var16 && var16.method_5643(var2.method_48963().method_48821(girl), 35.0F)) {
         double var18 = Math.max(0.0, 1.0 - var16.method_26825(class_5134.field_23718));
         var16.method_5762(var11.field_1352 * 2.5 * var18, var11.field_1351 * 0.5 * var18, var11.field_1350 * 2.5 * var18);
         var16.field_6037 = true;
      }
   }

   private xA() {
   }
}
