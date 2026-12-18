package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationController.State;
import software.bernie.geckolib.core.animation.AnimationProcessor.QueuedAnimation;

public final class zL {
   private static final Set<String> FREE = Set.of("idle", "walk", "busy", "sit");
   public static final String PREFIX = "animation.tangle.limbs_";
   public static final String DOLL_PREFIX = "animation.tangle.dollloop_";
   private static final String[][] ACTION = new String[][]{
      {"station_", "work"},
      {"crawl", "tuck"},
      {"hug", "hug"},
      {"cuddle", "hug"},
      {"embrace", "hug"},
      {"lap_", "hug"},
      {"thighs", "hug"},
      {"hand_offer", "hug"},
      {"contact", "hug"},
      {"kiss", "shy"},
      {"blush", "shy"},
      {"shy", "shy"},
      {"tongue", "shy"},
      {"wave", "wave"},
      {"greet", "wave"},
      {"hello", "wave"},
      {"bye", "wave"},
      {"salute", "wave"},
      {"eat", "hold"},
      {"drink", "hold"},
      {"snack", "hold"},
      {"tea", "hold"},
      {"wine", "hold"},
      {"carrot", "hold"},
      {"potion", "hold"},
      {"feed", "hold"},
      {"cook", "work"},
      {"hit_", "strike"},
      {"punch", "strike"},
      {"uppercut", "strike"},
      {"kick", "strike"},
      {"attack", "strike"},
      {"slash", "strike"},
      {"shoot", "strike"},
      {"dance", "dance"},
      {"ddr", "dance"},
      {"twirl", "dance"},
      {"spin", "dance"},
      {"pattycake", "cheer"},
      {"clap", "cheer"},
      {"cheer", "cheer"},
      {"jump", "cheer"},
      {"celebr", "cheer"},
      {"victory", "cheer"},
      {"joy", "cheer"},
      {"pet", "pat"},
      {"pat_", "pat"},
      {"stroke", "pat"},
      {"sleep", "tuck"},
      {"lie", "tuck"},
      {"bed", "tuck"},
      {"ride", "carry"},
      {"carry", "carry"},
      {"sit", "sit"},
      {"kneel", "sit"},
      {"chop", "work"},
      {"mine", "work"},
      {"dig", "work"},
      {"gather", "work"},
      {"fish", "work"},
      {"clean", "work"},
      {"mop", "work"},
      {"sweep", "work"},
      {"smith", "work"},
      {"sort", "work"},
      {"craft", "work"},
      {"work", "work"},
      {"harvest", "work"},
      {"plant", "work"},
      {"brew", "work"},
      {"run", "run"},
      {"sprint", "run"},
      {"walk", "walk"},
      {"move", "walk"},
      {"swim", "walk"}
   };

   private zL() {
   }

   public static String state(GirlEntity girl) {
      Map var1;
      try {
         var1 = girl.getAnimatableInstanceCache().getManagerForId(girl.method_5628()).getAnimationControllers();
      } catch (RuntimeException var5) {
         return "idle";
      }

      String var2 = playing((AnimationController<?>)var1.get("action"));
      if (var2 != null && var2.contains("tangle_")) {
         return "idle";
      } else {
         String var3 = var2 != null ? classify(var2, "busy") : null;
         if (var3 == null && girl.method_31483() != null) {
            var3 = "carry";
         }

         if (var3 == null) {
            String var4 = playing((AnimationController<?>)var1.get("complex"));
            if (var4 != null) {
               var3 = classify(var4, "busy");
            }
         }

         if (var3 == null && girl.isWorkBusy()) {
            var3 = "work";
         }

         if (var3 == null && girl.method_6510()) {
            var3 = "strike";
         }

         if (var3 == null) {
            String var6 = playing((AnimationController<?>)var1.get("movement"));
            var3 = var6 != null ? classify(var6, "idle") : "idle";
         }

         return var3;
      }
   }

   private static String playing(AnimationController<?> c) {
      if (c == null) {
         return null;
      } else {
         QueuedAnimation var1 = c.getCurrentAnimation();
         return var1 != null && c.getAnimationState() != State.STOPPED ? var1.animation().name().toLowerCase(Locale.ROOT) : null;
      }
   }

   public static String classify(String name, String fallback) {
      for (String[] var5 : ACTION) {
         if (name.contains(var5[0])) {
            return var5[1];
         }
      }

      return fallback;
   }

   private static boolean ownGesture(GirlEntity girl) {
      try {
         String var1 = playing(
            (AnimationController<?>)girl.getAnimatableInstanceCache().getManagerForId(girl.method_5628()).getAnimationControllers().get("action")
         );
         return var1 != null && var1.contains("tangle_");
      } catch (RuntimeException var2) {
         return false;
      }
   }

   public static boolean free(GirlEntity girl) {
      return FREE.contains(state(girl)) && !ownGesture(girl);
   }

   public static String dollClip(GirlEntity girl) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.tangle.dollloop_">(state(girl));
   }

   public static String clip(GirlEntity girl) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.tangle.limbs_">(state(girl));
   }
}
