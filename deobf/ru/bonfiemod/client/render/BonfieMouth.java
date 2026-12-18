package ru.bonfiemod.client.render;

import java.util.Set;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.entity.face.MouthShape;
import ru.bonfiemod.obf.Gg;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zs;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationController.State;
import software.bernie.geckolib.core.animation.AnimationProcessor.QueuedAnimation;

public final class BonfieMouth {
   private static final Set<String> AUTHORED_MOUTH_RIGS = Set.of("bonfie", "bonfie_overhaul", "bonfie_overhaul_nude");
   private static final Set<String> SMOOTH_KISS_TEXTURES = Set.of(
      "bonfie",
      "bonfie_bunnysuit",
      "bonfie_classic",
      "bonfie_dead",
      "bonfie_homey",
      "bonfie_morningstar",
      "bonfie_morningstar_v2",
      "bonfie_nude",
      "bonfie_nude_v2",
      "bonfie_pogran",
      "bonfie_romantic",
      "bonfie_overhaul",
      "bonfie_overhaul_nude"
   );
   private static final String[] TALK_FRAMES = new String[]{"mouth_talk_1", "mouth_talk_2", "mouth_talk_3"};
   private static final String CLOSED = "bone37";
   private static final String MIKO_TALK = "miko_Mouth_talk_Main";
   private static final String MIKO_OPEN = "miko_MouthOpen";
   private static final String[] MIKO_TALK_FRAMES = new String[]{"miko_talk_1", "miko_talk_2", "miko_talk_3"};
   private static final String[] PLATE_TALK = new String[]{"plate_talk_1", "plate_talk_2", "plate_talk_3"};
   private static final String[] RUN_OPEN = new String[]{"bone41", "bone36"};
   private static final String TONGUE = "tongue";
   private static final String[] TONGUE_CHAIN = new String[]{"tongue", "tongue_mid_1", "tongue_mid_2", "tongue_tip"};
   private static final String MARIE_TONGUE = "marie_tongue";
   private static final String CALM = "mouth_calm";
   private static final String[] OVERLAY_TALK = new String[]{
      "mouth_ovl_talk_1", "mouth_ovl_talk_2", "mouth_ovl_talk_3", "mouth_ovl_talk_4", "mouth_ovl_talk_5"
   };
   public static final int FRAMES = TALK_FRAMES.length + 1;
   private static final String[] EMOTION_PLATES = MouthShape.bones();
   private static final String[] LIVE_SMILE_PLATES = new String[]{
      "mouth_live_smile_1", "mouth_live_smile_2", "mouth_live_smile_3", "mouth_live_smile_4", "mouth_live_smile_5"
   };
   private static final String[] OVERLAY_PLATES = new String[EMOTION_PLATES.length + LIVE_SMILE_PLATES.length + OVERLAY_TALK.length + 2];
   private static final int[] PATTERN = new int[]{1, 3, 2, 1, 0, 4, 2, 5, 1, 3, 0, 2, 4, 1, 5, 2, 1};
   private static final int TICKS_PER_STEP = 2;

   private BonfieMouth() {
   }

   public static int kissFrame(GirlEntity girl) {
      if (cK.isKissScene(girl)
         && "bonfie".equals(girl.girlAssetId())
         && SMOOTH_KISS_TEXTURES.contains(girl.getStyle().textureName(girl.girlAssetId(), girl.getStyleVariant()))) {
         float var1 = cK.kissClipTick() + PartialTick.now();
         return var1 >= 99.09F && var1 < 189.09F ? 5 : 0;
      } else {
         return -1;
      }
   }

   public static void neutral(BakedGeoModel model) {
      apply(model, 0, false);
   }

   public static void authoredRest(BakedGeoModel model, boolean ownMouth) {
      if (!ownMouth) {
         neutral(model);
      } else {
         for (String var5 : OVERLAY_PLATES) {
            hide(model, var5, true);
         }

         for (String var12 : TALK_FRAMES) {
            hide(model, var12, !"mouth_talk_1".equals(var12));
         }

         for (String var13 : RUN_OPEN) {
            hide(model, var13, false);
         }

         hide(model, "bone37", true);
         tongue(model, true);
      }
   }

