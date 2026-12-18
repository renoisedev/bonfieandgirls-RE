package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.DoubleFunction;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class ep {
   private static final double LIFT_MAX = 2.2;
   private static double[] gUp;
   private static final int LIFT_SPREAD = 3;
   private static final double PEAK_U = 0.12;
   private static final double ELBOW_RAISE_SPAN = 20.0;
   private static final float[] MIRROR_SIGN = new float[35];
   private static final int[] MIRROR_SRC = new int[35];
   public static final int TWIST = 4;
   private static final double LIFT_FROM = 0.25;
   private static final Map<String, eo> RIGS;
   private static final Map<String, float[]> GRIDS;
   private static final double ELBOW_FWD_FROM = 30.0;
   private static em plan;
   public static final int LE = 23;
   private static final double HOLD_CAP = 6.0;
   private static final double ELBOW_HIGH_SPAN = 50.0;
   public static final int LA = 20;
   private static final double GROUND_BELOW = 0.8;
   public static final int RE = 14;
   public static final int RW = 17;
   private static Map<String, ek> kits;
   private static final double MIN_GAP_MS = 190.0;
   private static final int GRID_W = 7;
   private static final double ELBOW_LIMIT = 84.0;
   public static final int LF = 32;
   public static final int BODY = 5;
   private static final double LIFT_DELTA = 0.15;
   public static final int RISE = 1;
   public static final int SPIN = 3;
   private static double[] gFwd;
   private static final double ELBOW_SOFT = 4.0;
   private static final double ELBOW_RAISE_FROM = 35.0;
   private static final double ELBOW_HIGH_FROM = 60.0;
   private static final double ELBOW_FWD_SPAN = 18.0;
   public static final int RA = 11;
   private static final double TAKE = 0.85;
   private static final float FADE_SECONDS = 0.6F;
   public static final int N = 35;
   private static double[] gOut;
   public static final int HEAD = 8;
   private static final double COMBO_EDGE = 0.75;
   private static final double FINALE_BLEND = 1.5;
   private static final double LIFT_GAIN = 0.6;
   private static final double ELBOW_HIGH_DROP = 14.0;
   private static final double LIFT_STEP = 0.075;
   private static final double WARM_BLEND = 1.5;
   public static final int SWAY = 0;
   private static final double ELBOW_FWD_DROP = 16.0;
   public static final int FWD = 2;
   public static final int LW = 26;
   private static final double MIN_GAP_BEATS = 0.45;
   public static final int RF = 29;
   private static final String[] KINDS;

   private static double[] footXZ(float[] p, int f) {
      double var2 = f == 32 ? -1.0 : 1.0;
      double var4 = var2 * (p[f] + 2.34);
      double var6 = p[f + 2];
      double var8 = Math.toRadians(p[3]);
      return new double[]{var4 * Math.cos(var8) + var6 * Math.sin(var8), -var4 * Math.sin(var8) + var6 * Math.cos(var8)};
   }

   private static double[] doubles(JsonArray a) {
      double[] var1 = new double[a.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = a.get(var2).getAsDouble();
      }

      return var1;
   }

   private static int upperBound(double[] a, double x) {
      int var3 = 0;
      int var4 = a.length;

      while (var3 < var4) {
         int var5 = var3 + var4 >>> 1;
         if (a[var5] <= x) {
            var3 = var5 + 1;
         } else {
            var4 = var5;
         }
      }

      return var3;
   }

   private static el leg(JsonObject o) {
      return new el(o.get("sig").getAsString(), doubles(o.getAsJsonArray("rest")), o.has("foot") ? o.get("foot").getAsString() : null);
   }

   private static double smooth(double u) {
      u = Math.max(0.0, Math.min(1.0, u));
      return u * u * (3.0 - 2.0 * u);
   }

   static void elbowGuard(float[] p) {
      for (int var1 = 0; var1 < 2; var1++) {
         int var2 = var1 == 0 ? 13 : 22;
         int var3 = var1 == 0 ? 15 : 24;
         double var4 = var1 == 0 ? -1.0 : 1.0;
         double var6 = var4 * -p[var2];
         double var8 = smooth((var6 - 35.0) / 20.0);
         if (!(var8 <= 0.0)) {
            double var10 = var4 * p[var3];
            double var12 = var4 * p[var2 - 1];
            double var14 = 84.0 - Math.max(14.0 * smooth((var6 - 60.0) / 50.0), 16.0 * smooth((var12 - 30.0) / 18.0));
            double var16 = var14 - var10;
            double var18 = var16 < 40.0 ? var14 - 4.0 * Math.log1p(Math.exp(var16 / 4.0)) : var10;
            p[var3] = (float)(var4 * (var10 + (var18 - var10) * var8));
         }
      }
   }

   private static int cell(double[] axis, double v, double[] frac) {
      int var4 = axis.length;
      if (v <= axis[0]) {
         frac[0] = 0.0;
         return 0;
      } else if (v >= axis[var4 - 1]) {
         frac[0] = 1.0;
         return var4 - 2;
      } else {
         for (int var5 = 0; var5 < var4 - 1; var5++) {
            if (v <= axis[var5 + 1]) {
               frac[0] = (v - axis[var5]) / (axis[var5 + 1] - axis[var5]);
               return var5;
            }
         }

         frac[0] = 1.0;
         return var4 - 2;
      }
   }

   private static void put(Map<String, float[][]> bones, String name, float[] c, int at) {
      bones.put(name, new float[][]{{c[at], c[at + 1], c[at + 2]}, null, null});
   }

   private static double[] lookup(float[] t, double o, double f, double u) {
      double[] var7 = new double[1];
      double[] var8 = new double[1];
      double[] var9 = new double[1];
      int var10 = cell(gOut, o, var7);
      int var11 = cell(gFwd, f, var8);
      int var12 = cell(gUp, u, var9);
      int var13 = gFwd.length;
      int var14 = gUp.length;
      double[] var15 = new double[7];

      for (int var16 = 0; var16 < 2; var16++) {
         double var17 = var16 == 0 ? 1.0 - var7[0] : var7[0];

         for (int var19 = 0; var19 < 2; var19++) {
            double var20 = var19 == 0 ? 1.0 - var8[0] : var8[0];

            for (int var22 = 0; var22 < 2; var22++) {
               double var23 = var17 * var20 * (var22 == 0 ? 1.0 - var9[0] : var9[0]);
               if (var23 != 0.0) {
                  int var25 = (((var10 + var16) * var13 + var11 + var19) * var14 + var12 + var22) * 7;

                  for (int var26 = 0; var26 < 7; var26++) {
                     var15[var26] += var23 * t[var25 + var26];
                  }
               }
            }
         }
      }

      return var15;
   }

   private static float[] channelsLifted(ek kit, em p, rW song, double b) {
      return lifted(x -> channels(kit, p, song, x), b);
   }

   private static float[] channels(ek kit, em p, rW song, double b) {
      float[] var5 = kit.groove().at(b);
      if (b < p.first) {
         var5 = lerp(kit.warmup().at(b), var5, smooth((b - (p.first - 1.5)) / 1.5));
      }

      float[] var6 = offsets(p, b);

      for (int var7 = 0; var7 < song.comboCount(); var7++) {
         double var8 = b - song.beatAt(song.comboStartMs(var7));
         if (var8 >= 0.0 && var8 < 8.0) {
            double var10 = smooth(Math.min(var8, 8.0 - var8) / 0.75);
            var6 = lerp(var6, kit.combos()[song.comboKind(var7) % kit.combos().length].at(var8), var10);
         }
      }

      float[] var12 = new float[35];

      for (int var13 = 0; var13 < 35; var13++) {
         var12[var13] = var5[var13] + var6[var13];
      }

      if (b > p.end) {
         var12 = lerp(var12, (float[])kit.finale().clone(), smooth((b - p.end) / 1.5));
      }

      elbowGuard(var12);
      return var12;
   }

   private static void foot(Map<String, float[][]> bones, el leg, double[] q) {
      if (leg.foot() != null) {
         bones.put(leg.foot(), new float[][]{{(float)q[4], (float)q[5], (float)q[6]}, null, null});
      }
   }

   private static Map<String, float[][]> body(eo rig, float[] c) {
      double var2 = c[1];
      double[][] var4 = legs(rig, c, var2);
      double var5 = 0.0;

      for (int var7 = 0; var7 < 2; var7++) {
         int var8 = var7 == 0 ? 29 : 32;
         double var9 = Math.min(1.0, Math.max(0.0, 1.0 - c[var8 + 1] / 0.8));
         var5 = Math.max(var5, var9 * var4[1 + var7][3]);
      }

      if (var5 > 0.0) {
         var4 = legs(rig, c, var2 - var5);
      }

      HashMap var11 = new HashMap();
      double[] var12 = var4[0];
      double[] var13 = var4[1];
      double[] var10 = var4[2];
      var11.put("ALL", new float[][]{{0.0F, c[3] + c[4], 0.0F}, {(float)var12[0], (float)var12[1], (float)var12[2]}, null});
      put(var11, "Body", c, 5);
      put(var11, "Head", c, 8);
      put(var11, "RightArm", c, 11);
      put(var11, "bone4", c, 14);
      put(var11, "bone5", c, 17);
      put(var11, "LeftArm", c, 20);
      put(var11, "bone18", c, 23);
      put(var11, "bone19", c, 26);
      var11.put("RightLeg", new float[][]{{(float)var13[0], 0.0F, (float)var13[1]}, null, null});
      var11.put("r_lowerleg3", new float[][]{{(float)var13[2], 0.0F, 0.0F}, null, null});
      var11.put("LeftLeg", new float[][]{{(float)var10[0], 0.0F, (float)var10[1]}, null, null});
      var11.put("r_lowerleg2", new float[][]{{(float)var10[2], 0.0F, 0.0F}, null, null});
      foot(var11, rig.right(), var13);
      foot(var11, rig.left(), var10);
      return var11;
   }

   static Map<String, float[][]> body(GirlEntity girl, float[] c) {
      kits();
      eo var2 = RIGS.getOrDefault(girl.rigId(), RIGS.get("bonfie"));
      return var2 == null ? null : body(var2, c);
   }

   private static double wrap(double d) {
      d = (d + 180.0) % 360.0;
      if (d < 0.0) {
         d += 360.0;
      }

      return d - 180.0;
   }

   private static float[] lerp(float[] a, float[] b, double w) {
      float[] var4 = new float[35];

      for (int var5 = 0; var5 < 35; var5++) {
         var4[var5] = (float)(a[var5] + (b[var5] - a[var5]) * w);
      }

      var4[3] = (float)(a[3] + wrap(b[3] - a[3]) * w);
      return var4;
   }

   private static void readKits(JsonObject songs, Map<String, ek> out) {
      for (Entry var3 : songs.entrySet()) {
         JsonObject var4 = ((JsonElement)var3.getValue()).getAsJsonObject();
         JsonObject var5 = var4.getAsJsonObject("moves");
         ej[][] var6 = new ej[KINDS.length][];

         for (int var7 = 0; var7 < KINDS.length; var7++) {
            JsonArray var8 = var5.getAsJsonArray(KINDS[var7]);
            var6[var7] = new ej[]{new ej(var8.get(0).getAsJsonObject(), false), new ej(var8.get(1).getAsJsonObject(), false)};
         }

         JsonArray var10 = var4.getAsJsonArray("combos");
         ej[] var11 = new ej[var10.size()];

         for (int var9 = 0; var9 < var11.length; var9++) {
            var11[var9] = new ej(var10.get(var9).getAsJsonObject(), false);
         }

         out.put(
            (String)var3.getKey(),
            new ek(
               new ej(var4.getAsJsonObject("groove"), true), new ej(var4.getAsJsonObject("warmup"), true), var6, var11, floats(var4.getAsJsonArray("finale"))
            )
         );
      }
   }

   private static float[] mirror(float[] v) {
      float[] var1 = new float[35];

      for (int var2 = 0; var2 < 35; var2++) {
         var1[var2] = v[MIRROR_SRC[var2]] * MIRROR_SIGN[var2];
      }

      return var1;
   }

   private static synchronized Map<String, ek> kits() {
      if (kits != null) {
         return kits;
      } else {
         HashMap var0 = new HashMap();

         try (InputStreamReader var1 = new InputStreamReader(
               ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", "ddr_dance.json")).orElseThrow()).method_14482(),
               StandardCharsets.UTF_8
            )) {
            JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject();
            readKits(var2.getAsJsonObject("songs"), var0);
            readRigs(var2);
         } catch (Exception var9) {
            LoggerFactory.getLogger("bonfie").error("DDR: не прочитан танец ddr_dance.json", var9);
         }

         try (InputStreamReader var10 = new InputStreamReader(
               ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", "ddr_celestia_dance.json")).orElseThrow())
                  .method_14482(),
               StandardCharsets.UTF_8
            )) {
            JsonObject var11 = JsonParser.parseReader(var10).getAsJsonObject();
            readKits(var11.getAsJsonObject("songs"), var0);
            readRigs(var11);
         } catch (Exception var6) {
            LoggerFactory.getLogger("bonfie").error("DDR: не прочитан личный танец Селестии", var6);
         }

         kits = var0;
         return var0;
      }
   }

   private static float[] move(em p, int k, double b) {
      double var4 = b - p.beat[k];
      if (p.hold[k] > 0.0 && var4 > 0.12) {
         var4 = var4 < 0.12 + p.hold[k] ? 0.12 : var4 - p.hold[k];
      }

      float[] var6 = p.clip[k].at(var4);
      float var7 = (float)p.amp[k];

      for (int var8 = 0; var8 < 35; var8++) {
         var6[var8] *= var7;
      }

      return p.mirror[k] ? mirror(var6) : var6;
   }

   private static float[] floats(JsonArray a) {
      float[] var1 = new float[a.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = a.get(var2).getAsFloat();
      }

      return var1;
   }

   private static em plan(rW song, rS notes, ek kit) {
      if (plan != null && plan.notes == notes && plan.song == song) {
         return plan;
      } else {
         ArrayList var3 = new ArrayList();
         int[] var4 = new int[5];
         double var5 = Double.NaN;
         double var7 = Double.NaN;
         int var9 = notes == null ? 0 : notes.size();
         int var10 = 0;

         while (var10 < var9) {
            int var11 = notes.timeMs[var10];
            int var12 = 0;
            int var13 = 0;

            int var14;
            for (var14 = var10; var14 < var9 && notes.timeMs[var14] == var11; var14++) {
               var12 |= 1 << notes.lane[var14];
               var13 = Math.max(var13, notes.holdMs[var14]);
            }

            var10 = var14;
            double var15 = song.beatAt(var11);
            if (Double.isNaN(var5) || !(var15 - var5 < 0.45) && !(var11 - var7 < 190.0)) {
               int var17;
               int var18;
               if (Integer.bitCount(var12) >= 2) {
                  var17 = 4;
                  var18 = 3;
               } else {
                  var17 = Integer.numberOfTrailingZeros(var12);
                  var18 = var17 == 3 ? 0 : var17;
               }

               Object var19 = var4[var17]++;
               boolean var20 = var17 == 3 || var17 != 0 && var19 / 2 % 2 == 1;
               var3.add(new double[]{var15, var18, var19 % 2, var20 ? 1.0 : 0.0, var13 > 0 ? Math.min(6.0, var13 / song.beatMs) : 0.0});
               var5 = var15;
               var7 = var11;
            }
         }

         em var21 = new em();
         int var22 = var3.size();
         var21.notes = notes;
         var21.song = song;
         var21.beat = new double[var22];
         var21.amp = new double[var22];
         var21.pre = new double[var22];
         var21.start = new double[var22];
         var21.hold = new double[var22];
         var21.clip = new ej[var22];
         var21.kind = new int[var22];
         var21.mirror = new boolean[var22];

         for (int var23 = 0; var23 < var22; var23++) {
            double[] var25 = (double[])var3.get(var23);
            var21.beat[var23] = var25[0];
            var21.clip[var23] = kit.moves()[(int)var25[1]][(int)var25[2]];
            var21.kind[var23] = (int)var25[1];
            var21.mirror[var23] = var25[3] > 0.0;
            var21.hold[var23] = var25[4];
         }

         for (int var24 = 0; var24 < var22; var24++) {
            double var26 = var24 > 0 ? var21.beat[var24] - var21.beat[var24 - 1] : 99.0;
            double var27 = var24 + 1 < var22 ? var21.beat[var24 + 1] - var21.beat[var24] : 99.0;
            var21.amp[var24] = Math.min(1.0, Math.max(0.55, 0.5 + 0.5 * Math.min(var26, var27)));
            var21.pre[var24] = Math.min(-var21.clip[var24].u0, 0.85 * var26);
            var21.start[var24] = var21.beat[var24] - var21.pre[var24];
         }

         var21.first = var22 > 0 ? var21.beat[0] : song.beatAt(song.startMs);
         var21.end = Math.round(song.beatAt(song.endMs));
         plan = var21;
         return var21;
      }
   }

   private static double weight(em p, int k, double b) {
      if (p.pre[k] <= 1.0E-6) {
         return b >= p.beat[k] ? 1.0 : 0.0;
      } else {
         return smooth((b - p.start[k]) / (0.85 * p.pre[k]));
      }
   }

   private static double[][] legs(eo rig, float[] p, double rise) {
      double var4 = rig.scale();
      double[] var6 = rig.p0();
      double var7 = Math.toRadians(p[3] + p[4]);
      double var9 = Math.toRadians(p[3]);
      double var11 = Math.cos(var7);
      double var13 = Math.sin(var7);
      double var15 = Math.cos(var9);
      double var17 = Math.sin(var9);
      double[] var19 = new double[]{-p[0] * var4, rise * var4, -p[2] * var4};
      double[][] var20 = new double[][]{var19, null, null};

      for (int var21 = 0; var21 < 2; var21++) {
         el var22 = var21 == 0 ? rig.right() : rig.left();
         int var23 = var21 == 0 ? 29 : 32;
         double var24 = var21 == 0 ? -1.0 : 1.0;
         double var26 = var22.rest()[0] - var6[0];
         double var28 = var22.rest()[1] - var6[1];
         double var30 = var22.rest()[2] - var6[2];
         double var32 = var26 + var24 * p[var23] * var4;
         double var34 = var28 + p[var23 + 1] * var4;
         double var36 = var30 - p[var23 + 2] * var4;
         double var38 = var15 * var32 + var17 * var36;
         double var42 = -var17 * var32 + var15 * var36;
         double var44 = var38 - var19[0];
         double var46 = var34 - var19[1];
         double var48 = var42 - var19[2];
         double var50 = var11 * var44 - var13 * var48;
         double var54 = var13 * var44 + var11 * var48;
         double var56 = var50 - var26;
         double var58 = var46 - var28;
         double var60 = var54 - var30;
         var20[1 + var21] = lookup(GRIDS.get(var22.sig()), var24 * var56 / var4, -var60 / var4, var58 / var4);
      }

      return var20;
   }

   static {
      for (int var0 = 0; var0 < 35; var0++) {
         MIRROR_SRC[var0] = var0;
         MIRROR_SIGN[var0] = 1.0F;
      }

      for (int var3 : new int[]{0, 3, 4, 6, 7, 9, 10}) {
         MIRROR_SIGN[var3] = -1.0F;
      }

      int[][] var7 = new int[][]{{11, 20}, {14, 23}, {17, 26}};

      for (int[] var4 : var7) {
         for (int var5 = 0; var5 < 3; var5++) {
            MIRROR_SRC[var4[0] + var5] = var4[1] + var5;
            MIRROR_SRC[var4[1] + var5] = var4[0] + var5;
            if (var5 > 0) {
               MIRROR_SIGN[var4[0] + var5] = -1.0F;
               MIRROR_SIGN[var4[1] + var5] = -1.0F;
            }
         }
      }

      for (int var9 = 0; var9 < 3; var9++) {
         MIRROR_SRC[29 + var9] = 32 + var9;
         MIRROR_SRC[32 + var9] = 29 + var9;
      }

      KINDS = new String[]{"left", "down", "up", "jump"};
      GRIDS = new HashMap<>();
      RIGS = new HashMap<>();
      gOut = new double[]{0.0};
      gFwd = new double[]{0.0};
      gUp = new double[]{0.0};
   }

   static float[] lifted(DoubleFunction<float[]> channelsAt, double b) {
      byte var3 = 5;
      float[][] var4 = new float[2 * var3 + 1][];

      for (int var5 = -var3; var5 <= var3; var5++) {
         var4[var5 + var3] = (float[])channelsAt.apply(b + var5 * 0.075);
      }

      float[] var20 = (float[])var4[var3].clone();

      for (int var9 : new int[]{29, 32}) {
         double var10 = 0.0;

         for (int var12 = -3; var12 <= 3; var12++) {
            double[] var13 = footXZ(var4[var3 + var12 - 2], var9);
            double[] var14 = footXZ(var4[var3 + var12], var9);
            double[] var15 = footXZ(var4[var3 + var12 + 2], var9);
            double var16 = Math.max(Math.hypot(var14[0] - var13[0], var14[1] - var13[1]), Math.hypot(var15[0] - var14[0], var15[1] - var14[1])) / 0.15;
            double var18 = Math.min(2.2, Math.max(0.0, (var16 - 0.25) * 0.6));
            var10 = Math.max(var10, var18 * (1.0 - Math.abs(var12) / 4.0));
         }

         var20[var9 + 1] = (float)Math.max((double)var20[var9 + 1], var10);
      }

      return var20;
   }

   private static float[] offsets(em p, double b) {
      int var3 = upperBound(p.start, b) - 1;
      if (var3 < 0) {
         return new float[35];
      } else {
         int var4 = var3;

         while (var4 > Math.max(0, var3 - 8) && weight(p, var4, b) < 1.0) {
            var4--;
         }

         double var5 = weight(p, var4, b);
         float[] var7 = move(p, var4, b);
         if (var5 < 1.0) {
            var7 = lerp(new float[35], var7, var5);
         }

         for (int var8 = var4 + 1; var8 <= var3; var8++) {
            var7 = lerp(var7, move(p, var8, b), weight(p, var8, b));
         }

         return var7;
      }
   }

   private static void readRigs(JsonObject root) {
      JsonObject var1 = root.getAsJsonObject("rig");
      gOut = doubles(var1.getAsJsonArray("out"));
      gFwd = doubles(var1.getAsJsonArray("fwd"));
      gUp = doubles(var1.getAsJsonArray("up"));

      for (Entry var3 : root.getAsJsonObject("grids").entrySet()) {
         float[] var4 = new float[gOut.length * gFwd.length * gUp.length * 7];
         int var5 = 0;

         for (JsonElement var7 : ((JsonElement)var3.getValue()).getAsJsonArray()) {
            for (JsonElement var9 : var7.getAsJsonArray()) {
               for (JsonElement var11 : var9.getAsJsonArray()) {
                  for (JsonElement var13 : var11.getAsJsonArray()) {
                     var4[var5++] = var13.getAsFloat();
                  }
               }
            }
         }

         GRIDS.put((String)var3.getKey(), var4);
      }

      for (Entry var15 : root.getAsJsonObject("girls").entrySet()) {
         JsonObject var16 = ((JsonElement)var15.getValue()).getAsJsonObject();
         JsonObject var17 = var16.getAsJsonObject("legs");
         RIGS.put(
            (String)var15.getKey(),
            new eo(var16.get("scale").getAsDouble(), doubles(var16.getAsJsonArray("P0")), leg(var17.getAsJsonObject("R")), leg(var17.getAsJsonObject("L")))
         );
      }
   }

   private ep() {
   }

   public static float hairDrive(rW song, double songMs) {
      double var3 = song.beatAt(songMs);
      double var5 = Math.round(song.beatAt(song.endMs));
      return (float)(Math.sin(Math.PI * var3) * (1.0 - smooth((var3 - var5) / 1.5)));
   }

   static em currentPlan() {
      return plan;
   }

   public static boolean active(GirlEntity girl) {
      return ei.dancingGirl(girl);
   }

   public static Map<String, float[][]> assemble(GirlEntity girl, DoubleFunction<float[]> channelsAt, double beat, boolean guardElbows) {
      float[] var5 = lifted(x -> {
         float[] var4 = (float[])channelsAt.apply(x);
         if (guardElbows) {
            elbowGuard(var4);
         }

         return var4;
      }, beat);
      return body(girl, var5);
   }

   static float fade(float seconds) {
      return (float)smooth(seconds / 0.6F);
   }

   public static en compute(GirlEntity girl, rW song, rS notes, double songMs, float weight) {
      ek var6 = kits().get(song.id());
      String var7 = song.isCelestiaExclusive() && "celestia".equals(girl.girlAssetId()) ? "celestia" : girl.rigId();
      eo var8 = RIGS.getOrDefault(var7, RIGS.get("bonfie"));
      if (var6 != null && var8 != null && !(weight <= 0.0F)) {
         em var9 = plan(song, notes, var6);
         double var10 = song.beatAt(songMs);
         float[] var12 = channelsLifted(var6, var9, song, var10);
         eh.headAndWrists(song, var9, var10, var12);
         Map var13 = body(var8, var12);
         eh.fingers(song, var9, var10, var13);
         return new en(var13, weight);
      } else {
         return null;
      }
   }
}
