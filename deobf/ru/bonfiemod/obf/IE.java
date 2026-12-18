package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class IE extends class_2248 {
   public static final class_2758 PHASE = class_2758.method_11867("phase", 0, 10);
   private static final int REACH = 9;

   public void method_9496(class_2680 state, class_1937 world, class_2338 pos, class_5819 random) {
      double var5 = pos.method_10263() + 0.5;
      double var7 = pos.method_10260() + 0.5;

      for (int var9 = 0; var9 < 2; var9++) {
         world.method_8406(
            class_2398.field_11238,
            var5 + (random.method_43058() - 0.5) * 0.4,
            pos.method_10264() + 1.05,
            var7 + (random.method_43058() - 0.5) * 0.4,
            0.0,
            0.04,
            0.0
         );
      }

      if ((Integer)state.method_11654(PHASE) == 0 && random.method_43048(4) == 0) {
         world.method_8406(class_2398.field_11241, var5, pos.method_10264() + 1.6, var7, 0.0, 0.02, 0.0);
      }
   }

   public void method_9588(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
      int var5 = (Integer)state.method_11654(PHASE);
      if (var5 == 0) {
         world.method_8652(pos, (class_2680)state.method_11657(PHASE, 10), 2);
         world.method_8396(null, pos, class_3417.field_15161, class_3419.field_15245, 1.6F, 0.6F);
         world.method_8396(null, pos, class_3417.field_19198, class_3419.field_15245, 0.5F, 1.4F);
         erupt(world, pos, random, true);
         world.method_39279(pos, this, 4);
      } else {
         erupt(world, pos, random, false);
         int var6 = var5 - 1;
         world.method_8652(pos, (class_2680)state.method_11657(PHASE, var6), 2);
         world.method_39279(pos, this, var6 == 0 ? quiet(random) : 4);
      }
   }

   private static void erupt(class_3218 world, class_2338 pos, class_5819 random, boolean first) {
      double var4 = pos.method_10263() + 0.5;
      double var6 = pos.method_10260() + 0.5;

      for (int var8 = 1; var8 <= 9; var8++) {
         double var9 = pos.method_10264() + var8;
         world.method_14199(class_2398.field_11202, var4, var9, var6, 6, 0.18, 0.4, 0.18, 0.2);
         world.method_14199(class_2398.field_11238, var4, var9, var6, 2, 0.15, 0.3, 0.15, 0.05);
      }

      world.method_14199(class_2398.field_11204, var4, pos.method_10264() + 9, var6, first ? 14 : 4, 0.5, 0.3, 0.5, 0.03);
      world.method_14199(class_2398.field_18306, var4, pos.method_10264() + 9 - 1, var6, 10, 1.0, 0.4, 1.0, 0.0);
      class_238 var12 = new class_238(
         pos.method_10263() - 0.3, pos.method_10264() + 1, pos.method_10260() - 0.3, pos.method_10263() + 1.3, pos.method_10264() + 9, pos.method_10260() + 1.3
      );

      for (class_1297 var10 : world.method_8333(null, var12, e -> e instanceof class_1309)) {
         if (!(var10 instanceof class_1657 var11 && (var11.method_7325() || var11.method_31549().field_7479))) {
            var10.method_18800(var10.method_18798().field_1352 * 0.5, Math.max(var10.method_18798().field_1351, 1.25), var10.method_18798().field_1350 * 0.5);
            var10.field_6017 = 0.0F;
            var10.field_6037 = true;
            if (var10 instanceof class_3222 var14 && first) {
               Ix.geyser(var14);
            }

            if (var10 instanceof class_3222 var15) {
               b.virtualGeyser(var15);
            }
         }
      }
   }

   public IE(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(PHASE, 0));
   }

   public void method_9615(class_2680 state, class_1937 world, class_2338 pos, class_2680 oldState, boolean notify) {
      if (!world.field_9236 && !oldState.method_27852(this)) {
         world.method_39279(pos, this, quiet(world.method_8409()));
      }
   }

   public boolean method_9542(class_2680 state) {
      return true;
   }

   public void method_9514(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
      if (!world.method_14196().method_8674(pos, this)) {
         world.method_39279(pos, this, quiet(random));
      }
   }

   public static int quiet(class_5819 random) {
      return 160 + random.method_43048(120);
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{PHASE});
   }
}
