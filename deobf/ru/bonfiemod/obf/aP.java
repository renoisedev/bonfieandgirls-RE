package ru.bonfiemod.obf;

import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_5819;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public class aP extends class_2248 {
   private static final class_265 X_SHAPE = class_2248.method_9541(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
   public static final class_2754<class_2351> AXIS = class_2741.field_12529;
   private static final class_265 Z_SHAPE = class_2248.method_9541(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);

   public aP(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(AXIS, class_2351.field_11048));
   }

   public void method_9496(class_2680 state, class_1937 world, class_2338 pos, class_5819 random) {
      if (random.method_43048(100) == 0) {
         world.method_8486(
            pos.method_10263() + 0.5,
            pos.method_10264() + 0.5,
            pos.method_10260() + 0.5,
            class_3417.field_14802,
            class_3419.field_15245,
            0.4F,
            random.method_43057() * 0.4F + 0.8F,
            false
         );
      }

      for (int var5 = 0; var5 < 3; var5++) {
         double var6 = pos.method_10263() + random.method_43058();
         double var8 = pos.method_10264() + random.method_43058();
         double var10 = pos.method_10260() + random.method_43058();
         world.method_8406(
            class_2398.field_11214,
            var6,
            var8,
            var10,
            (random.method_43057() - 0.5) * 0.5,
            (random.method_43057() - 0.5) * 0.5,
            (random.method_43057() - 0.5) * 0.5
         );
      }
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{AXIS});
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return state.method_11654(AXIS) == class_2351.field_11051 ? Z_SHAPE : X_SHAPE;
   }
}
