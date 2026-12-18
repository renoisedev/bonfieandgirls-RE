package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import net.minecraft.class_3414;

@Environment(EnvType.CLIENT)
public final class pp {
   private static final double[] MARIE_3_SLOW = new double[]{1.0, 1.75, 13.75};
   private static final double RUBIE_1_LOOP_PERIOD = 0.70833;
   private static final double[] MARIE_3_FAST = new double[]{0.5, 1.25, 47.25};
   private static final double MARIE_3_END_LAST = 1.5;
   private static final double[] SCENE_1_END_HITS = new double[]{0.3333, 0.9583, 1.4583, 1.9167};
   private static final double[] ELORA_3_SLOW_HITS = new double[]{0.85};
   private static int stage = -1;
   private static final double RUBIE_3_CLIMAX_HIT = 0.2;
   private static final double RUBIE_3_END_HIT = 0.5;
   private static final double[] ELORA_3_SHIFT_HITS = new double[]{0.65, 1.5, 1.9, 2.2};
   private static final double ELORA_3_END_LAST = 3.3;
   private static final double[] FRENNI_1_SLOW_HITS = new double[]{0.8, 1.45};
   private static final double RUBIE_2_LOOP_PERIOD = 0.54167;
   private static final double[] ELORA_3_END_HITS = new double[]{0.65, 1.75, 3.0};
   private static final double FRENNI_1_FAST_PERIOD = 1.0;
   private static final float FIRST_PERSON_GAIN = 1.45F;
   private static int fingeringIndex;
   private static final double ELORA_2_FAST_PERIOD = 1.0;
   private static int scene = -1;
   private static int sucIndex;
   private static final double[] ELORA_2_INTRO_HITS = new double[]{3.15, 3.7};
   private static final double ELORA_2_SLOW_PERIOD = 1.5;
   private static final double RUBIE_2_CLIMAX_HIT = 0.325;
   private static final double[] MARIE_3_MEDIUM = new double[]{1.0, 2.5, 50.5};
   private static final double RUBIE_2_END_HIT = 0.75;
   private static int doggyPlapIndex;
   private static final double FRENNI_1_END_LAST = 1.15;
   private static final double RUBIE_1_END_HIT = 0.7;
   private static byte soundGirl = -1;
   private static final double[] MARIE_2_SLOW_HITS = new double[]{0.6, 1.5, 2.45, 4.5, 5.45, 7.5, 8.45, 10.5, 11.45, 13.5, 14.45, 16.9};
   private static final double RUBIE_1_LOOP_HIT = 0.3;
   private static final double RUBIE_3_LOOP_PERIOD = 0.58333;
   private static final double[] FRENNI_1_FAST_HITS = new double[]{0.1, 0.75};
   private static final double[] ELORA_2_SHIFT_HITS = new double[]{0.9, 1.35, 2.35, 3.0};
   private static final double[] ELORA_2_FAST_HITS = new double[]{0.3, 0.8};
   private static final double ELORA_3_FAST_PERIOD = 0.875;
   private static final double[] MARIE_2_MEDIUM_HITS = new double[]{
      0.7,
      3.0,
      4.05,
      5.05,
      6.05,
      7.05,
      8.05,
      8.95,
      10.0,
      11.0,
      12.0,
      13.0,
      14.0,
      15.0,
      16.0,
      17.0,
      18.0,
      19.0,
      20.0,
      21.0,
      22.0,
      23.0,
      24.0,
      25.0,
      26.0,
      26.9,
      27.95,
      28.95,
      29.95,
      30.95,
      31.95,
      32.95,
      33.95,
      34.95,
      35.95,
      36.95,
      37.95,
      38.95,
      39.95,
      40.95,
      41.95,
      42.95,
      43.95,
      44.9,
      45.9,
      46.9,
      47.9,
      48.9,
      49.9,
      50.9,
      51.9,
      52.9,
      53.9,
      54.9,
      55.9,
      56.9
   };
   private static final double[] FRENNI_1_END_HITS = new double[]{0.1, 0.75};
   private static final double[] RUBIE_1_INTRO_HITS = new double[]{2.3, 4.6};
   private static po current;
   private static final double[] SCENE_1_SLOW_HITS = new double[]{
      0.5, 1.375, 2.25, 3.125, 4.0, 4.875, 5.75, 6.625, 8.5, 9.375, 10.25, 11.125, 12.0, 12.875, 13.75, 14.625
   };
   private static final double[] MARIE_2_FAST_HITS = new double[]{
      1.0,
      2.95,
      3.7,
      4.45,
      5.2,
      5.95,
      6.7,
      7.45,
      8.2,
      8.95,
      9.7,
      10.45,
      11.2,
      11.95,
      12.7,
      13.45,
      14.2,
      14.95,
      15.7,
      16.45,
      17.2,
      17.95,
      18.7,
      19.45,
      20.2,
      20.95,
      21.7,
      22.45,
      23.2,
      23.95,
      24.7,
      25.45,
      26.2,
      26.95,
      27.7,
      28.45,
      29.2,
      29.95,
      30.7,
      31.45,
      32.2,
      32.95,
      33.7,
      34.45,
      35.2,
      35.95,
      36.7,
      37.45,
      38.2,
      38.95,
      39.7,
      40.45,
      41.2,
      41.95,
      42.7,
      43.45,
      44.2,
      44.95,
      45.7,
      46.45,
      47.2,
      47.95,
      48.7,
      49.45,
      50.2,
      50.95,
      51.7,
      52.45,
      53.2,
      53.95,
      54.7,
      55.45,
      56.2
   };
   private static int stageTicks;
   private static final double FRENNI_1_SLOW_PERIOD = 1.5;
   private static final double[] FRENNI_1_SHIFT_HITS = new double[]{0.5, 0.95, 1.6, 2.05};
   private static final double[] SCENE_1_FAST_HITS = new double[]{0.3333, 0.9583, 1.5417, 2.125};
   private static final double RUBIE_3_LOOP_HIT = 0.325;
   private static final double ELORA_2_END_HIT = 3.0;
   private static final double ELORA_3_SLOW_PERIOD = 1.20833;
   private static final double MARIE_3_END_HIT = 0.5;
   private static final double MARIE_3_SLOW_FIRST = 0.45;
   private static final double RUBIE_2_LOOP_HIT = 0.325;
   private static final double[] ELORA_3_FAST_HITS = new double[]{0.25, 0.55, 0.8};
   private static final double[] ELORA_2_SLOW_HITS = new double[]{0.75};

