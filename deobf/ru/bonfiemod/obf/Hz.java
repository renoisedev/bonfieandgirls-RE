package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;

public final class Hz {
   private static final int COOLDOWN = 60;
   private static final Map<UUID, Long> LAST_SHOT = new HashMap<>();

   public static void hint(class_3222 player) {
      player.method_7353(class_2561.method_43471("bonfie.survival.rocket.hint"), false);
   }

   private Hz() {
   }

   public static void fire(class_3222 player) {
      if (Hy.hasAmulet(player)) {
         if (player.method_37908() instanceof class_3218 var1) {
            long var8 = var1.method_8510();
            Long var4 = LAST_SHOT.get(player.method_5667());
            if (var4 == null || var8 - var4 >= 60L) {
               LAST_SHOT.put(player.method_5667(), var8);
               class_243 var5 = player.method_33571();
               class_243 var6 = player.method_5828(1.0F);
               Ac var7 = new Ac(var1, player, null);
               var7.setDamage(40.0F);
               var7.method_5808(
                  var5.field_1352 + var6.field_1352,
                  var5.field_1351 - 0.2 + var6.field_1351,
                  var5.field_1350 + var6.field_1350,
                  player.method_36454(),
                  player.method_36455()
               );
               var7.method_18800(var6.field_1352 * 0.75, var6.field_1351 * 0.75, var6.field_1350 * 0.75);
               var1.method_8649(var7);
               var1.method_43128(
                  null, player.method_23317(), player.method_23318(), player.method_23321(), class_3417.field_14702, player.method_5634(), 1.0F, 1.1F
               );
            }
         }
      }
   }
}