   public static void authoredRest(BakedGeoModel model, GirlEntity girl, boolean ownMouth) {
      if (ownMouth && !originalAuthoredMouth(girl)) {
         AuthoredRestFace.apply(model, girl);
      } else {
         authoredRest(model, ownMouth);
      }
   }

   private static boolean originalAuthoredMouth(GirlEntity girl) {
      return AUTHORED_MOUTH_RIGS.contains(Gg.rigId(girl));
   }

   public static void emotion(BakedGeoModel model, MouthShape shape, String liveSmilePlate) {
      String var3 = liveSmilePlate == null ? restingBone(model, shape) : liveSmilePlate;
      boolean var4 = var3 != null && model.getBone(var3).isPresent();

      for (String var8 : OVERLAY_PLATES) {
         hide(model, var8, true);
      }

      hide(model, "bone37", var4);
      hide(model, "miko_Mouth_talk_Main", true);
      hide(model, "miko_MouthOpen", true);

      for (String var23 : MIKO_TALK_FRAMES) {
         hide(model, var23, true);
      }

      for (String var24 : TALK_FRAMES) {
         hide(model, var24, true);
      }

      for (String var25 : PLATE_TALK) {
         hide(model, var25, true);
      }

      if (!var4 && model.getBone(PLATE_TALK[0]).isPresent()) {
         boolean var12 = shape == MouthShape.SMILE || shape == MouthShape.GRIN;
         boolean var17 = shape == MouthShape.OPEN;
         hide(model, "bone37", !var12);
         hide(model, PLATE_TALK[0], var12 || var17);
         hide(model, PLATE_TALK[1], !var17);
      }

      for (String var26 : RUN_OPEN) {
         hide(model, var26, false);
      }

      tongue(model, false);
   }

   public static void apply(BakedGeoModel model, int frame, boolean talking) {
      int var3 = Math.max(0, Math.min(FRAMES - 1, frame));
      boolean var4 = model.getBone(TALK_FRAMES[0]).isPresent() || model.getBone(PLATE_TALK[0]).isPresent();
      boolean var5 = model.getBone(OVERLAY_TALK[0]).isPresent();

      for (String var9 : OVERLAY_PLATES) {
         hide(model, var9, true);
      }

      boolean var11 = model.getBone("miko_Mouth_talk_Main").isPresent() && talking && frame != 0;
      model.getBone("miko_MouthOpen").ifPresent(bone -> bone.setScaleY(var11 && frame == 5 ? 0.6F : 1.0F));
      hide(model, "bone37", var5 && talking || var4 && var3 != 0 || var11);
      hide(model, "miko_Mouth_talk_Main", !var11 || frame != 3);
      hide(model, "miko_MouthOpen", !var11 || frame != 5);

      for (int var12 = 0; var12 < MIKO_TALK_FRAMES.length; var12++) {
         int var15 = var12 == 2 ? 4 : var12 + 1;
         hide(model, MIKO_TALK_FRAMES[var12], !var11 || frame != var15);
      }

      for (int var13 = 0; var13 < TALK_FRAMES.length; var13++) {
         hide(model, TALK_FRAMES[var13], var3 != var13 + 1);
         hide(model, PLATE_TALK[var13], var3 != var13 + 1);
      }

      for (String var10 : RUN_OPEN) {
         hide(model, var10, talking);
      }

      tongue(model, false);
   }

   public static void openWide(BakedGeoModel model) {
      boolean var1 = false;

      for (String var5 : RUN_OPEN) {
         var1 |= model.getBone(var5).isPresent();
      }

      boolean var9 = model.getBone("miko_MouthOpen").isPresent();
      model.getBone("miko_MouthOpen").ifPresent(bone -> bone.setScaleY(1.0F));
      boolean var10 = model.getBone(widestOverlayTalk()).isPresent();
      boolean var11 = model.getBone(PLATE_TALK[PLATE_TALK.length - 1]).isPresent();
      hide(model, "bone37", var1 || var10 || var9 || var11);
      hide(model, "miko_Mouth_talk_Main", true);
      hide(model, "miko_MouthOpen", false);

      for (String var8 : MIKO_TALK_FRAMES) {
         hide(model, var8, true);
      }

      for (String var25 : TALK_FRAMES) {
         hide(model, var25, true);
      }

      for (String var26 : PLATE_TALK) {
         hide(model, var26, true);
      }

      if (var11) {
         hide(model, PLATE_TALK[PLATE_TALK.length - 1], false);
      }

      for (String var27 : OVERLAY_PLATES) {
         hide(model, var27, true);
      }

      for (String var28 : RUN_OPEN) {
         hide(model, var28, false);
      }

      tongue(model, true);
   }

