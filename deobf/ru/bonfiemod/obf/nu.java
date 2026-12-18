package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import ru.bonfiemod.client.render.GirlSkinTextures;
import ru.bonfiemod.guitar.GuitarSong;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public class nu extends GeoModel<Bk> {
   private static final class_2960 STAGE_V5 = new class_2960("bonfie", "animations/guitar_stage_v5.animation.json");
   private static final class_2960 TEXTURE = new class_2960("bonfie", "textures/entity/bonfie_guitar.png");
   private static final String[] SINGING_MOUTHS = new String[]{"never_mouth_1", "never_mouth_2", "never_mouth_3"};
   private static final class_2960 PLAYER_MODEL = new class_2960("bonfie", "geo/bonfie_fnf_player.geo.json");
   private static final class_2960 GUITAR_MODEL = new class_2960("bonfie", "geo/bonfie_fnf_player_guitar.geo.json");
   private static final class_2960 ANIMATIONS = new class_2960("bonfie", "animations/bonfie_fnf.animation.json");

   public class_2960 getTextureResource(Bk animatable) {
      if (animatable.isGuitarPart()) {
         return TEXTURE;
      } else {
         class_310 var2 = class_310.method_1551();
         if (animatable.isPlayerPart() && var2.field_1724 != null) {
            return var2.field_1724.method_3117();
         } else if (animatable.isPlayerPart()) {
            return TEXTURE;
         } else {
            String var3 = animatable.girlTexturePath();
            String var4 = var3.substring("textures/entity/".length(), var3.length() - ".png".length());
            return GirlSkinTextures.get(var4, animatable.outfitColor(), animatable.makeupColor(), animatable.hairColor());
         }
      }
   }

   private static void applySingingFace(GeoModel<Bk> model, int frame, float eyes, String prefix) {
      CoreGeoBone var4 = model.getAnimationProcessor()
         .getBone(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","bone37">(prefix));
      CoreGeoBone var5 = model.getAnimationProcessor()
         .getBone(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","bone41">(prefix));
      if (var4 != null) {
         var4.setPosX(0.0F);
         var4.setPosY(0.0F);
         var4.setPosZ(frame == 0 ? 0.0F : 1.0F);
         var4.setScaleX(1.0F);
         var4.setScaleY(1.0F);
         var4.setScaleZ(1.0F);
      }

      if (var5 != null) {
         var5.setPosX(0.0F);
         var5.setPosY(0.0F);
         var5.setPosZ(0.0F);
         var5.setScaleX(1.0F);
         var5.setScaleY(1.0F);
         var5.setScaleZ(1.0F);
      }

      for (int var6 = 0; var6 < SINGING_MOUTHS.length; var6++) {
         CoreGeoBone var7 = model.getAnimationProcessor().getBone(prefix + SINGING_MOUTHS[var6]);
         if (var7 != null) {
            var7.setPosX(0.0F);
            var7.setPosY(0.0F);
            var7.setPosZ(frame == var6 + 1 ? 0.0F : 1.0F);
            var7.setRotX(0.0F);
            var7.setRotY(0.0F);
            var7.setRotZ(0.0F);
            var7.setScaleX(1.0F);
            var7.setScaleY(1.0F);
            var7.setScaleZ(1.0F);
         }
      }

      applyEye(
         model,
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","bone30">(prefix),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","bone33">(prefix),
         eyes
      );
      applyEye(
         model,
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","bone31">(prefix),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","bone32">(prefix),
         eyes
      );
   }

   static void applySingingFace(GeoModel<Bk> model, int frame, float eyes) {
      applySingingFace(model, frame, eyes, "");
   }

   private static void applyEye(GeoModel<Bk> model, String upperName, String lowerName, float amount) {
      CoreGeoBone var4 = model.getAnimationProcessor().getBone(upperName);
      if (var4 != null) {
         var4.setPosX(0.0F);
         var4.setPosY(1.4F * amount);
         var4.setPosZ(0.0F);
         var4.setRotX(0.0F);
         var4.setRotY(0.0F);
         var4.setRotZ(0.0F);
         var4.setScaleX(1.0F);
         var4.setScaleY(1.0F + 1.3F * amount);
         var4.setScaleZ(1.0F);
      }

      CoreGeoBone var5 = model.getAnimationProcessor().getBone(lowerName);
      if (var5 != null) {
         var5.setPosX(0.0F);
         var5.setPosY(-1.2F * amount);
         var5.setPosZ(0.0F);
         var5.setRotX(0.0F);
         var5.setRotY(0.0F);
         var5.setRotZ(0.0F);
         var5.setScaleX(1.0F);
         var5.setScaleY(1.0F);
         var5.setScaleZ(1.0F);
      }
   }

   public class_2960 getAnimationResource(Bk animatable) {
      return animatable.song().stageV5() ? STAGE_V5 : ANIMATIONS;
   }

   static void anchorPlayerRoot(GeoModel<Bk> model) {
      CoreGeoBone var1 = model.getAnimationProcessor().getBone("Player");
      if (var1 != null) {
         var1.setPosX(15.0F);
         var1.setPosY(0.0F);
         var1.setPosZ(-31.0F);
         var1.setRotX(0.0F);
         var1.setRotY((float) Math.PI);
         var1.setRotZ(0.0F);
      }
   }

   private static void applyAuthorBlink(GeoModel<Bk> model, float amount) {
      CoreGeoBone var2 = model.getAnimationProcessor().getBone("HD_Eyes");
      CoreGeoBone var3 = model.getAnimationProcessor().getBone("guitar_blink_anchor");
      if (var2 != null && var3 != null) {
         float var4 = 1.0F - 0.97F * amount;
         var2.setScaleY(var4);
         var2.setPosY((var3.getPivotY() - var2.getPivotY()) * (1.0F - var4));
      }
   }

   private static void applyAuthorSingingFace(GeoModel<Bk> model, int frame) {
      CoreGeoBone var2 = model.getAnimationProcessor().getBone("guitar_mouth_closed");
      CoreGeoBone var3 = model.getAnimationProcessor().getBone("guitar_mouth_open");
      if (var2 != null && var3 != null) {
         var2.setHidden(frame != 0);
         var3.setHidden(frame == 0);

         float var4 = switch (frame) {
            case 1 -> 0.58F;
            case 2 -> 0.8F;
            default -> 1.0F;
         };
         CoreGeoBone var5 = model.getAnimationProcessor().getBone("guitar_mouth_lip");
         var3.setPosX(0.0F);
         var3.setPosY(var5 == null ? 0.0F : (var5.getPivotY() - var3.getPivotY()) * (1.0F - var4));
         var3.setPosZ(0.0F);
         var3.setScaleX(1.0F);
         var3.setScaleY(var4);
         var3.setScaleZ(1.0F);
      }
   }

   public void setCustomAnimations(Bk animatable, long instanceId, AnimationState<Bk> animationState) {
      super.setCustomAnimations(animatable, instanceId, animationState);
      if (!animatable.isPlayerPart() && !animatable.isGuitarPart()) {
         ns.apply(this, animatable, animationState.getPartialTick());
         nm.apply(this, animatable);
         int var5 = (int)ni.visualSongTimeMs(animatable, animationState.getPartialTick());

         int var6 = switch (animatable.song()) {
            case NEVER_LEAVE -> Br.mouthFrame(var5);
            case RABBIT_HOLE_HARD -> Bt.mouthFrame(var5);
            case BUNNY_BLAST -> Bp.mouthFrame(var5);
            default -> 0;
         };

         float var7 = switch (animatable.song()) {
            case NEVER_LEAVE -> Br.closedEyes(var5);
            case BUNNY_BLAST -> passionEyes(var5);
            default -> 0.0F;
         };
         var7 = Math.max(var7, songBlink(animatable.song(), var5));
         if (animatable.overhaulRig()) {
            applySingingFace(this, var6, var7, "overhaul_");
         } else if (this.getAnimationProcessor().getBone("HD_Mouth") != null) {
            applyAuthorSingingFace(this, var6);
         } else {
            applySingingFace(this, var6, var7);
         }

         if (this.getAnimationProcessor().getBone("HD_Eyes") != null && this.getAnimationProcessor().getBone("guitar_blink_anchor") != null) {
            applyAuthorBlink(this, var7);
         } else {
            applyEye(this, "bone30", "bone33", var7);
            applyEye(this, "bone31", "bone32", var7);
         }
      } else {
         anchorPlayerRoot(this);
         if (animatable.song().expansionSong()) {
            ns.apply(this, animatable, animationState.getPartialTick());
         }
      }
   }

   public class_2960 getModelResource(Bk animatable) {
      if (animatable.isGuitarPart()) {
         return GUITAR_MODEL;
      } else {
         return animatable.isPlayerPart() ? PLAYER_MODEL : new class_2960("bonfie", animatable.girlModelPath());
      }
   }

   public static float songBlink(GuitarSong song, int songMs) {
      if (songMs < 0) {
         return 0.0F;
      } else {
         int var2 = songMs / 4000;
         int var3 = Math.floorMod(var2 * 1103515245 + song.ordinal() * 12345, 2500);
         int var4 = songMs % 4000 - 650 - var3;
         if (var2 % 4 == 1 && var4 >= 400) {
            var4 -= 400;
         }

         if (var4 >= 0 && var4 < 300) {
            float var5 = var4 < 80 ? var4 / 80.0F : (var4 < 170 ? 1.0F : (300 - var4) / 130.0F);
            return var5 * var5 * (3.0F - 2.0F * var5);
         } else {
            return 0.0F;
         }
      }
   }

   private static float passionEyes(int songMs) {
      float var1 = Bp.closedEyes(songMs);
      return var1 > 0.2F ? var1 : Math.max(var1, Bp.blink(songMs));
   }
}
