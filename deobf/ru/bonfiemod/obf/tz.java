package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2386;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_2338.class_2339;

public final class tz {
   private final LinkedHashMap<class_2338, Long> ice = new LinkedHashMap<>();
   private final GirlEntity girl;
   private static final int LEAD_STEP = 4;
   private static final int MELT_BUDGET = 64;
   public static final int LIFETIME = 400;
   private static final int LEAD_MIN = 5;
   private static final int LEAD_TICKS = 30;
   private long[] restored;
   private static final int SCAN_UP = 1;
   private static final int LEAD_MAX = 16;
   public static final int RADIUS = 5;
   private static final int MAX_ICE = 6000;
   private class_2338 lastScanPos = null;
   private static final int SCAN_DOWN = 3;
   private static final double KEEP_RADIUS_SQ = 9.0;

   public tz(GirlEntity girl) {
      this.restored = null;
      this.girl = girlx;
   }

   private void melt(class_3218 world, class_2338 pos) {
      if (world.method_22340(pos)) {
         if (world.method_8320(pos).method_27852(class_2246.field_10110)) {
            if (world.method_8597().comp_644()) {
               world.method_8650(pos, false);
            } else {
               world.method_8501(pos, class_2386.method_51170());
               world.method_8492(pos, class_2246.field_10382, pos);
            }
         }
      }
   }

   public void tick() {
      if (this.girl.method_37908() instanceof class_3218 var1) {
         if (this.restored != null) {
            long var17 = var1.method_8510() + 400L;

            for (long var7 : this.restored) {
               this.ice.put(class_2338.method_10092(var7), var17);
            }

            this.restored = null;
         }

         this.meltExpired(var1);
         if (this.girl.hasFrostWalk()) {
            class_2338 var18 = this.girl.method_24515();
            boolean var3 = !var18.equals(this.lastScanPos);
            if (this.girl.method_5799() || var3 || this.girl.field_6012 % 4 == 0) {
               this.lastScanPos = var18;
               long var19 = var1.method_8510();
               this.freezeCircle(var1, this.girl.method_23317(), this.girl.method_23321(), 5, var19);
               class_243 var20 = this.girl.method_18798();
               double var21 = Math.sqrt(var20.field_1352 * var20.field_1352 + var20.field_1350 * var20.field_1350);
               if (!(var21 <= 0.02)) {
                  double var9 = class_3532.method_15350(var21 * 30.0, 5.0, 16.0);
                  double var11 = var20.field_1352 / var21;
                  double var13 = var20.field_1350 / var21;

                  for (double var15 = 4.0; var15 <= var9 + 0.001; var15 += 4.0) {
                     this.freezeCircle(var1, this.girl.method_23317() + var11 * var15, this.girl.method_23321() + var13 * var15, 5, var19);
                  }
               }
            }
         }
      }
   }

   private void place(class_3218 world, class_2338 pos, long now) {
      class_2680 var5 = class_2246.field_10110.method_9564();
      if (var5.method_26184(world, pos)) {
         if (world.method_8628(var5, pos, class_3726.method_16194())) {
            class_2338 var6 = pos.method_10062();
            world.method_8501(var6, var5);
            world.method_39279(var6, class_2246.field_10110, class_3532.method_15395(this.girl.method_6051(), 60, 120));
            this.ice.put(var6, now + 400L);
         }
      }
   }

   public void writeNbt(class_2487 nbt) {
      int var2 = this.ice.size() + (this.restored == null ? 0 : this.restored.length);
      if (var2 != 0) {
         long[] var3 = new long[var2];
         int var4 = 0;

         for (class_2338 var6 : this.ice.keySet()) {
            var3[var4++] = var6.method_10063();
         }

         if (this.restored != null) {
            System.arraycopy(this.restored, 0, var3, var4, this.restored.length);
         }

         nbt.method_10564("BonfieFrostIce", var3);
      }
   }

   private void freezeColumn(class_3218 world, class_2339 probe, int x, int z, int baseY, long now) {
      for (int var8 = baseY + 1; var8 >= baseY - 3; var8--) {
         probe.method_10103(x, var8, z);
         if (world.method_8320(probe) == class_2386.method_51170()) {
            probe.method_10103(x, var8 + 1, z);
            if (world.method_8320(probe).method_26215()) {
               probe.method_10103(x, var8, z);
               this.place(world, probe, now);
               return;
            }
         }
      }
   }

   public int trackedCells() {
      return this.ice.size() + (this.restored == null ? 0 : this.restored.length);
   }

   private void meltExpired(class_3218 world) {
      if (!this.ice.isEmpty()) {
         long var2 = world.method_8510();
         boolean var4 = this.girl.hasFrostWalk();
         double var5 = this.girl.method_23317();
         double var7 = this.girl.method_23318();
         double var9 = this.girl.method_23321();
         ArrayList var11 = null;
         Iterator var12 = this.ice.entrySet().iterator();
         int var13 = 64;

         while (var12.hasNext() && var13 > 0) {
            Entry var14 = (Entry)var12.next();
            boolean var15 = this.ice.size() > 6000;
            if (!var15 && (Long)var14.getValue() > var2) {
               break;
            }

            class_2338 var16 = (class_2338)var14.getKey();
            var12.remove();
            var13--;
            if (var4 && !var15) {
               double var17 = var16.method_10263() + 0.5 - var5;
               double var19 = var16.method_10260() + 0.5 - var9;
               if (var17 * var17 + var19 * var19 <= 9.0 && var16.method_10264() <= var7 && var16.method_10264() >= var7 - 3.0) {
                  if (var11 == null) {
                     var11 = new ArrayList();
                  }

                  var11.add(var16);
                  continue;
               }
            }

            this.melt(world, var16);
         }

         if (var11 != null) {
            for (class_2338 var22 : var11) {
               this.ice.put(var22, var2 + 400L);
            }
         }
      }
   }

   public void readNbt(class_2487 nbt) {
      this.ice.clear();
      this.restored = nbt.method_10545("BonfieFrostIce") ? nbt.method_10565("BonfieFrostIce") : null;
   }

   private void freezeCircle(class_3218 world, double cx, double cz, int radius, long now) {
      int var9 = class_3532.method_15357(this.girl.method_23318());
      int var10 = class_3532.method_15357(cx - radius);
      int var11 = class_3532.method_15357(cx + radius);
      int var12 = class_3532.method_15357(cz - radius);
      int var13 = class_3532.method_15357(cz + radius);
      double var14 = (double)radius * radius;
      class_2339 var16 = new class_2339();

      for (int var17 = var10; var17 <= var11; var17++) {
         double var18 = var17 + 0.5 - cx;

         for (int var20 = var12; var20 <= var13; var20++) {
            double var21 = var20 + 0.5 - cz;
            if (!(var18 * var18 + var21 * var21 > var14)) {
               this.freezeColumn(world, var16, var17, var20, var9, now);
            }
         }
      }
   }

   public void forget() {
      this.ice.clear();
      this.restored = null;
   }
}
