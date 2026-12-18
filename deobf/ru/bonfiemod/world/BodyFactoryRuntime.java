package ru.bonfiemod.world;

import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Lj;
import ru.bonfiemod.obf.b;

public final class BodyFactoryRuntime {
   private BodyFactoryRuntime() {
   }

   public static void syncGirl(GirlEntity girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         class_3218 var4 = Lj.world(var1.method_8503(), girl);
         if (var4 != null) {
            int var3 = Math.round(girl.getMood() / 100.0F * 100.0F);
            BodyFactoryState.get(var4).syncGirl(System.currentTimeMillis(), var3, !girl.isPoweredOff());
         }
      }
   }

   public static void favoriteGift(GirlEntity girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         class_3218 var5 = Lj.world(var1.method_8503(), girl);
         if (var5 != null) {
            BodyFactoryState.get(var5).activateFavoriteGift(System.currentTimeMillis());
            if (girl.method_35057() instanceof class_3222 var3) {
               var3.method_7353(class_2561.method_43471("bonfie.body.boost.started"), true);
               b.bodyBoost(var3);
            }
         }
      }
   }
}
