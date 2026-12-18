package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents.AfterPlayerChange;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5454;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;

public final class tt {
   static final double NEAR = 24.0;

   static void teleport(GirlEntity girl, class_3222 player, class_3218 destination) {
      girl.method_24346(false);
      girl.method_6179(false);
      girl.method_5942().method_6340();
      class_243 var3 = player.method_19538();
      GirlEntity var5 = FabricDimensions.teleport(girl, destination, new class_5454(var3, class_243.field_1353, player.method_36454(), player.method_36455()));
      if (var5 != null) {
         String var6 = "bonfie.dimfollow." + (ci.girlId(var5)) + ".";
         String[] var7 = new String[]{
            (var6) + "1",
            (var6) + "2",
            (var6) + "3"
         };
         var5.sayTo(player, co.pick(var5, "dimfollow", var7), SpeechPriority.REACTION, "dimfollow");
         var5.requestActionForced("look_around");
      }
   }

   tt() {
   }

   public static void register() {
      ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((AfterPlayerChange)(player, origin, destination) -> follow(player, origin, destination));
   }

   static void follow(class_3222 player, class_3218 origin, class_3218 destination) {
      if (origin != destination) {
         if (!LD.isInner(destination)
            && !LD.isInner(origin)
            && !Lj.isBody(destination)
            && !Lj.isBody(origin)
            && !In.isVirtual(destination)
            && !In.isVirtual(origin)) {
            for (GirlEntity var5 : origin.method_8390(
               GirlEntity.class,
               player.method_5829().method_1014(24.0),
               g -> g.method_5805()
                  && g.method_6181()
                  && g.method_35057() == null
                  && player.method_5667().equals(g.method_6139())
                  && g.getMode() == BonfieMode.FOLLOW
                  && !g.isHeldStill()
            )) {
               teleport(var5, player, destination);
            }
         }
      }
   }
}
