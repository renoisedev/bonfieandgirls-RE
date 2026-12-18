package ru.bonfiemod.obf;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import net.minecraft.class_1923;
import net.minecraft.class_1948;
import net.minecraft.class_1959;
import net.minecraft.class_1992;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2791;
import net.minecraft.class_2794;
import net.minecraft.class_2826;
import net.minecraft.class_2902;
import net.minecraft.class_2919;
import net.minecraft.class_2960;
import net.minecraft.class_3233;
import net.minecraft.class_4543;
import net.minecraft.class_4966;
import net.minecraft.class_5138;
import net.minecraft.class_5281;
import net.minecraft.class_5321;
import net.minecraft.class_5539;
import net.minecraft.class_5689;
import net.minecraft.class_5691;
import net.minecraft.class_5803;
import net.minecraft.class_5819;
import net.minecraft.class_5820;
import net.minecraft.class_6673;
import net.minecraft.class_6748;
import net.minecraft.class_6880;
import net.minecraft.class_6903;
import net.minecraft.class_7138;
import net.minecraft.class_7924;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2893.class_2894;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_6880.class_6883;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import net.minecraft.class_1966;
import net.minecraft.class_2769;
import net.minecraft.class_2893;
import net.minecraft.class_5425;
import ru.bonfiemod.obf.EO;
import ru.bonfiemod.obf.EV;
import ru.bonfiemod.obf.Ir;
import ru.bonfiemod.obf.It;
import ru.bonfiemod.obf.Jt;
import ru.bonfiemod.obf.Jw;
import ru.bonfiemod.obf.Kc;
import ru.bonfiemod.obf.Kd;

