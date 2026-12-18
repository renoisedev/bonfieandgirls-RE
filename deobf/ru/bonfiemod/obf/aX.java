package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import ru.bonfiemod.block.CoolerPart;

public final class aX extends be {
   public static final class_2754<CoolerPart> PART = class_2754.method_11850("part", CoolerPart.class);
   private static boolean busy;

   private boolean complete(class_4538 world, class_2338 origin, class_2350 facing, class_2350 across, int size) {
      for (int var6 = 0; var6 < size; var6++) {
         for (int var7 = 0; var7 < size; var7++) {
            class_2338 var8 = origin.method_10079(across, var6).method_10079(class_2350.field_11036, var7);
            class_2680 var9 = world.method_8320(var8);
            if (!var9.method_27852(this) || var9.method_11654(field_11177) != facing) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean agreed(class_4538 world, class_2338 origin, class_2350 facing, int size) {
      class_2350 var5 = facing.method_10170();

      for (int var6 = 0; var6 < size; var6++) {
         for (int var7 = 0; var7 < size; var7++) {
            class_2338 var8 = origin.method_10079(var5, var6).method_10079(class_2350.field_11036, var7);
            class_2338 var9 = this.candidate(world, var8, facing, size);
            if (var9 == null || !var9.equals(origin)) {
               return false;
            }
         }
      }

      return true;
   }

   public void method_9536(class_2680 state, class_1937 world, class_2338 pos, class_2680 newState, boolean moved) {
      if (!state.method_27852(newState.method_26204())) {
         refreshAround(world, pos, (class_2350)state.method_11654(field_11177));
      }
   }

   private static int along(class_2338 pos, class_2338 origin, class_2350 direction) {
      return switch (direction) {
         case field_11034 -> pos.method_10263() - origin.method_10263();
         case field_11039 -> origin.method_10263() - pos.method_10263();
         case field_11035 -> pos.method_10260() - origin.method_10260();
         case field_11043 -> origin.method_10260() - pos.method_10260();
         case field_11036 -> pos.method_10264() - origin.method_10264();
         case field_11033 -> origin.method_10264() - pos.method_10264();
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public aX(class_2251 settings) {
      super(settings);
      this.method_9590((class_2680)this.method_9564().method_11657(PART, CoolerPart.SINGLE));
   }

   private Integer slot(class_4538 world, class_2338 pos, class_2350 facing, int size) {
      class_2338 var5 = this.candidate(world, pos, facing, size);
      if (var5 != null && this.agreed(world, var5, facing, size)) {
         class_2350 var6 = facing.method_10170();
         int var7 = along(pos, var5, var6);
         int var8 = along(pos, var5, class_2350.field_11036);
         return var8 * size + var7;
      } else {
         return null;
      }
   }

   private class_2338 candidate(class_4538 world, class_2338 pos, class_2350 facing, int size) {
      class_2350 var5 = facing.method_10170();
      class_2338 var6 = null;

      for (int var7 = 0; var7 < size; var7++) {
         for (int var8 = 0; var8 < size; var8++) {
            class_2338 var9 = pos.method_10079(var5, -var7).method_10079(class_2350.field_11036, -var8);
            if (this.complete(world, var9, facing, var5, size) && (var6 == null || compare(var9, var6) < 0)) {
               var6 = var9;
            }
         }
      }

      return var6;
   }

   private static int compare(class_2338 left, class_2338 right) {
      int var2 = Integer.compare(left.method_10263(), right.method_10263());
      if (var2 != 0) {
         return var2;
      } else {
         var2 = Integer.compare(left.method_10264(), right.method_10264());
         return var2 != 0 ? var2 : Integer.compare(left.method_10260(), right.method_10260());
      }
   }

   private static void refreshAround(class_1937 world, class_2338 pos, class_2350 facing) {
      if (!world.field_9236 && !busy) {
         busy = true;

         try {
            class_2350 var3 = facing.method_10170();

            for (int var4 = -2; var4 <= 2; var4++) {
               for (int var5 = -2; var5 <= 2; var5++) {
                  class_2338 var6 = pos.method_10079(var3, var4).method_10079(class_2350.field_11036, var5);
                  class_2680 var7 = world.method_8320(var6);
                  if (var7.method_26204() instanceof aX var8 && var7.method_11654(field_11177) == facing) {
                     class_2680 var13 = var8.resolve(world, var6, var7);
                     if (!var13.equals(var7)) {
                        world.method_8652(var6, var13, 2);
                     }
                  }
               }
            }
         } finally {
            busy = false;
         }
      }
   }

   private class_2680 resolve(class_4538 world, class_2338 pos, class_2680 state) {
      class_2350 var4 = (class_2350)state.method_11654(field_11177);
      Integer var5 = this.slot(world, pos, var4, 3);
      if (var5 != null) {
         return (class_2680)state.method_11657(PART, CoolerPart.huge(var5));
      } else {
         Integer var6 = this.slot(world, pos, var4, 2);
         return var6 != null ? (class_2680)state.method_11657(PART, CoolerPart.large(var6)) : (class_2680)state.method_11657(PART, CoolerPart.SINGLE);
      }
   }

   public void method_9615(class_2680 state, class_1937 world, class_2338 pos, class_2680 old, boolean notify) {
      if (!old.method_27852(state.method_26204())) {
         refreshAround(world, pos, (class_2350)state.method_11654(field_11177));
      }
   }

   public void method_9612(class_2680 state, class_1937 world, class_2338 pos, class_2248 source, class_2338 sourcePos, boolean notify) {
      refreshAround(world, pos, (class_2350)state.method_11654(field_11177));
   }

   @Override
   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      super.method_9515(builder);
      builder.method_11667(new class_2769[]{PART});
   }
}
