package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_4076;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.home.RoomStatus;

public final class BT {
   private static final int MIN_STOREY_FLOOR = 8;
   private final class_2338 max;
   private int[] floorCount;
   private BitSet doorish;
   private BitSet visited;
   private static final int MAX_STOREYS = 10;
   private final List<int[]> storeys;
   private BR phase = BR.PREPARE;
   private int yHi;
   private static final int GROUND_BAND = 4;
   private int fillCursor;
   private final class_2338 min;
   private static final int[][] NEIGHBOURS = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
   private int yardLevel;
   private final List<BH> floors;
   private final List<BS> regions;
   private final class_3218 world;
   private static final int MAX_ROOM_CELLS = 16384;
   private BitSet threshold;
   public static final int BAND_BELOW = 32;
   private int storeyCursor;
   private final class_2338 confirmPoint;
   private int yLo;
   public static final int BAND_ABOVE = 48;
   private int width;
   private String summary;
   private static final int[][] FLAT_NEIGHBOURS = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private int sampleCursor;
   private int height;
   private static final int MIN_STOREY_GAP = 3;
   private final List<BM> rooms;
   private int depth;
   private BitSet passable;
   private int[] topSolid;
   private static final int MAX_OUTDOOR_SIDE = 64;

   private void fill(int budget) {
      int var2 = 0;

      while (this.storeyCursor < this.storeys.size() && var2 < budget) {
         int var3 = this.bandEnd(this.storeyCursor);

         while (this.fillCursor < var3 && var2 < budget) {
            int var4 = this.fillCursor++;
            if (this.passable.get(var4) && !this.threshold.get(var4) && !this.visited.get(var4)) {
               var2 += this.flood(var4, this.storeys.get(this.storeyCursor));
            }
         }

         if (this.fillCursor < var3) {
            return;
         }

         this.storeyCursor++;
         if (this.storeyCursor < this.storeys.size()) {
            this.fillCursor = this.bandStart(this.storeyCursor);
         }
      }

      if (this.storeyCursor >= this.storeys.size()) {
         this.classify();
         this.phase = BR.DONE;
      }
   }

   private BM buildOutdoor(BS region) {
      int var2 = Math.min(64, region.maxX - region.minX + 1);
      int var3 = Math.min(64, region.maxZ - region.minZ + 1);
      if (var2 >= 3 && var3 >= 3) {
         int var4 = (int)(region.sumX / Math.max(1, region.cells));
         int var5 = (int)(region.sumZ / Math.max(1, region.cells));
         int var6 = Math.max(this.min.method_10263(), Math.min(this.max.method_10263() - var2 + 1, var4 - var2 / 2));
         int var7 = Math.max(this.min.method_10260(), Math.min(this.max.method_10260() - var3 + 1, var5 - var3 / 2));
         BQ var8 = this.growthUnder(region);
         if (var8 == BQ.NONE) {
            return null;
         } else {
            BM var9 = this.build(region, "", RoomStatus.UNSET, var6, var7, var2, var3, region.minY, region.minY + 4 - 1);
            if (var9.area() < 9) {
               return null;
            } else {
               this.yardLevel = region.minY;
               if (var8 == BQ.PLANTS) {
                  var9.setStatus(RoomStatus.GARDEN);
               }

               return var9;
            }
         }
      } else {
         return null;
      }
   }

   public boolean isDone() {
      return this.phase == BR.DONE;
   }

   private boolean solidAt(int x, int y, int z) {
      return !this.inside(x, y, z) ? true : !this.passable.get(this.index(x, y, z));
   }

   private void classify() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;

      for (BS var4 : this.regions) {
         List var5 = this.splitByLayout(var4);
         if (var5.size() > 1) {
            var2 += var5.size();
         }

         var1.addAll(var5);
      }

      this.regions.clear();
      this.regions.addAll(var1);
      ArrayList var14 = new ArrayList();
      int var15 = 0;
      int var16 = 0;
      int var6 = 0;
      int var7 = 0;
      HashSet var8 = new HashSet();

