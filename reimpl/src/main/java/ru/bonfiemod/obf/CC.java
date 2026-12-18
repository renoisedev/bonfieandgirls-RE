package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_1792.class_1793;
import ru.bonfiemod.entity.software.GirlSoftware;

public final class CC extends class_1792 {
   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("bonfie.legendary.tooltip.software").method_27692(class_124.field_1065));
      tooltip.add(class_2561.method_43471("bonfie.legendary.tooltip.power").method_27692(class_124.field_1080));
      tooltip.add(class_2561.method_43471("bonfie.legendary.tooltip.inventory").method_27692(class_124.field_1080));
      tooltip.add(class_2561.method_43471("bonfie.legendary.tooltip.reset").method_27692(class_124.field_1061));
   }

   public CC(class_1793 settings) {
      super(settings);
   }

   public class_1269 method_7847(class_1799 stack, class_1657 player, class_1309 target, class_1268 hand) {
      if (target instanceof GirlEntity var5) {
         if (player.method_37908().field_9236) {
            return class_1269.field_5812;
         } else if (!var5.method_6171(player)) {
            player.method_7353(class_2561.method_43471("bonfie.legendary.owner_required"), true);
            return class_1269.field_5814;
         } else if (var5.getSoftware() != GirlSoftware.UPDATE_2) {
            player.method_7353(class_2561.method_43471("bonfie.legendary.software_required"), true);
            return class_1269.field_5814;
         } else if (!var5.installLegendaryUpgrade()) {
            player.method_7353(class_2561.method_43471("bonfie.legendary.already"), true);
            return class_1269.field_5814;
         } else {
            if (!player.method_31549().field_7477) {
               stack.method_7934(1);
            }

            player.method_7353(class_2561.method_43471("bonfie.legendary.installed"), true);
            if (player instanceof class_3222 var6) {
               b.legendaryInstalled(var6, var5);
               zQ.onLegendaryInstalled(var5, var6);
            }

            return class_1269.field_5812;
         }
      } else {
         return class_1269.field_5811;
      }
   }
}
