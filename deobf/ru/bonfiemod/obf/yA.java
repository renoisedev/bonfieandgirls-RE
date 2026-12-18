package ru.bonfiemod.obf;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2453;
import net.minecraft.class_2680;
import ru.bonfiemod.entity.BonfieMode;

public final class yA {
   private static final int LAMP_INTERVAL = 4;
   private final GirlEntity girl;
   private static final int FALL_DURATION = 60;
   private static final double FALL_RANGE_SQ = 1024.0;
   private static final int FALL_INTERVAL = 16;
   private static final int LAMP_RADIUS = 2;
   private final Set<class_2338> lit = new HashSet<>();
   private static final int BLINK_PERIOD = 8;

   private static void apply(class_1309 target) {
      target.method_6092(new class_1293(class_1294.field_5906, 60, 0, true, false, true));
   }

   private void tickSlowFall() {
      if (this.girl.hasEscortSlowFall()) {
         if (this.girl.getMode() == BonfieMode.FOLLOW || this.girl.getMode() == BonfieMode.RIDE || this.girl.hasRider()) {
            if (this.girl.field_6012 % 16 == 0) {
               apply(this.girl);
               class_1309 var1 = this.girl.method_35057();
               if (var1 != null && var1.method_5805() && var1.method_5858(this.girl) <= 1024.0) {
                  apply(var1);
               }
            }
         }
      }
   }

   public yA(GirlEntity girl) {
      this.girl = girlx;
   }

   private void tickLamps() {
      if (this.girl.field_6012 % 4 == 0) {
         class_1937 var1 = this.girl.method_37908();
         if (!LD.isInner(var1)) {
            boolean var2 = this.girl.field_6012 / 8 % 2 == 0;
            class_2338 var3 = this.girl.method_24515();
            HashSet var4 = new HashSet();

            for (int var5 = -2; var5 <= 2; var5++) {
               for (int var6 = -2; var6 <= 2; var6++) {
                  for (int var7 = -2; var7 <= 2; var7++) {
                     class_2338 var8 = var3.method_10069(var5, var6, var7);
                     class_2680 var9 = var1.method_8320(var8);
                     if (var9.method_27852(class_2246.field_10524) && !var1.method_49803(var8)) {
                        var4.add(var8.method_10062());
                        if ((Boolean)var9.method_11654(class_2453.field_11413) != var2) {
                           var1.method_8652(var8, (class_2680)var9.method_11657(class_2453.field_11413, var2), 2);
                        }

                        if (var2) {
                           this.lit.add(var8.method_10062());
                        }
                     }
                  }
               }
            }

            this.lit.removeIf(pos -> {
               if (var4.contains(pos)) {
                  return false;
               } else {
                  class_2680 var3x = var1.method_8320(pos);
                  if (var3x.method_27852(class_2246.field_10524) && (Boolean)var3x.method_11654(class_2453.field_11413) && !var1.method_49803(pos)) {
                     var1.method_8652(pos, (class_2680)var3x.method_11657(class_2453.field_11413, false), 2);
                  }

                  return true;
               }
            });
         }
      }
   }

   private boolean isGoldie() {
      return "goldie".equals(this.girl.girlAssetId());
   }

   public void tick() {
      if (!this.girl.method_37908().field_9236) {
         if (this.isGoldie()) {
            this.tickSlowFall();
            this.tickLamps();
         }
      }
   }

   public void release() {
      if (!this.lit.isEmpty()) {
         class_1937 var1 = this.girl.method_37908();

         for (class_2338 var3 : this.lit) {
            class_2680 var4 = var1.method_8320(var3);
            if (var4.method_27852(class_2246.field_10524) && (Boolean)var4.method_11654(class_2453.field_11413) && !var1.method_49803(var3)) {
               var1.method_8652(var3, (class_2680)var4.method_11657(class_2453.field_11413, false), 2);
            }
         }

         this.lit.clear();
      }
   }
}