      for (BS var10 : this.regions) {
         if (var10.cells != 0) {
            if (!isIndoors(var10)) {
               var7++;
            } else {
               int var11 = var10.maxX - var10.minX + 1;
               int var12 = var10.maxZ - var10.minZ + 1;
               int var13 = var10.maxY - var10.minY + 1;
               if (var11 < 3 || var12 < 3 || var13 < 2) {
                  var15++;
               } else if (var11 > 32 || var12 > 32 || var13 > 16) {
                  var16++;
               } else if (!var10.hasEntrance && !this.looksBuilt(var10)) {
                  var6++;
               } else {
                  var14.add(this.build(var10, "", RoomStatus.UNSET, var10.minX, var10.minZ, var11, var12, var10.minY, var10.maxY));
                  var8.add(var10.storey);
               }
            }
         }
      }

      BS var17 = this.pickYard(var8);
      String var18 = "no outdoor regions";
      if (var17 != null) {
         BM var19 = this.buildOutdoor(var17);
         if (var19 != null) {
            var14.add(var19);
            var18 = String.format("yard %dx%d, footprint %d", var19.width(), var19.depth(), var19.area());
         } else {
            var18 = String.format(
               "yard dropped (cells %d, floors %d, growth %s, box %dx%d, y %d)",
               var17.cells,
               var17.floorCells.size(),
               this.growthUnder(var17),
               var17.maxX - var17.minX + 1,
               var17.maxZ - var17.minZ + 1,
               var17.minY
            );
         }
      }

      StringBuilder var20 = new StringBuilder();

      for (int[] var22 : this.storeys) {
         if (var20.length() > 0) {
            var20.append(',');
         }

         var20.append(var22[0]).append('-').append(var22[1]);
      }

