package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.After;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_3222;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;

public final class wm {
   static final double NEAR = 48.0;

   public static void register() {
      PlayerBlockBreakEvents.AFTER
         .register(
            (After)(world, player, pos, state, blockEntity) -> {
               if (!world.field_9236) {
                  if (player instanceof class_3222) {
                     List var5 = world.method_8390(
                        GirlEntity.class,
                        new class_238(pos).method_1014(48.0),
                        g -> g.method_35057() == player
                           && g.getMode() == BonfieMode.GATHER
                           && g.getGatherTask() == BonfieGatherTask.MINE
                           && g.getMineTask() == BonfieMineTask.TUNNEL
                           && g.getTunnelCenter() == null
                     );
                     class_2350 var6 = player.method_5735();

                     for (GirlEntity var8 : (Iterable<GirlEntity>)(var5)) {
                        var8.designateTunnelCenter(pos, var6);
                     }
                  }
               }
            }
         );
   }

   wm() {
   }
}
