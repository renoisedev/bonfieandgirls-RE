package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_5819;

public final class JW {
   public static final int LAVA = 4;
   public static final int AZURE = 2;
   public final List<JN> fields;
   public JT river;
   public final List<JT> streams;
   public final List<JS> tombs;
   public static final int RAINBOW = 1;
   public final List<JS> statues;
   public final List<JQ> springs;
   public final List<JS> sacredTrees;
   public int lavaLevel;
   public final List<JS> citadels;
   public static final int FIELD_KINDS = 8;
   public static final int MUD = 5;
   public final List<JR> ravines;
   public final List<JS> ruins;
   public JP volcano;
   public final List<JP> massifs;
   public final List<JQ> muds = new ArrayList<>();
   private static final double POND_CALM = 10.0;
   public static final int HOT = 3;
   public final List<JO> geysers;
   public final List<JS> bearDens;
   public static final double CRATER = 0.24;
   public static final int VANILLA = 0;
   public final List<JS> camps;
   public JQ lake;
   public final List<JS> rockGardens = new ArrayList<>();
   public final List<JS> stoneCircles = new ArrayList<>();
   public final List<JV> waterfalls;
   public final List<JS> mines;
   private static final int EDGE = 185;
   public final List<JS> mangroves = new ArrayList<>();
   public final List<JS> palaces;
   public final List<JQ> ponds;
   public final List<JU> swamps;

   private boolean farFromSwamps(double x, double z, double d) {
      for (JU var8 : this.swamps) {
         if (Math.hypot(x - var8.x(), z - var8.z()) < d) {
            return false;
         }
      }

      return true;
   }

   public static double segmentDistance(double x, double z, double x0, double z0, double x1, double z1) {
      double var12 = x1 - x0;
      double var14 = z1 - z0;
      double var16 = var12 * var12 + var14 * var14;
      double var18 = var16 == 0.0 ? 0.0 : Math.max(0.0, Math.min(1.0, ((x - x0) * var12 + (z - z0) * var14) / var16));
      return Math.hypot(x - (x0 + var12 * var18), z - (z0 + var14 * var18));
   }

   private boolean farFromFields(double x, double z, double d) {
      for (JN var8 : this.fields) {
         if (Math.hypot(x - var8.x(), z - var8.z()) < d) {
            return false;
         }
      }

      return true;
   }

   private boolean clearOfWater(double x, double z, double margin) {
      for (JQ var8 : this.ponds) {
         if (Math.hypot(x - var8.x, z - var8.z) < var8.radius + margin) {
            return false;
         }
      }

      return this.lake == null || Math.hypot(x - this.lake.x, z - this.lake.z) >= this.lake.radius + margin;
   }

