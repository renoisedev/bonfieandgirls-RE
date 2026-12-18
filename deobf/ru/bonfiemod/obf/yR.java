package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.Animation.LoopType;

public final class yR {
   private static final Map<String, Integer> LENGTHS = Map.ofEntries(
      Map.entry("kaboom_ash", 32),
      Map.entry("kaboom_burst", 26),
      Map.entry("kaboom_cook", 40),
      Map.entry("kaboom_idle_1", 83),
      Map.entry("kaboom_idle_10", 83),
      Map.entry("kaboom_idle_2", 90),
      Map.entry("kaboom_idle_3", 77),
      Map.entry("kaboom_idle_4", 83),
      Map.entry("kaboom_idle_5", 90),
      Map.entry("kaboom_idle_6", 77),
      Map.entry("kaboom_idle_7", 83),
      Map.entry("kaboom_idle_8", 90),
      Map.entry("kaboom_idle_9", 77),
      Map.entry("kaboom_mine", 36),
      Map.entry("kaboom_rush", 20),
      Map.entry("nyx_breath", 42),
      Map.entry("nyx_breath_flight", 42),
      Map.entry("nyx_flight_takeoff", 32),
      Map.entry("nyx_flight_hover", 32),
      Map.entry("nyx_flight_cruise", 24),
      Map.entry("nyx_flight_boost", 24),
      Map.entry("nyx_flight_land", 32),
      Map.entry("nyx_flight_dash_forward", 8),
      Map.entry("nyx_flight_dash_backward", 8),
      Map.entry("nyx_flight_dash_left", 8),
      Map.entry("nyx_flight_dash_right", 8),
      Map.entry("nyx_gather", 36),
      Map.entry("nyx_idle_1", 133),
      Map.entry("nyx_idle_10", 133),
      Map.entry("nyx_idle_2", 144),
      Map.entry("nyx_idle_3", 122),
      Map.entry("nyx_idle_4", 133),
      Map.entry("nyx_idle_5", 144),
      Map.entry("nyx_idle_6", 122),
      Map.entry("nyx_idle_7", 133),
      Map.entry("nyx_idle_8", 144),
      Map.entry("nyx_idle_9", 122),
      Map.entry("nyx_meteor", 40),
      Map.entry("nyx_repair", 44),
      Map.entry("nyx_stasis", 36),
      Map.entry("nyx_sunder", 30),
      Map.entry("nyx_wings_1", 96),
      Map.entry("nyx_wings_2", 96),
      Map.entry("nyx_wings_3", 96),
      Map.entry("nyx_wings_4", 96),
      Map.entry("nyx_wings_5", 96),
      Map.entry("nyx_wings_6", 96),
      Map.entry("skelliga_aegis", 36),
      Map.entry("skelliga_challenge", 32),
      Map.entry("skelliga_horns_1", 72),
      Map.entry("skelliga_horns_2", 72),
      Map.entry("skelliga_horns_3", 72),
      Map.entry("skelliga_horns_4", 72),
      Map.entry("skelliga_idle_1", 148),
      Map.entry("skelliga_idle_10", 148),
      Map.entry("skelliga_idle_2", 160),
      Map.entry("skelliga_idle_3", 135),
      Map.entry("skelliga_idle_4", 148),
      Map.entry("skelliga_idle_5", 160),
      Map.entry("skelliga_idle_6", 135),
      Map.entry("skelliga_idle_7", 148),
      Map.entry("skelliga_idle_8", 160),
      Map.entry("skelliga_idle_9", 135),
      Map.entry("skelliga_mining", 44),
      Map.entry("skelliga_roar", 40),
      Map.entry("skelliga_slam", 32),
      Map.entry("skelliga_sonic", 35),
      Map.entry("skelliga_throw", 35),
      Map.entry("skelliga_vision", 32)
   );
   private static final String[] GIRLS = new String[]{"nyx", "skelliga", "kaboom"};

   private yR() {
   }

   static RawAnimation animationOf(String name) {
      return flightPreview(name)
         ? RawAnimation.begin()
            .then(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.">(name), LoopType.PLAY_ONCE)
         : RawAnimation.begin().thenPlay(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.">(name));
   }

   public static String[] idle(String girl) {
      Stream var10000 = IntStream.rangeClosed(1, 10).mapToObj(i -> girl + i);

      return Stream.concat(var10000, switch (girl) {
         case "nyx" -> IntStream.rangeClosed(1, 6).mapToObj(i -> i + "");
         case "skelliga" -> IntStream.rangeClosed(1, 4).mapToObj(i -> i + "");
         default -> Stream.empty();
      }).toArray(String[]::new);
   }

   public static boolean personal(String anim) {
      if (anim == null) {
         return false;
      } else {
         for (String var4 : GIRLS) {
            if (anim.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(var4))) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean ability(String anim) {
      return "nyx_breath_flight".equals(anim) || yQ.isAction(anim);
   }

   public static boolean flightPreview(String anim) {
      return anim != null && anim.startsWith("nyx_flight_") && LENGTHS.containsKey(anim);
   }

   public static <T extends GirlEntity> AnimationController<T> withClips(AnimationController<T> controller) {
      for (String var2 : lengths().keySet()) {
         controller.triggerableAnim(var2, animationOf(var2));
      }

      return controller;
   }

   public static Map<String, Integer> lengths() {
      return LENGTHS;
   }
}
