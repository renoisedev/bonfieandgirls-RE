package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7924;

public final class In {
   public static final int PLAZA_RADIUS = 11;
   public static final int OUTER = 96;
   public static final int SHORE = 16;
   public static final int HALF = 225;
   private static final Map<String, class_5321<class_1937>> KEY_OF = new HashMap<>();
   public static final int PORTAL_X = -1;
   public static final String PREFIX = "virtual_";
   public static final int PLAZA_Y = 67;
   public static final int LIMIT = 224;
   public static final int PORTAL_Z = -6;
   public static final float ARRIVAL_YAW = 0.0F;
   private static final Map<class_5321<class_1937>, String> GIRL_OF = new HashMap<>();

   public static class_2338 terminal() {
      return new class_2338(3, 68, -5);
   }

   public static class_243 arrival() {
      return new class_243(0.5, 68.0, -1.5);
   }

   public static boolean inside(double x, double z, double margin) {
      return Math.abs(x) <= 225.0 - margin && Math.abs(z) <= 225.0 - margin;
   }

   public static String girlOf(class_5321<class_1937> key) {
      return GIRL_OF.get(key);
   }

   public static class_5321<class_1937> keyFor(String girlId) {
      return KEY_OF.get(girlId);
   }

   private In() {
   }

   public static boolean inPortal(class_243 pos) {
      int var1 = (int)Math.floor(pos.field_1352);
      int var2 = (int)Math.floor(pos.field_1351);
      int var3 = (int)Math.floor(pos.field_1350);
      return var3 == -6 && var1 >= -1 && var1 <= 0 && var2 >= 68 && var2 <= 70;
   }

   public static boolean isVirtual(class_5321<class_1937> key) {
      return key != null && GIRL_OF.containsKey(key);
   }

   public static class_2338 portalBase() {
      return new class_2338(-1, 68, -6);
   }

   public static String girlOf(class_1937 world) {
      return world == null ? null : GIRL_OF.get(world.method_27983());
   }

   public static Iterable<class_5321<class_1937>> keys() {
      return KEY_OF.values();
   }

   public static boolean isVirtual(class_1937 world) {
      return world != null && GIRL_OF.containsKey(world.method_27983());
   }

   static {
      for (String var3 : bs.GIRLS) {
         class_5321 var4 = class_5321.method_29179(
            class_7924.field_41223,
            new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual_">(var3))
         );
         GIRL_OF.put(var4, var3);
         KEY_OF.put(var3, var4);
      }
   }
}
