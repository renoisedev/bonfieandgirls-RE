package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1799;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5575;

public final class Cc {
   private static final double WHISTLE_RADIUS = 10.0;

   public static void offer(class_3222 player, GirlEntity girl, Ca gift, class_1799 stack) {
      long var4 = girl.method_37908().method_8532() / 24000L;
      aM var6 = aM.get(player.method_5682());
      if (!var6.addGirlFestivity(player.method_5667(), girl.girlAssetId(), var4, gift.getKind().getFestivity())) {
         player.method_7353(class_2561.method_43471("bonfie.birthday.gift.inactive"), true);
      } else {
         aJ var7 = var6.findGirl(player.method_5667(), girl.girlAssetId());
         if (var7 != null) {
            girl.setBirthdayFestivity(var7.getFestivity());
            switch (gift.getKind()) {
               case CANDY:
               case CHOCOLATE:
               case TEA:
                  var7.noteSweet();
                  break;
               default:
                  var7.noteGift();
            }

            if (var7.getFestivity() == 100) {
               e.grant(player, e.PERFECT_CELEBRATION);
            }
         }

         if (!player.method_31549().field_7477) {
            stack.method_7934(1);
         }

         switch (gift.getKind()) {
            case CANDY:
               girl.requestAction("gift_soft");
               girl.triggerDynamicSmile();
               break;
            case CHOCOLATE:
               girl.requestAction("gift_wow");
               girl.triggerGiftWowFace(120);
               break;
            case TEA:
               girl.requestAction("nod_smile");
               girl.triggerDynamicSmile();
               break;
            case POPPER:
               girl.requestAction("gift_wow");
               girl.triggerGiftWowFace(160);
               if (girl.method_37908() instanceof class_3218 var8) {
                  var8.method_14199(class_2398.field_11248, girl.method_23317(), girl.method_23323(0.7), girl.method_23321(), 24, 0.45, 0.55, 0.45, 0.08);
               }

               girl.method_37908()
                  .method_43128(null, girl.method_23317(), girl.method_23318(), girl.method_23321(), class_3417.field_14917, class_3419.field_15254, 0.8F, 1.3F);
               break;
            case WHISTLE:
               girl.requestAction("wink");
               girl.triggerWinkFace(60);
               girl.method_37908()
                  .method_43128(null, girl.method_23317(), girl.method_23318(), girl.method_23321(), Hn.PARTY_WHISTLE, class_3419.field_15254, 0.9F, 1.0F);
         }

         String var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.gift.">(gift.getKind().getId());
         girl.sayTo(player, var10);
      }
   }

   public static void whistle(class_3222 player) {
      long var1 = player.method_37908().method_8532() / 24000L;
      aM var3 = aM.get(player.method_5682());

      for (GirlEntity var5 : player.method_37908()
         .method_18023(
            class_5575.method_31795(GirlEntity.class),
            player.method_5829().method_1014(10.0),
            candidate -> candidate.method_5805() && candidate.method_6181() && candidate.method_6171(player)
         )) {
         if (var3.claimWhistle(player.method_5667(), var5.girlAssetId(), var1, 5, 3)) {
            aJ var6 = var3.findGirl(player.method_5667(), var5.girlAssetId());
            if (var6 != null) {
               var5.setBirthdayFestivity(var6.getFestivity());
            }

            var5.requestAction("laugh");
            var5.triggerDynamicSmile();
            String var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.whistle.cheer.">(
               var5.girlAssetId()
            );
            var5.sayTo(player, var7);
         }
      }
   }

   private Cc() {
   }
}