   public static void restoreClosedPose(BakedGeoModel model) {
      model.getBone("bone37").ifPresent(bone -> bone.setPosZ(0.0F));

      for (String var4 : RUN_OPEN) {
         model.getBone(var4).ifPresent(bone -> bone.setPosZ(0.0F));
      }
   }

   public static void applyAnimatedPose(BakedGeoModel model, GirlEntity girl) {
      if (Gn.ownsMouth(girl)) {
         if (!originalAuthoredMouth(girl)) {
            AuthoredRestFace.apply(model, girl);
         }
      } else if (castingMouthOpen(girl)) {
         emotion(model, MouthShape.OPEN, null);
         hideRunMouth(model);
      } else if (("bonfie".equals(girl.girlAssetId()) || "frenni".equals(girl.girlAssetId()))
         && !girl.inContactSequence()
         && !girl.isLyingInBed()
         && !kissing(girl)) {
         if (girl.isTalking() || !girl.isRunMouthActive() || GirlPortrait.active()) {
            restoreClosedPose(model);
            hideRunMouth(model);
         }
      }
   }

   public static void hideRunMouth(BakedGeoModel model) {
      for (String var4 : RUN_OPEN) {
         hide(model, var4, true);
      }
   }

   public static void hideAll(BakedGeoModel model) {
      hide(model, "bone37", true);
      hide(model, "mouth_calm", true);
      hide(model, "miko_Mouth_talk_Main", true);
      hide(model, "miko_MouthOpen", true);

      for (String var4 : TALK_FRAMES) {
         hide(model, var4, true);
      }

      for (String var17 : PLATE_TALK) {
         hide(model, var17, true);
      }

      for (String var18 : MIKO_TALK_FRAMES) {
         hide(model, var18, true);
      }

      for (String var19 : OVERLAY_PLATES) {
         hide(model, var19, true);
      }

      for (String var20 : OVERLAY_TALK) {
         hide(model, var20, true);
      }

      hideRunMouth(model);
      tongue(model, false);
      hide(model, "marie_tongue", true);
   }

   public static void scaleTongue(BakedGeoModel model, float scale) {
      model.getBone("tongue").ifPresent(bone -> {
         bone.setScaleX(scale);
         bone.setScaleY(scale);
         bone.setScaleZ(scale);
      });
   }

   static void tongue(BakedGeoModel model, boolean visible) {
      for (String var5 : TONGUE_CHAIN) {
         hide(model, var5, !visible);
      }
   }

   public static MouthShape restingShape(GirlEntity girl) {
      if (castingMouthOpen(girl)) {
         return MouthShape.OPEN;
      } else if (kissFrame(girl) >= 0) {
         return MouthShape.NEUTRAL;
      } else if (kissing(girl)) {
         return MouthShape.NEUTRAL;
      } else {
         return girl.isTalking() ? MouthShape.NEUTRAL : FaceAnimator.of(girl).mouth();
      }
   }

   public static String liveSmileBone(GirlEntity girl) {
      if (castingMouthOpen(girl)) {
         return null;
      } else if (kissFrame(girl) >= 0) {
         return null;
      } else if (!girl.isTalking() && !kissing(girl)) {
         int var1 = girl.getDynamicSmileFrame();
         return var1 <= 0 ? null : LIVE_SMILE_PLATES[Math.min(var1, LIVE_SMILE_PLATES.length) - 1];
      } else {
         return null;
      }
   }

   private static String widestOverlayTalk() {
      return OVERLAY_TALK[OVERLAY_TALK.length - 1];
   }

   public static String restingBone(BakedGeoModel model, MouthShape shape) {
      if (shape == MouthShape.NEUTRAL) {
         return model.getBone("mouth_calm").isPresent() ? "mouth_calm" : null;
      } else {
         return shape.bone();
      }
   }