   JW(long seed, Kd terrain) {
      this.camps = new ArrayList<>();
      this.ruins = new ArrayList<>();
      this.statues = new ArrayList<>();
      this.citadels = new ArrayList<>();
      this.mines = new ArrayList<>();
      this.palaces = new ArrayList<>();
      this.tombs = new ArrayList<>();
      this.bearDens = new ArrayList<>();
      this.sacredTrees = new ArrayList<>();
      this.ponds = new ArrayList<>();
      this.springs = new ArrayList<>();
      this.waterfalls = new ArrayList<>();
      this.geysers = new ArrayList<>();
      this.streams = new ArrayList<>();
      this.fields = new ArrayList<>();
      this.swamps = new ArrayList<>();
      this.massifs = new ArrayList<>();
      this.ravines = new ArrayList<>();
      terrain.layout = this;
      class_5819 var4 = class_5819.method_43049(seed ^ 108517L);
      int var5 = 1 + var4.method_43048(2);

      for (int var6 = 0; var6 < 40 && this.massifs.size() < var5; var6++) {
         double var7 = rand(var4, 155.0);
         double var9 = rand(var4, 155.0);
         if (!(Math.hypot(var7, var9) < 110.0) && farFrom(this.massifs, var7, var9, 170.0)) {
            this.massifs.add(new JP(var7, var9, 46.0 + var4.method_43058() * 22.0, 34.0 + var4.method_43058() * 26.0));
         }
      }

      for (JP var28 : this.massifs) {
         if (this.volcano == null || var28.radius() * var28.height() > this.volcano.radius() * this.volcano.height()) {
            this.volcano = var28;
         }
      }

      if (var4.method_43057() < 0.55F) {
         for (int var26 = 0; var26 < 60 && this.lake == null; var26++) {
            double var29 = rand(var4, 145.0);
            double var32 = rand(var4, 145.0);
            double var11 = 20.0 + var4.method_43058() * 10.0;
            if (!(Math.hypot(var29, var32) < 70.0 + var11) && terrain.lowland(var29, var32, var11 + 12.0)) {
               this.lake = new JQ(var29, var32, var11, 4 + var4.method_43048(3), 1 + var4.method_43048(3), var4.method_43058() * 6.28);
            }
         }
      }

      int var27 = 3 + var4.method_43048(3);
      int[] var30 = new int[]{1, 2, 3};

      for (int var8 = 0; var8 < 400 && this.ponds.size() < var27; var8++) {
         double var33 = rand(var4, 185.0);
         double var37 = rand(var4, 185.0);
         double var13 = 6.5 + var4.method_43058() * 5.5;
         if (!(Math.hypot(var33, var37) < 42.0 + var13)
            && terrain.lowland(var33, var37, var13 + 8.0)
            && farFrom(this.ponds, var33, var37, 60.0)
            && (this.lake == null || !(Math.hypot(var33 - this.lake.x, var37 - this.lake.z) < this.lake.radius + var13 + 30.0))) {
            int var15 = var30[(this.ponds.size() + var4.method_43048(2)) % 3];
            this.ponds.add(new JQ(var33, var37, var13, 2 + var4.method_43048(3), var15, var4.method_43058() * 6.28));
         }
      }

      int var31 = 1 + var4.method_43048(2);

      for (int var34 = 0; var34 < 400 && this.swamps.size() < var31; var34++) {
         double var10 = rand(var4, 175.0);
         double var12 = rand(var4, 175.0);
         double var14 = var34 < 200 ? 20.0 + var4.method_43058() * 12.0 : 14.0 + var4.method_43058() * 8.0;
         if (!(Math.hypot(var10, var12) < 60.0 + var14)
            && terrain.lowland(var10, var12, var14 + 10.0)
            && this.clearOfWater(var10, var12, var14 + 16.0)
            && this.farFromSwamps(var10, var12, var14 + 60.0)) {
            this.swamps.add(new JU(var10, var12, var14));
         }
      }

      int var35 = 2 + var4.method_43048(3);
      ArrayList var36 = new ArrayList();

      for (int var38 = 0; var38 < 8; var38++) {
         var36.add(var38);
      }

      for (int var39 = var36.size() - 1; var39 > 0; var39--) {
         int var42 = var4.method_43048(var39 + 1);
         Integer var45 = (Integer)var36.get(var39);
         var36.set(var39, (Integer)var36.get(var42));
         var36.set(var42, var45);
      }

      var36.remove(Integer.valueOf(var4.method_43056() ? 0 : 1));
      var36.add(0, var36.contains(0) ? 1 : 0);

      for (int var40 = 0; var40 < 300 && this.fields.size() < var35; var40++) {
         double var43 = rand(var4, 185.0);
         double var47 = rand(var4, 185.0);
         double var16 = 9.0 + var4.method_43058() * 8.0;
         if (!(Math.hypot(var43, var47) < 34.0 + var16)
            && terrain.lowland(var43, var47, var16 + 4.0)
            && this.clearOfWater(var43, var47, var16 + 10.0)
            && this.farFromFields(var43, var47, var16 + 40.0)) {
            boolean var18 = false;

            for (JU var20 : this.swamps) {
               if (Math.hypot(var43 - var20.x, var47 - var20.z) < var20.radius + var16 + 10.0) {
                  var18 = true;
               }
            }

            if (!var18) {
               this.fields.add(new JN(var43, var47, var16, (Integer)var36.get(this.fields.size())));
            }
         }
      }

      int var41 = 1 + var4.method_43048(2);

      for (int var44 = 0; var44 < 200 && this.ravines.size() < var41; var44++) {
         double var46 = rand(var4, 165.0);
         double var48 = rand(var4, 165.0);
         double var17 = var4.method_43058() * Math.PI * 2.0;
         double var49 = 36.0 + var4.method_43058() * 34.0;
         double var21 = var46 + Math.cos(var17) * var49;
         double var23 = var48 + Math.sin(var17) * var49;
         if (!(Math.abs(var21) > 165.0)
            && !(Math.abs(var23) > 165.0)
            && !(segmentDistance(0.0, 0.0, var46, var48, var21, var23) < 50.0)
            && this.clearOfWater(var46, var48, 24.0)
            && this.clearOfWater(var21, var23, 24.0)
            && this.clearOfWater((var46 + var21) / 2.0, (var48 + var23) / 2.0, 24.0)) {
            this.ravines.add(new JR(var46, var48, var21, var23, 2.4 + var4.method_43058() * 2.2, 16 + var4.method_43048(10)));
         }
      }

      this.placeWaterfalls(terrain, var4);
   }