   private static pm elora3Cue(int stage, int tick) {
      if (stagex == 2 && crossedAny(tick, 1.20833, ELORA_3_SLOW_HITS)) {
         return new pm(pn.DOGGY_PLAP, 0.34F);
      } else if (stagex == 3 && crossedAnyOnce(tick, ELORA_3_SHIFT_HITS)) {
         return new pm(pn.DOGGY_PLAP, 0.4F);
      } else if (stagex == 4 && crossedAny(tick, 0.875, ELORA_3_FAST_HITS)) {
         return new pm(pn.DOGGY_PLAP, 0.45F);
      } else {
         if (stagex == 5) {
            if (crossedOnce(tick, 3.3)) {
               return new pm(pn.SCENE_1_END, 0.5F);
            }

            if (crossedAnyOnce(tick, ELORA_3_END_HITS)) {
               return new pm(pn.DOGGY_PLAP, 0.42F);
            }
         }

         return null;
      }
   }

   private static boolean crossedPeriodic(int tick, double period, double moment) {
      double var5 = tick / 20.0;
      if (var5 < moment) {
         return false;
      } else {
         double var7 = (tick - 1) / 20.0;
         long var9 = (long)Math.floor((var7 - moment) / period);
         long var11 = (long)Math.floor((var5 - moment) / period);
         return var11 > var9;
      }
   }

