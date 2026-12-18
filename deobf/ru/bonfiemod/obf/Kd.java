package ru.bonfiemod.obf;

import java.util.List;
import java.util.Map;
import net.minecraft.class_3532;
import net.minecraft.class_3541;
import net.minecraft.class_5819;

public final class Kd {
   private final class_3541 puddleN;
   private final class_3541 entranceN;
   private final class_3541 rareN;
   private final class_3541 forestN;
   public static final int SNOW_LINE = 134;
   private final class_3541 swampN;
   private final class_3541 magmaN;
   public static final int PODZOL = 4;
   private final class_3541 rareK;
   private final class_3541 mountainMask;
   private final class_3541 hillA;
   public static final int GRAVEL = 6;
   private static final Map<Long, Kd> BY_SEED = new Kb(4, 0.75F, true);
   public static final int CLAY = 10;
   public static final int SNOW = 8;
   public static final int CALCITE = 11;
   public static final int SEA = 62;
   private final class_3541 cherryN;
   public static final int SAND = 5;
   private final class_3541 ridge;
   private final class_3541 fieldN;
   private final class_3541 lakeN;
   private final class_3541 meadowN;
   public static final int MUD = 9;
   private final class_3541 dripN;
   private final class_3541 lushN;
   private final class_3541 cheeseN;
   private final class_3541 rockN;
   final long seed;
   private final class_3541 rootN;
   public static final int MAGMA = 15;
   private final class_3541 hillC;
   private final class_3541 clearingN;
   private final class_3541 podzolN;
   private final class_3541 caveB;
   public static final int ROOTED = 2;
   private final class_3541 rough;
   private final class_3541 caveA;
   public JW layout;
   public static final int BLACKSTONE = 14;
   private final class_3541 mossN;
   public static final int STONE = 7;
   private final Map<Long, Kc[]> cache = new Ka(this, 64, 0.75F, true);
   public static final int COARSE = 1;
   private final class_3541 stoneN;
   private final class_3541 caveW;
   public static final int OBSIDIAN = 16;
   public static final int GRASS = 0;
   public static final int PLAZA = 12;
   private final class_3541 deepN;
   public static final int BASALT = 13;
   private final class_3541 hillD;
   private final class_3541 stoneM;
   public static final int MOSS = 3;
   private final class_3541 shore;
   private final class_3541 hillB;
   private final class_3541 azaleaN;

   private void zones(Kc c, int x, int z) {
      double var4 = smooth(-0.3, 0.5, this.forestN.method_15433(x / 88.0, z / 88.0));
      if (this.clearingN.method_15433(x / 31.0, z / 31.0) > 0.5) {
         var4 *= 0.08;
      }

      c.meadow = smooth(0.15, 0.6, this.meadowN.method_15433(x / 74.0, z / 74.0));
      c.forest = var4 * (1.0 - c.meadow * 0.85);
      c.cherry = this.cherryN.method_15433(x / 96.0, z / 96.0) > 0.6;
      c.azalea = this.azaleaN.method_15433(x / 44.0, z / 44.0) > 0.62;
      c.rocky = this.rockN.method_15433(x / 26.0, z / 26.0) > 0.56 || c.mountain > 0.25;

      for (int var6 = 0; var6 < this.layout.fields.size(); var6++) {
         JN var7 = this.layout.fields.get(var6);
         double var8 = Math.hypot(x - var7.x(), z - var7.z());
         if (var8 < var7.radius() * (1.0 + 0.18 * this.fieldN.method_15433(x / 7.0, z / 7.0))) {
            c.field = var7.flower();
            c.forest = 0.0;
            c.meadow = 0.0;
            c.rocky = false;
         }
      }

      double var10 = this.base(x + 2, z) - this.base(x - 2, z);
      double var11 = this.base(x, z + 2) - this.base(x, z - 2);
      c.slope = Math.max(Math.abs(var10), Math.abs(var11)) / 4.0;
   }

