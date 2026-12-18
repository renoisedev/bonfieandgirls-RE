package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2394;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3621;
import net.minecraft.class_4538;
import net.minecraft.class_5819;

abstract class EI extends class_3621 {
   public void method_15776(class_1937 world, class_2338 pos, class_3610 state, class_5819 random) {
      if (state.method_15771() && random.method_43048(14) == 0 && world.method_22347(pos.method_10084())) {
         double var5 = pos.method_10264() + state.method_15763(world, pos);
         world.method_8406(
            EM.MUD_BUBBLE,
            pos.method_10263() + 0.2 + random.method_43058() * 0.6,
            var5 + 0.005,
            pos.method_10260() + 0.2 + random.method_43058() * 0.6,
            0.0,
            0.0,
            0.0
         );
      }
   }

   public class_2394 method_15787() {
      return null;
   }

   public class_3611 method_15751() {
      return EM.STILL;
   }

   public boolean method_15780(class_3611 other) {
      return EM.isMud(other);
   }

   public int method_15733(class_4538 world) {
      return 3;
   }

   private EI() {
   }

   public class_3611 method_15750() {
      return EM.FLOWING;
   }

   public class_1792 method_15774() {
      return EM.BUCKET;
   }

   public class_2680 method_15790(class_3610 state) {
      return (class_2680)EM.BLOCK.method_9564().method_11657(class_2404.field_11278, method_15741(state));
   }

   public int method_15789(class_4538 world) {
      return 15;
   }

   protected boolean method_15737(class_1937 world) {
      return false;
   }

   public int method_15739(class_4538 world) {
      return 2;
   }
}
