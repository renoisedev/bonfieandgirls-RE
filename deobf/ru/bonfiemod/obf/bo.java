package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2237;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2464;
import net.minecraft.class_2470;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class bo extends class_2237 {
   private final String girlId;
   private static final class_265 SHAPE = class_2248.method_9541(5.0, 0.0, 5.0, 11.0, 10.0, 11.0);

   public String getGirlId() {
      return this.girlId;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{class_2741.field_12481});
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (!world.field_9236) {
         world.method_8396(
            null, pos, Hn.GIGGLE, class_3419.field_15245, 0.78F, Cv.voicePitchFor(this.girlId) * (0.97F + world.field_9229.method_43057() * 0.06F)
         );
      }

      return class_1269.field_5812;
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPE;
   }

   public bo(String girlId, class_2251 settings) {
      super(settings);
      this.girlId = girlIdx;
      this.method_9590((class_2680)((class_2680)this.method_9595().method_11664()).method_11657(class_2741.field_12481, class_2350.field_11035));
   }

   public class_2680 method_9569(class_2680 state, class_2415 mirror) {
      return state.method_26186(mirror.method_10345((class_2350)state.method_11654(class_2741.field_12481)));
   }

   public class_2680 method_9598(class_2680 state, class_2470 rotation) {
      return (class_2680)state.method_11657(class_2741.field_12481, rotation.method_10503((class_2350)state.method_11654(class_2741.field_12481)));
   }

   public class_2586 method_10123(class_2338 pos, class_2680 state) {
      return new bN(pos, state);
   }

   public class_2680 method_9605(class_1750 context) {
      return (class_2680)this.method_9564().method_11657(class_2741.field_12481, context.method_8042().method_10153());
   }

   public class_2464 method_9604(class_2680 state) {
      return class_2464.field_11455;
   }
}
