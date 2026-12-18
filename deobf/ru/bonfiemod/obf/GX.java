package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_238;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2604;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.keyframe.event.ParticleKeyframeEvent;
import software.bernie.geckolib.util.GeckoLibUtil;

public class GX extends class_1297 implements GeoEntity {
   private static final double[][] FRENNI_3_CENTRE = new double[][]{
      {0.0, 1.45, 0.37},
      {0.0, 1.08, 0.17},
      {0.0, 1.23, 0.7},
      {0.0, 1.24, 1.01},
      {0.0, 1.2, 1.56},
      {0.0, 1.09, 2.14},
      {0.0, 1.11, 2.12},
      {0.0, 1.0, 2.32},
      {0.0, 1.01, 2.33}
   };
   private static final boolean[][][] LOOPS = new boolean[][][]{
      {{false, true, false}, {true, false, true}, {true, false, true}},
      {{false, false, false, false, false, false, false}, {false, false, false, false, false}, {false, false, false, false, false}},
      {{false, true, true, false}, {false, true, true, false}, {true, true, false}},
      {{false, true, true, false}, {false, true, false, true, false}, {false, true, false, true, false}},
      {{false, true, false, true, false}, new boolean[20], {false, true, false, true, false, true, false, true, false}, {false, true, false, true, false}},
      {{false, true, false, true, false}, {false, true, false, true, false}, {false, true, false, true, false}},
      {{false, false, false, true, false, true, false}},
      {{false, true, true, false}}
   };
   private static final double[][] CHIKU_1_CENTRE = new double[][]{{-0.089, 1.511, 0.492}, {-0.172, 1.025, 0.509}, {-0.062, 1.025, 0.511}, {0.0, 1.113, 0.578}};
   private static final double[][][] LOOP_CLIP_SECONDS = new double[][][]{
      {{0.0, 0.70833, 0.0}, {0.54167, 0.0, 1.89394}, {0.58333, 0.0, 1.75}},
      {{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0}, {0.0, 0.0, 0.0, 0.0, 0.0}, {0.0, 0.0, 0.0, 0.0, 0.0}},
      {{0.0, 15.75, 2.375, 0.0}, {0.0, 1.0, 0.5, 0.0}, {1.0, 0.5417, 0.0}},
      {{0.0, 1.0, 1.0, 0.0}, {0.0, 1.5, 0.0, 1.0, 0.0}, {0.0, 1.20833, 0.0, 0.875, 0.0}},
      {{0.0, 1.5, 0.0, 1.0, 0.0}, new double[20], {0.0, 1.125, 0.0, 0.75, 0.0, 1.54167, 0.0, 0.91667, 0.0}, {0.0, 0.70833, 0.0, 0.54167, 0.0}},
      {{0.0, 15.33333, 0.0, 9.0, 0.0}, {0.0, 24.75, 0.0, 15.0, 0.0}, {0.0, 22.54167, 0.0, 11.25, 0.0}},
      {{0.0, 0.0, 0.0, 0.5, 0.0, 1.0, 0.0}},
      {{0.0, 3.41667, 0.95833, 0.0}}
   };
   private static final int CELESTIA_PARTICLE_COUNT = 100;
   public static final byte GIRL_CHIKU = 7;
   public static final byte LOOK_NUDE = 1;
   private int playbackKey;
   private static final float FRENNI_3_EYE_FORWARD = 0.0F;
   public static final byte LOOK_FULL_NUDE = 2;
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   private static final double[][] FEXA_1_CENTRE = new double[][]{
      {0.102, 1.471, 0.703},
      {-0.023, 1.415, 0.339},
      {0.044, 1.068, -0.738},
      {-0.018, 0.925, -0.76},
      {0.015, 0.841, -0.838},
      {0.141, 0.898, -0.706},
      {0.083, 0.928, -0.758}
   };
   private static final float[] CELESTIA_SCENE_AFFECTION = new float[]{60.0F, 80.0F, 100.0F};
   private static final double CELESTIA_PARTICLE_RADIUS = 0.5;
   public static final byte LOOK_OVERHAUL_NUDE = 3;
   private static final class_2940<Byte> SCENE = class_2945.method_12791(GX.class, class_2943.field_13319);
   public static final byte STAGE_INTRO = 1;
   public static final byte STAGE_SECOND = 2;
   private static final class_2940<Byte> PART = class_2945.method_12791(GX.class, class_2943.field_13319);
   private static final float[] CHIKU_SCENE_AFFECTION = new float[]{60.0F};
   public static final byte PART_EXTRA = 2;
   private static final float[] ELORA_SCENE_AFFECTION = new float[]{60.0F, 80.0F, 100.0F};
   private static final class_2940<Byte> GIRL = class_2945.method_12791(GX.class, class_2943.field_13319);
   public static final byte STAGE_LOOP = 2;
   public static final byte SCENE_FIRST = 1;
   public static final byte GIRL_RUBIE = 0;
   public static final byte GIRL_BONFIE = 2;
   private static final float[] FEXA_SCENE_AFFECTION = new float[]{80.0F};
   public static final byte STAGE_THIRD = 3;
   public static final byte GIRL_CELESTIA = 5;
   public static final byte GIRL_MARIE = 1;
   public static final int LOOK_COUNT = 4;
   public static final byte PART_PLAYER = 1;
   private static final double CELESTIA_PARTICLE_SPEED = 0.15;
   private static final float FRENNI_2_EYE_FORWARD = 0.2F;
   private static final int[] FRENNI_2_CUTS = new int[]{7, 14};
   public static final byte PART_GIRL = 0;
   private static final float[] FRENNI_SCENE_AFFECTION = new float[]{60.0F, 80.0F, 100.0F, 100.0F};
   private static final class_2940<Byte> STAGE = class_2945.method_12791(GX.class, class_2943.field_13319);
   private static final float[] BONFIE_SCENE_AFFECTION = new float[]{60.0F, 80.0F, 100.0F};
   public static final byte SCENE_LAST = 3;
   public static final byte LOOK_MORNING_STAR = 0;
   private static final float[] MARIE_SCENE_AFFECTION = new float[]{0.0F, 60.0F, 80.0F};
   private static final String[][][] STAGES = new String[][][]{
      {
            {"animation.rubie_scene1.intro", "animation.rubie_scene1.loop", "animation.rubie_scene1.end"},
            {"animation.rubie_scene2.loop", "animation.rubie_scene2.climax", "animation.rubie_scene2.after"},
            {"animation.rubie_scene3.loop", "animation.rubie_scene3.climax", "animation.rubie_scene3.after"}
      },
      {
            {
                  "animation.marie_scene1.start",
                  "animation.marie_scene1.slow",
                  "animation.marie_scene1.slow_loop",
                  "animation.marie_scene1.fast",
                  "animation.marie_scene1.fast_loop",
                  "animation.marie_scene1.cum",
                  "animation.marie_scene1.end"
            },
            {
                  "animation.marie_scene2.intro",
                  "animation.marie_scene2.slow",
                  "animation.marie_scene2.medium",
                  "animation.marie_scene2.fast",
                  "animation.marie_scene2.end"
            },
            {
                  "animation.marie_scene3.intro",
                  "animation.marie_scene3.slow",
                  "animation.marie_scene3.medium",
                  "animation.marie_scene3.fast",
                  "animation.marie_scene3.end"
            }
      },
      {
            {"animation.bonfie_scene1.intro", "animation.bonfie_scene1.slow", "animation.bonfie_scene1.fast", "animation.bonfie_scene1.end"},
            {"animation.bonfie_scene2.intro", "animation.bonfie_scene2.slow", "animation.bonfie_scene2.fast", "animation.bonfie_scene2.end"},
            {"animation.bonfie_scene3.slow", "animation.bonfie_scene3.fast", "animation.bonfie_scene3.end"}
      },
      {
            {"animation.elora_scene1.intro", "animation.elora_scene1.slow", "animation.elora_scene1.fast", "animation.elora_scene1.end"},
            {
                  "animation.elora_scene2.intro",
                  "animation.elora_scene2.slow",
                  "animation.elora_scene2.shift",
                  "animation.elora_scene2.fast",
                  "animation.elora_scene2.end"
            },
            {
                  "animation.elora_scene3.intro",
                  "animation.elora_scene3.slow",
                  "animation.elora_scene3.shift",
                  "animation.elora_scene3.fast",
                  "animation.elora_scene3.end"
            }
      },
      {
            {
                  "animation.frenni_scene1.intro",
                  "animation.frenni_scene1.slow",
                  "animation.frenni_scene1.shift",
                  "animation.frenni_scene1.fast",
                  "animation.frenni_scene1.end"
            },
            {
                  "animation.frenni_scene2.legup_start",
                  "animation.frenni_scene2.legup_slow",
                  "animation.frenni_scene2.legup_medium",
                  "animation.frenni_scene2.legup_fast",
                  "animation.frenni_scene2.legup_extreme",
                  "animation.frenni_scene2.legup_cm",
                  "animation.frenni_scene2.cut1",
                  "animation.frenni_scene2.miss_start",
                  "animation.frenni_scene2.miss_slow",
                  "animation.frenni_scene2.miss_medium",
                  "animation.frenni_scene2.miss_fast",
                  "animation.frenni_scene2.miss_extreme",
                  "animation.frenni_scene2.miss_cm",
                  "animation.frenni_scene2.cut2",
                  "animation.frenni_scene2.pz_start",
                  "animation.frenni_scene2.pz_slow",
                  "animation.frenni_scene2.pz_medium",
                  "animation.frenni_scene2.pz_fast",
                  "animation.frenni_scene2.pz_extreme",
                  "animation.frenni_scene2.pz_cm"
            },
            {
                  "animation.frenni_scene3.intro",
                  "animation.frenni_scene3.slow",
                  "animation.frenni_scene3.shift1",
                  "animation.frenni_scene3.medium",
                  "animation.frenni_scene3.shift2",
                  "animation.frenni_scene3.ride",
                  "animation.frenni_scene3.shift3",
                  "animation.frenni_scene3.fast",
                  "animation.frenni_scene3.end"
            },
            {
                  "animation.frenni_scene4.intro",
                  "animation.frenni_scene4.slow",
                  "animation.frenni_scene4.shift",
                  "animation.frenni_scene4.fast",
                  "animation.frenni_scene4.end"
            }
      },
      {
            {
                  "animation.celestia_scene1.intro",
                  "animation.celestia_scene1.slow",
                  "animation.celestia_scene1.shift",
                  "animation.celestia_scene1.fast",
                  "animation.celestia_scene1.end"
            },
            {
                  "animation.celestia_scene2.intro",
                  "animation.celestia_scene2.slow",
                  "animation.celestia_scene2.shift",
                  "animation.celestia_scene2.fast",
                  "animation.celestia_scene2.end"
            },
            {
                  "animation.celestia_scene3.intro",
                  "animation.celestia_scene3.slow",
                  "animation.celestia_scene3.shift",
                  "animation.celestia_scene3.fast",
                  "animation.celestia_scene3.end"
            }
      },
      {
            {
                  "animation.fexa_scene1.intro",
                  "animation.fexa_scene1.approach",
                  "animation.fexa_scene1.settle",
                  "animation.fexa_scene1.slow",
                  "animation.fexa_scene1.shift",
                  "animation.fexa_scene1.fast",
                  "animation.fexa_scene1.end"
            }
      },
      {{"animation.chiku_scene1.intro", "animation.chiku_scene1.slow", "animation.chiku_scene1.fast", "animation.chiku_scene1.end"}}
   };
   public static final byte GIRL_FEXA = 6;
   private static final class_2940<Byte> LOOK = class_2945.method_12791(GX.class, class_2943.field_13319);
   public static final byte GIRL_FRENNI = 4;
   public static final byte GIRL_ELORA = 3;
   private static final class_2940<Integer> OWNER_ID = class_2945.method_12791(GX.class, class_2943.field_13327);
   private static final double[][] FRENNI_4_CENTRE = new double[][]{
      {0.0, 1.37, 0.92}, {0.0, 1.01, 1.85}, {0.0, 0.89, 0.53}, {0.0, 0.37, -0.45}, {0.0, 0.38, -0.23}
   };
   public static final byte STAGE_END = 3;

