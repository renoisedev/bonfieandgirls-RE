package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3621;
import net.minecraft.class_5819;

abstract class EU extends class_3621 {
   final EP family;

   public class_1792 method_15774() {
      return this.family.bucket;
   }

   public boolean method_15780(class_3611 other) {
      return other == this.family.still || other == this.family.flowing;
   }

   EU(EP family) {
      this.family = familyx;
   }

   public class_3611 method_15751() {
      return this.family.still;
   }

   public void method_15776(class_1937 world, class_2338 pos, class_3610 state, class_5819 random) {
      if (this.family.hot() && random.method_43048(5) == 0) {
         double var5 = pos.method_10263() + random.method_43058();
         double var7 = pos.method_10260() + random.method_43058();
         double var9 = pos.method_10264() + state.method_15763(world, pos);
         world.method_8406(
            EV.SPRING_BUBBLE,
            var5,
            pos.method_10264() + random.method_43058() * Math.max(0.1, var9 - pos.method_10264() - 0.08),
            var7,
            (random.method_43058() - 0.5) * 0.008,
            0.025 + random.method_43058() * 0.015,
            0.0
         );
         if (world.method_22347(pos.method_10084())) {
            world.method_8406(EV.SPRING_STEAM, var5, var9 + 0.04, var7, (random.method_43058() - 0.5) * 0.008, 0.014 + random.method_43058() * 0.01, 0.0);
         }
      }
   }

   public class_2680 method_15790(class_3610 state) {
      return (class_2680)this.family.block.method_9564().method_11657(class_2404.field_11278, method_15741(state));
   }

   public class_3611 method_15750() {
      return this.family.flowing;
   }
}