   public static String overlayMouthBone(GirlEntity girl, BakedGeoModel model) {
      if (Gn.ownsMouth(girl)) {
         return originalAuthoredMouth(girl) ? null : present(model, AuthoredRestFace.closeness(girl) > 0.25F ? OVERLAY_TALK[0] : "mouth_calm");
      } else if (kissFrame(girl) >= 0) {
         return null;
      } else if (zs.coversMouth(girl)) {
         return null;
      } else if (castingMouthOpen(girl)) {
         return present(model, restingBone(model, MouthShape.OPEN));
      } else if (kissing(girl)) {
         return present(model, widestOverlayTalk());
      } else if (girl.isTalking()) {
         if (!model.getBone(OVERLAY_TALK[0]).isPresent()) {
            return null;
         } else {
            int var3 = talkFrame(girl);
            return var3 <= 0 ? present(model, "mouth_calm") : present(model, OVERLAY_TALK[Math.min(var3, OVERLAY_TALK.length) - 1]);
         }
      } else {
         String var2 = liveSmileBone(girl);
         return var2 != null ? present(model, var2) : present(model, restingBone(model, restingShape(girl)));
      }
   }

   public static String overlayTongueBone(GirlEntity girl, BakedGeoModel model) {
      if (Gn.rigShown(girl)) {
         return null;
      } else {
         return !kissing(girl) ? null : present(model, "marie_tongue");
      }
   }

   public static boolean kissing(GirlEntity girl) {
      return cK.isKissScene(girl) ? cK.kissMouthOpen() : girl.getFaceEmotion() == FaceEmotion.KISS;
   }

   public static boolean castingMouthOpen(GirlEntity girl) {
      if (girl instanceof xY var1 && var1.isNyxBreathEmitting()) {
         return true;
      } else {
         String var3 = girl.girlAssetId();
         if (!"nyx".equals(var3) && !"skelliga".equals(var3)) {
            return false;
         } else {
            AnimationController var2 = (AnimationController)girl.getAnimatableInstanceCache()
               .getManagerForId(girl.method_5628())
               .getAnimationControllers()
               .get("action");
            return castingMouthOpen(var3, var2);
         }
      }
   }

   static boolean castingMouthOpen(String girlId, AnimationController<?> controller) {
      if (controller != null && controller.isPlayingTriggeredAnimation() && controller.getAnimationState() != State.STOPPED) {
         QueuedAnimation var2 = controller.getCurrentAnimation();
         if (var2 == null) {
            return false;
         } else {
            String var3 = var2.animation().name();
            return "nyx".equals(girlId) && ("animation.bonfie.nyx_breath".equals(var3) || "animation.bonfie.nyx_breath_flight".equals(var3))
               || "skelliga".equals(girlId) && "animation.bonfie.skelliga_roar".equals(var3);
         }
      } else {
         return false;
      }
   }

   public static int talkFrame(GirlEntity girl) {
      int var1 = dX.mouthFrame(girl);
      if (var1 >= 0) {
         return var1;
      } else {
         int var2 = (girl.field_6012 + girl.method_5628() * 5) / 2;
         return PATTERN[Math.floorMod(var2, PATTERN.length)];
      }
   }

   private static String present(BakedGeoModel model, String bone) {
      return bone != null && model.getBone(bone).isPresent() ? bone : null;
   }

   public static String[] overlayBones() {
      return OVERLAY_PLATES;
   }

   private static void hide(BakedGeoModel model, String bone, boolean hidden) {
      model.getBone(bone).ifPresent(b -> b.setHidden(hidden));
   }

   static {
      int var0 = 0;
      System.arraycopy(EMOTION_PLATES, 0, OVERLAY_PLATES, var0, EMOTION_PLATES.length);
      var0 += EMOTION_PLATES.length;
      System.arraycopy(LIVE_SMILE_PLATES, 0, OVERLAY_PLATES, var0, LIVE_SMILE_PLATES.length);
      var0 += LIVE_SMILE_PLATES.length;
      System.arraycopy(OVERLAY_TALK, 0, OVERLAY_PLATES, var0, OVERLAY_TALK.length);
      var0 += OVERLAY_TALK.length;
      OVERLAY_PLATES[var0++] = "mouth_calm";
      OVERLAY_PLATES[var0] = "marie_tongue";
   }
}