   public static double segmentT(double x, double z, double x0, double z0, double x1, double z1) {
      double var12 = x1 - x0;
      double var14 = z1 - z0;
      double var16 = var12 * var12 + var14 * var14;
      return var16 == 0.0 ? 0.0 : Math.max(0.0, Math.min(1.0, ((x - x0) * var12 + (z - z0) * var14) / var16));
   }

   private static double outside(JQ p, double x, double z) {
      return Math.hypot(x - p.x, z - p.z) - p.radiusAt(x - p.x, z - p.z);
   }

   private boolean openGround(Kd terrain, double x, double z, double r, double margin) {
      if (!terrain.lowland(x, z, r + 4.0)) {
         return false;
      } else if (this.clearOfWater(x, z, r + margin) && this.farFromFields(x, z, r + margin) && this.farFromSwamps(x, z, r + 30.0)) {
         for (JQ var11 : this.springs) {
            if (Math.hypot(x - var11.x, z - var11.z) < var11.radius + r + margin) {
               return false;
            }
         }

         if (this.river != null) {
            for (int var13 = 0; var13 + 1 < this.river.xs.length; var13++) {
               if (segmentDistance(x, z, this.river.xs[var13], this.river.zs[var13], this.river.xs[var13 + 1], this.river.zs[var13 + 1]) < r + margin) {
                  return false;
               }
            }
         }

         for (JT var16 : this.streams) {
            for (int var12 = 0; var12 + 1 < var16.xs.length; var12++) {
               if (segmentDistance(x, z, var16.xs[var12], var16.zs[var12], var16.xs[var12 + 1], var16.zs[var12 + 1]) < r + margin) {
                  return false;
               }
            }
         }

         for (JR var17 : this.ravines) {
            if (segmentDistance(x, z, var17.x0(), var17.z0(), var17.x1(), var17.z1()) < r + margin + 4.0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void placeWaterfalls(Kd terrain, class_5819 random) {
      int var3 = 1 + random.method_43048(3);

      for (JP var5 : this.massifs) {
         if (var5 != this.volcano || this.massifs.size() <= 1) {
            for (int var6 = 0; var6 < 48 && this.waterfalls.size() < var3; var6++) {
               double var7 = random.method_43058() * Math.PI * 2.0;
               double var9 = 0.8 + random.method_43058() * 0.5;
               double var11 = Math.cos(var7);
               double var13 = Math.sin(var7);
               double var15 = var5.x() + var11 * var5.radius() * var9;
               double var17 = var5.z() + var13 * var5.radius() * var9;
               double var19 = 3.2 + random.method_43058() * 1.2;
               if (!(Math.hypot(var15, var17) < 70.0) && !(terrain.edge(var15, var17) < 45.0) && this.clearOfWater(var15, var17, var19 + 24.0)) {
                  boolean var21 = true;

                  for (JV var23 : this.waterfalls) {
                     if (Math.hypot(var23.pool().x - var15, var23.pool().z - var17) < 50.0) {
                        var21 = false;
                     }
                  }

                  if (var21) {
                     int var36 = (int)Math.floor(var15 - var11 * (var19 + 0.8));
                     int var37 = (int)Math.floor(var17 - var13 * (var19 + 0.8));
                     int var24 = (int)Math.floor(terrain.lowestBase(var15, var17, var19 + 3.0)) - 1;
                     double var25 = terrain.base(var36 + 0.5, var37 + 0.5) - var24;
                     if (!(var25 < 9.0)
                        && !(var25 > 24.0)
                        && !(terrain.highestBase(var36 + 0.5, var37 + 0.5, 2.0) - terrain.lowestBase(var36 + 0.5, var37 + 0.5, 2.0) > 4.0)) {
                        JQ var27 = new JQ(var15, var17, var19, 2, 3, random.method_43058() * 6.28);
                        var27.cliffAngle = Math.atan2(-var13, -var11);
                        this.springs.add(var27);
                        this.waterfalls.add(new JV(var36, var37, var11, var13, var27));
                     }
                  }
               }
            }
         }
      }

      ArrayList var28 = new ArrayList();

      for (JQ var31 : this.ponds) {
         if (var31.water == 3) {
            var28.add(var31);
         }
      }

      if (this.lake != null && this.lake.water == 3) {
         var28.add(this.lake);
      }

      var28.addAll(this.springs);

      for (JQ var32 : var28) {
         double var33 = random.method_43058() * Math.PI * 2.0;
         double var34 = this.springs.contains(var32) ? 0.0 : var32.radius * 0.3 * random.method_43058();
         if (this.springs.contains(var32)) {
            var33 = var32.cliffAngle + Math.PI;
            var34 = var32.radius * 0.45;
         }

         this.geysers.add(new JO((int)Math.floor(var32.x + Math.cos(var33) * var34), (int)Math.floor(var32.z + Math.sin(var33) * var34)));
         if (var32 == this.lake) {
            double var35 = var33 + Math.PI;
            this.geysers
               .add(new JO((int)Math.floor(var32.x + Math.cos(var35) * var32.radius * 0.5), (int)Math.floor(var32.z + Math.sin(var35) * var32.radius * 0.5)));
         }
      }
   }

   void linkStreams(Kd terrain, long seed) {
      class_5819 var4 = class_5819.method_43049(seed ^ 360099L);
      ArrayList var5 = new ArrayList<>(this.ponds);
      if (this.lake != null) {
         var5.add(this.lake);
      }

      int var6 = 1 + var4.method_43048(3);
      boolean[][] var7 = new boolean[var5.size()][var5.size()];

      for (int var8 = 0; var8 < 30 && this.streams.size() < var6; var8++) {
         int var9 = var4.method_43048(var5.size());
         int var10 = var4.method_43048(var5.size());
         if (var9 != var10 && !var7[var9][var10]) {
            var7[var9][var10] = var7[var10][var9] = true;
            JQ var11 = (JQ)var5.get(var9);
            JQ var12 = (JQ)var5.get(var10);
            if (var11.level < var12.level) {
               JQ var13 = var11;
               var11 = var12;
               var12 = var13;
            }

            double var16 = Math.hypot(var12.x - var11.x, var12.z - var11.z);
            if (!(var16 > 170.0) && !(var16 < 30.0)) {
               JT var15 = this.trace(terrain, var4, var11, var12);
               if (var15 != null) {
                  this.streams.add(var15);
               }
            }
         }
      }
   }

   private static double rand(class_5819 random, double half) {
      return (random.method_43058() * 2.0 - 1.0) * half;
   }

   private boolean levelThroughPonds(JT river) {
      ArrayList var2 = new ArrayList<>(this.ponds);
      if (this.lake != null) {
         var2.add(this.lake);
      }

      int var3 = riverx.levels.length;
      int[] var4 = new int[var3];
      Arrays.fill(var4, Integer.MIN_VALUE);

      for (JQ var6 : var2) {
         int var7 = -1;
         int var8 = -1;

         for (int var9 = 0; var9 < var3; var9++) {
            if (outside(var6, riverx.xs[var9], riverx.zs[var9]) < 10.0) {
               if (var7 < 0) {
                  var7 = var9;
               }

               var8 = var9;
            }
         }

         if (var7 >= 0) {
            int var12 = var6.level;
            if (var12 < 62) {
               return false;
            }

            for (int var10 = 0; var10 < var3; var10++) {
               int var11 = var10 < var7 ? Math.max(riverx.levels[var10], var12) : (var10 > var8 ? Math.min(riverx.levels[var10], var12) : var12);
               if (var4[var10] != Integer.MIN_VALUE && var4[var10] != var11) {
                  return false;
               }

               riverx.levels[var10] = var11;
               if (var10 >= var7 && var10 <= var8) {
                  var4[var10] = var12;
               }
            }
         }
      }

      return true;
   }

   void placeExtras(Kd terrain, long seed) {
      class_5819 var4 = class_5819.method_43049(seed ^ 952229L);
      int var5 = 1 + var4.method_43048(2);

      for (int var6 = 0; var6 < 300 && this.muds.size() < var5; var6++) {
         double var7 = rand(var4, 185.0);
         double var9 = rand(var4, 185.0);
         double var11 = 4.0 + var4.method_43058() * 2.5;
         if (this.freeSpot(terrain, var7, var9, var11, 14.0) && farFrom(this.muds, var7, var9, 70.0)) {
            this.muds.add(new JQ(var7, var9, var11, 2, 5, var4.method_43058() * 6.28));
         }
      }

      int var22 = 1 + var4.method_43048(2);

      for (int var23 = 0; var23 < 300 && this.rockGardens.size() < var22; var23++) {
         double var8 = rand(var4, 185.0);
         double var10 = rand(var4, 185.0);
         int var12 = 6 + var4.method_43048(3);
         if (this.freeSpot(terrain, var8, var10, var12, 10.0) && this.farFromSpots(var8, var10, 60.0)) {
            this.rockGardens.add(new JS((int)var8, (int)var10, var12));
         }
      }

      int var24 = 1 + var4.method_43048(2);

      for (int var25 = 0; var25 < 300 && this.stoneCircles.size() < var24; var25++) {
         double var28 = rand(var4, 185.0);
         double var31 = rand(var4, 185.0);
         int var13 = 6 + var4.method_43048(3);
         if (this.freeSpot(terrain, var28, var31, var13 + 2, 10.0) && this.farFromSpots(var28, var31, 60.0)) {
            this.stoneCircles.add(new JS((int)var28, (int)var31, var13));
         }
      }

      for (JU var29 : this.swamps) {
         int var30 = 2 + var4.method_43048(3);
         int var32 = 0;

         for (int var33 = 0; var33 < 60 && var32 < var30; var33++) {
            double var34 = var4.method_43058() * Math.PI * 2.0;
            double var15 = Math.sqrt(var4.method_43058()) * var29.radius() * 0.75;
            int var17 = (int)(var29.x() + Math.cos(var34) * var15);
            int var18 = (int)(var29.z() + Math.sin(var34) * var15);
            boolean var19 = true;

            for (JS var21 : this.mangroves) {
               if (Math.hypot(var21.x() - var17, var21.z() - var18) < 11.0) {
                  var19 = false;
               }
            }

            if (var19) {
               this.mangroves.add(new JS(var17, var18, 5));
               var32++;
            }
         }
      }

      class_5819 var27 = class_5819.method_43049(seed ^ 828661L);
      this.spots(terrain, var27, this.camps, 1 + var27.method_43048(2), 9, 1);
      this.spots(terrain, var27, this.ruins, 1 + var27.method_43048(2), 8, 1);
      this.spots(terrain, var27, this.statues, 1 + var27.method_43048(2), 6, 1);
      this.deepPlaces(terrain, seed);
   }

   private boolean freeSpot(Kd terrain, double x, double z, double r, double margin) {
      return Math.hypot(x, z) >= 50.0 + r && this.openGround(terrain, x, z, r, margin);
   }

   private void bearDen(Kd terrain, class_5819 random) {
      JP var3 = null;

      for (JP var5 : this.massifs) {
         if (var5 != this.volcano && (var3 == null || var5.radius() * var5.height() > var3.radius() * var3.height())) {
            var3 = var5;
         }
      }

      if (var3 == null) {
         var3 = this.volcano;
      }

      if (var3 != null) {
         double var30 = random.method_43058() * Math.PI * 2.0;
         JS var6 = null;
         double var7 = -1.0;

         for (int var9 = 0; var9 < 10; var9++) {
            double var10 = var30 + var9 * Math.PI * 2.0 / 10.0;
            double var12 = Math.cos(var10);
            double var14 = Math.sin(var10);
            double var16 = var3.x() + var12 * var3.radius() * 1.15;
            double var18 = var3.z() + var14 * var3.radius() * 1.15;
            if (!(Math.abs(var16) > 185.0) && !(Math.abs(var18) > 185.0)) {
               Kc var20 = terrain.at((int)var16, (int)var18);
               if (!var20.empty && !var20.hasWater()) {
                  for (double var21 = var3.radius() * 1.1; var21 > var3.radius() * 0.3; var21--) {
                     int var23 = (int)Math.round(var3.x() + var12 * var21);
                     int var24 = (int)Math.round(var3.z() + var14 * var21);
                     Kc var25 = terrain.at(var23, var24);
                     if (var25.empty || var25.hasWater()) {
                        break;
                     }

                     if (var25.ground >= var20.ground + 8) {
                        if (var3 == this.volcano && var25.volcano > 0.35) {
                           break;
                        }

                        int var26 = (int)Math.round(var3.x() + var12 * (var21 - 15.0));
                        int var27 = (int)Math.round(var3.z() + var14 * (var21 - 15.0));
                        double var28 = terrain.at(var26, var27).ground - var25.ground;
                        if (var28 > var7) {
                           var7 = var28;
                           var6 = new JS(var23, var24, 6);
                        }
                        break;
                     }
                  }
               }
            }
         }

         if (var6 != null && var7 >= 8.0) {
            this.bearDens.add(var6);
         }
      }
   }

   private boolean farFromSpots(double x, double z, double d) {
      for (JS var8 : this.rockGardens) {
         if (Math.hypot(x - var8.x(), z - var8.z()) < d) {
            return false;
         }
      }

      for (JS var14 : this.stoneCircles) {
         if (Math.hypot(x - var14.x(), z - var14.z()) < d) {
            return false;
         }
      }

      for (List var15 : List.of(this.camps, this.ruins, this.statues, this.citadels, this.mines, this.palaces, this.tombs, this.sacredTrees)) {
         for (JS var10 : var15) {
            if (Math.hypot(x - var10.x(), z - var10.z()) < d) {
               return false;
            }
         }
      }

      for (JQ var16 : this.muds) {
         if (Math.hypot(x - var16.x, z - var16.z) < d * 0.6) {
            return false;
         }
      }

      return true;
   }

   private void spots(Kd terrain, class_5819 random, List<JS> into, int want, int radius, int spread) {
      for (int var7 = 0; var7 < 400 && into.size() < want; var7++) {
         double var8 = rand(random, 185.0);
         double var10 = rand(random, 185.0);
         int var12 = radius + random.method_43048(spread + 1);
         if (this.freeSpot(terrain, var8, var10, var12 + 2, 10.0) && this.farFromSpots(var8, var10, 60.0)) {
            into.add(new JS((int)var8, (int)var10, var12));
         }
      }
   }

   private void sacredTree(Kd terrain, class_5819 random) {
      for (int var3 = 0; var3 < 3 && this.sacredTrees.isEmpty(); var3++) {
         double var4 = 34 + var3 * 20;
         double var6 = 60 + var3 * 30;

         for (int var8 = 0; var8 < 400 && this.sacredTrees.isEmpty(); var8++) {
            double var9 = random.method_43058() * Math.PI * 2.0;
            double var11 = var4 + random.method_43058() * (var6 - var4);
            double var13 = Math.cos(var9) * var11;
            double var15 = Math.sin(var9) * var11;
            if (this.openGround(terrain, var13, var15, 9.0, 6.0) && this.farFromSpots(var13, var15, 40.0)) {
               this.sacredTrees.add(new JS((int)var13, (int)var15, 17));
            }
         }
      }
   }

   private JT trace(Kd terrain, class_5819 random, JQ from, JQ to) {
      double var5 = to.x - from.x;
      double var7 = to.z - from.z;
      double var9 = Math.hypot(var5, var7);
      int var11 = Math.max(8, (int)(var9 / 5.0));
      double var12 = -var7 / var9;
      double var14 = var5 / var9;
      double var16 = 4.0 + random.method_43058() * 7.0;
      double var18 = random.method_43058() * 6.28;
      double[] var20 = new double[var11 + 1];
      double[] var21 = new double[var11 + 1];

      for (int var22 = 0; var22 <= var11; var22++) {
         double var23 = (double)var22 / var11;
         double var25 = Math.sin(Math.PI * var23);
         double var27 = var16 * var25 * (Math.sin(var23 * 6.1 + var18) * 0.7 + Math.sin(var23 * 13.3 + var18 * 2.0) * 0.3);
         var20[var22] = from.x + var5 * var23 + var12 * var27;
         var21[var22] = from.z + var7 * var23 + var14 * var27;
      }

      JT var29 = new JT(var20, var21, 1.3 + random.method_43058() * 0.9, from.water);
      int var30 = from.level;

      for (int var24 = 0; var24 <= var11; var24++) {
         if (terrain.mountain(var20[var24], var21[var24]) > 0.12) {
            return null;
         }

         int var32 = (int)Math.floor(terrain.lowestBase(var20[var24], var21[var24], var29.width + 2.0));
         var30 = Math.min(var30, var32 - 1);
         if (terrain.highestBase(var20[var24], var21[var24], var29.width + 1.0) - var30 > 9.0) {
            return null;
         }

         var29.levels[var24] = Math.max(var30, to.level);
      }

      for (int var31 = 0; var31 <= var11; var31++) {
         if (outside(from, var20[var31], var21[var31]) < 10.0) {
            var29.levels[var31] = from.level;
         }

         if (outside(to, var20[var31], var21[var31]) < 10.0) {
            var29.levels[var31] = to.level;
         }

         if (var31 > 0) {
            var29.levels[var31] = Math.min(var29.levels[var31], var29.levels[var31 - 1]);
         }
      }

      return var29;
   }

   void traceRiver(Kd terrain, long seed) {
      class_5819 var4 = class_5819.method_43049(seed ^ 334823L);
      JT var5 = null;

      for (int var6 = 0; var6 < 80 && this.river == null; var6++) {
         boolean var7 = var6 < 40 && !this.massifs.isEmpty();
         double var8;
         double var10;
         double var12;
         double var14;
         if (var7) {
            JP var16 = this.massifs.get(var4.method_43048(this.massifs.size()));
            double var17 = var4.method_43058() * Math.PI * 2.0;
            var8 = var16.x() + Math.cos(var17) * var16.radius() * 1.35;
            var10 = var16.z() + Math.sin(var17) * var16.radius() * 1.35;
            var12 = var16.x();
            var14 = var16.z();
         } else {
            double var50 = var4.method_43058() * Math.PI * 2.0;
            double var18 = 70.0 + var4.method_43058() * 60.0;
            var8 = Math.cos(var50) * var18;
            var10 = Math.sin(var50) * var18;
            var12 = 0.0;
            var14 = 0.0;
         }

         if (!(terrain.edge(var8, var10) < 60.0) && !(Math.hypot(var8, var10) < 60.0) && !(terrain.mountain(var8, var10) > 0.25)) {
            double var51 = var8 - var12;
            double var53 = var10 - var14;
            double var20 = Math.hypot(var51, var53);
            var51 /= var20;
            var53 /= var20;
            double var22 = var8;
            double var24 = var10;

            for (int var26 = 0; terrain.edge(var22, var24) > 10.0 && var26++ < 400; var24 += var53 * 2.0) {
               var22 += var51 * 2.0;
            }

            double var27 = Math.hypot(var22 - var8, var24 - var10);
            if (!(var27 < 90.0) && !(var27 > 360.0)) {
               int var29 = (int)(var27 / 5.0);
               double var30 = -var53;
               double var32 = var51;
               double var34 = 6.0 + var4.method_43058() * 8.0;
               double var36 = var4.method_43058() * 6.28;
               double[] var38 = new double[var29 + 1];
               double[] var39 = new double[var29 + 1];
               boolean var40 = true;

               for (int var41 = 0; var41 <= var29 && var40; var41++) {
                  double var42 = (double)var41 / var29;
                  double var44 = Math.min(1.0, Math.min(var42, 1.0 - var42) * 6.0);
                  double var46 = var34 * var44 * (Math.sin(var42 * 7.3 + var36) * 0.7 + Math.sin(var42 * 17.1 + var36 * 2.0) * 0.3);
                  var38[var41] = var8 + (var22 - var8) * var42 + var30 * var46;
                  var39[var41] = var10 + (var24 - var10) * var42 + var32 * var46;
                  if (Math.hypot(var38[var41], var39[var41]) < 37.0) {
                     var40 = false;
                  }

                  if (terrain.mountain(var38[var41], var39[var41]) > 0.25) {
                     var40 = false;
                  }

                  for (JQ var49 : this.springs) {
                     if (Math.hypot(var38[var41] - var49.x, var39[var41] - var49.z) < var49.radius + 12.0) {
                        var40 = false;
                     }
                  }
               }

               if (var40) {
                  JT var55 = new JT(var38, var39, 2.4 + var4.method_43058() * 1.2, 0);
                  int var56 = (int)Math.floor(terrain.lowestBase(var38[0], var39[0], var55.width + 3.0)) - 1;

                  for (int var43 = 0; var43 <= var29 && var40; var43++) {
                     int var58 = (int)Math.floor(terrain.lowestBase(var38[var43], var39[var43], var55.width + 3.0));
                     var56 = Math.min(var56, var58 - 1);
                     if (terrain.highestBase(var38[var43], var39[var43], var55.width + 1.0) - var56 > (var7 ? 11 : 14)) {
                        var40 = false;
                     }

                     var55.levels[var43] = Math.max(var56, 62);
                  }

                  if (var40) {
                     int[] var57 = (int[])var55.levels.clone();
                     if (this.levelThroughPonds(var55)) {
                        this.river = var55;
                     } else if (var5 == null) {
                        System.arraycopy(var57, 0, var55.levels, 0, var57.length);
                        var5 = var55;
                     }
                  }
               }
            }
         }
      }

      if (this.river == null) {
         this.river = var5;
      }
   }

   private void deepPlaces(Kd terrain, long seed) {
      class_5819 var4 = class_5819.method_43049(seed ^ 865205L);

      for (byte var5 = 13; var5 >= 9 && this.citadels.isEmpty(); var5 -= 2) {
         for (int var6 = 0; var6 < 500 && this.citadels.isEmpty(); var6++) {
            double var7 = rand(var4, 175.0);
            double var9 = rand(var4, 175.0);
            if (this.freeSpot(terrain, var7, var9, var5, 12.0) && this.farFromSpots(var7, var9, 50 + var5)) {
               this.citadels.add(new JS((int)var7, (int)var9, 16));
            }
         }
      }

      this.spots(terrain, var4, this.mines, 2, 5, 0);
      this.spots(terrain, var4, this.palaces, 1, 5, 0);
      this.spots(terrain, var4, this.tombs, 1, 9, 0);
      this.bearDen(terrain, var4);
      this.sacredTree(terrain, var4);
   }

   private static boolean farFrom(List<?> list, double x, double z, double d) {
      for (Object var8 : list) {
         double var9;
         double var11;
         if (var8 instanceof JQ var14) {
            var9 = var14.x;
            var11 = var14.z;
         } else {
            if (!(var8 instanceof JP var13)) {
               continue;
            }

            var9 = var13.x();
            var11 = var13.z();
         }

         if (Math.hypot(x - var9, z - var11) < d) {
            return false;
         }
      }

      return true;
   }
}