   public static void tick(class_310 client, GX girl) {
      byte var2 = girl.girl();
      boolean var3 = var2 == 1 && girl.scene() >= 2;
      boolean var4 = var2 == 1 && girl.scene() >= 3;
      if (var2 != 2 && var2 != 3 && var2 != 0 && var2 != 4 && var2 != 5 && var2 != 6 && var2 != 7 && !var3) {
         if (scene >= 0) {
            reset(client);
         }

         ps.tick(client, girl, 0);
      } else {
         if (var2 != soundGirl) {
            reset(client);
            soundGirl = var2;
         }

         byte var5 = girl.scene();
         byte var6 = girl.stage();
         boolean var7 = scene != var5;
         if (var7 || stage != var6) {
            stopCurrent(client);
            stageTicks = 0;
            if (var7) {
               sucIndex = 0;
               fingeringIndex = 0;
               doggyPlapIndex = 0;
            }
         }

         scene = var5;
         stage = var6;
         pm var8 = var2 == 3
            ? (var5 >= 3 ? elora3Cue(var6, stageTicks) : (var5 >= 2 ? elora2Cue(var6, stageTicks) : eloraCue(var6, stageTicks)))
            : (
               var2 == 4
                  ? (
                     var5 >= 4
                        ? frenni4Cue(var6, stageTicks)
                        : (var5 == 3 ? frenni3Cue(var6, stageTicks) : (var5 == 2 ? frenni2Cue(var6, stageTicks) : frenniCue(var6, stageTicks)))
                  )
                  : (
                     var4
                        ? marie3Cue(var6, stageTicks)
                        : (
                           var3
                              ? marieCue(var6, stageTicks)
                              : (
                                 var2 == 0
                                    ? rubieCue(var5, var6, stageTicks)
                                    : (
                                       var2 == 5
                                          ? celestiaCue(var5, var6, stageTicks)
                                          : (var2 == 6 ? fexaCue(var6, stageTicks) : (var2 == 7 ? chikuCue(var6, stageTicks) : cue(var5, var6, stageTicks)))
                                    )
                              )
                        )
                  )
            );
         if (var8 != null) {
            play(client, girl, var8);
         }

         ps.tick(client, girl, var8 == null ? 0 : (var8.kind().ordinal() >= pn.SCENE_1_END.ordinal() ? 2 : 1));
         stageTicks++;
      }
   }

   private static pm marieCue(int stage, int tick) {
      if (stagex == 2 && crossedAnyOnce(tick, MARIE_2_SLOW_HITS)) {
         return new pm(pn.SUC, 0.32F);
      } else if (stagex == 3 && crossedAnyOnce(tick, MARIE_2_MEDIUM_HITS)) {
         return new pm(pn.SUC, 0.38F);
      } else if (stagex == 4 && crossedAnyOnce(tick, MARIE_2_FAST_HITS)) {
         return new pm(pn.SUC, 0.45F);
      } else {
         return stagex == 5 && crossedOnce(tick, 0.4583) ? new pm(pn.SCENE_2_END, 0.5F) : null;
      }
   }

   private static pm frenni4Cue(int stage, int tick) {
      int var2 = stagex - 1;
      if (var2 >= 0 && var2 < pa.KIND.length) {
         double var3 = pa.END_AT[var2];
         if (var3 >= 0.0 && crossedOnce(tick, var3)) {
            return new pm(pn.SCENE_1_END, 0.5F);
         } else if (pa.KIND[var2] == 0) {
            return null;
         } else {
            double var5 = pa.PERIOD[var2];
            boolean var7 = var5 > 0.0 ? crossedAny(tick, var5, pa.HITS[var2]) : crossedAnyOnce(tick, pa.HITS[var2]);
            if (!var7) {
               return null;
            } else {
               float var8 = 0.34F + 0.03F * Math.min(3, var2);
               return new pm(pn.DOGGY_PLAP, var8);
            }
         }
      } else {
         return null;
      }
   }

   private static pm fexaCue(int stage, int tick) {
      int var2 = stagex - 1;
      if (var2 >= 0 && var2 < oX.HITS.length) {
         double var3 = oX.END_AT[var2];
         if (var3 >= 0.0 && crossedOnce(tick, var3)) {
            return new pm(pn.SCENE_1_END, 0.5F);
         } else {
            double var5 = oX.PERIOD[var2];
            boolean var7 = var5 > 0.0 ? crossedAny(tick, var5, oX.HITS[var2]) : crossedAnyOnce(tick, oX.HITS[var2]);
            return var7 ? new pm(pn.DOGGY_PLAP, stagex == 6 ? 0.42F : 0.34F) : null;
         }
      } else {
         return null;
      }
   }

