package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;

public final class bv {
   public static final int CAKE_FESTIVITY = 10;
   private static final double RADIUS = 16.0;

   public static void fireworksLit(class_3218 world, class_2338 pos, class_3222 owner) {
      if (owner != null) {
         aM var3 = aM.get(world.method_8503());
         long var4 = world.method_8532() / 24000L;

         for (GirlEntity var7 : world.method_18023(
            class_5575.method_31795(GirlEntity.class),
            new class_238(pos).method_1014(16.0),
            candidate -> candidate.method_5805() && candidate.method_6181() && candidate.method_6171(owner)
         )) {
            aJ var8 = var3.findGirl(owner.method_5667(), var7.girlAssetId());
            if (var8 != null && var8.getActiveDay() == var4) {
               var8.noteFireworks();
               var3.method_80();
            }
         }
      }
   }

   private bv() {
   }

   public static void cakePlaced(class_3218 world, class_2338 pos, class_3222 owner) {
      award(world, pos, owner);
   }

   private static void award(class_3218 world, class_2338 pos, class_3222 owner) {
      if (owner != null) {
         long var3 = world.method_8532() / 24000L;
         aM var5 = aM.get(world.method_8503());

         for (GirlEntity var7 : world.method_18023(
            class_5575.method_31795(GirlEntity.class),
            new class_238(pos).method_1014(16.0),
            candidate -> candidate.method_5805() && candidate.method_6181() && candidate.method_6171(owner)
         )) {
            boolean var8 = var5.claimCake(owner.method_5667(), var7.girlAssetId(), var3, 10);
            if (var8) {
               aJ var9 = var5.findGirl(owner.method_5667(), var7.girlAssetId());
               if (var9 != null) {
                  var7.setBirthdayFestivity(var9.getFestivity());
               }

               var7.requestAction("gift_wow");
               var7.triggerGiftWowFace(120);
               String var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.decor.cake.">(
                  var7.girlAssetId()
               );
               var7.sayTo(owner, var10);
            }
         }
      }
   }
}