   public static double[] orbitCentre(byte girl, int scene, int stage) {
      if (girl == 7) {
         int var7 = Math.max(1, Math.min(CHIKU_1_CENTRE.length, stage)) - 1;
         return (double[])CHIKU_1_CENTRE[var7].clone();
      } else if (girl == 6) {
         int var6 = Math.max(1, Math.min(FEXA_1_CENTRE.length, stage)) - 1;
         return (double[])FEXA_1_CENTRE[var6].clone();
      } else if (girl == 5) {
         return scene <= 1 ? new double[]{0.0, 0.96, 0.42} : (scene == 2 ? new double[]{-0.1, 0.97, -1.5} : new double[]{0.0, 1.4, -0.06});
      } else if (girl == 4 && scene >= 3) {
         double[][] var5 = scene == 3 ? FRENNI_3_CENTRE : FRENNI_4_CENTRE;
         int var4 = Math.max(1, Math.min(var5.length, stage)) - 1;
         return (double[])var5[var4].clone();
      } else if (girl == 4 && scene == 2) {
         int var3 = frenni2Pose(stage);
         return var3 == 0 ? new double[]{0.0, 1.22, -0.19} : (var3 == 1 ? new double[]{0.0, 0.72, -0.91} : new double[]{0.0, 0.9, 1.18});
      } else {
         return girl == 4 ? new double[]{0.0, 1.15, -1.05} : new double[]{0.0, 1.15, 0.0};
      }
   }