   public static void reset(class_310 client) {
      stopCurrent(client);
      ps.reset(client);
      soundGirl = -1;
      scene = -1;
      stage = -1;
      stageTicks = 0;
      sucIndex = 0;
      fingeringIndex = 0;
      doggyPlapIndex = 0;
   }

   private static pm rubieCue(int scene, int stage, int tick) {
      if (scenex == 1) {
         if (stagex == 1 && crossedAnyOnce(tick, RUBIE_1_INTRO_HITS)) {
            return new pm(pn.SUC, 0.28F);
         } else if (stagex == 2 && crossedPeriodic(tick, 0.70833, 0.3)) {
            return new pm(pn.SUC, 0.38F);
         } else {
            return stagex == 3 && crossedOnce(tick, 0.7) ? new pm(pn.SCENE_2_END, 0.5F) : null;
         }
      } else if (scenex == 2) {
         if (stagex == 1 && crossedPeriodic(tick, 0.54167, 0.325)) {
            return new pm(pn.DOGGY_PLAP, 0.4F);
         } else if (stagex == 2 && crossedOnce(tick, 0.325)) {
            return new pm(pn.DOGGY_PLAP, 0.42F);
         } else {
            return stagex == 2 && crossedOnce(tick, 0.75) ? new pm(pn.SCENE_1_END, 0.5F) : null;
         }
      } else {
         if (scenex == 3) {
            if (stagex == 1 && crossedPeriodic(tick, 0.58333, 0.325)) {
               return new pm(pn.FINGERING, 0.36F);
            }

            if (stagex == 2 && crossedOnce(tick, 0.2)) {
               return new pm(pn.FINGERING, 0.4F);
            }

            if (stagex == 2 && crossedOnce(tick, 0.5)) {
               return new pm(pn.SCENE_3_END, 0.5F);
            }
         }

         return null;
      }
   }

   private static pm chikuCue(int stage, int tick) {
      int var2 = stagex - 1;
      if (var2 >= 0 && var2 < oW.HITS.length) {
         double var3 = oW.PERIOD[var2];
         boolean var5 = var3 > 0.0 ? crossedAny(tick, var3, oW.HITS[var2]) : crossedAnyOnce(tick, oW.HITS[var2]);
         return var5 ? new pm(pn.SUC, stagex == 3 ? 0.45F : 0.32F) : null;
      } else {
         return null;
      }
   }

   private static boolean crossedAny(int tick, double period, double[] moments) {
      for (double var7 : moments) {
         if (crossedPeriodic(tick, period, var7)) {
            return true;
         }
      }

      return false;
   }

   private pp() {
   }

   private static boolean crossedSpan(int tick, double[] span) {
      double var2 = tick / 20.0;
      return var2 <= span[2] + 1.0E-6 && crossedPeriodic(tick, span[0], span[1]);
   }

   private static pm marie3Cue(int stage, int tick) {
      if (stagex != 2 || !crossedOnce(tick, 0.45) && !crossedSpan(tick, MARIE_3_SLOW)) {
         if (stagex == 3 && crossedSpan(tick, MARIE_3_MEDIUM)) {
            return new pm(pn.DOGGY_PLAP, 0.38F);
         } else if (stagex == 4 && crossedSpan(tick, MARIE_3_FAST)) {
            return new pm(pn.DOGGY_PLAP, 0.42F);
         } else {
            if (stagex == 5) {
               if (crossedOnce(tick, 1.5)) {
                  return new pm(pn.SCENE_1_END, 0.5F);
               }

               if (crossedOnce(tick, 0.5)) {
                  return new pm(pn.DOGGY_PLAP, 0.42F);
               }
            }

            return null;
         }
      } else {
         return new pm(pn.DOGGY_PLAP, 0.34F);
      }
   }