      this.summary = String.format(
         "band y %d..%d, storeys [%s], entrance level %s, regions %d (layout parts %d): rooms %d, too small %d, too big %d, sealed natural %d, outdoor %d; %s",
         this.yLo,
         this.yHi,
         var20,
         this.yardLevel == Integer.MIN_VALUE ? "?" : this.yardLevel,
         this.regions.size(),
         var2,
         var14.size(),
         var15,
         var16,
         var6,
         var7,
         var18
      );
      this.assignFloors(var14);
      this.rooms.clear();
      this.rooms.addAll(var14);
   }

   private boolean inside(int x, int y, int z) {
      return x >= this.min.method_10263()
         && x <= this.max.method_10263()
         && z >= this.min.method_10260()
         && z <= this.max.method_10260()
         && y >= this.yLo
         && y <= this.yHi;
   }

   private BQ growthUnder(BS region) {
      class_2339 var2 = new class_2339();
      boolean var3 = false;
      int var4 = 0;

      for (int var6 : region.floorCells) {
         if (var4++ <= 4096) {
            int var7 = var6 % this.width;
            int var8 = var6 / this.width;
            int var9 = var8 % this.depth;
            int var10 = var8 / this.depth;
            if (this.yLo + var10 > region.minY + 4 - 1) {
               continue;
            }

            var2.method_10103(this.min.method_10263() + var7, this.yLo + var10 - 1, this.min.method_10260() + var9);
            class_2680 var11 = this.world.method_8320(var2);
            if (var11.method_27852(class_2246.field_10362) || var11.method_26164(class_3481.field_29822) && !var11.method_27852(class_2246.field_10194)) {
               var2.method_10103(this.min.method_10263() + var7, this.yLo + var10, this.min.method_10260() + var9);
               class_2680 var12 = this.world.method_8320(var2);
               if (var12.method_26164(class_3481.field_20341)
                  || var12.method_26164(class_3481.field_20339)
                  || var12.method_26164(class_3481.field_15462)
                  || var12.method_27852(class_2246.field_10479)
                  || var12.method_27852(class_2246.field_10214)) {
                  return BQ.PLANTS;
               }

               if (var11.method_27852(class_2246.field_10362)) {
                  return BQ.PLANTS;
               }
            }

            if (!var11.method_26164(class_3481.field_15503) && !var11.method_26164(class_3481.field_15475)) {
               if (var11.method_27852(class_2246.field_10194)
                  || var11.method_26164(class_3481.field_15469)
                  || var11.method_26164(class_3481.field_15459)
                  || var11.method_26164(class_3481.field_15471)) {
                  var3 = true;
               }
               continue;
            }

            return BQ.PLANTS;
         }
         break;
      }

      return var3 ? BQ.DECOR : BQ.NONE;
   }

   public boolean step(int budget) {
      switch (this.phase) {
         case PREPARE:
            this.prepare();
            break;
         case SAMPLE:
            this.sample(budget);
            break;
         case FILL:
            this.fill(budget);
         case DONE:
      }

      return this.phase == BR.DONE;
   }

   private static boolean isNatural(class_2680 state) {
      return state.method_26164(class_3481.field_25806)
         || state.method_26164(class_3481.field_25807)
         || state.method_26164(class_3481.field_29822)
         || state.method_26164(class_3481.field_15466)
         || state.method_26164(class_3481.field_15503)
         || state.method_26164(class_3481.field_29823)
         || state.method_26164(class_3481.field_15467)
         || state.method_27852(class_2246.field_10255)
         || state.method_27852(class_2246.field_10460);
   }

   private void markThresholds() {
      for (int var1 = this.yLo; var1 <= this.yHi; var1++) {
         for (int var2 = this.min.method_10260(); var2 <= this.max.method_10260(); var2++) {
            for (int var3 = this.min.method_10263(); var3 <= this.max.method_10263(); var3++) {
               int var4 = this.index(var3, var1, var2);
               if (this.passable.get(var4)) {
                  boolean var5 = this.solidAt(var3 - 1, var1, var2) && this.solidAt(var3 + 1, var1, var2);
                  boolean var6 = this.solidAt(var3, var1, var2 - 1) && this.solidAt(var3, var1, var2 + 1);
                  if (var5 || var6) {
                     this.threshold.set(var4);
                  }
               }
            }
         }
      }
   }

   public List<BM> rooms() {
      return this.rooms;
   }

   private static boolean linked(int a, int b) {
      return a != Integer.MAX_VALUE && b != Integer.MAX_VALUE && Math.abs(a - b) <= 1;
   }

   private static int[][] partBoxes(int[] label, int rw, int rd, int parts) {
      int[][] var4 = new int[parts][];

      for (int var5 = 0; var5 < parts; var5++) {
         var4[var5] = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 0};
      }

      for (int var9 = 0; var9 < label.length; var9++) {
         int var6 = label[var9];
         if (var6 >= 0) {
            int var7 = var9 % rw;
            int var8 = var9 / rw;
            var4[var6][0] = Math.min(var4[var6][0], var7);
            var4[var6][1] = Math.min(var4[var6][1], var8);
            var4[var6][2] = Math.max(var4[var6][2], var7);
            var4[var6][3] = Math.max(var4[var6][3], var8);
            var4[var6][4]++;
         }
      }

      return var4;
   }

   private int bandEnd(int storey) {
      return (this.storeys.get(storey)[1] - this.yLo + 1) * this.depth * this.width;
   }

   private static boolean isIndoors(BS region) {
      return region.covered && !region.touchesEdge;
   }

   private void addFloorCell(BS part, int idx, int x, int y, int z, int column, int ceilingCap) {
      part.cells++;
      part.floorCells.add(idx);
      part.minX = Math.min(part.minX, x);
      part.maxX = Math.max(part.maxX, x);
      part.minZ = Math.min(part.minZ, z);
      part.maxZ = Math.max(part.maxZ, z);
      part.minY = Math.min(part.minY, y);
      part.sumX += x;
      part.sumZ += z;
      if (x == this.min.method_10263() || x == this.max.method_10263() || z == this.min.method_10260() || z == this.max.method_10260()) {
         part.touchesEdge = true;
      }

      int var8 = y;

      while (var8 + 1 <= ceilingCap && this.passable.get(this.index(x, var8 + 1, z))) {
         var8++;
      }

      part.maxY = Math.max(part.maxY, var8);
      boolean var9 = var8 + 1 <= ceilingCap || this.topSolid[column] > var8;
      if (!var9) {
         part.covered = false;
      }
   }

   private void prepare() {
      int var1 = Math.max(this.world.method_31607(), this.confirmPoint.method_10264() - 32);
      int var2 = Math.min(this.world.method_31600() - 1, this.confirmPoint.method_10264() + 48);
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MIN_VALUE;

      for (int var5 = this.min.method_10263() >> 4; var5 <= this.max.method_10263() >> 4; var5++) {
         for (int var6 = this.min.method_10260() >> 4; var6 <= this.max.method_10260() >> 4; var6++) {
            class_2818 var7 = this.world.method_8497(var5, var6);
            class_2826[] var8 = var7.method_12006();

            for (int var9 = 0; var9 < var8.length; var9++) {
               class_2826 var10 = var8[var9];
               if (var10 != null && !var10.method_38292()) {
                  int var11 = class_4076.method_18688(var7.method_31604(var9));
                  if (var11 + 15 >= var1 && var11 <= var2) {
                     var3 = Math.min(var3, var11);
                     var4 = Math.max(var4, var11 + 15);
                  }
               }
            }
         }
      }

      if (var3 > var4) {
         this.phase = BR.DONE;
      } else {
         this.yLo = Math.max(var1, var3);
         this.yHi = Math.min(var2, var4 + 1);
         this.width = this.max.method_10263() - this.min.method_10263() + 1;
         this.depth = this.max.method_10260() - this.min.method_10260() + 1;
         this.height = this.yHi - this.yLo + 1;
         this.passable = new BitSet(this.width * this.depth * this.height);
         this.threshold = new BitSet(this.width * this.depth * this.height);
         this.doorish = new BitSet(this.width * this.depth * this.height);
         this.visited = new BitSet(this.width * this.depth * this.height);
         this.topSolid = new int[this.width * this.depth];
         Arrays.fill(this.topSolid, Integer.MIN_VALUE);
         this.floorCount = new int[this.height];
         this.phase = BR.SAMPLE;
      }
   }

   private boolean looksBuilt(BS region) {
      class_2339 var2 = new class_2339();
      int var3 = 0;
      int var4 = 0;

      for (int var6 : region.floorCells) {
         if (var4 >= 256) {
            break;
         }

         int var7 = var6 % this.width;
         int var8 = var6 / this.width;
         int var9 = var8 % this.depth;
         int var10 = var8 / this.depth;
         var2.method_10103(this.min.method_10263() + var7, this.yLo + var10 - 1, this.min.method_10260() + var9);
         class_2680 var11 = this.world.method_8320(var2);
         if (!var11.method_26215()) {
            var4++;
            if (!isNatural(var11)) {
               var3++;
            }
         }

         var2.method_10103(this.min.method_10263() + var7, region.maxY + 1, this.min.method_10260() + var9);
         class_2680 var12 = this.world.method_8320(var2);
         if (!var12.method_26215()) {
            var4++;
            if (!isNatural(var12)) {
               var3++;
            }
         }
      }

      return var4 > 0 && var3 * 2 >= var4;
   }

   private static int[] grow(int[] level, int[] seed, int rw, int rd) {
      int[] var4 = (int[])seed.clone();

      for (int var5 = 0; var5 < 2; var5++) {
         ArrayDeque var6 = new ArrayDeque();

         for (int var7 = 0; var7 < var4.length; var7++) {
            if (var4[var7] >= 0) {
               var6.add(var7);
            }
         }

         while (!var6.isEmpty()) {
            int var15 = (Integer)var6.poll();

            for (int[] var11 : FLAT_NEIGHBOURS) {
               int var12 = var15 % rw + var11[0];
               int var13 = var15 / rw + var11[1];
               if (var12 >= 0 && var13 >= 0 && var12 < rw && var13 < rd) {
                  int var14 = var13 * rw + var12;
                  if (var4[var14] < 0 && level[var14] != Integer.MAX_VALUE && (var5 != 0 || linked(level[var15], level[var14]))) {
                     var4[var14] = var4[var15];
                     var6.add(var14);
                  }
               }
            }
         }
      }

      return var4;
   }

   public List<BH> floors() {
      return this.floors;
   }

   private BS pickYard(Set<Integer> storeysWithRooms) {
      BS var2 = null;
      boolean var3 = false;

      for (BS var5 : this.regions) {
         if (var5.cells != 0 && !isIndoors(var5)) {
            boolean var6 = storeysWithRooms.contains(var5.storey);
            if (var2 == null || var6 && !var3 || var6 == var3 && var5.floorCells.size() > var2.floorCells.size()) {
               var2 = var5;
               var3 = var6;
            }
         }
      }

      return var2;
   }

   private static boolean isDoorish(class_2680 state) {
      class_2248 var1 = state.method_26204();
      return var1 instanceof class_2323 || var1 instanceof class_2533 || var1 instanceof class_2349;
   }

   private BM build(BS region, String name, RoomStatus status, int boxX, int boxZ, int w, int d, int yLow, int yHigh) {
      byte[] var10 = new byte[(w * d + 7) / 8];
      int var11 = 0;

      for (int var13 : region.floorCells) {
         int var14 = var13 % this.width;
         int var15 = var13 / this.width;
         int var16 = var15 % this.depth;
         int var17 = this.yLo + var15 / this.depth;
         if (var17 >= yLow && var17 <= yHigh) {
            int var18 = this.min.method_10263() + var14;
            int var19 = this.min.method_10260() + var16;
            int var20 = var18 - boxX;
            int var21 = var19 - boxZ;
            if (var20 >= 0 && var21 >= 0 && var20 < w && var21 < d) {
               int var22 = var21 * w + var20;
               if ((var10[var22 >> 3] & 1 << (var22 & 7)) == 0) {
                  var10[var22 >> 3] = (byte)(var10[var22 >> 3] | (byte)(1 << (var22 & 7)));
                  var11++;
               }
            }
         }
      }

      class_2338 var23 = new class_2338(boxX, yLow, boxZ);
      class_2338 var24 = new class_2338(boxX + w - 1, yHigh, boxZ + d - 1);
      class_2338 var25 = this.centreOf(var10, var23, w, d, yLow);
      return new BM(0, name, status, 0, var23, var24, var25, var10, Math.max(1, var11));
   }

   private int columns() {
      return this.width * this.depth;
   }

   private int flood(int start, int[] band) {
      BS var3 = new BS();
      var3.storey = band[0];
      ArrayDeque var4 = new ArrayDeque();
      var4.add(start);
      this.visited.set(start);
      int var5 = 0;

      while (!var4.isEmpty() && var3.cells <= 16384) {
         int var6 = (Integer)var4.poll();
         var5++;
         int var7 = var6 % this.width;
         int var8 = var6 / this.width;
         int var9 = var8 % this.depth;
         int var10 = var8 / this.depth;
         int var11 = this.min.method_10263() + var7;
         int var12 = this.yLo + var10;
         int var13 = this.min.method_10260() + var9;
         var3.cells++;
         var3.minX = Math.min(var3.minX, var11);
         var3.maxX = Math.max(var3.maxX, var11);
         var3.minY = Math.min(var3.minY, var12);
         var3.maxY = Math.max(var3.maxY, var12);
         var3.minZ = Math.min(var3.minZ, var13);
         var3.maxZ = Math.max(var3.maxZ, var13);
         var3.sumX += var11;
         var3.sumZ += var13;
         if (var11 == this.min.method_10263() || var11 == this.max.method_10263() || var13 == this.min.method_10260() || var13 == this.max.method_10260()) {
            var3.touchesEdge = true;
         }

         int var14 = this.topSolid[var9 * this.width + var7];
         if (var14 == Integer.MIN_VALUE || var14 <= var12) {
            var3.covered = false;
         }

         if (this.inside(var11, var12 - 1, var13) && !this.passable.get(this.index(var11, var12 - 1, var13))) {
            var3.floorCells.add(var6);
         }

         for (int[] var18 : NEIGHBOURS) {
            int var19 = var11 + var18[0];
            int var20 = var12 + var18[1];
            int var21 = var13 + var18[2];
            if (var20 >= band[0] && var20 <= band[1] && this.inside(var19, var20, var21)) {
               int var22 = this.index(var19, var20, var21);
               if (!this.passable.get(var22)) {
                  if (this.doorish.get(var22)) {
                     var3.hasEntrance = true;
                  }
               } else if (this.threshold.get(var22)) {
                  var3.hasEntrance = true;
               } else if (!this.visited.get(var22)) {
                  this.visited.set(var22);
                  var4.add(var22);
               }
            }
         }
      }

      this.regions.add(var3);
      return var5;
   }

   private int index(int x, int y, int z) {
      return ((y - this.yLo) * this.depth + (z - this.min.method_10260())) * this.width + (x - this.min.method_10263());
   }

   public float progress() {
      return switch (this.phase) {
         case PREPARE -> 0.0F;
         case SAMPLE -> 0.05F + 0.6F * (this.width * this.depth == 0 ? 0.0F : (float)this.sampleCursor / (this.width * this.depth));
         case FILL -> 0.65F + 0.3F * (this.storeys.isEmpty() ? 0.0F : (float)this.storeyCursor / this.storeys.size());
         case DONE -> 1.0F;
      };
   }

   public BT(class_3218 world, class_2338 a, class_2338 b, class_2338 confirmPoint) {
      this.storeys = new ArrayList<>();
      this.yardLevel = Integer.MIN_VALUE;
      this.regions = new ArrayList<>();
      this.rooms = new ArrayList<>();
      this.floors = new ArrayList<>();
      this.summary = "";
      this.world = worldx;
      this.min = new class_2338(
         Math.min(a.method_10263(), b.method_10263()), Math.min(a.method_10264(), b.method_10264()), Math.min(a.method_10260(), b.method_10260())
      );
      this.max = new class_2338(
         Math.max(a.method_10263(), b.method_10263()), Math.max(a.method_10264(), b.method_10264()), Math.max(a.method_10260(), b.method_10260())
      );
      this.confirmPoint = confirmPointx.method_10062();
   }

   private void findStoreys() {
      int[] var1 = this.floorCount;
      ArrayList var2 = new ArrayList();
      int var3 = -1;

      for (int var4 = 0; var4 < this.height; var4++) {
         if (var1[var4] >= 8) {
            if (var3 < 0 || this.yLo + var4 - (this.yLo + var3) >= 3) {
               var3 = var4;
               var2.add(this.yLo + var4);
            } else if (var1[var4] > var1[var3]) {
               var3 = var4;
               var2.set(var2.size() - 1, this.yLo + var4);
            }
         }
      }

      this.storeys.clear();
      if (var2.isEmpty()) {
         this.storeys.add(new int[]{this.yLo, this.yHi});
      } else {
         for (int var7 = 0; var7 < var2.size() && this.storeys.size() < 10; var7++) {
            int var5 = (Integer)var2.get(var7);
            int var6 = var7 + 1 < var2.size() ? (Integer)var2.get(var7 + 1) - 1 : this.yHi;
            this.storeys.add(new int[]{var5, Math.min(var6, var5 + 16 - 1)});
         }
      }

      this.storeyCursor = 0;
      this.fillCursor = this.bandStart(0);
   }

   private int bandStart(int storey) {
      return (this.storeys.get(storey)[0] - this.yLo) * this.depth * this.width;
   }

   public String summary() {
      return this.summary;
   }

   private List<BS> splitByLayout(BS region) {
      byte var2 = 9;
      if (region.cells != 0 && region.floorCells.size() >= 2 * var2) {
         int var3 = region.minX;
         int var4 = region.minZ;
         int var5 = region.maxX - var3 + 1;
         int var6 = region.maxZ - var4 + 1;
         int[] var7 = new int[var5 * var6];
         Arrays.fill(var7, Integer.MAX_VALUE);

         for (int var9 : region.floorCells) {
            int var10 = this.min.method_10263() + var9 % this.width;
            int var11 = var9 / this.width;
            int var12 = this.min.method_10260() + var11 % this.depth;
            int var13 = this.yLo + var11 / this.depth;
            int var14 = (var12 - var4) * var5 + (var10 - var3);
            var7[var14] = Math.min(var7[var14], var13);
         }

         int[] var26 = new int[var5 * var6];
         Arrays.fill(var26, -1);
         boolean[] var27 = new boolean[var5 * var6];

         for (int var28 = 0; var28 < var6; var28++) {
            for (int var30 = 0; var30 < var5; var30++) {
               int var32 = var28 * var5 + var30;
               if (var7[var32] != Integer.MAX_VALUE) {
                  boolean var35 = true;

                  for (int var38 = -1; var38 <= 1 && var35; var38++) {
                     for (int var15 = -1; var15 <= 1 && var35; var15++) {
                        int var16 = var30 + var15;
                        int var17 = var28 + var38;
                        if (var16 < 0 || var17 < 0 || var16 >= var5 || var17 >= var6 || !linked(var7[var32], var7[var17 * var5 + var16])) {
                           var35 = false;
                        }
                     }
                  }

                  var27[var32] = var35;
               }
            }
         }

         int var29 = 0;
         ArrayDeque var31 = new ArrayDeque();

         for (int var33 = 0; var33 < var27.length; var33++) {
            if (var27[var33] && var26[var33] < 0) {
               var26[var33] = var29;
               var31.add(var33);

               while (!var31.isEmpty()) {
                  int var36 = (Integer)var31.poll();

                  for (int[] var47 : FLAT_NEIGHBOURS) {
                     int var18 = var36 % var5 + var47[0];
                     int var19 = var36 / var5 + var47[1];
                     if (var18 >= 0 && var19 >= 0 && var18 < var5 && var19 < var6) {
                        int var20 = var19 * var5 + var18;
                        if (var27[var20] && var26[var20] < 0 && linked(var7[var36], var7[var20])) {
                           var26[var20] = var29;
                           var31.add(var20);
                        }
                     }
                  }
               }

               var29++;
            }
         }

         if (var29 < 2) {
            return List.of(region);
         } else {
            int[] var34 = grow(var7, var26, var5, var6);
            int[][] var37 = partBoxes(var34, var5, var6, var29);
            int var40 = 0;
            int[] var42 = new int[var29];

            for (int var44 = 0; var44 < var29; var44++) {
               boolean var48 = var37[var44][4] >= var2 && var37[var44][2] - var37[var44][0] + 1 >= 3 && var37[var44][3] - var37[var44][1] + 1 >= 3;
               var42[var44] = var48 ? var40++ : -1;
            }

            if (var40 < 2) {
               return List.of(region);
            } else {
               if (var40 < var29) {
                  for (int var45 = 0; var45 < var26.length; var45++) {
                     if (var26[var45] >= 0) {
                        var26[var45] = var42[var26[var45]];
                     }
                  }

                  var34 = grow(var7, var26, var5, var6);
               }

               ArrayList var46 = new ArrayList();

               for (int var49 = 0; var49 < var40; var49++) {
                  BS var52 = new BS();
                  var52.storey = region.storey;
                  var52.hasEntrance = region.hasEntrance;
                  var46.add(var52);
               }

               for (int var53 : region.floorCells) {
                  int var55 = var53 % this.width;
                  int var57 = var53 / this.width;
                  int var21 = var57 % this.depth;
                  int var22 = this.min.method_10263() + var55;
                  int var23 = this.min.method_10260() + var21;
                  int var24 = this.yLo + var57 / this.depth;
                  int var25 = var34[(var23 - var4) * var5 + (var22 - var3)];
                  if (var25 >= 0) {
                     this.addFloorCell((BS)var46.get(var25), var53, var22, var24, var23, var21 * this.width + var55, region.maxY);
                  }
               }

               if (isIndoors(region)) {
                  return var46;
               } else {
                  ArrayList var51 = new ArrayList();
                  BitSet var54 = new BitSet();

                  for (BS var58 : var46) {
                     int var59 = var58.maxX - var58.minX + 1;
                     int var60 = var58.maxZ - var58.minZ + 1;
                     int var61 = var58.maxY - var58.minY + 1;
                     if (isIndoors(var58) && var61 >= 2 && var59 <= 32 && var60 <= 32 && this.looksBuilt(var58)) {
                        var58.hasEntrance = true;
                        var51.add(var58);

                        for (int var63 : var58.floorCells) {
                           var54.set(var63);
                        }
                     }
                  }

                  if (var51.isEmpty()) {
                     return List.of(region);
                  } else {
                     region.floorCells.removeIf(var54::get);
                     var51.add(0, region);
                     return var51;
                  }
               }
            }
         }
      } else {
         return List.of(region);
      }
   }

   private void assignFloors(List<BM> found) {
      if (!found.isEmpty()) {
         ArrayList var2 = new ArrayList();

         for (BM var4 : found) {
            var2.add(var4.min().method_10264());
         }

         var2.sort(Integer::compareTo);
         ArrayList var14 = new ArrayList();
         int var15 = (Integer)var2.get(0);
         int var5 = var15;

         for (int var6 = 1; var6 < var2.size(); var6++) {
            int var7 = (Integer)var2.get(var6);
            if (var7 - var5 > 3) {
               var14.add(new int[]{var15, var5});
               var15 = var7;
            }

            var5 = var7;
         }

         var14.add(new int[]{var15, var5});
         int var16 = this.yardLevel != Integer.MIN_VALUE ? this.yardLevel : this.confirmPoint.method_10264();
         int var17 = 0;
         int var8 = Integer.MAX_VALUE;

         for (int var9 = 0; var9 < var14.size(); var9++) {
            int var10 = Math.min(Math.abs(((int[])var14.get(var9))[0] - var16), Math.abs(((int[])var14.get(var9))[1] - var16));
            if (var10 < var8) {
               var8 = var10;
               var17 = var9;
            }
         }

         this.floors.clear();

         for (int var18 = 0; var18 < var14.size(); var18++) {
            int[] var20 = (int[])var14.get(var18);
            int var11 = var20[1];

            for (BM var13 : found) {
               if (var13.min().method_10264() >= var20[0] && var13.min().method_10264() <= var20[1]) {
                  var11 = Math.max(var11, var13.max().method_10264());
               }
            }

            this.floors.add(new BH(var18 - var17, var20[0], var11));
         }

         for (BM var21 : found) {
            for (BH var23 : this.floors) {
               if (var21.min().method_10264() >= var23.yMin() && var21.min().method_10264() <= var23.yMax()) {
                  var21.setFloor(var23.index());
                  break;
               }
            }
         }
      }
   }

   private boolean isBarrier(class_2680 state, class_2338 pos) {
      if (state.method_26215()) {
         return false;
      } else if (isDoorish(state)) {
         return true;
      } else {
         return !state.method_26227().method_15769() ? true : !state.method_26220(this.world, pos).method_1110();
      }
   }

   private class_2338 centreOf(byte[] mask, class_2338 boxMin, int w, int d, int y) {
      double var6 = (w - 1) / 2.0;
      double var8 = (d - 1) / 2.0;
      int var10 = 0;
      int var11 = 0;
      double var12 = Double.MAX_VALUE;
      boolean var14 = false;

      for (int var15 = 0; var15 < d; var15++) {
         for (int var16 = 0; var16 < w; var16++) {
            int var17 = var15 * w + var16;
            if ((mask[var17 >> 3] & 1 << (var17 & 7)) != 0) {
               double var18 = (var16 - var6) * (var16 - var6) + (var15 - var8) * (var15 - var8);
               if (var18 < var12) {
                  var12 = var18;
                  var10 = var16;
                  var11 = var15;
                  var14 = true;
               }
            }
         }
      }

      return !var14 ? boxMin.method_10069(w / 2, 0, d / 2) : new class_2338(boxMin.method_10263() + var10, y, boxMin.method_10260() + var11);
   }

   private int cells() {
      return Math.max(1, this.width * this.depth * this.height);
   }

   private void sample(int budget) {
      class_2339 var2 = new class_2339();
      int var3 = 0;

      while (this.sampleCursor < this.columns() && var3 < budget) {
         int var4 = this.sampleCursor % this.width;
         int var5 = this.sampleCursor / this.width;
         int var6 = this.min.method_10263() + var4;
         int var7 = this.min.method_10260() + var5;
         int var8 = Integer.MIN_VALUE;
         int var9 = Integer.MIN_VALUE;

         for (int var10 = this.yHi; var10 >= this.yLo; var10--) {
            var2.method_10103(var6, var10, var7);
            class_2680 var11 = this.world.method_8320(var2);
            var3++;
            if (this.isBarrier(var11, var2)) {
               if (var8 == Integer.MIN_VALUE) {
                  var8 = var10;
               }

               if (isDoorish(var11)) {
                  this.doorish.set(this.index(var6, var10, var7));
               }

               if (var9 != Integer.MIN_VALUE) {
                  this.floorCount[var9 - this.yLo]++;
               }

               var9 = Integer.MIN_VALUE;
            } else {
               this.passable.set(this.index(var6, var10, var7));
               var9 = var10;
            }
         }

         this.topSolid[var5 * this.width + var4] = var8;
         this.sampleCursor++;
      }

      if (this.sampleCursor >= this.columns()) {
         this.markThresholds();
         this.findStoreys();
         this.phase = BR.FILL;
      }
   }
}