public final class Ju extends class_2794 {
   static final class_2680 AIR = class_2246.field_10124.method_9564();
   final String girl;
   static final int CAVE_LAKE = 2;
   public static final class_5321<class_1959> BIOME = class_5321.method_29179(class_7924.field_41236, new class_2960("bonfie", "virtual_space"));
   public static final int HEIGHT = 384;
   static final class_2680[] STONES = new class_2680[]{
      class_2246.field_10340.method_9564(),
      class_2246.field_10115.method_9564(),
      class_2246.field_10508.method_9564(),
      class_2246.field_10474.method_9564(),
      class_2246.field_28888.method_9564(),
      class_2246.field_27165.method_9564()
   };
   public static final Codec<Ju> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(Codec.STRING.fieldOf("girl").forGetter(g -> g.girl), class_6903.method_46637(BIOME)).apply(instance, instance.stable(Ju::new))
   );
   public static final int MIN_Y = -64;
   static final int LAVA_SEA = -54;

   public static boolean oreHost(class_2680 state) {
      return state.method_27852(class_2246.field_10340)
         || state.method_27852(class_2246.field_10115)
         || state.method_27852(class_2246.field_10508)
         || state.method_27852(class_2246.field_10474)
         || state.method_27852(class_2246.field_28888)
         || state.method_27852(class_2246.field_27165);
   }

   public Ju(String girl, class_6883<class_1959> biome) {
      super(new class_1992(biome));
      this.girl = girl;
   }

   static class_2680 under(Kc c, int y, int x, int z) {
      return switch (c.surface) {
         case 2 -> class_2246.field_28685.method_9564();
         default -> c.mountain > 0.3 ? class_2246.field_10340.method_9564() : class_2246.field_10566.method_9564();
         case 5 -> y > c.ground - 3 ? class_2246.field_10102.method_9564() : class_2246.field_9979.method_9564();
         case 6 -> class_2246.field_10255.method_9564();
         case 7 -> class_2246.field_10340.method_9564();
         case 8 -> y == c.ground - 1 ? class_2246.field_10491.method_9564() : class_2246.field_10340.method_9564();
         case 9 -> class_2246.field_37576.method_9564();
         case 10 -> y == c.ground - 1 ? class_2246.field_10460.method_9564() : class_2246.field_10566.method_9564();
         case 11 -> class_2246.field_27114.method_9564();
         case 12 -> class_2246.field_10566.method_9564();
         case 13, 15, 16 -> class_2246.field_22091.method_9564();
         case 14 -> class_2246.field_23869.method_9564();
      };
   }

   public static class_2680 water(int kind) {
      return switch (kind) {
         case 1 -> EO.WATERS.get(0).still.method_15785().method_15759();
         case 2 -> EO.WATERS.get(1).still.method_15785().method_15759();
         case 3 -> EO.WATERS.get(2).still.method_15785().method_15759();
         case 4 -> class_2246.field_10164.method_9564();
         case 5 -> EV.mudSource();
         default -> class_2246.field_10382.method_9564();
      };
   }

   public int method_16397(int x, int z, class_2903 heightmap, class_5539 world, class_7138 noiseConfig) {
      Kc var6 = this.terrain().at(x, z);
      if (var6.empty) {
         return world.method_31607();
      } else {
         return heightmap != class_2903.field_13200 && heightmap != class_2903.field_13195
            ? Math.max(var6.ground, var6.hasWater() ? var6.water : var6.ground) + 1
            : var6.ground + 1;
      }
   }

   public String girl() {
      return this.girl;
   }

   static boolean flowsAway(Kc[] cols, int lx, int lz, Kc c) {
      int[][] var4 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

      for (int[] var8 : var4) {
         Kc var9 = cols[lx + 1 + var8[0] + (lz + 1 + var8[1]) * 18];
         if (!var9.empty && (var9.hasWater() ? var9.water < c.water : var9.ground < c.water)) {
            return true;
         }
      }

      return false;
   }

   static class_2680 plaza(int x, int z, int roll) {
      double var3 = Math.hypot(x + 0.5 - 0.0, z + 0.5 - -6.0);
      double var5 = Math.hypot(x + 0.5, z + 0.5);
      if (var3 < 4.6) {
         return roll < 5 ? class_2246.field_10065.method_9564() : (roll < 7 ? class_2246.field_10416.method_9564() : class_2246.field_10056.method_9564());
      } else if (var5 > 7.2 && var5 < 8.8 || Math.abs(x + 0.5) < 1.1 && z > -6) {
         return roll < 3 ? class_2246.field_10253.method_9564() : class_2246.field_10194.method_9564();
      } else {
         return class_2246.field_10219.method_9564();
      }
   }

   public CompletableFuture<class_2791> method_12088(
      Executor executor, class_6748 blender, class_7138 noiseConfig, class_5138 structureAccessor, class_2791 chunk
   ) {
      fill(chunk, this.terrain());
      return CompletableFuture.completedFuture(chunk);
   }

   static class_2680 top(Kc c, int x, int z, long h) {
      int var5 = (int)(h >>> 8 & 15L);

      return switch (c.surface) {
         case 1 -> var5 < 3
            ? class_2246.field_10255.method_9564()
            : (var5 < 5 ? class_2246.field_10340.method_9564() : (var5 < 6 ? class_2246.field_10445.method_9564() : class_2246.field_10253.method_9564()));
         case 2 -> var5 < 4 ? class_2246.field_10219.method_9564() : class_2246.field_28685.method_9564();
         case 3 -> class_2246.field_28681.method_9564();
         case 4 -> var5 < 5 ? class_2246.field_10219.method_9564() : class_2246.field_10520.method_9564();
         case 5 -> class_2246.field_10102.method_9564();
         case 6 -> class_2246.field_10255.method_9564();
         case 7 -> var5 < 4 ? class_2246.field_10115.method_9564() : (var5 < 5 ? class_2246.field_9989.method_9564() : class_2246.field_10340.method_9564());
         case 8 -> class_2246.field_10491.method_9564();
         case 9 -> class_2246.field_37576.method_9564();
         case 10 -> class_2246.field_10460.method_9564();
         case 11 -> var5 < 4 ? class_2246.field_28049.method_9564() : class_2246.field_27114.method_9564();
         case 12 -> plaza(x, z, var5);
         case 13 -> var5 < 6 ? class_2246.field_29032.method_9564() : class_2246.field_22091.method_9564();
         case 14 -> var5 < 3 ? class_2246.field_27165.method_9564() : class_2246.field_23869.method_9564();
         case 15 -> class_2246.field_10092.method_9564();
         case 16 -> var5 < 2 ? class_2246.field_22423.method_9564() : class_2246.field_10540.method_9564();
         default -> class_2246.field_10219.method_9564();
      };
   }

   public int method_12104() {
      return 384;
   }

   static void vines(class_2791 chunk, int lx, int y, int lz, boolean[] hollow, int i, int bottom, int length, class_5819 random) {
      int var9 = 0;

      while (var9 < length && i - var9 - 1 >= 0 && hollow[i - var9] && hollow[i - var9 - 1]) {
         var9++;
      }

      for (int var10 = 0; var10 < var9; var10++) {
         boolean var11 = var10 == var9 - 1;
         class_2680 var12 = (class_2680)(var11 ? class_2246.field_28675 : class_2246.field_28676)
            .method_9564()
            .method_11657(class_5803.field_28688, random.method_43048(3) == 0);
         put(chunk, lx, bottom + i - var10, lz, var12);
         hollow[i - var10] = false;
      }
   }

   public void method_40450(List<String> list, class_7138 class_71382, class_2338 class_23382) {
        Kc kc = this.terrain().at(class_23382.method_10263(), class_23382.method_10260());
        list.add((String)((Object)("Virtual " + ((String)this.girl) + ": ground " + ((int)kc.ground) + " surface " + (kc.surface) + (String.format(" mountain %.2f forest %.2f swamp %.2f field %d", kc.mountain, kc.forest, kc.swamp, kc.field)))));
    }

   public void method_12107(class_3233 region) {
      class_1923 var2 = region.method_33561();
      class_6880<net.minecraft.class_1959> var3 = region.method_23753(var2.method_8323().method_33096(region.method_31600() - 1));
      class_2919 var4 = new class_2919(new class_5820(class_6673.method_39001()));
      var4.method_12661(region.method_8412(), var2.method_8326(), var2.method_8328());
      class_1948.method_8661(region, var3, var2, var4);
   }

   static void ores(class_2791 chunk, Kd terrain) {
      class_1923 var2 = chunk.method_12004();
      class_5819 var3 = class_5819.method_43049(hash(terrain.seed ^ 229L, var2.field_9181, var2.field_9180));
      class_2339 var4 = new class_2339();

      for (Jt var8 : Jt.values()) {
         for (int var9 = 0; var9 < var8.tries; var9++) {
            int var10 = var3.method_43048(16);
            int var11 = var3.method_43048(16);
            int var12 = var8.minY + var3.method_43048(var8.maxY - var8.minY + 1);
            int var13 = 1 + var3.method_43048(var8.size);

            for (int var14 = 0; var14 < var13; var14++) {
               int var15 = var10 + var3.method_43048(3) - 1;
               int var16 = var12 + var3.method_43048(3) - 1;
               int var17 = var11 + var3.method_43048(3) - 1;
               if (var15 >= 0 && var15 <= 15 && var17 >= 0 && var17 <= 15) {
                  class_2680 var18 = chunk.method_8320(var4.method_10103(var15, var16, var17));
                  if (oreHost(var18)) {
                     put(chunk, var15, var16, var17, var8.in(var18));
                  }

                  var10 = var15;
                  var12 = var16;
                  var11 = var17;
               }
            }
         }
      }
   }

   public static void fill(class_2791 chunk, Kd terrain) {
      fill(chunk, terrain, chunk::method_12039);
   }

   public class_4966 method_26261(int x, int z, class_5539 world, class_7138 noiseConfig) {
      Kd var5 = this.terrain();
      Kc var6 = var5.at(x, z);
      class_2680[] var7 = new class_2680[world.method_31605()];

      for (int var8 = 0; var8 < var7.length; var8++) {
         int var9 = world.method_31607() + var8;
         if (var6.empty) {
            var7[var8] = AIR;
         } else if (var9 <= var6.ground) {
            var7[var8] = var9 == var6.ground ? top(var6, x, z, hash(var5.seed, x, z)) : stoneState(var5.stone(x, var9, z, false));
         } else if (var6.hasWater() && var9 <= var6.water) {
            var7[var8] = water(var6.waterKind);
         } else {
            var7[var8] = AIR;
         }
      }

      return new class_4966(world.method_31607(), var7);
   }

   static void put(class_2791 chunk, int lx, int y, int lz, class_2680 state) {
      int var5 = chunk.method_31602(y);
      if (var5 >= 0 && var5 < chunk.method_32890()) {
         class_2826 var6 = chunk.method_38259(var5);
         if (!state.method_26215() || !var6.method_38292()) {
            var6.method_12256(lx, y & 15, lz, state, false);
         }
      }
   }

   static class_2680 stoneState(int index) {
      if (index < STONES.length) {
         return STONES[index];
      } else {
         class_2248 var1 = It.byGeneratorIndex(index);
         return var1 == null ? STONES[0] : var1.method_9564();
      }
   }

   public Kd terrain() {
      return Kd.of(Ir.seedOf(this.girl));
   }

   protected Codec<? extends class_2794> method_28506() {
      return CODEC;
   }

   public int method_33730() {
      return -64;
   }

   public int method_16398() {
      return 62;
   }

   static void lichen(class_2791 chunk, int lx, int y, int lz) {
      put(chunk, lx, y, lz, (class_2680)class_2246.field_28411.method_9564().method_11657(class_2741.field_12519, true));
   }

   public void method_12108(
      class_3233 chunkRegion, long seed, class_7138 noiseConfig, class_4543 biomeAccess, class_5138 structureAccessor, class_2791 chunk, class_2894 carverStep
   ) {
   }

   static long hash(long seed, int x, int z) {
      long var4 = seed ^ x * -7046029254386353131L ^ z * -4417276706812531889L;
      var4 ^= var4 >>> 33;
      var4 *= -49064778989728563L;
      return var4 ^ var4 >>> 33;
   }

   public void method_12102(class_5281 world, class_2791 chunk, class_5138 structureAccessor) {
      Jw.decorate(world, chunk, this.terrain(), this);
   }

   public static void fill(class_2791 chunk, Kd terrain, Consumer<class_2338> flowing) {
      class_1923 var3 = chunk.method_12004();
      Kc[] var4 = terrain.chunk(var3.field_9181, var3.field_9180);
      int var5 = chunk.method_31607();
      int var6 = chunk.method_31600();
      class_2339 var7 = new class_2339();

      for (int var8 = 0; var8 < 16; var8++) {
         for (int var9 = 0; var9 < 16; var9++) {
            Kc var10 = var4[var9 + 1 + (var8 + 1) * 18];
            int var11 = var3.method_8326() + var9;
            int var12 = var3.method_8328() + var8;

            for (int var13 = var5; var13 < var6; var13++) {
               put(chunk, var9, var13, var8, AIR);
            }

            if (!var10.empty) {
               long var22 = hash(terrain.seed, var11, var12);
               int var15 = var5 + (int)(var22 & 3L);
               int var16 = 3 + (int)(var22 >> 3 & 1L);
               boolean[] var17 = new boolean[var10.ground - var5 + 3];
               int var18 = var10.ground;

               for (int var19 = -1; var19 <= 1; var19++) {
                  for (int var20 = -1; var20 <= 1; var20++) {
                     Kc var21 = var4[var9 + 1 + var20 + (var8 + 1 + var19) * 18];
                     if (!var21.empty) {
                        var18 = Math.min(var18, var21.ground);
                     }
                  }
               }

               var18 -= 2;

               for (int var24 = var5; var24 <= var10.ground; var24++) {
                  class_2680 var26;
                  if (var24 <= var15) {
                     var26 = class_2246.field_9987.method_9564();
                  } else if (var24 == var10.ground) {
                     var26 = top(var10, var11, var12, var22);
                  } else if (var24 > var10.ground - var16) {
                     var26 = under(var10, var24, var11, var12);
                  } else {
                     var26 = stoneState(terrain.stone(var11, var24, var12, var24 < var18));
                  }

                  if (var24 > var15 + 3 && var24 <= var10.caveTop && terrain.cave(var11, var24, var12)
                     || var10.waterDist > 6.0 && !var10.plaza && var24 > var15 + 3 && terrain.ravine(var11, var24, var12, var10.ground)) {
                     var26 = AIR;
                     var17[var24 - var5] = true;
                  }

                  put(chunk, var9, var24, var8, var26);
               }

               caves(chunk, terrain, var10, var9, var8, var11, var12, var5, var17, var22);
               if (var10.hasWater()) {
                  class_2680 var25 = water(var10.waterKind);

                  for (int var27 = var10.ground + 1; var27 <= var10.water; var27++) {
                     put(chunk, var9, var27, var8, var25);
                  }

                  if (flowsAway(var4, var9, var8, var10)) {
                     flowing.accept(var7.method_10103(var11, var10.water, var12));
                  }
               }
            }
         }
      }

      ores(chunk, terrain);
      class_2902.method_16684(
         chunk,
         EnumSet.of(
            class_2903.field_13195, class_2903.field_13194, class_2903.field_13197, class_2903.field_13203, class_2903.field_13200, class_2903.field_13202
         )
      );
   }

   static boolean chunkSolid(class_2791 chunk, int lx, int y, int lz) {
      class_2680 var4 = chunk.method_8320(new class_2338(lx, y, lz));
      return !var4.method_26215() && var4.method_26227().method_15769() && !var4.method_27852(class_2246.field_9987);
   }

   static void dripstone(class_2791 chunk, int lx, int y, int lz, boolean[] hollow, int i, int bottom, class_2350 dir, int length) {
      int var9 = dir == class_2350.field_11036 ? 1 : -1;

      int var10;
      for (var10 = 0; var10 < length; var10++) {
         int var11 = i + var9 * var10;
         if (var11 + var9 < 0 || var11 + var9 >= hollow.length || !hollow[var11] || !hollow[var11 + var9]) {
            break;
         }
      }

      for (int var13 = 0; var13 < var10; var13++) {
         class_5691 var12 = var13 == var10 - 1
            ? class_5691.field_28065
            : (var13 == var10 - 2 ? class_5691.field_28066 : (var13 == 0 ? class_5691.field_28068 : class_5691.field_28067));
         put(
            chunk,
            lx,
            bottom + i + var9 * var13,
            lz,
            (class_2680)((class_2680)class_2246.field_28048.method_9564().method_11657(class_5689.field_28050, dir))
               .method_11657(class_5689.field_28051, var12)
         );
         hollow[i + var9 * var13] = false;
      }
   }

   public void method_12110(class_3233 region, class_5138 structures, class_7138 noiseConfig, class_2791 chunk) {
   }

   static void caves(class_2791 chunk, Kd terrain, Kc c, int lx, int lz, int x, int z, int bottom, boolean[] hollow, long h) {
      class_5819 var11 = class_5819.method_43049(h ^ 51838L);
      double var12 = terrain.caveLake(x, z);

      for (int var14 = 1; var14 < hollow.length - 2; var14++) {
         if (hollow[var14]) {
            int var15 = bottom + var14;
            if (var15 > -54 && (!(var12 < -0.5) || var15 > -28)) {
               if (var12 > 0.35 && var15 <= 2) {
                  put(chunk, lx, var15, lz, class_2246.field_10382.method_9564());
                  hollow[var14] = false;
               }
            } else {
               put(chunk, lx, var15, lz, class_2246.field_10164.method_9564());
               hollow[var14] = false;
            }
         }
      }

      for (int var20 = 1; var20 < hollow.length - 2; var20++) {
         if (hollow[var20]) {
            int var21 = bottom + var20;
            boolean var16 = !hollow[var20 - 1] && var20 - 1 >= 0 && chunkSolid(chunk, lx, var21 - 1, lz);
            boolean var17 = !hollow[var20 + 1] && var21 + 1 <= c.ground && chunkSolid(chunk, lx, var21 + 1, lz);
            int var18 = terrain.caveZone(x, var21, z);
            float var19 = var11.method_43057();
            if (var16) {
               if (var18 == 1) {
                  put(chunk, lx, var21 - 1, lz, class_2246.field_28681.method_9564());
                  if (var19 < 0.3F) {
                     put(chunk, lx, var21, lz, class_2246.field_28680.method_9564());
                  } else if (var19 < 0.36F) {
                     put(chunk, lx, var21, lz, class_2246.field_28678.method_9564());
                  } else if (var19 < 0.39F) {
                     put(chunk, lx, var21, lz, class_2246.field_28679.method_9564());
                  } else if (var19 < 0.47F) {
                     put(chunk, lx, var21, lz, class_2246.field_10479.method_9564());
                  }
               } else if (var18 == 2) {
                  put(chunk, lx, var21 - 1, lz, class_2246.field_28049.method_9564());
                  if (var19 < 0.16F) {
                     dripstone(chunk, lx, var21, lz, hollow, var20, bottom, class_2350.field_11036, 1 + var11.method_43048(3));
                  }
               } else if (var19 < 0.025F) {
                  dripstone(chunk, lx, var21, lz, hollow, var20, bottom, class_2350.field_11036, 1 + var11.method_43048(2));
               }
            } else if (var17) {
               if (var18 == 1) {
                  if (var19 < 0.12F) {
                     vines(chunk, lx, var21, lz, hollow, var20, bottom, 1 + var11.method_43048(4), var11);
                  } else if (var19 < 0.17F) {
                     put(chunk, lx, var21, lz, class_2246.field_28686.method_9564());
                  } else if (var19 < 0.21F) {
                     lichen(chunk, lx, var21, lz);
                  }
               } else if (var18 == 2) {
                  put(chunk, lx, var21 + 1, lz, class_2246.field_28049.method_9564());
                  if (var19 < 0.22F) {
                     dripstone(chunk, lx, var21, lz, hollow, var20, bottom, class_2350.field_11033, 1 + var11.method_43048(4));
                  }
               } else if (var19 < 0.04F) {
                  dripstone(chunk, lx, var21, lz, hollow, var20, bottom, class_2350.field_11033, 1 + var11.method_43048(3));
               } else if (var19 < 0.065F) {
                  lichen(chunk, lx, var21, lz);
               }
            }
         }
      }
   }
}