   private static pm eloraCue(int stage, int tick) {
      if (stagex == 2 && crossedPeriodic(tick, 1.0, 0.25)) {
         return new pm(pn.SUC, 0.32F);
      } else if (stagex != 3 || !crossedPeriodic(tick, 1.0, 0.1667) && !crossedPeriodic(tick, 1.0, 0.625)) {
         return stagex == 4 && crossedOnce(tick, 0.1667) ? new pm(pn.SCENE_2_END, 0.5F) : null;
      } else {
         return new pm(pn.SUC, 0.45F);
      }
   }

   private static pm frenniCue(int stage, int tick) {
      if (stagex == 2 && crossedAny(tick, 1.5, FRENNI_1_SLOW_HITS)) {
         return new pm(pn.DOGGY_PLAP, 0.34F);
      } else if (stagex == 3 && crossedAnyOnce(tick, FRENNI_1_SHIFT_HITS)) {
         return new pm(pn.DOGGY_PLAP, 0.4F);
      } else if (stagex == 4 && crossedAny(tick, 1.0, FRENNI_1_FAST_HITS)) {
         return new pm(pn.DOGGY_PLAP, 0.45F);
      } else {
         if (stagex == 5) {
            if (crossedOnce(tick, 1.15)) {
               return new pm(pn.SCENE_1_END, 0.5F);
            }

            if (crossedAnyOnce(tick, FRENNI_1_END_HITS)) {
               return new pm(pn.DOGGY_PLAP, 0.42F);
            }
         }

         return null;
      }
   }

   private static pm celestiaCue(int scene, int stage, int tick) {
      int var3 = scenex - 1;
      int var4 = stagex - 1;
      if (var3 < 0 || var3 >= oV.HITS.length || var4 < 0 || var4 >= oV.HITS[var3].length) {
         return null;
      } else if (stagex == 5 && crossedOnce(tick, oV.END_AT[var3])) {
         return new pm(scenex == 3 ? pn.SCENE_3_END : pn.SCENE_1_END, 0.5F);
      } else {
         double[] var5 = oV.HITS[var3][var4];
         double var6 = oV.PERIOD[var3][var4];
         boolean var8 = var6 > 0.0 ? crossedAny(tick, var6, var5) : crossedAnyOnce(tick, var5);
         if (!var8) {
            return null;
         } else {
            float var9 = switch (stagex) {
               case 2 -> 0.34F;
               case 3 -> 0.4F;
               case 4 -> 0.45F;
               default -> 0.42F;
            };
            return new pm(scenex == 3 ? pn.FINGERING : pn.DOGGY_PLAP, var9);
         }
      }
   }

   private static pm frenni3Cue(int stage, int tick) {
      int var2 = stagex - 1;
      if (var2 >= 0 && var2 < oZ.KIND.length) {
         double var3 = oZ.END_AT[var2];
         if (var3 >= 0.0 && crossedOnce(tick, var3)) {
            return new pm(pn.SCENE_1_END, 0.5F);
         } else if (oZ.KIND[var2] == 0) {
            return null;
         } else {
            double var5 = oZ.PERIOD[var2];
            boolean var7 = var5 > 0.0 ? crossedAny(tick, var5, oZ.HITS[var2]) : crossedAnyOnce(tick, oZ.HITS[var2]);
            if (!var7) {
               return null;
            } else {
               float var8 = 0.32F + 0.02F * Math.min(6, var2);
               return new pm(pn.DOGGY_PLAP, var8);
            }
         }
      } else {
         return null;
      }
   }

   private static boolean crossedOnce(int tick, double moment) {
      double var3 = tick / 20.0;
      double var5 = (tick - 1) / 20.0;
      return var5 < moment && var3 >= moment;
   }

   private static void play(class_310 client, GX girl, pm cue) {
      class_3414 var3 = switch (cue.kind()) {
         case SUC -> Hn.bonfieSceneSuc(sucIndex++);
         case FINGERING -> Hn.bonfieSceneFingering(fingeringIndex++);
         case DOGGY_PLAP -> Hn.bonfieSceneDoggyPlap(doggyPlapIndex++);
         case SCENE_1_END -> Hn.BONFIE_SCENE_1_END;
         case SCENE_2_END -> Hn.BONFIE_SCENE_2_END;
         case SCENE_3_END -> Hn.BONFIE_SCENE_3_END;
      };
      stopCurrent(client);
      current = new po(girl, var3, cue.volume());
      client.method_1483().method_4873(current);
   }