   public double base(double x, double z) {
      double var5 = 66.0
         + 6.0 * this.hillA.method_15433(x / 112.0, z / 112.0)
         + 3.0 * this.hillB.method_15433(x / 46.0, z / 46.0)
         + 1.1 * this.hillC.method_15433(x / 16.0, z / 16.0)
         + 4.0 * Math.max(0.0, this.hillD.method_15433(x / 71.0, z / 71.0));
      double var7 = this.mountain(x, z);
      if (var7 > 0.0) {
         double var9 = 1.0 - Math.abs(this.ridge.method_15433(x / 76.0, z / 76.0));
         double var11 = this.massifPeak(x, z);
         double var13 = this.volcanoBody(x, z);
         var5 += var7 * (20.0 + 50.0 * var9 * var9 * (1.0 - 0.92 * var13) + 7.0 * this.rough.method_15433(x / 23.0, z / 23.0) * (1.0 - 0.75 * var13)) + var11;
      }

      double var17 = Math.hypot(x, z);
      if (var17 < 29.0) {
         var5 = class_3532.method_16436(smooth(11.0, 29.0, var17), 67.0, var5);
      }

      double var18 = this.edge(x, z);
      double var19 = smooth(12.0, 32.0, var18);
      double var15 = 61.0 - class_3532.method_15350((16.0 - var18) * 0.3, 0.0, 6.0) + 0.8 * this.hillC.method_15433(x / 9.0, z / 9.0);
      return class_3532.method_16436(var19, var15, var5);
   }

   public Kc at(int x, int z) {
      Kc[] var3 = this.chunk(Math.floorDiv(x, 16), Math.floorDiv(z, 16));
      return var3[Math.floorMod(x, 16) + 1 + (Math.floorMod(z, 16) + 1) * 18];
   }

   public double lowestBase(double x, double z, double r) {
      double var7 = this.base(x, z);

      for (int var9 = 0; var9 < 8; var9++) {
         double var10 = var9 * Math.PI / 4.0;
         var7 = Math.min(var7, this.base(x + Math.cos(var10) * r, z + Math.sin(var10) * r));
      }

      return var7;
   }

   public boolean lowland(double x, double z, double r) {
      if (this.edge(x, z) < r + 30.0) {
         return false;
      } else {
         for (int var7 = 0; var7 < 9; var7++) {
            double var8 = var7 * Math.PI * 2.0 / 8.0;
            double var10 = var7 == 8 ? x : x + Math.cos(var8) * r;
            double var12 = var7 == 8 ? z : z + Math.sin(var8) * r;
            if (this.mountain(var10, var12) > 0.03) {
               return false;
            }
         }

         return this.highestBase(x, z, r) - this.lowestBase(x, z, r) < 7.0;
      }
   }

   static double smooth(double edge0, double edge1, double v) {
      double var6 = (v - edge0) / (edge1 - edge0);
      var6 = Math.max(0.0, Math.min(1.0, var6));
      return var6 * var6 * (3.0 - 2.0 * var6);
   }

   public boolean cave(int x, int y, int z) {
      double var4 = this.caveA.method_22416(x / 52.0, y / 34.0, z / 52.0);
      double var6 = this.caveB.method_22416(x / 52.0, y / 34.0, z / 52.0);
      double var8 = 0.0042 * (1.0 + 0.65 * this.caveW.method_22416(x / 30.0, y / 20.0, z / 30.0));
      return var4 * var4 + var6 * var6 < var8 ? true : y < 24 && this.cheeseN.method_22416(x / 80.0, y / 44.0, z / 80.0) > 0.62 - (24 - y) * 0.003;
   }

   public int rare(int x, int y, int z) {
      if (this.rareN.method_22416(x / 21.0, y / 15.0, z / 21.0) < 0.64) {
         return -1;
      } else {
         double var4 = this.rareK.method_22416(x / 95.0, y / 70.0, z / 95.0);
         int var6 = var4 < -0.25 ? 0 : (var4 < 0.25 ? 1 : 2);
         return 6 + (y < 0 ? new int[]{2, 4, 5}[var6] : new int[]{0, 1, 3}[var6]);
      }
   }