   public static float eyeForwardBlocks(byte girl, int scene) {
      if (girl == 6) {
         return 0.0F;
      } else if (girl == 4 && scene == 2) {
         return 0.2F;
      } else if (girl == 4 && scene >= 3) {
         return 0.0F;
      } else {
         return girl == 4 ? -0.375F : 0.2F;
      }
   }

   private static int frenni2Pose(int stage) {
      return stage <= FRENNI_2_CUTS[0] ? 0 : (stage <= FRENNI_2_CUTS[1] ? 1 : 2);
   }

   public void setLook(int look) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(LOOK, (byte)(look >= 0 && look < 4 ? look : 0));
      }
   }

   private static void onParticleKeyframe(ParticleKeyframeEvent<GX> event) {
      GX var1 = (GX)event.getAnimatable();
      if (var1.method_37908().field_9236 && var1.girl() == 5 && var1.part() == 0 && "ender".equals(event.getKeyframeData().getEffect())) {
         class_243 var2 = var1.celestiaLocator(event.getKeyframeData().getLocator());
         if (var2 != null) {
            class_2388 var3 = new class_2388(class_2398.field_11217, class_2246.field_10446.method_9564());
            class_1937 var4 = var1.method_37908();
            double var5 = 0.25;

            for (int var7 = 0; var7 < 100; var7++) {
               double var8;
               double var10;
               double var12;
               double var14;
               do {
                  var8 = (var4.field_9229.method_43058() * 2.0 - 1.0) * 0.5;
                  var10 = (var4.field_9229.method_43058() * 2.0 - 1.0) * 0.5;
                  var12 = (var4.field_9229.method_43058() * 2.0 - 1.0) * 0.5;
                  var14 = var8 * var8 + var10 * var10 + var12 * var12;
               } while (var14 > var5 || var14 < 1.0E-6);

               double var16 = 0.15 / Math.sqrt(var14);
               var4.method_8406(var3, var2.field_1352 + var8, var2.field_1351 + var10, var2.field_1350 + var12, var8 * var16, var10 * var16, var12 * var16);
            }
         }
      }
   }

   public class_2596<class_2602> method_18002() {
      return new class_2604(this);
   }

   public int ownerId() {
      return (Integer)this.field_6011.method_12789(OWNER_ID);
   }

   public byte look() {
      byte var1 = (Byte)this.field_6011.method_12789(LOOK);
      return var1 >= 0 && var1 < 4 ? var1 : 0;
   }

   public static int autoOrbitTick(byte girl, int scene) {
      return girl == 4 && scene <= 1 ? 90 : -1;
   }

   protected void method_5693() {
      this.field_6011.method_12784(STAGE, (byte)1);
      this.field_6011.method_12784(SCENE, (byte)1);
      this.field_6011.method_12784(OWNER_ID, -1);
      this.field_6011.method_12784(PART, (byte)0);
      this.field_6011.method_12784(GIRL, (byte)0);
      this.field_6011.method_12784(LOOK, (byte)0);
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public static boolean eyesBlocked(byte girl, int scene, int stage) {
      if (girl == 2) {
         return bonfieEyesBlocked(scene, stage);
      } else if (girl == 6) {
         return stage == 5;
      } else {
         return girl == 4 ? false : girl == 3 && scene >= 2 && stage == 1;
      }
   }

   public void setOwnerId(int id) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(OWNER_ID, id);
      }
   }

   private class_243 celestiaLocator(String name) {
      class_243 var2 = switch (name) {
         case "locator" -> new class_243(0.0, 25.0, 10.0);
         case "locator2" -> new class_243(0.0, 25.0, 25.0);
         case "locator3" -> new class_243(0.0, 25.0, 18.0);
         case "locator4" -> new class_243(0.0, 13.0, -4.0);
         default -> null;
      };
      if (var2 == null) {
         return null;
      } else {
         double var3 = Math.toRadians(this.method_36454());
         double var5 = (Math.cos(var3) * var2.field_1352 + Math.sin(var3) * var2.field_1350) / 16.0;
         double var7 = (Math.sin(var3) * var2.field_1352 - Math.cos(var3) * var2.field_1350) / 16.0;
         return new class_243(this.method_23317() + var5, this.method_23318() + var2.field_1351 / 16.0, this.method_23321() + var7);
      }
   }

   private static int clampGirl(byte girl) {
      return Math.max(0, Math.min(STAGES.length - 1, girl));
   }

   public static boolean poseCut(byte girl, int scene, int stage) {
      if (girl == 4 && scene == 2) {
         for (int var6 : FRENNI_2_CUTS) {
            if (stage == var6) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean method_5679(class_1282 source) {
      return true;
   }

   public void method_5773() {
      this.field_5953 = false;
   }

   public boolean method_5863() {
      return false;
   }

   public byte part() {
      return (Byte)this.field_6011.method_12789(PART);
   }

   public class_238 method_5830() {
      return this.method_5829().method_1009(3.0, 1.5, 3.0);
   }

   public void setScene(int scene) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(SCENE, (byte)clampScene(this.girl(), scene));
      }
   }

   public static boolean hasPlayer(byte girl, int scene) {
      return girl != 1 || scene > 1;
   }

   public void setStage(byte stage) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(STAGE, stage);
      }
   }

   public static boolean glidesCentre(byte girl, int scene) {
      return girl == 6 || girl == 7 || girl == 4 && scene >= 3;
   }

   public static boolean opensFromCut(byte girl, int scene, int stage) {
      return poseCut(girl, scene, stage - 1);
   }

   public void setGirl(byte girl) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(GIRL, (byte)clampGirl(girl));
      }
   }

   public static float requiredAffection(byte girl, int scene) {
      float[] var2 = girl != 2 && girl != 0
         ? (
            girl == 3
               ? ELORA_SCENE_AFFECTION
               : (
                  girl == 1
                     ? MARIE_SCENE_AFFECTION
                     : (
                        girl == 4
                           ? FRENNI_SCENE_AFFECTION
                           : (girl == 5 ? CELESTIA_SCENE_AFFECTION : (girl == 6 ? FEXA_SCENE_AFFECTION : (girl == 7 ? CHIKU_SCENE_AFFECTION : null)))
                     )
               )
         )
         : BONFIE_SCENE_AFFECTION;
      return var2 == null ? 0.0F : var2[Math.max(1, Math.min(var2.length, scene)) - 1];
   }

   public static double loopClipSeconds(byte girl, int scene, int stage) {
      double[] var3 = LOOP_CLIP_SECONDS[clampGirl(girl)][clampScene(girl, scene) - 1];
      return stage >= 1 && stage <= var3.length ? var3[stage - 1] : 0.0;
   }

   public byte scene() {
      return (Byte)this.field_6011.method_12789(SCENE);
   }

   public byte stage() {
      return (Byte)this.field_6011.method_12789(STAGE);
   }

   public static boolean isLoopStage(byte girl, int scene, int stage) {
      boolean[] var3 = LOOPS[clampGirl(girl)][clampScene(girl, scene) - 1];
      return stage >= 1 && stage <= var3.length && var3[stage - 1];
   }

   public void setPart(byte part) {
      if (!this.method_37908().field_9236) {
         this.field_6011.method_12778(PART, part);
      }
   }

   public static double[] orbitCentre(byte girl, int scene) {
      return orbitCentre(girl, scene, 1);
   }

   private static boolean bonfieEyesBlocked(int scene, int stage) {
      return scene == 3 && stage >= 2 || scene == 2 && stage == 1;
   }

   public static boolean isTimedLoop(byte girl, int scene, int stage) {
      return girl == 0 && scene >= 2 && stage == 3 ? false : isLoopStage(girl, scene, stage);
   }

   public static int sceneCount(byte girl) {
      return STAGES[clampGirl(girl)].length;
   }

   public byte girl() {
      return (Byte)this.field_6011.method_12789(GIRL);
   }

   public boolean method_5732() {
      return false;
   }

   public static boolean showsViewHint(byte girl, int scene) {
      return girl != 4;
   }

   public boolean method_31746() {
      return false;
   }

   protected void method_5749(class_2487 nbt) {
   }

   public static boolean closesWithFade(byte girl, int scene) {
      return girl == 2 || girl == 3 || girl == 0 || girl == 4 || girl == 5 || girl == 6 || girl == 7 || girl == 1 && scene >= 2;
   }

   public static int stageCount(byte girl, int scene) {
      return STAGES[clampGirl(girl)][clampScene(girl, scene) - 1].length;
   }

   public void registerControllers(ControllerRegistrar controllers) {
      AnimationController var2 = new AnimationController(
         this,
         "scene",
         0,
         state -> {
            int var2x = clampGirl(this.girl());
            int var3 = clampScene(this.girl(), this.scene());
            String[] var4 = STAGES[var2x][var3 - 1];
            int var5 = Math.max(1, Math.min(var4.length, this.stage())) - 1;
            String var6 = var4[var5];
            int var7 = var2x << 16 | var3 << 8 | var5;
            if (this.playbackKey != var7) {
               if (this.playbackKey != Integer.MIN_VALUE) {
                  state.getController().forceAnimationReset();
               }

               this.playbackKey = var7;
            }

            return LOOPS[var2x][var3 - 1][var5]
               ? state.setAndContinue(RawAnimation.begin().thenLoop(var6))
               : state.setAndContinue(RawAnimation.begin().thenPlayAndHold(var6));
         }
      );
      var2.setParticleKeyframeHandler(GX::onParticleKeyframe);
      controllers.add(new AnimationController[]{var2});
   }

   public GX(class_1299<? extends GX> type, class_1937 world) {
      super(type, world);
      this.playbackKey = Integer.MIN_VALUE;
      this.field_5960 = true;
      this.method_5875(true);
   }

   private static int clampScene(byte girl, int scene) {
      return Math.max(1, Math.min(STAGES[clampGirl(girl)].length, scene));
   }

   protected void method_5652(class_2487 nbt) {
   }
}