   private static boolean crossedAnyOnce(int tick, double[] moments) {
      for (double var5 : moments) {
         if (crossedOnce(tick, var5)) {
            return true;
         }
      }

      return false;
   }

   private static pm cue(int scene, int stage, int tick) {
      if (scenex == 1) {
         if (stagex == 2 && crossedAny(tick, 15.75, SCENE_1_SLOW_HITS)) {
            return new pm(pn.DOGGY_PLAP, 0.34F);
         } else if (stagex == 3 && crossedAny(tick, 2.375, SCENE_1_FAST_HITS)) {
            return new pm(pn.DOGGY_PLAP, 0.42F);
         } else {
            if (stagex == 4) {
               if (crossedOnce(tick, 2.6667)) {
                  return new pm(pn.SCENE_1_END, 0.5F);
               }

               if (crossedAnyOnce(tick, SCENE_1_END_HITS)) {
                  return new pm(pn.DOGGY_PLAP, 0.42F);
               }
            }

            return null;
         }
      } else if (scenex == 2) {
         if (stagex == 2 && crossedPeriodic(tick, 1.0, 0.4167)) {
            return new pm(pn.SUC, 0.32F);
         } else if (stagex == 3 && crossedPeriodic(tick, 0.5, 0.25)) {
            return new pm(pn.SUC, 0.45F);
         } else {
            return stagex == 4 && crossedOnce(tick, 2.6667) ? new pm(pn.SCENE_2_END, 0.5F) : null;
         }
      } else {
         if (scenex == 3) {
            if (stagex == 1 && crossedPeriodic(tick, 1.0, 0.5)) {
               return new pm(pn.FINGERING, 0.34F);
            }

            if (stagex == 2 && crossedPeriodic(tick, 0.5417, 0.25)) {
               return new pm(pn.FINGERING, 0.34F);
            }

            if (stagex == 3 && crossedOnce(tick, 6.5833)) {
               return new pm(pn.SCENE_3_END, 0.5F);
            }
         }

         return null;
      }
   }

   private static pm frenni2Cue(int stage, int tick) {
      int var2 = stagex - 1;
      if (var2 >= 0 && var2 < oY.KIND.length) {
         int var3 = oY.KIND[var2];
         double var4 = oY.END_AT[var2];
         if (var4 >= 0.0 && crossedOnce(tick, var4)) {
            return new pm(var3 == 2 ? pn.SCENE_2_END : pn.SCENE_1_END, 0.5F);
         } else if (var3 != 0 && crossedAnyOnce(tick, oY.HITS[var2])) {
            int var6 = Math.floorMod(var2, 7);
            float var7 = 0.3F + 0.04F * Math.min(4, Math.max(0, var6 - 1));
            return new pm(var3 == 2 ? pn.SUC : pn.DOGGY_PLAP, var7);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void stopCurrent(class_310 client) {
      if (current != null) {
         current.finish();
         client.method_1483().method_4870(current);
         current = null;
      }
   }

   private static pm elora2Cue(int stage, int tick) {
      if (stagex == 1 && crossedAnyOnce(tick, ELORA_2_INTRO_HITS)) {
         return new pm(pn.FINGERING, 0.3F);
      } else if (stagex == 2 && crossedAny(tick, 1.5, ELORA_2_SLOW_HITS)) {
         return new pm(pn.FINGERING, 0.34F);
      } else if (stagex == 3 && crossedAnyOnce(tick, ELORA_2_SHIFT_HITS)) {
         return new pm(pn.FINGERING, 0.4F);
      } else if (stagex == 4 && crossedAny(tick, 1.0, ELORA_2_FAST_HITS)) {
         return new pm(pn.FINGERING, 0.45F);
      } else {
         return stagex == 5 && crossedOnce(tick, 3.0) ? new pm(pn.SCENE_3_END, 0.5F) : null;
      }
   }
}