   public boolean ravine(int x, int y, int z, int ground) {
      for (JR var6 : this.layout.ravines) {
         double var7 = JW.segmentDistance(x, z, var6.x0(), var6.z0(), var6.x1(), var6.z1());
         if (!(var7 > var6.width() + 1.5)) {
            double var9 = JW.segmentT(x, z, var6.x0(), var6.z0(), var6.x1(), var6.z1());
            double var11 = Math.sin(Math.PI * var9);
            double var13 = var6.depth() * Math.pow(var11, 0.5);
            double var15 = ground - var13;
            if (!(y < var15) && y <= ground + 1) {
               double var17 = 0.6 * this.rough.method_15433(x / 6.0, z / 6.0);
               double var19 = (var6.width() * Math.pow(var11, 0.6) + 0.3) * (0.35 + 0.65 * (y - var15) / Math.max(1.0, var13)) + var17;
               if (var7 < var19) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public int stone(int x, int y, int z) {
      return this.stone(x, y, z, true);
   }

   public double caveLake(int x, int z) {
      return this.lakeN.method_15433(x / 48.0, z / 48.0);
   }

   public double edge(double x, double z) {
      double var5 = Math.abs(x);
      double var7 = Math.abs(z);
      double var9 = Math.pow(Math.pow(var5, 6.0) + Math.pow(var7, 6.0), 0.16666666666666666);
      return 225.0 - var9 + 5.0 * this.hillD.method_15433(x / 41.0, z / 41.0);
   }

   private double pond(JQ p, int x, int z, double h, Kc c) {
      double var7 = x - p.x;
      double var9 = z - p.z;
      double var11 = Math.hypot(var7, var9);
      double var13 = p.radiusAt(var7, var9);
      boolean var15 = !Double.isNaN(p.cliffAngle) && Math.abs(class_3532.method_15338(Math.toDegrees(Math.atan2(var9, var7) - p.cliffAngle))) < 55.0;
      if (var11 < var13) {
         double var16 = var11 / var13;
         double var18 = p.level - 0.6 - p.depth * (1.0 - var16 * var16);
         h = Math.min(h, var18);
         c.water = p.level;
         c.waterKind = p.water;
         c.waterDist = 0.0;
      } else {
         double var20 = var11 - var13;
         if (!var15) {
            double var21 = Math.max(0.0, var20 - 20.0);
            h = Math.min(h, p.level + 0.15 + var20 * 0.5 + var21 * var21 * 0.15);
            if (var20 < 6.0) {
               h = Math.max(h, p.level + 0.15);
            }
         }

         if (var20 < 64.0) {
            c.waterDist = Math.min(c.waterDist, var20);
         }

         if (var20 < 3.2 && !var15) {
            if (p.water == 5) {
               c.mudBank = true;
            } else {
               c.beach = true;
            }
         }
      }

      return h;
   }

   private int lavaLevel(JP v) {
      double var2 = Double.MAX_VALUE;
      double var4 = v.radius() * 0.24 * 1.1;

      for (int var6 = 0; var6 < 24; var6++) {
         double var7 = var6 * Math.PI * 2.0 / 24.0;
         var2 = Math.min(var2, this.base(v.x() + Math.cos(var7) * var4, v.z() + Math.sin(var7) * var4));
      }

      return (int)Math.floor(var2) - 9;
   }

   public Kd(long seed) {
      this.seed = seedx;
      class_5819 var3 = class_5819.method_43049(seedx);
      this.hillA = new class_3541(var3);
      this.hillB = new class_3541(var3);
      this.hillC = new class_3541(var3);
      this.hillD = new class_3541(var3);
      this.mountainMask = new class_3541(var3);
      this.ridge = new class_3541(var3);
      this.rough = new class_3541(var3);
      this.shore = new class_3541(var3);
      this.forestN = new class_3541(var3);
      this.clearingN = new class_3541(var3);
      this.meadowN = new class_3541(var3);
      this.cherryN = new class_3541(var3);
      this.azaleaN = new class_3541(var3);
      this.rockN = new class_3541(var3);
      this.rootN = new class_3541(var3);
      this.mossN = new class_3541(var3);
      this.podzolN = new class_3541(var3);
      this.puddleN = new class_3541(var3);
      this.swampN = new class_3541(var3);
      this.entranceN = new class_3541(var3);
      this.caveA = new class_3541(var3);
      this.caveB = new class_3541(var3);
      this.caveW = new class_3541(var3);
      this.cheeseN = new class_3541(var3);
      this.stoneN = new class_3541(var3);
      this.stoneM = new class_3541(var3);
      this.deepN = new class_3541(var3);
      this.fieldN = new class_3541(var3);
      this.lushN = new class_3541(var3);
      this.dripN = new class_3541(var3);
      this.lakeN = new class_3541(var3);
      this.magmaN = new class_3541(var3);
      this.rareN = new class_3541(var3);
      this.rareK = new class_3541(var3);
      this.layout = new JW(seedx, this);

      for (JQ var5 : this.layout.ponds) {
         var5.level = this.pondLevel(var5);
      }

      for (JQ var8 : this.layout.springs) {
         var8.level = this.pondLevel(var8);
      }

      if (this.layout.lake != null) {
         this.layout.lake.level = this.pondLevel(this.layout.lake);
      }

      this.layout.linkStreams(this, seedx);
      this.layout.traceRiver(this, seedx);
      if (this.layout.volcano != null) {
         this.layout.lavaLevel = this.lavaLevel(this.layout.volcano);
      }

      this.layout.placeExtras(this, seedx);

      for (JQ var9 : this.layout.muds) {
         var9.level = this.pondLevel(var9);
      }
   }

   private int surface(Kc c, int x, int z) {
      double var4 = this.stoneM.method_15433(x / 5.0, z / 5.0);
      if (c.plaza) {
         return 12;
      } else if (c.hasWater()) {
         return switch (c.waterKind) {
            case 0 -> !c.river && !c.fall ? (var4 > 0.2 ? 10 : 9) : (var4 > 0.3 ? 6 : 5);
            case 1 -> var4 > 0.45 ? 10 : 5;
            default -> 5;
            case 3 -> var4 > 0.3 ? 11 : 6;
            case 4 -> var4 > 0.2 ? 15 : 13;
            case 5 -> 9;
         };
      } else {
         if (c.volcano > 0.04) {
            JP var6 = this.layout.volcano;
            double var7 = Math.hypot(x - var6.x(), z - var6.z()) / var6.radius();
            if (var7 < 0.348) {
               return var4 > -0.2 ? 16 : 15;
            }

            double var9 = Math.atan2(z - var6.z(), x - var6.x());
            double var11 = Math.abs(Math.sin(var9 * 9.0 + 2.2 * this.magmaN.method_15433(x / 19.0, z / 19.0)));
            if (var11 < 0.06 + 0.05 * c.volcano && var7 < 0.5) {
               return 15;
            }

            double var13 = this.rough.method_15433(x / 7.0, z / 7.0) + (1.0 - c.volcano) * 1.6;
            if (var13 < 0.2) {
               return var4 > 0.5 ? 14 : 13;
            }

            if (var13 < 0.6) {
               return var4 > 0.0 ? 14 : 1;
            }
         }

         if (c.mudBank && c.land) {
            return var4 > 0.35 ? 2 : 9;
         } else if (c.land && (c.ground > 63 || !(c.waterDist < 3.0) || !(c.swamp < 0.3))) {
            if (c.beach) {
               return var4 > 0.55 ? 6 : 5;
            } else if (c.ground >= 134.0 + 4.0 * this.rough.method_15433(x / 13.0, z / 13.0)) {
               return 8;
            } else if (c.slope > 1.25) {
               return 7;
            } else if (c.mountain > 0.3 && c.slope > 0.7) {
               return var4 > 0.3 ? 6 : (var4 < -0.4 ? 7 : 1);
            } else if (c.swamp > 0.45) {
               return var4 < -0.25 ? 9 : 0;
            } else if (c.field >= 0) {
               return 0;
            } else if (c.rocky && this.rockN.method_15433(x / 9.0, z / 9.0) > 0.0) {
               return 1;
            } else if (this.rootN.method_15433(x / 21.0, z / 21.0) < -0.64) {
               return 2;
            } else if (c.azalea || this.mossN.method_15433(x / 19.0, z / 19.0) > 0.6) {
               return 3;
            } else {
               return c.forest > 0.7 && this.podzolN.method_15433(x / 17.0, z / 17.0) > 0.5 ? 4 : 0;
            }
         } else {
            return 5;
         }
      }
   }

   private double massifPeak(double x, double z) {
      double var5 = 0.0;
      if (this.layout == null) {
         return 0.0;
      } else {
         for (JP var8 : this.layout.massifs) {
            double var9 = Math.hypot(x - var8.x(), z - var8.z()) / var8.radius();
            if (!(var9 >= 1.0)) {
               if (var8 == this.layout.volcano) {
                  double var11 = 0.24;
                  double var13 = var8.height() * Math.pow(1.0 - Math.max(var9, var11), 1.15);
                  if (var9 < var11) {
                     var13 -= 22.0 * (1.0 - Math.pow(var9 / var11, 3.0));
                  }

                  var5 = Math.max(var5, var13);
               } else {
                  var5 = Math.max(var5, var8.height() * Math.pow(1.0 - var9, 1.6));
               }
            }
         }

         return var5;
      }
   }

   public Kc[] chunk(int chunkX, int chunkZ) {
      long var3 = (long)chunkX << 32 ^ chunkZ & 4294967295L;
      synchronized (this.cache) {
         Kc[] var6 = this.cache.get(var3);
         if (var6 != null) {
            return var6;
         }
      }

      Kc[] var14 = new Kc[400];
      int var15 = chunkX * 16 - 2;
      int var7 = chunkZ * 16 - 2;

      for (int var8 = 0; var8 < 20; var8++) {
         for (int var9 = 0; var9 < 20; var9++) {
            Kc var10 = new Kc();
            this.column(var15 + var9, var7 + var8, var10);
            var14[var9 + var8 * 20] = var10;
         }
      }

      Kc[] var16 = new Kc[324];
      contain(var14, 20, var16, 18);
      synchronized (this.cache) {
         this.cache.put(var3, var16);
         return var16;
      }
   }

   private int pondLevel(JQ p) {
      return (int)Math.floor(this.lowestBase(p.x, p.z, p.radius + 3.0)) - 1;
   }

   public double mountain(double x, double z) {
      double var5 = smooth(0.4, 0.86, this.mountainMask.method_15433(x / 185.0, z / 185.0));

      for (JP var8 : this.layout == null ? List.of() : this.layout.massifs) {
         double var9 = Math.hypot(x - var8.x(), z - var8.z()) / var8.radius();
         if (var9 < 1.6) {
            var5 = Math.max(var5, smooth(1.6, 0.35, var9));
         }
      }

      return var5 * smooth(70.0, 120.0, Math.hypot(x, z)) * smooth(30.0, 70.0, this.edge(x, z));
   }

   private static void contain(Kc[] raw, int w, Kc[] out, int ow) {
      int[][] var4 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

      for (int var5 = 0; var5 < ow; var5++) {
         for (int var6 = 0; var6 < ow; var6++) {
            Kc var7 = copy(raw[var6 + 1 + (var5 + 1) * w]);
            out[var6 + var5 * ow] = var7;
            if (!var7.empty) {
               int var8 = Integer.MIN_VALUE;
               boolean var9 = false;

               for (int[] var13 : var4) {
                  Kc var14 = raw[var6 + 1 + var13[0] + (var5 + 1 + var13[1]) * w];
                  if (!var14.empty && var14.hasWater()) {
                     var8 = Math.max(var8, var14.water);
                     boolean var15 = var7.river && var14.river
                        || (var7.river || var7.stream) && (var14.river || var14.stream) && var7.waterKind == var14.waterKind;
                     if (var7.hasWater() && !var7.fall && var14.water < var7.water && !var15) {
                        var9 = true;
                     }
                  }
               }

               var7.dam = false;
               if (var7.hasWater()) {
                  if (var9) {
                     var7.dam = true;
                     var7.ground = var7.water;
                     var7.water = Integer.MIN_VALUE;
                     var7.surface = var7.waterKind == 4 ? 13 : 7;
                     var7.caveTop = Math.min(var7.caveTop, var7.ground - 10);
                  }
               } else if (var8 != Integer.MIN_VALUE && var7.ground < var8) {
                  var7.ground = var8;
                  var7.caveTop = Math.min(var7.caveTop, var7.ground - 10);
               }
            }
         }
      }
   }

   public static Kd of(long seed) {
      synchronized (BY_SEED) {
         Kd var3 = BY_SEED.get(seedx);
         if (var3 == null) {
            var3 = new Kd(seedx);
            BY_SEED.put(seedx, var3);
         }

         return var3;
      }
   }

   public double volcano(double x, double z) {
      JP var5 = this.layout == null ? null : this.layout.volcano;
      return var5 == null ? 0.0 : smooth(0.62, 0.25, Math.hypot(x - var5.x(), z - var5.z()) / var5.radius());
   }

   private static Kc copy(Kc s) {
      Kc var1 = new Kc();
      var1.x = s.x;
      var1.z = s.z;
      var1.empty = s.empty;
      var1.ground = s.ground;
      var1.water = s.water;
      var1.waterKind = s.waterKind;
      var1.surface = s.surface;
      var1.mountain = s.mountain;
      var1.swamp = s.swamp;
      var1.forest = s.forest;
      var1.meadow = s.meadow;
      var1.slope = s.slope;
      var1.cherry = s.cherry;
      var1.azalea = s.azalea;
      var1.rocky = s.rocky;
      var1.beach = s.beach;
      var1.plaza = s.plaza;
      var1.land = s.land;
      var1.field = s.field;
      var1.caveTop = s.caveTop;
      var1.waterDist = s.waterDist;
      var1.volcano = s.volcano;
      var1.river = s.river;
      var1.stream = s.stream;
      var1.fall = s.fall;
      var1.dam = s.dam;
      var1.mudBank = s.mudBank;
      return var1;
   }

   public int stone(int x, int y, int z, boolean allowRare) {
      int var5 = allowRare ? this.rare(x, y, z) : -1;
      if (var5 >= 0) {
         return var5;
      } else {
         double var6 = y + 4.0 * this.deepN.method_22416(x / 11.0, y / 9.0, z / 11.0);
         double var8 = this.stoneN.method_22416(x / 26.0, y / 17.0, z / 26.0);
         if (var6 < 0.0) {
            return var8 > 0.62 ? 5 : 4;
         } else if (var8 > 0.58) {
            return 1;
         } else if (var8 < -0.6) {
            return 2;
         } else {
            return this.stoneM.method_22416(x / 30.0, y / 21.0, z / 30.0) > 0.66 ? 3 : 0;
         }
      }
   }

   public void column(int x, int z, Kc c) {
      c.x = x;
      c.z = z;
      c.empty = false;
      c.water = Integer.MIN_VALUE;
      c.waterKind = 0;
      c.field = -1;
      c.swamp = 0.0;
      c.beach = false;
      c.mudBank = false;
      c.waterDist = 64.0;
      double var4 = this.edge(x, z);
      if (var4 < -96.0) {
         c.empty = true;
      } else {
         double var6 = this.base(x, z);
         c.land = var4 > 14.0;
         c.mountain = this.mountain(x, z);
         double var8 = Math.hypot(x, z);
         c.plaza = var8 <= 11.0;
         if (c.plaza) {
            var6 = 67.0;
         }

         double var10 = Double.MAX_VALUE;
         boolean var12 = var6 < 62.5 && var4 < 30.0;
         if (var12) {
            c.water = 62;
            c.waterKind = 2;
            var10 = 62.0;
            c.waterDist = 0.0;
         } else if (var4 < 40.0) {
            var10 = 62.0;
            c.waterDist = Math.min(c.waterDist, Math.max(0.0, var4 - 16.0));
         }

         for (JU var14 : this.layout.swamps) {
            double var15 = Math.hypot(x - var14.x(), z - var14.z()) / var14.radius();
            if (!(var15 >= 1.35)) {
               double var17 = smooth(1.35, 0.75, var15);
               double var19 = 63.6 + 1.1 * this.swampN.method_15433(x / 9.0, z / 9.0);
               var6 = class_3532.method_16436(var17, var6, var19);
               c.swamp = Math.max(c.swamp, var17);
               var10 = Math.min(var10, 63.0);
               if (var17 > 0.55 && this.puddleN.method_15433(x / 7.0, z / 7.0) < -0.05) {
                  var6 = Math.min(var6, 62.4);
                  c.water = 63;
                  c.waterKind = 0;
               }

               c.waterDist = Math.min(c.waterDist, Math.max(0.0, (var15 - 0.9) * var14.radius()));
            }
         }

         for (JQ var30 : this.layout.ponds) {
            var6 = this.pond(var30, x, z, var6, c);
         }

         if (this.layout.lake != null) {
            var6 = this.pond(this.layout.lake, x, z, var6, c);
         }

         for (JQ var31 : this.layout.ponds) {
            double var38 = Math.hypot(x - var31.x, z - var31.z) - var31.radiusAt(x - var31.x, z - var31.z);
            if (var38 < 12.0) {
               var10 = Math.min(var10, (double)var31.level);
            }
         }

         if (this.layout.lake != null) {
            JQ var23 = this.layout.lake;
            double var32 = Math.hypot(x - var23.x, z - var23.z) - var23.radiusAt(x - var23.x, z - var23.z);
            if (var32 < 12.0) {
               var10 = Math.min(var10, (double)var23.level);
            }
         }

         c.stream = false;

         for (JT var33 : this.layout.streams) {
            double[] var39 = this.carve(var33, x, z, var6, c, 5.0, false);
            var6 = var39[0];
            if (var39[1] < var10) {
               var10 = var39[1];
            }
         }

         c.river = false;
         if (this.layout.river != null) {
            double[] var25 = this.carve(this.layout.river, x, z, var6, c, 9.0, var12);
            var6 = var25[0];
            if (var25[1] < var10) {
               var10 = var25[1];
            }
         }

         for (JQ var34 : this.layout.springs) {
            var6 = this.pond(var34, x, z, var6, c);
            double var40 = Math.hypot(x - var34.x, z - var34.z) - var34.radiusAt(x - var34.x, z - var34.z);
            if (var40 < 12.0) {
               var10 = Math.min(var10, (double)var34.level);
            }
         }

         for (JQ var35 : this.layout.muds) {
            var6 = this.pond(var35, x, z, var6, c);
            double var41 = Math.hypot(x - var35.x, z - var35.z) - var35.radiusAt(x - var35.x, z - var35.z);
            if (var41 < 12.0) {
               var10 = Math.min(var10, (double)var35.level);
            }
         }

         c.fall = false;

         for (JV var36 : this.layout.waterfalls) {
            if (Math.abs(x - var36.x()) <= 10 && Math.abs(z - var36.z()) <= 10) {
               List var42 = var36.path();
               boolean var16 = false;

               for (int var43 = 0; var43 < var42.size() - 1; var43++) {
                  if (((int[])var42.get(var43))[0] == x && ((int[])var42.get(var43))[1] == z) {
                     var16 = true;
                  }
               }

               if (var16) {
                  int var44 = (int)Math.floor(this.base(var36.x() + 0.5, var36.z() + 0.5));
                  var6 = var44 - 1 + 0.5;
                  c.water = var44;
                  c.waterKind = 0;
                  c.fall = true;
                  c.waterDist = 0.0;
               }

               if (c.water != Integer.MIN_VALUE && c.waterKind == 3 && Math.abs(x - var36.landX()) <= 1 && Math.abs(z - var36.landZ()) <= 1) {
                  c.waterKind = 0;
               }
            }
         }

         c.volcano = this.volcano(x, z);
         JP var29 = this.layout.volcano;
         if (var29 != null && Math.hypot(x - var29.x(), z - var29.z()) < var29.radius() * 0.24 * 1.15 && var6 < this.layout.lavaLevel + 0.5) {
            c.water = this.layout.lavaLevel;
            c.waterKind = 4;
         }

         c.ground = (int)Math.floor(var6);
         if (c.water != Integer.MIN_VALUE && c.water <= c.ground) {
            c.water = Integer.MIN_VALUE;
         }

         int var37 = c.ground - 7;
         if (var10 != Double.MAX_VALUE && c.waterDist < 14.0) {
            var37 = Math.min(var37, (int)var10 - 10);
         }

         if (c.hasWater()) {
            var37 = Math.min(var37, c.ground - 10);
         }

         if (!c.plaza && c.waterDist > 18.0 && c.mountain < 0.35 && this.entranceN.method_15433(x / 36.0, z / 36.0) > 0.84) {
            var37 = c.ground + 1;
         }

         c.caveTop = var37;
         this.zones(c, x, z);
         c.surface = this.surface(c, x, z);
      }
   }

   private double[] carve(JT s, int x, int z, double h, Kc c, double bankWidth, boolean sea) {
      int var10 = -1;
      double var11 = Double.MAX_VALUE;

      for (int var13 = 0; var13 + 1 < s.xs.length; var13++) {
         double var14 = JW.segmentDistance(x, z, s.xs[var13], s.zs[var13], s.xs[var13 + 1], s.zs[var13 + 1]);
         if (var14 < var11) {
            var11 = var14;
            var10 = var13;
         }
      }

      if (var10 >= 0 && !(var11 > s.width + bankWidth + 20.0)) {
         double var19 = JW.segmentT(x, z, s.xs[var10], s.zs[var10], s.xs[var10 + 1], s.zs[var10 + 1]);
         int var15 = var19 < 0.5 ? s.levels[var10] : s.levels[var10 + 1];
         int var16 = var15;

         for (int var17 = Math.max(0, var10 - 2); var17 <= var10 + 1; var17++) {
            var16 = Math.max(var16, s.levels[var17]);
         }

         c.waterDist = Math.min(c.waterDist, Math.max(0.0, var11 - s.width));
         if (var11 < s.width) {
            h = Math.min(h, var15 - (var11 < s.width * 0.55 ? 1.6 : 0.6));
            if (c.water < var15) {
               c.water = var15;
               c.waterKind = s.water;
            }

            if (s == this.layout.river) {
               c.river = true;
            } else {
               c.stream = true;
            }
         } else {
            double var20 = var11 - s.width;
            if (!sea) {
               h = Math.min(h, var16 + 0.15 + var20 * (5.0 / bankWidth) * 0.5);
               if (var20 < 3.0 && c.water == Integer.MIN_VALUE) {
                  h = Math.max(h, var16 + 0.15);
               }
            }

            if (s == this.layout.river && var20 < 2.0) {
               c.beach = true;
            }
         }

         return new double[]{h, var11 > s.width + bankWidth ? Double.MAX_VALUE : var15};
      } else {
         return new double[]{h, Double.MAX_VALUE};
      }
   }

   public long seed() {
      return this.seed;
   }

   public int caveZone(int x, int y, int z) {
      if (this.lushN.method_22416(x / 34.0, y / 22.0, z / 34.0) > 0.32) {
         return 1;
      } else {
         return this.dripN.method_22416(x / 30.0, y / 20.0, z / 30.0) > 0.36 ? 2 : 0;
      }
   }

   public double highestBase(double x, double z, double r) {
      double var7 = this.base(x, z);

      for (int var9 = 0; var9 < 8; var9++) {
         double var10 = var9 * Math.PI / 4.0;
         var7 = Math.max(var7, this.base(x + Math.cos(var10) * r, z + Math.sin(var10) * r));
      }

      return var7;
   }

   private double volcanoBody(double x, double z) {
      JP var5 = this.layout == null ? null : this.layout.volcano;
      return var5 == null ? 0.0 : smooth(1.05, 0.45, Math.hypot(x - var5.x(), z - var5.z()) / var5.radius());
   }
}
