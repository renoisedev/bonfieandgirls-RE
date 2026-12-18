package ru.bonfiemod.obf;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1937;
import net.minecraft.class_5321;

public final class HY {
   private static final Map<String, HX> BY_GIRL = new ConcurrentHashMap<>();

   public static HX of(class_5321<class_1937> key) {
      String var1 = In.girlOf(key);
      return var1 == null ? null : BY_GIRL.get(var1);
   }

   public static HX of(String girl) {
      return BY_GIRL.get(girl);
   }

   private HY() {
   }

   public static int scaledCap(class_1937 world, int cap) {
      return Math.max(1, (int)Math.round(cap * mobScale(world)));
   }

   public static HX of(class_1937 world) {
      String var1 = In.girlOf(world);
      return var1 == null ? null : BY_GIRL.get(var1);
   }

   public static void clear() {
      BY_GIRL.clear();
   }

   public static void put(String girl, Ik settings, Iz weather, long now) {
      Ik var5 = new Ik();
      var5.copyFrom(settings);
      HX var6 = BY_GIRL.get(girl);
      Iz var7 = weather;
      long var8 = now - 200L;
      if (var6 != null) {
         if (var6.weather != weather) {
            var7 = var6.weather;
            var8 = now;
         } else {
            var7 = var6.previous;
            var8 = var6.changedAt;
         }
      }

      BY_GIRL.put(girl, new HX(var5, weather, var7, var8));
   }

   public static double mobScale(class_1937 world) {
      HX var1 = of(world);
      return var1 == null ? 1.0 : var1.settings.mobScale();
   }

   public static boolean allows(class_1937 world, Ib rule) {
      HX var2 = of(world);
      return var2 == null || var2.settings.on(rule);
   }
}
