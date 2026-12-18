package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1814;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1792.class_1793;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class IN extends class_1792 {
   public IN() {
      super(new class_1793().method_7895(96).method_7894(class_1814.field_8903));
   }

   public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
      tooltip.add(class_2561.method_43471("item.bonfie.cloud_step_charm.use").method_27692(class_124.field_1076));
      tooltip.add(class_2561.method_43471("item.bonfie.cloud_step_charm.cooldown").method_27692(class_124.field_1080));
   }

   public boolean method_7878(class_1799 stack, class_1799 ingredient) {
      return ingredient.method_31574(VirtualFauna.ROSE_RABBIT_PELT) || super.method_7878(stack, ingredient);
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 player, class_1268 hand) {
      class_1799 var4 = player.method_5998(hand);
      if (!world.field_9236) {
         player.method_6092(new class_1293(class_1294.field_5906, 240, 0));
         player.method_6092(new class_1293(class_1294.field_5904, 240, 0));
         player.method_7357().method_7906(this, 600);
         var4.method_7956(1, player, p -> p.method_20236(hand));
         world.method_8396(null, player.method_24515(), class_3417.field_26980, class_3419.field_15248, 0.6F, 1.3F);
      }

      return class_1271.method_29237(var4, world.field_9236);
   }
}
