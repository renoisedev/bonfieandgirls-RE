package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.Set;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_742;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public class oN extends GeoModel<GX> {
   private static final class_2960 FEXA_EXTRA_MODEL = new class_2960("bonfie", "geo/fexa_scene1_extra.geo.json");
   private static final class_2960[] CELESTIA_ANIMATIONS = new class_2960[]{
      new class_2960("bonfie", "animations/celestia_scene1.animation.json"),
      new class_2960("bonfie", "animations/celestia_scene2.animation.json"),
      new class_2960("bonfie", "animations/celestia_scene3.animation.json")
   };
   private static final class_2960 GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/rubie_scene1.png");
   private static final class_2960 CHIKU_GIRL_MODEL = new class_2960("bonfie", "geo/chiku_scene1.geo.json");
   private static final class_2960 FRENNI4_GIRL_MODEL = new class_2960("bonfie", "geo/frenni_scene4.geo.json");
   private static final class_2960 FRENNI3_ANIMATIONS = new class_2960("bonfie", "animations/frenni_scene3.animation.json");
   private static final class_2960 MARIE3_ANIMATIONS = new class_2960("bonfie", "animations/marie_scene3.animation.json");
   private static final class_2960[] BONFIE_OVERHAUL_ANIMATIONS = new class_2960[]{
      new class_2960("bonfie", "animations/bonfie_scene1_overhaul.animation.json"),
      new class_2960("bonfie", "animations/bonfie_scene2_overhaul.animation.json"),
      new class_2960("bonfie", "animations/bonfie_scene3_overhaul.animation.json")
   };
   private static final class_2960 MARIE_TEXTURE = new class_2960("bonfie", "textures/entity/marie_scene1.png");
   private static final class_2960 FRENNI_ANIMATIONS = new class_2960("bonfie", "animations/frenni_scene1.animation.json");
   private static final class_2960 ELORA2_GIRL_MODEL = new class_2960("bonfie", "geo/elora_scene2.geo.json");
   private static final class_2960 FRENNI2_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene2.png");
   private static final class_2960 ELORA2_ANIMATIONS = new class_2960("bonfie", "animations/elora_scene2.animation.json");
   private static final class_2960 FRENNI2_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene2_extra.png");
   private static final class_2960 ELORA_PLAYER_MODEL = new class_2960("bonfie", "geo/elora_scene1_player.geo.json");
   private static final class_2960[] BONFIE_ANIMATIONS = new class_2960[]{
      new class_2960("bonfie", "animations/bonfie_scene1.animation.json"),
      new class_2960("bonfie", "animations/bonfie_scene2.animation.json"),
      new class_2960("bonfie", "animations/bonfie_scene3.animation.json")
   };
   private static final class_2960 MARIE2_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/marie_scene2_extra.png");
   private static final class_2960 FRENNI4_ANIMATIONS = new class_2960("bonfie", "animations/frenni_scene4.animation.json");
   private static final class_2960[] BONFIE_GIRL_MODELS = new class_2960[]{
      new class_2960("bonfie", "geo/bonfie_morningstar_v2.geo.json"),
      new class_2960("bonfie", "geo/bonfie_nude_scene.geo.json"),
      new class_2960("bonfie", "geo/bonfie_nude_v2_scene.geo.json"),
      new class_2960("bonfie", "geo/bonfie_overhaul_nude.geo.json")
   };
   private static final class_2960 FRENNI2_PLAYER_MODEL = new class_2960("bonfie", "geo/frenni_scene2_player.geo.json");
   private static final class_2960 FEXA_ANIMATIONS = new class_2960("bonfie", "animations/fexa_scene1.animation.json");
   private static final float FRENNI_GLANCE = 0.3F;
   private static final class_2960 ELORA3_ANIMATIONS = new class_2960("bonfie", "animations/elora_scene3.animation.json");
   private static final String[] SLIM_ARMS = new String[]{"leftArmAlex", "rightArmAlex", "leftLowerArmAlex", "rightLowerArmAlex"};
   private static final class_2960 BONFIE_EXTRA_MODEL = new class_2960("bonfie", "geo/bonfie_scene_extra.geo.json");
   private static final float MOUTH_THRESHOLD = 0.12F;
   private static final float[] FRENNI_LID_SULTRY = new float[]{1.0F, 1.0F, 0.0F};
   private static final class_2960 ELORA2_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/elora_scene2_extra.png");
   private static final class_2960 EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/rubie_scene1_extra.png");
   private static final class_2960 ELORA2_PLAYER_MODEL = new class_2960("bonfie", "geo/elora_scene2_player.geo.json");
   private static final class_2960 CHIKU_ANIMATIONS = new class_2960("bonfie", "animations/chiku_scene1.animation.json");
   private static final class_2960 ELORA_EXTRA_MODEL = new class_2960("bonfie", "geo/elora_scene1_extra.geo.json");
   private static final class_2960 FRENNI_PLAYER_MODEL = new class_2960("bonfie", "geo/frenni_scene1_player.geo.json");
   private static final class_2960 CHIKU_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/chiku_scene1_extra.png");
   private static final class_2960 FRENNI_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene1_extra.png");
   private static final class_2960 MARIE2_ANIMATIONS = new class_2960("bonfie", "animations/marie_scene2.animation.json");
   private static final class_2960 CELESTIA_EXTRA_MODEL = new class_2960("bonfie", "geo/celestia_scene_extra.geo.json");
   private static final class_2960 FRENNI2_EXTRA_MODEL = new class_2960("bonfie", "geo/frenni_scene2_extra.geo.json");
   private static final class_2960 GIRL_MODEL = new class_2960("bonfie", "geo/rubie_scene1.geo.json");
   private static final class_2960 CELESTIA_GIRL_MODEL = new class_2960("bonfie", "geo/celestia_scene.geo.json");
   private static final class_2960 ELORA2_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/elora_scene2.png");
   private static final class_2960 CELESTIA_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/celestia_scene_extra.png");
   private static final class_2960 MARIE2_GIRL_MODEL = new class_2960("bonfie", "geo/marie_scene2.geo.json");
   private static final class_2960 MARIE_ANIMATIONS = new class_2960("bonfie", "animations/marie_scene1.animation.json");
   private static final class_2960 FRENNI3_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene3.png");
   private static final class_2960 FRENNI_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene1.png");
   private static final class_2960 FEXA_PLAYER_MODEL = new class_2960("bonfie", "geo/fexa_scene1_player.geo.json");
   private static final class_2960 FRENNI3_GIRL_MODEL = new class_2960("bonfie", "geo/frenni_scene3.geo.json");
   private static final class_2960 CHIKU_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/chiku_scene1.png");
   private static final class_2960 PLAYER_MODEL = new class_2960("bonfie", "geo/rubie_scene1_player.geo.json");
   private static final class_2960 FRENNI_GIRL_MODEL = new class_2960("bonfie", "geo/frenni_scene1.geo.json");
   private static final class_2960 EXTRA_MODEL = new class_2960("bonfie", "geo/rubie_scene1_extra.geo.json");
   private static final class_2960 FRENNI_EXTRA_MODEL = new class_2960("bonfie", "geo/frenni_scene1_extra.geo.json");
   private static final class_2960 FRENNI2_GIRL_MODEL = new class_2960("bonfie", "geo/frenni_scene2.geo.json");
   private static final class_2960 FRENNI4_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene4_extra.png");
   private static final class_2960 ELORA_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/elora_scene1.png");
   private static final class_2960 MARIE_MODEL = new class_2960("bonfie", "geo/marie_scene1.geo.json");
   static final Set<String> BONFIE_HIDDEN = Set.of(
      "Carrot",
      "Cloth",
      "Duster",
      "Watering",
      "broom",
      "carrot_leaves",
      "carrot_low",
      "carrot_mid",
      "carrot_tip",
      "carrot_top",
      "Flash",
      "anger1",
      "cheek1",
      "cheek2",
      "cheek_bright1",
      "cheek_bright2",
      "cheek_warm1",
      "cheek_warm2",
      "eye_dark1",
      "eye_dark2",
      "heart1",
      "heart2",
      "mouth_emo_grin",
      "mouth_emo_open",
      "mouth_emo_sad",
      "mouth_emo_smile",
      "mouth_emo_tight",
      "mouth_live_smile_1",
      "mouth_live_smile_2",
      "mouth_live_smile_3",
      "mouth_live_smile_4",
      "mouth_live_smile_5",
      "mouth_talk_1",
      "mouth_talk_2",
      "pupil_dilation_0_1",
      "pupil_dilation_0_2",
      "pupil_dilation_1_1",
      "pupil_dilation_1_2",
      "pupil_dilation_2_1",
      "pupil_dilation_2_2",
      "pupil_dilation_3_1",
      "pupil_dilation_3_2",
      "pupil_dilation_4_1",
      "pupil_dilation_4_2",
      "pupil_dilation_5_1",
      "pupil_dilation_5_2",
      "pupil_dilation_6_1",
      "pupil_dilation_6_2",
      "pupil_dilation_7_1",
      "pupil_dilation_7_2",
      "shade1",
      "star1",
      "star2",
      "sweat1",
      "tear1",
      "tear2",
      "TeaCup",
      "TeaCup_axis",
      "tea_cup",
      "tea_liquid"
   );
   private static final class_2960 ELORA_GIRL_MODEL = new class_2960("bonfie", "geo/elora_scene1.geo.json");
   private static final class_2960 ELORA_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/elora_scene1_extra.png");
   private static final class_2960 FRENNI3_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene3_extra.png");
   private static final float[] FRENNI_LID_CLOSED = new float[]{2.2F, 1.0F, 0.0F};
   private static final class_2960 CHIKU_EXTRA_MODEL = new class_2960("bonfie", "geo/chiku_scene1_extra.geo.json");
   private static final class_2960 MARIE2_PLAYER_MODEL = new class_2960("bonfie", "geo/marie_scene2_player.geo.json");
   private static final class_2960 CHIKU_PLAYER_MODEL = new class_2960("bonfie", "geo/chiku_scene1_player.geo.json");
   private static final class_2960 FEXA_GIRL_MODEL = new class_2960("bonfie", "geo/fexa_scene1.geo.json");
   private static final class_2960 FEXA_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/fexa_scene1.png");
   private static final class_2960 BONFIE_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/bonfie_scene_extra.png");
   private static final class_2960 ELORA2_EXTRA_MODEL = new class_2960("bonfie", "geo/elora_scene2_extra.geo.json");
   private static final class_2960 FEXA_EXTRA_TEXTURE = new class_2960("bonfie", "textures/entity/fexa_scene1_extra.png");
   private static final class_2960 MARIE2_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/marie_scene2.png");
   private static final class_2960 FRENNI3_EXTRA_MODEL = new class_2960("bonfie", "geo/frenni_scene3_extra.geo.json");
   private static final class_2960 FRENNI3_PLAYER_MODEL = new class_2960("bonfie", "geo/frenni_scene3_player.geo.json");
   private static final class_2960[] RUBIE_ANIMATIONS = new class_2960[]{
      new class_2960("bonfie", "animations/rubie_scene1.animation.json"),
      new class_2960("bonfie", "animations/rubie_scene2.animation.json"),
      new class_2960("bonfie", "animations/rubie_scene3.animation.json")
   };
   private static final String[] FRENNI_TALK = new String[]{"mouth_talk_1", "mouth_talk_2", "mouth_talk_3"};
   private static final class_2960 FRENNI2_ANIMATIONS = new class_2960("bonfie", "animations/frenni_scene2.animation.json");
   private static final class_2960 ELORA_ANIMATIONS = new class_2960("bonfie", "animations/elora_scene1.animation.json");
   private static final String[] CLASSIC_ARMS = new String[]{"leftArmSteve", "rightArmSteve", "leftLowerArmSteve", "rightLowerArmSteve"};
   private static final class_2960 MARIE2_EXTRA_MODEL = new class_2960("bonfie", "geo/marie_scene2_extra.geo.json");
   private static final class_2960 FRENNI4_EXTRA_MODEL = new class_2960("bonfie", "geo/frenni_scene4_extra.geo.json");
   private static final class_2960 FRENNI4_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/frenni_scene4.png");
   private static final class_2960 FRENNI4_PLAYER_MODEL = new class_2960("bonfie", "geo/frenni_scene4_player.geo.json");
   private static final class_2960 CELESTIA_GIRL_TEXTURE = new class_2960("bonfie", "textures/entity/celestia_scene.png");
   private static final class_2960 BONFIE_PLAYER_MODEL = new class_2960("bonfie", "geo/bonfie_scene_player.geo.json");
   private static final class_2960 CELESTIA_PLAYER_MODEL = new class_2960("bonfie", "geo/celestia_scene_player.geo.json");
   private static final class_2960[] BONFIE_GIRL_TEXTURES = new class_2960[]{
      new class_2960("bonfie", "textures/entity/bonfie_morningstar_v2.png"),
      new class_2960("bonfie", "textures/entity/bonfie_nude.png"),
      new class_2960("bonfie", "textures/entity/bonfie_nude_v2.png"),
      new class_2960("bonfie", "textures/entity/bonfie_overhaul_nude.png")
   };

   private static boolean frenni2(GX animatable) {
      return frenni(animatable) && animatable.scene() == 2;
   }

   private static boolean chiku(GX animatable) {
      return animatable.girl() == 7;
   }

   private void setSceneEye(String upperName, String lowerName, float amount) {
      this.setUpperEyelid(upperName, amount);
      CoreGeoBone var4 = this.getAnimationProcessor().getBone(lowerName);
      if (var4 != null) {
         var4.setPosX(0.0F);
         var4.setPosY(-1.2F * amount);
         var4.setPosZ(0.0F);
         var4.setRotX(0.0F);
         var4.setRotY(0.0F);
         var4.setRotZ(0.0F);
         var4.setScaleX(1.0F);
         var4.setScaleY(1.0F);
         var4.setScaleZ(1.0F);
      }
   }

   private static float envelope(float t, float start, float full, float holdEnd, float end) {
      if (t <= start || t >= end) {
         return 0.0F;
      } else if (t < full) {
         return smooth((t - start) / (full - start));
      } else {
         return t <= holdEnd ? 1.0F : smooth(1.0F - (t - holdEnd) / (end - holdEnd));
      }
   }

   private void setFrenniLid(String name, float sultry, float close) {
      CoreGeoBone var4 = this.getAnimationProcessor().getBone("Eyelashes");
      CoreGeoBone var5 = this.getAnimationProcessor().getBone(name);
      if (var4 != null && var5 != null) {
         float var6 = var4.getScaleY();
         float var7 = var4.getScaleZ();
         float var8 = var4.getPosY();
         if (!(Math.abs(var6) < 1.0E-4F) && !(Math.abs(var7) < 1.0E-4F)) {
            if (var7 >= 0.9F) {
               sultry = 0.0F;
            }

            float var9 = Math.min(1.0F, sultry * 3.0F);
            float var10 = lerp(var6, FRENNI_LID_SULTRY[0], var9);
            float var11 = lerp(var7, FRENNI_LID_SULTRY[1], sultry);
            float var12 = lerp(var8, FRENNI_LID_SULTRY[2], var9);
            float var13 = Math.min(1.0F, close * 3.0F);
            var10 = lerp(var10, FRENNI_LID_CLOSED[0], close);
            var11 = lerp(var11, FRENNI_LID_CLOSED[1], var13);
            var12 = lerp(var12, FRENNI_LID_CLOSED[2], close);
            var5.setRotX(0.0F);
            var5.setRotY(0.0F);
            var5.setRotZ(0.0F);
            var5.setScaleX(1.0F);
            var5.setScaleY(var10 / var6);
            var5.setScaleZ(var11 / var7);
            var5.setPosX(0.0F);
            var5.setPosY((var12 - var8 + (var10 - var6) * (var5.getPivotY() - var4.getPivotY())) / var6);
            var5.setPosZ((var11 - var7) * (var5.getPivotZ() - var4.getPivotZ()) / var7);
         }
      }
   }

   private static float lerp(float from, float to, float amount) {
      return from + (to - from) * amount;
   }

   private void hide(String[] bones, boolean hidden) {
      for (String var6 : bones) {
         CoreGeoBone var7 = this.getAnimationProcessor().getBone(var6);
         if (var7 != null) {
            var7.setHidden(hidden);
         }
      }
   }

   static boolean overhaulGirl(GX animatable) {
      return bonfie(animatable) && animatable.part() == 0 && animatable.look() == 3;
   }

   private void setUpperEyelid(String name, float amount) {
      CoreGeoBone var3 = this.getAnimationProcessor().getBone(name);
      if (var3 != null) {
         var3.setPosX(0.0F);
         var3.setPosY(1.4F * amount);
         var3.setPosZ(0.0F);
         var3.setRotX(0.0F);
         var3.setRotY(0.0F);
         var3.setRotZ(0.0F);
         var3.setScaleX(1.0F);
         var3.setScaleY(1.0F + 1.3F * amount);
         var3.setScaleZ(1.0F);
      }
   }

   private static boolean marie(GX animatable) {
      return animatable.girl() == 1;
   }

   private static boolean marieSolo(GX animatable) {
      return marie(animatable) && animatable.scene() <= 1;
   }

   private static boolean fexa(GX animatable) {
      return animatable.girl() == 6;
   }

   private static boolean bonfie(GX animatable) {
      return animatable.girl() == 2;
   }

   private static boolean celestia(GX animatable) {
      return animatable.girl() == 5;
   }

   private void applyVoiceMouth(GX animatable) {
      float var2 = ps.mouthOpen(class_310.method_1551().method_1488());
      if (frenni(animatable) && this.getAnimationProcessor().getBone("Mouth") == null) {
         String var12 = var2 < 0.12F ? null : (var2 < 0.4F ? "mouth_talk_1" : (var2 < 0.7F ? "mouth_talk_2" : "mouth_talk_3"));

         for (String var7 : FRENNI_TALK) {
            CoreGeoBone var8 = this.getAnimationProcessor().getBone(var7);
            if (var8 != null) {
               var8.setHidden(!var7.equals(var12));
            }
         }
      } else if (!(var2 < 0.12F)) {
         if (bonfie(animatable)) {
            CoreGeoBone var3 = this.getAnimationProcessor().getBone("mouth_talk_3");
            if (var3 == null || var3.getPosZ() < 0.5F) {
               return;
            }

            String var4 = var2 < 0.4F ? "mouth_talk_1" : (var2 < 0.7F ? "mouth_talk_2" : "mouth_talk_3");
            CoreGeoBone var5 = this.getAnimationProcessor().getBone(var4);
            if (var5 == null) {
               return;
            }

            var5.setHidden(false);
            var5.setPosZ(0.0F);
         } else if (marie(animatable)) {
            CoreGeoBone var9 = this.getAnimationProcessor().getBone("mouth 1");
            CoreGeoBone var13 = this.getAnimationProcessor().getBone("mouth_3");
            if (var9 == null || var13 == null || var9.getPosZ() > 0.5F) {
               return;
            }

            float var18 = 1.0F + 0.8F * var2;
            var9.setPosZ(1.0F);
            var13.setPosZ(-1.0F);
            var13.setScaleX(var18);
            var13.setScaleY(var18);
         } else if (frenni(animatable)) {
            CoreGeoBone var10 = this.getAnimationProcessor().getBone("Mouth");
            CoreGeoBone var14 = this.getAnimationProcessor().getBone("Mouth2");
            CoreGeoBone var19 = this.getAnimationProcessor().getBone("Mouth3");
            if (var10 == null || var10.getPosZ() > 0.5F) {
               return;
            }

            if (var14 == null) {
               var14 = this.getAnimationProcessor().getBone("Mouth_Talk1");
               Object var20 = null;
               CoreGeoBone var22 = this.getAnimationProcessor().getBone("Mouth_Talk2");
               if (var14 == null) {
                  return;
               }

               var10.setPosZ(1.0F);
               (!(var2 < 0.5F) && var22 != null ? var22 : var14).setPosZ(-1.0F);
               return;
            }

            var10.setPosZ(1.0F);
            if (!(var2 < 0.45F) && var19 != null) {
               float var6 = 1.0F + (var2 - 0.45F) / 0.55F * 0.5F;
               var19.setPosZ(-1.0F);
               var19.setScaleX(var6);
               var19.setScaleY(var6);
            } else {
               var14.setPosZ(-1.0F);
            }
         } else if (animatable.girl() == 0) {
            CoreGeoBone var11 = this.getAnimationProcessor().getBone("mouth5");
            CoreGeoBone var16 = this.getAnimationProcessor().getBone("mouth6");
            if (var11 == null || var11.getPosZ() < -0.1F || var16 != null && var16.getPosZ() < -0.05F) {
               return;
            }

            var11.setPosZ(-0.2F);
            var11.setScaleX(1.5F);
            var11.setScaleY(1.0F + 0.5F * var2);
         }
      }
   }

   private static float winkCurve(float t) {
      if (t < 0.0F || t >= 11.0F) {
         return 0.0F;
      } else if (t < 3.0F) {
         return smooth(t / 3.0F);
      } else {
         return t < 6.0F ? 1.0F : smooth(1.0F - (t - 6.0F) / 5.0F);
      }
   }

   public class_2960 getModelResource(GX animatable) {
      if (chiku(animatable)) {
         return switch (animatable.part()) {
            case 1 -> CHIKU_PLAYER_MODEL;
            case 2 -> CHIKU_EXTRA_MODEL;
            default -> CHIKU_GIRL_MODEL;
         };
      } else if (fexa(animatable)) {
         return switch (animatable.part()) {
            case 1 -> FEXA_PLAYER_MODEL;
            case 2 -> FEXA_EXTRA_MODEL;
            default -> FEXA_GIRL_MODEL;
         };
      } else if (marieSolo(animatable)) {
         return MARIE_MODEL;
      } else if (marieDuo(animatable)) {
         return switch (animatable.part()) {
            case 1 -> MARIE2_PLAYER_MODEL;
            case 2 -> MARIE2_EXTRA_MODEL;
            default -> MARIE2_GIRL_MODEL;
         };
      } else if (bonfie(animatable)) {
         return switch (animatable.part()) {
            case 1 -> BONFIE_PLAYER_MODEL;
            case 2 -> BONFIE_EXTRA_MODEL;
            default -> BONFIE_GIRL_MODELS[animatable.look()];
         };
      } else if (celestia(animatable)) {
         return switch (animatable.part()) {
            case 1 -> CELESTIA_PLAYER_MODEL;
            case 2 -> CELESTIA_EXTRA_MODEL;
            default -> CELESTIA_GIRL_MODEL;
         };
      } else if (frenni4(animatable)) {
         return switch (animatable.part()) {
            case 1 -> FRENNI4_PLAYER_MODEL;
            case 2 -> FRENNI4_EXTRA_MODEL;
            default -> FRENNI4_GIRL_MODEL;
         };
      } else if (frenni3(animatable)) {
         return switch (animatable.part()) {
            case 1 -> FRENNI3_PLAYER_MODEL;
            case 2 -> FRENNI3_EXTRA_MODEL;
            default -> FRENNI3_GIRL_MODEL;
         };
      } else if (frenni2(animatable)) {
         return switch (animatable.part()) {
            case 1 -> FRENNI2_PLAYER_MODEL;
            case 2 -> FRENNI2_EXTRA_MODEL;
            default -> FRENNI2_GIRL_MODEL;
         };
      } else if (frenni(animatable)) {
         return switch (animatable.part()) {
            case 1 -> FRENNI_PLAYER_MODEL;
            case 2 -> FRENNI_EXTRA_MODEL;
            default -> FRENNI_GIRL_MODEL;
         };
      } else if (elora2(animatable)) {
         return switch (animatable.part()) {
            case 1 -> ELORA2_PLAYER_MODEL;
            case 2 -> ELORA2_EXTRA_MODEL;
            default -> ELORA2_GIRL_MODEL;
         };
      } else if (elora(animatable)) {
         return switch (animatable.part()) {
            case 1 -> ELORA_PLAYER_MODEL;
            case 2 -> ELORA_EXTRA_MODEL;
            default -> ELORA_GIRL_MODEL;
         };
      } else {
         return switch (animatable.part()) {
            case 1 -> PLAYER_MODEL;
            case 2 -> EXTRA_MODEL;
            default -> GIRL_MODEL;
         };
      }
   }

   public void handleAnimations(GX animatable, long instanceId, AnimationState<GX> animationState) {
      if (bonfie(animatable) && animatable.part() == 0) {
         BakedGeoModel var5 = this.getBakedModel(this.getModelResource(animatable));
         ArrayDeque var6 = new ArrayDeque(var5.topLevelBones());

         while (!var6.isEmpty()) {
            GeoBone var7 = (GeoBone)var6.pop();
            var7.resetStateChanges();
            var6.addAll(var7.getChildBones());
         }
      }

      super.handleAnimations(animatable, instanceId, animationState);
   }

   private static boolean frenni4(GX animatable) {
      return frenni(animatable) && animatable.scene() >= 4;
   }

   public class_2960 getAnimationResource(GX animatable) {
      if (chiku(animatable)) {
         return CHIKU_ANIMATIONS;
      } else if (fexa(animatable)) {
         return FEXA_ANIMATIONS;
      } else if (marieSolo(animatable)) {
         return MARIE_ANIMATIONS;
      } else if (marieDuo(animatable)) {
         return animatable.scene() >= 3 ? MARIE3_ANIMATIONS : MARIE2_ANIMATIONS;
      } else if (elora2(animatable)) {
         return animatable.scene() >= 3 ? ELORA3_ANIMATIONS : ELORA2_ANIMATIONS;
      } else if (elora(animatable)) {
         return ELORA_ANIMATIONS;
      } else if (celestia(animatable)) {
         return CELESTIA_ANIMATIONS[sceneIndex(animatable, CELESTIA_ANIMATIONS.length)];
      } else if (frenni4(animatable)) {
         return FRENNI4_ANIMATIONS;
      } else if (frenni3(animatable)) {
         return FRENNI3_ANIMATIONS;
      } else if (frenni2(animatable)) {
         return FRENNI2_ANIMATIONS;
      } else if (frenni(animatable)) {
         return FRENNI_ANIMATIONS;
      } else if (bonfie(animatable)) {
         return overhaulGirl(animatable)
            ? BONFIE_OVERHAUL_ANIMATIONS[sceneIndex(animatable, BONFIE_OVERHAUL_ANIMATIONS.length)]
            : BONFIE_ANIMATIONS[sceneIndex(animatable, BONFIE_ANIMATIONS.length)];
      } else {
         return RUBIE_ANIMATIONS[sceneIndex(animatable, RUBIE_ANIMATIONS.length)];
      }
   }

   public void setCustomAnimations(GX animatable, long instanceId, AnimationState<GX> animationState) {
      super.setCustomAnimations(animatable, instanceId, animationState);
      if (bonfie(animatable) && animatable.part() == 0) {
         for (CoreGeoBone var10 : this.getAnimationProcessor().getRegisteredBones()) {
            var10.setHidden(BONFIE_HIDDEN.contains(var10.getName()));
         }

         if (animatable.scene() == 3) {
            this.applySceneThreeBlink(animatable);
         } else {
            this.setUpperEyelid("bone30", 0.0F);
            this.setUpperEyelid("bone31", 0.0F);
         }

         this.applyVoiceMouth(animatable);
      } else if (frenni(animatable) && animatable.part() == 0) {
         this.applyFrenniEyes(animatable);
         this.applyVoiceMouth(animatable);
      } else if (celestia(animatable) && animatable.part() == 0) {
         this.keepCelestiaMouthVisible();
      } else if (!fexa(animatable) || animatable.part() != 0) {
         if (!chiku(animatable) || animatable.part() != 0) {
            if (!marieSolo(animatable) && animatable.part() != 0) {
               boolean var5 = false;
               class_310 var6 = class_310.method_1551();
               if ((var6.field_1687 == null ? null : var6.field_1687.method_8469(animatable.ownerId())) instanceof class_742 var8) {
                  var5 = "slim".equals(var8.method_3121());
               } else if (var6.field_1724 != null) {
                  var5 = "slim".equals(var6.field_1724.method_3121());
               }

               this.hide(var5 ? CLASSIC_ARMS : SLIM_ARMS, true);
               this.hide(var5 ? SLIM_ARMS : CLASSIC_ARMS, false);
               this.hide(new String[]{"Head2"}, oP.hidesHeadOf(animatable));
            } else {
               this.applyVoiceMouth(animatable);
            }
         }
      }
   }

   private static float smooth(float value) {
      float var1 = Math.max(0.0F, Math.min(1.0F, value));
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static int blinkSeed(int entityId, int cycle) {
      int var2 = entityId * 521288629 + cycle * 1831565813;
      var2 ^= var2 >>> 16;
      var2 *= 2146121005;
      return var2 ^ var2 >>> 15;
   }

   private static float blinkSeries(float time, int count) {
      float var2 = 2.0F;
      float var3 = 1.0F;
      float var4 = 3.0F;
      float var5 = 2.0F;
      float var6 = 8.0F;
      if (!(time < 0.0F) && !(time >= 8.0F * count)) {
         float var7 = time % 8.0F;
         if (var7 < 2.0F) {
            return smooth(var7 / 2.0F);
         } else {
            var7 -= 2.0F;
            if (var7 < 1.0F) {
               return 1.0F;
            } else {
               var7--;
               return var7 < 3.0F ? smooth(1.0F - var7 / 3.0F) : 0.0F;
            }
         }
      } else {
         return 0.0F;
      }
   }

   private static boolean elora(GX animatable) {
      return animatable.girl() == 3;
   }

   private void applySceneThreeBlink(GX animatable) {
      float var2 = animatable.field_6012 + class_310.method_1551().method_1488();
      int var3 = (int)Math.floor(var2 / 160.0F);
      float var4 = var2 - var3 * 160.0F;
      int var5 = blinkSeed(animatable.method_5628(), var3);
      int var6 = 24 + Math.floorMod(var5, 72);
      int var7 = Math.floorMod(var5 >>> 8, 4) == 0 ? 3 : 1;
      float var8 = blinkSeries(var4 - var6, var7);
      this.setSceneEye("bone30", "bone33", var8);
      this.setSceneEye("bone31", "bone32", var8);
   }

   private void keepCelestiaMouthVisible() {
      CoreGeoBone var1 = this.getAnimationProcessor().getBone("Open_talk");
      CoreGeoBone var2 = this.getAnimationProcessor().getBone("Smile");
      CoreGeoBone var3 = this.getAnimationProcessor().getBone("Defoult");
      boolean var4 = var1 != null && var1.getPosZ() < -0.8002F || var2 != null && var2.getPosZ() < -0.8002F || var3 != null && var3.getPosZ() < 0.1998F;
      if (!var4 && var3 != null) {
         var3.setPosZ(0.0F);
      }
   }

   private static int sceneIndex(GX animatable, int count) {
      return Math.max(0, Math.min(count - 1, animatable.scene() - 1));
   }

   private static boolean frenni3(GX animatable) {
      return frenni(animatable) && animatable.scene() == 3;
   }

   private void applyFrenniEyes(GX animatable) {
      float var2 = animatable.field_6012 + class_310.method_1551().method_1488();
      int var3 = animatable.method_5628();
      int var4 = (int)Math.floor(var2 / 120.0F);
      int var5 = blinkSeed(var3, var4);
      int var6 = 16 + Math.floorMod(var5, 80);
      float var7 = blinkSeries(var2 - var4 * 120.0F - var6, Math.floorMod(var5 >>> 8, 4) == 0 ? 2 : 1);
      int var8 = (int)Math.floor(var2 / 200.0F);
      int var9 = blinkSeed(var3 ^ 1597463007, var8);
      float var10 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      if (Math.floorMod(var9, 4) != 0) {
         float var14 = var2 - var8 * 200.0F - (20 + Math.floorMod(var9 >>> 4, 110));
         var10 = envelope(var14, 0.0F, 8.0F, 50.0F, 62.0F);
         var11 = ((var9 >>> 12 & 1) == 0 ? 1.0F : -1.0F) * envelope(var14, 6.0F, 12.0F, 26.0F, 33.0F);
         if ((var9 >>> 13 & 1) == 0) {
            float var15 = winkCurve(var14 - 38.0F);
            if ((var9 >>> 14 & 1) == 0) {
               var12 = var15;
            } else {
               var13 = var15;
            }
         }
      }

      this.setFrenniLid("LeftOne", var10, Math.max(var7, var12));
      this.setFrenniLid("RightOne", var10, Math.max(var7, var13));
      CoreGeoBone var16 = this.getAnimationProcessor().getBone("Eyes");
      if (var16 != null) {
         var16.setPosX(0.3F * var11);
         var16.setPosY(0.0F);
         var16.setPosZ(0.0F);
      }
   }

   static class_2960 missingCelestiaResource(class_3300 resources, int scene) {
      int var2 = Math.max(0, Math.min(CELESTIA_ANIMATIONS.length - 1, scene - 1));
      class_2960[] var3 = new class_2960[]{
         CELESTIA_GIRL_MODEL, CELESTIA_PLAYER_MODEL, CELESTIA_EXTRA_MODEL, CELESTIA_GIRL_TEXTURE, CELESTIA_EXTRA_TEXTURE, CELESTIA_ANIMATIONS[var2]
      };

      for (class_2960 var7 : var3) {
         if (resources.method_14486(var7).isEmpty()) {
            return var7;
         }
      }

      return null;
   }

   private static boolean marieDuo(GX animatable) {
      return marie(animatable) && animatable.scene() >= 2;
   }

   public class_2960 getTextureResource(GX animatable) {
      if (marieSolo(animatable)) {
         return MARIE_TEXTURE;
      } else {
         if (animatable.part() == 1) {
            class_310 var2 = class_310.method_1551();
            if (var2.field_1687 != null && var2.field_1687.method_8469(animatable.ownerId()) instanceof class_742 var4) {
               return var4.method_3117();
            }

            if (var2.field_1724 != null) {
               return var2.field_1724.method_3117();
            }
         }

         if (bonfie(animatable)) {
            return animatable.part() == 2 ? BONFIE_EXTRA_TEXTURE : BONFIE_GIRL_TEXTURES[animatable.look()];
         } else if (fexa(animatable)) {
            return animatable.part() == 2 ? FEXA_EXTRA_TEXTURE : FEXA_GIRL_TEXTURE;
         } else if (chiku(animatable)) {
            return animatable.part() == 2 ? CHIKU_EXTRA_TEXTURE : CHIKU_GIRL_TEXTURE;
         } else if (celestia(animatable)) {
            return animatable.part() == 2 ? CELESTIA_EXTRA_TEXTURE : CELESTIA_GIRL_TEXTURE;
         } else if (frenni4(animatable)) {
            return animatable.part() == 2 ? FRENNI4_EXTRA_TEXTURE : FRENNI4_GIRL_TEXTURE;
         } else if (frenni3(animatable)) {
            return animatable.part() == 2 ? FRENNI3_EXTRA_TEXTURE : FRENNI3_GIRL_TEXTURE;
         } else if (frenni2(animatable)) {
            return animatable.part() == 2 ? FRENNI2_EXTRA_TEXTURE : FRENNI2_GIRL_TEXTURE;
         } else if (frenni(animatable)) {
            return animatable.part() == 2 ? FRENNI_EXTRA_TEXTURE : FRENNI_GIRL_TEXTURE;
         } else if (elora2(animatable)) {
            return animatable.part() == 2 ? ELORA2_EXTRA_TEXTURE : ELORA2_GIRL_TEXTURE;
         } else if (elora(animatable)) {
            return animatable.part() == 2 ? ELORA_EXTRA_TEXTURE : ELORA_GIRL_TEXTURE;
         } else if (marieDuo(animatable)) {
            return animatable.part() == 2 ? MARIE2_EXTRA_TEXTURE : MARIE2_GIRL_TEXTURE;
         } else {
            return animatable.part() == 2 ? EXTRA_TEXTURE : GIRL_TEXTURE;
         }
      }
   }

   private static boolean elora2(GX animatable) {
      return elora(animatable) && animatable.scene() >= 2;
   }

   private static boolean frenni(GX animatable) {
      return animatable.girl() == 4;
   }
}
