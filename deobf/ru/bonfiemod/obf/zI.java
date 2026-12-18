package ru.bonfiemod.obf;

import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class zI {
   public static final String[] DOLL = new String[]{"look_around", "nod", "shake_no", "wave", "clap", "peekaboo", "wiggle", "stretch", "nuzzle", "doze"};
   public static final int[] DOLL_TICKS = new int[]{56, 32, 32, 44, 36, 52, 44, 48, 52, 64};
   public static final int[] ARM_TICKS = new int[]{48, 44, 44, 52, 48, 44, 44, 52, 52, 60, 64, 44, 48, 48, 48, 44};
   public static final String[] ARM = new String[]{
      "wave",
      "thumbs_up",
      "shake_fist",
      "middle_finger",
      "finger_guns",
      "peace",
      "ok",
      "beckon",
      "drum",
      "scratch",
      "count",
      "snap",
      "point",
      "salute",
      "rock",
      "high_five"
   };
   public static final String[] ARM_IDLE = new String[]{
      "wave", "thumbs_up", "shake_fist", "finger_guns", "peace", "ok", "beckon", "drum", "scratch", "count", "snap", "point", "salute", "rock", "high_five"
   };

   private zI() {
   }

   public static <T extends GeoAnimatable> AnimationController<T> dollClips(AnimationController<T> c) {
      return c.triggerableAnim("doll_look_around", RawAnimation.begin().thenPlay("animation.tangle.act_doll_look_around"))
         .triggerableAnim("doll_nod", RawAnimation.begin().thenPlay("animation.tangle.act_doll_nod"))
         .triggerableAnim("doll_shake_no", RawAnimation.begin().thenPlay("animation.tangle.act_doll_shake_no"))
         .triggerableAnim("doll_wave", RawAnimation.begin().thenPlay("animation.tangle.act_doll_wave"))
         .triggerableAnim("doll_clap", RawAnimation.begin().thenPlay("animation.tangle.act_doll_clap"))
         .triggerableAnim("doll_peekaboo", RawAnimation.begin().thenPlay("animation.tangle.act_doll_peekaboo"))
         .triggerableAnim("doll_wiggle", RawAnimation.begin().thenPlay("animation.tangle.act_doll_wiggle"))
         .triggerableAnim("doll_stretch", RawAnimation.begin().thenPlay("animation.tangle.act_doll_stretch"))
         .triggerableAnim("doll_nuzzle", RawAnimation.begin().thenPlay("animation.tangle.act_doll_nuzzle"))
         .triggerableAnim("doll_doze", RawAnimation.begin().thenPlay("animation.tangle.act_doll_doze"));
   }

   public static <T extends GeoAnimatable> AnimationController<T> armClips(AnimationController<T> c) {
      return c.triggerableAnim("arm_wave", RawAnimation.begin().thenPlay("animation.tangle.act_arm_wave"))
         .triggerableAnim("arm_thumbs_up", RawAnimation.begin().thenPlay("animation.tangle.act_arm_thumbs_up"))
         .triggerableAnim("arm_shake_fist", RawAnimation.begin().thenPlay("animation.tangle.act_arm_shake_fist"))
         .triggerableAnim("arm_middle_finger", RawAnimation.begin().thenPlay("animation.tangle.act_arm_middle_finger"))
         .triggerableAnim("arm_finger_guns", RawAnimation.begin().thenPlay("animation.tangle.act_arm_finger_guns"))
         .triggerableAnim("arm_peace", RawAnimation.begin().thenPlay("animation.tangle.act_arm_peace"))
         .triggerableAnim("arm_ok", RawAnimation.begin().thenPlay("animation.tangle.act_arm_ok"))
         .triggerableAnim("arm_beckon", RawAnimation.begin().thenPlay("animation.tangle.act_arm_beckon"))
         .triggerableAnim("arm_drum", RawAnimation.begin().thenPlay("animation.tangle.act_arm_drum"))
         .triggerableAnim("arm_scratch", RawAnimation.begin().thenPlay("animation.tangle.act_arm_scratch"))
         .triggerableAnim("arm_count", RawAnimation.begin().thenPlay("animation.tangle.act_arm_count"))
         .triggerableAnim("arm_snap", RawAnimation.begin().thenPlay("animation.tangle.act_arm_snap"))
         .triggerableAnim("arm_point", RawAnimation.begin().thenPlay("animation.tangle.act_arm_point"))
         .triggerableAnim("arm_salute", RawAnimation.begin().thenPlay("animation.tangle.act_arm_salute"))
         .triggerableAnim("arm_rock", RawAnimation.begin().thenPlay("animation.tangle.act_arm_rock"))
         .triggerableAnim("arm_high_five", RawAnimation.begin().thenPlay("animation.tangle.act_arm_high_five"));
   }
}
