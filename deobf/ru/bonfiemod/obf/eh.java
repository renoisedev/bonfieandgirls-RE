package ru.bonfiemod.obf;

import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.bonfiemod.entity.face.FaceEmotion;

@Environment(EnvType.CLIENT)
public final class eh {
   private static final double G_IN = 0.25;
   private static final float[][][] SHAPES = new float[][][]{eh.SOFT, eh.OPEN, eh.FIST, eh.POINT, eh.PEACE, eh.HORNS};
   private static final float[][] HORNS = with(
      with(eh.FIST, 4, new float[]{0.0F, -9.0F, 42.0F}, new float[]{0.0F, 0.0F, 64.0F}), 2, new float[]{0.0F, 9.0F, 42.0F}, new float[]{0.0F, 0.0F, 64.0F}
   );
   private static final float[][] POINT = with(eh.FIST, 4, new float[]{0.0F, 0.0F, 42.0F}, new float[]{0.0F, 0.0F, 64.0F});
   private static final float NOD = 3.5F;
   private static final double PHRASE_EYES = 16.0;
   private static final double G_OUT = 0.35;
   private static final int G_PEACE = 4;
   private static final double G_HOLD = 0.75;
   private static final float WRIST_BEAT = 6.0F;
   private static final String[] LEFT = new String[]{"bone20", "bone21", "bone26", "bone27", "bone24", "bone25", "bone22", "bone23"};
   private static final double EYES_TO = 15.25;
   private static final double LOOK_PHRASE = 4.0;
   private static final float[][] OPEN = shape(
      new float[][]{
         {0.0F, 0.0F, 42.0F},
         {0.0F, 0.0F, 64.0F},
         {0.0F, 9.0F, 42.0F},
         {0.0F, 0.0F, 64.0F},
         {0.0F, -9.0F, 42.0F},
         {0.0F, 0.0F, 64.0F},
         {0.0F, -14.0F, 34.0F},
         {0.0F, -24.0F, 0.0F}
      }
   );
   private static final String[] RIGHT = new String[]{"bone6", "bone7", "bone8", "bone9", "bone10", "bone11", "bone12", "bone13"};
   private static final int G_OPEN = 1;
   private static final int G_SOFT = 0;
   private static final int G_FIST = 2;
   private static final float BEAT_CURL = 7.0F;
   private static final float[][] SOFT = shape(
      new float[][]{
         {0.0F, 0.0F, 24.0F},
         {0.0F, 0.0F, 38.0F},
         {0.0F, 4.0F, 22.0F},
         {0.0F, 0.0F, 36.0F},
         {0.0F, -4.0F, 26.0F},
         {0.0F, 0.0F, 40.0F},
         {0.0F, -8.0F, 16.0F},
         {0.0F, -12.0F, 0.0F}
      }
   );
   private static final int G_HORNS = 5;
   private static final double LOOK_BLEND = 0.9;
   private static final double HOLD_EYES = 1.5;
   private static final float[][] FIST = shape(
      new float[][]{
         {0.0F, 0.0F, -42.0F},
         {0.0F, 0.0F, -20.0F},
         {0.0F, 0.0F, -42.0F},
         {0.0F, 0.0F, -20.0F},
         {0.0F, 0.0F, -42.0F},
         {0.0F, 0.0F, -20.0F},
         {0.0F, 10.0F, -22.0F},
         {0.0F, -22.0F, 0.0F}
      }
   );
   private static final int G_POINT = 3;
   private static final float[][] PEACE = with(
      with(FIST, 4, new float[]{0.0F, -13.0F, 44.0F}, new float[]{0.0F, 0.0F, 64.0F}), 0, new float[]{0.0F, 13.0F, 44.0F}, new float[]{0.0F, 0.0F, 64.0F}
   );
   private static final float[][] LOOKS = new float[][]{
      {0.0F, 0.0F, 0.0F},
      {-4.0F, 16.0F, 6.0F},
      {-4.0F, -16.0F, -6.0F},
      {-9.0F, 0.0F, 0.0F},
      {3.0F, 10.0F, -9.0F},
      {3.0F, -10.0F, 9.0F},
      {-6.0F, 20.0F, 0.0F},
      {-6.0F, -20.0F, 0.0F}
   };
   private static final int GESTURE_ONE_IN = 3;
   private static final double EYES_FROM = 13.5;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static FaceEmotion[] moods(rW song) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lru/bonfiemod/obf/rW; with value 4
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:356)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1014)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:891)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:91)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1326)
      //
      // Bytecode:
      // 00: getstatic ru/bonfiemod/obf/eg.$SwitchMap$ru$bonfiemod$dance$DanceSong [I
      // 03: aload 0
      // 04: invokevirtual ru/bonfiemod/obf/rW.ordinal ()I
      // 07: iaload
      // 08: tableswitch 189 1 12 64 64 189 64 89 114 139 139 164 164 164 139
      // 48: bipush 3
      // 49: anewarray 87
      // 4c: dup
      // 4d: bipush 0
      // 4e: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // 51: aastore
      // 52: dup
      // 53: bipush 1
      // 54: getstatic ru/bonfiemod/entity/face/FaceEmotion.LAUGH Lru/bonfiemod/entity/face/FaceEmotion;
      // 57: aastore
      // 58: dup
      // 59: bipush 2
      // 5a: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // 5d: aastore
      // 5e: goto db
      // 61: bipush 3
      // 62: anewarray 87
      // 65: dup
      // 66: bipush 0
      // 67: getstatic ru/bonfiemod/entity/face/FaceEmotion.FLIRT Lru/bonfiemod/entity/face/FaceEmotion;
      // 6a: aastore
      // 6b: dup
      // 6c: bipush 1
      // 6d: getstatic ru/bonfiemod/entity/face/FaceEmotion.THOUGHTFUL Lru/bonfiemod/entity/face/FaceEmotion;
      // 70: aastore
      // 71: dup
      // 72: bipush 2
      // 73: getstatic ru/bonfiemod/entity/face/FaceEmotion.FLIRT Lru/bonfiemod/entity/face/FaceEmotion;
      // 76: aastore
      // 77: goto db
      // 7a: bipush 3
      // 7b: anewarray 87
      // 7e: dup
      // 7f: bipush 0
      // 80: getstatic ru/bonfiemod/entity/face/FaceEmotion.FLIRT Lru/bonfiemod/entity/face/FaceEmotion;
      // 83: aastore
      // 84: dup
      // 85: bipush 1
      // 86: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // 89: aastore
      // 8a: dup
      // 8b: bipush 2
      // 8c: getstatic ru/bonfiemod/entity/face/FaceEmotion.FLIRT Lru/bonfiemod/entity/face/FaceEmotion;
      // 8f: aastore
      // 90: goto db
      // 93: bipush 3
      // 94: anewarray 87
      // 97: dup
      // 98: bipush 0
      // 99: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // 9c: aastore
      // 9d: dup
      // 9e: bipush 1
      // 9f: getstatic ru/bonfiemod/entity/face/FaceEmotion.LAUGH Lru/bonfiemod/entity/face/FaceEmotion;
      // a2: aastore
      // a3: dup
      // a4: bipush 2
      // a5: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // a8: aastore
      // a9: goto db
      // ac: bipush 3
      // ad: anewarray 87
      // b0: dup
      // b1: bipush 0
      // b2: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // b5: aastore
      // b6: dup
      // b7: bipush 1
      // b8: getstatic ru/bonfiemod/entity/face/FaceEmotion.THOUGHTFUL Lru/bonfiemod/entity/face/FaceEmotion;
      // bb: aastore
      // bc: dup
      // bd: bipush 2
      // be: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // c1: aastore
      // c2: goto db
      // c5: bipush 3
      // c6: anewarray 87
      // c9: dup
      // ca: bipush 0
      // cb: getstatic ru/bonfiemod/entity/face/FaceEmotion.HAPPY Lru/bonfiemod/entity/face/FaceEmotion;
      // ce: aastore
      // cf: dup
      // d0: bipush 1
      // d1: getstatic ru/bonfiemod/entity/face/FaceEmotion.FLIRT Lru/bonfiemod/entity/face/FaceEmotion;
      // d4: aastore
      // d5: dup
      // d6: bipush 2
      // d7: getstatic ru/bonfiemod/entity/face/FaceEmotion.LAUGH Lru/bonfiemod/entity/face/FaceEmotion;
      // da: aastore
      // db: areturn
   }

   private eh() {
   }

   public static FaceEmotion emotion(GirlEntity girl) {
      if (ei.isActive() && ep.active(girl)) {
         em var1 = ep.currentPlan();
         rW var2 = ei.song();
         if (var1 != null && var1.song == var2) {
            double var3 = var2.beatAt(ei.songMsPrecise());
            if (var3 < var1.first - 1.0) {
               return FaceEmotion.HAPPY;
            } else if (var3 > var1.end) {
               return var3 < var1.end + 2.0 ? FaceEmotion.PET : finaleEmotion(var2);
            } else if (isClosingEyes(var1, var3)) {
               return FaceEmotion.PET;
            } else {
               double var5 = comboWeight(var2, var3);
               if (var5 > 0.5) {
                  return comboEmotion(var2, comboKindAt(var2, var3));
               } else {
                  int var7 = hash((long)Math.floor(var3 / 8.0), var2.ordinal() * 17 + 1);
                  FaceEmotion[] var8 = moods(var2);
                  return var8[Math.floorMod(var7, var8.length)];
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static float[] look(rW song, long phrase) {
      if (phrase < 0L) {
         return LOOKS[0];
      } else {
         int var3 = hash(phrase, song.ordinal() * 31 + 7);
         return (phrase & 1L) == 0L && (var3 & 3) != 0 ? LOOKS[0] : LOOKS[1 + Math.floorMod(var3 >> 2, LOOKS.length - 1)];
      }
   }

   private static float[][] mix(float[][] a, float[][] b, double w) {
      float[][] var4 = new float[a.length][3];

      for (int var5 = 0; var5 < a.length; var5++) {
         for (int var6 = 0; var6 < 3; var6++) {
            var4[var5][var6] = (float)(a[var5][var6] + (b[var5][var6] - a[var5][var6]) * w);
         }
      }

      return var4;
   }

   private static FaceEmotion comboEmotion(rW song, int kind) {
      if (song.isCelestiaExclusive()) {
         return kind == 1 ? FaceEmotion.HAPPY : FaceEmotion.LAUGH;
      } else if (song != rW.ANGEL_OF_DARKNESS && song != rW.TAKE_IT_OFF) {
         return kind == 1 ? FaceEmotion.FLIRT : FaceEmotion.LAUGH;
      } else {
         return FaceEmotion.FLIRT;
      }
   }

   private static boolean isClosingEyes(em p, double b) {
      int var3 = upper(p.beat, b) - 1;
      if (var3 >= 0 && p.hold[var3] >= 1.5 && b > p.beat[var3] + 0.3 && b < p.beat[var3] + p.hold[var3]) {
         return true;
      } else {
         double var4 = b - Math.floor(b / 16.0) * 16.0;
         long var6 = (long)Math.floor(b / 16.0);
         return var4 >= 13.5 && var4 < 15.25 && (hash(var6, p.song.ordinal() + 91) & 1) == 0;
      }
   }

   private static int hash(long a, int salt) {
      long var3 = a * -7046029254386353131L + salt * -4417276706812531889L;
      var3 ^= var3 >>> 31;
      var3 *= -4658895280553007687L;
      var3 ^= var3 >>> 29;
      return (int)(var3 & 2147483647L);
   }

   private static boolean rocky(rW song) {
      return song == rW.BAD_BOY || song == rW.ROCK_MY_BODY || song == rW.MONEY_ON_THE_DASH;
   }

   private static double comboWeight(rW song, double b) {
      for (int var3 = 0; var3 < song.comboCount(); var3++) {
         double var4 = b - song.beatAt(song.comboStartMs(var3));
         if (var4 >= 0.0 && var4 < 8.0) {
            return smooth(Math.min(var4, 8.0 - var4) / 0.75);
         }
      }

      return 0.0;
   }

   private static float[][] with(float[][] base, int at, float[] a, float[] b) {
      float[][] var4 = new float[base.length][];

      for (int var5 = 0; var5 < base.length; var5++) {
         var4[var5] = (float[])base[var5].clone();
      }

      var4[at] = (float[])a.clone();
      var4[at + 1] = (float[])b.clone();
      return var4;
   }

   private static int comboKindAt(rW song, double b) {
      for (int var3 = 0; var3 < song.comboCount(); var3++) {
         double var4 = b - song.beatAt(song.comboStartMs(var3));
         if (var4 >= 0.0 && var4 < 8.0) {
            return song.comboKind(var3);
         }
      }

      return 0;
   }

   private static int[] finaleGestures(rW song) {
      return switch (song) {
         case BLUE, ON_THE_FLOOR -> new int[]{4, 1};
         case BAD_BOY, ROCK_MY_BODY -> new int[]{5, 2};
         default -> new int[]{0, 1};
         case WITHOUT_STOPPING -> new int[]{2, 1};
         case QUEEN_OF_THE_DANCE_FLOOR -> new int[]{1, 3};
         case TANGO, SCARLET_LOVE, QUEEN_OF_THE_NIGHT -> new int[]{0, 1};
         case DRUNK_BAR -> new int[]{1, 4};
         case MONEY_ON_THE_DASH -> new int[]{3, 0};
      };
   }

   private static float[] finaleLook(rW song) {
      return switch (song) {
         case BLUE, ON_THE_FLOOR -> new float[]{-6.0F, 0.0F, 8.0F};
         case BAD_BOY, ROCK_MY_BODY -> new float[]{-8.0F, -10.0F, 0.0F};
         case ANGEL_OF_DARKNESS -> new float[]{5.0F, 12.0F, -8.0F};
         case TAKE_IT_OFF -> new float[]{2.0F, 14.0F, 10.0F};
         case WITHOUT_STOPPING -> new float[]{-5.0F, 4.0F, 0.0F};
         case QUEEN_OF_THE_DANCE_FLOOR -> new float[]{-5.0F, -5.0F, 0.0F};
         case TANGO -> new float[]{-2.0F, -10.0F, 0.0F};
         case SCARLET_LOVE -> new float[]{-3.0F, 6.0F, -2.0F};
         case QUEEN_OF_THE_NIGHT -> new float[]{-4.0F, -8.0F, 0.0F};
         case DRUNK_BAR -> new float[]{-4.0F, 7.0F, 2.0F};
         default -> new float[]{-4.0F, 8.0F, 4.0F};
      };
   }

   private static double frac(double b) {
      return b - Math.floor(b);
   }

   private static double finale(em p, double b) {
      return smooth((b - p.end) / 1.5);
   }

   private static int comboGesture(rW song, int kind) {
      if (song.isCelestiaExclusive()) {
         return switch (song) {
            case WITHOUT_STOPPING -> kind == 0 ? 2 : 1;
            case QUEEN_OF_THE_DANCE_FLOOR -> kind == 1 ? 3 : 1;
            case TANGO, SCARLET_LOVE -> 0;
            case QUEEN_OF_THE_NIGHT -> kind == 1 ? 1 : 0;
            default -> kind == 1 ? 4 : 1;
         };
      } else if (kind == 0) {
         return 1;
      } else if (kind == 1) {
         return rocky(song) ? 5 : 4;
      } else {
         return 3;
      }
   }

   static void headAndWrists(rW song, em p, double b, float[] c) {
      double var5 = 1.0 - finale(p, b);
      double var7 = comboWeight(song, b);
      double var9 = Math.floor(b / 4.0);
      float[] var11 = look(song, (long)var9 - 1L);
      float[] var12 = look(song, (long)var9);
      double var13 = smooth((b - var9 * 4.0) / 0.9);
      float[] var15 = finaleLook(song);
      double var16 = finale(p, b);
      double var18 = 3.5 * (1.0 + var7) * (0.5 + 0.5 * Math.cos((Math.PI * 2) * frac(b))) * var5;

      for (int var20 = 0; var20 < 3; var20++) {
         double var21 = var11[var20] + (var12[var20] - var11[var20]) * var13;
         var21 = var21 * var5 + var15[var20] * var16;
         c[8 + var20] = c[8 + var20] + (float)var21;
      }

      c[8] += (float)var18;
      double var24 = Math.floor(b) % 2.0 == 0.0 ? 1.0 : 0.6;
      double var22 = 6.0 * var24 * (0.5 + 0.5 * Math.cos((Math.PI * 2) * frac(b))) * var5;
      c[19] -= (float)var22;
      c[28] += (float)var22;
   }

   static void fingers(rW song, em p, double b, Map<String, float[][]> bones) {
      float[][] var5 = (float[][])SOFT.clone();
      float[][] var6 = (float[][])SOFT.clone();
      int var7 = upper(p.beat, b + 0.25) - 1;

      for (int var8 = Math.max(0, var7 - 3); var8 <= var7; var8++) {
         int var9 = stepGesture(song, p, var8);
         if (var9 != 0) {
            double var10 = p.beat[var8] + 0.75 + Math.max(0.0, p.hold[var8]);
            double var12 = smooth((b - (p.beat[var8] - 0.25)) / 0.25) * (1.0 - smooth((b - var10) / 0.35));
            if (!(var12 <= 0.0)) {
               boolean var14 = p.kind[var8] == 3;
               boolean var15 = var14 || p.mirror[var8];
               boolean var16 = var14 || !p.mirror[var8];
               if (var15) {
                  var5 = mix(var5, SHAPES[var9], var12);
               }

               if (var16) {
                  var6 = mix(var6, SHAPES[var9], var12);
               }
            }
         }
      }

      double var17 = comboWeight(song, b);
      if (var17 > 0.0) {
         float[][] var18 = SHAPES[comboGesture(song, comboKindAt(song, b))];
         var5 = mix(var5, var18, var17);
         var6 = mix(var6, var18, var17);
      }

      double var19 = 1.0 - finale(p, b);
      float var20 = (float)(7.0 * (0.5 + 0.5 * Math.cos((Math.PI * 2) * frac(b))) * var19);
      double var13 = finale(p, b);
      if (var13 > 0.0) {
         int[] var21 = finaleGestures(song);
         var5 = mix(var5, SHAPES[var21[0]], var13);
         var6 = mix(var6, SHAPES[var21[1]], var13);
      }

      for (int var22 = 0; var22 < RIGHT.length; var22++) {
         float var23 = var22 % 2 == 1 && var22 < 6 ? -var20 : 0.0F;
         bones.put(RIGHT[var22], new float[][]{{var5[var22][0], var5[var22][1], var5[var22][2] + var23}, null, null});
         bones.put(LEFT[var22], new float[][]{{var6[var22][0], -var6[var22][1], -(var6[var22][2] + var23)}, null, null});
      }
   }

   private static double smooth(double u) {
      u = Math.max(0.0, Math.min(1.0, u));
      return u * u * (3.0 - 2.0 * u);
   }

   private static int stepGesture(rW song, em p, int k) {
      int var3 = hash(k, song.ordinal() * 131 + 3);
      if (Math.floorMod(var3, 3) != 0) {
         return 0;
      } else {
         int var4 = var3 >>> 8 & 1;

         return switch (p.kind[k]) {
            case 1 -> var4 == 0 ? 2 : 0;
            case 2 -> var4 == 0 ? 3 : 1;
            case 3 -> 2;
            default -> var4 == 0 ? 1 : (rocky(song) ? 5 : 4);
         };
      }
   }

   private static int upper(double[] a, double x) {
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

   private static float[][] shape(float[][] rows) {
      return rows;
   }

   private static FaceEmotion finaleEmotion(rW song) {
      return switch (song) {
         case BLUE, ON_THE_FLOOR, ROCK_MY_BODY -> FaceEmotion.LAUGH;
         default -> FaceEmotion.FLIRT;
         case WITHOUT_STOPPING, QUEEN_OF_THE_DANCE_FLOOR, DRUNK_BAR -> FaceEmotion.LAUGH;
         case TANGO, SCARLET_LOVE, QUEEN_OF_THE_NIGHT -> FaceEmotion.HAPPY;
      };
   }
}
