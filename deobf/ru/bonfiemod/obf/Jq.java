package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.class_5603;
import net.minecraft.class_5605;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;

public final class Jq {
   public static final float LIFT = 0.35F;
   private static Map<Jp, class_5606> parts;
   private static final Jp RIGHT_ARM = Jp.RIGHT_ARM;
   private static final Jp LEFT_ARM = Jp.LEFT_ARM;
   private static final Jp HEAD = Jp.HEAD;
   private static final Jp BODY = Jp.BODY;
   private static final Jp LEFT_LEG = Jp.LEFT_LEG;
   private static final Jp RIGHT_LEG = Jp.RIGHT_LEG;

   private static class_5607 finish() {
      class_5609 var0 = new class_5609();
      class_5610 var1 = var0.method_32111();

      for (Jp var5 : Jp.values()) {
         var1.method_32117(var5.id, parts.get(var5), class_5603.method_32090(var5.x, var5.y, var5.z));
      }

      var1.method_32117("hat", class_5606.method_32108(), class_5603.field_27701);
      parts = null;
      return class_5607.method_32110(var0, 64, 64);
   }

   private Jq() {
   }

   private static void cube(Jp part, int u, int v, boolean mirror, float x, float y, float z, float w, float h, float d, float inflate) {
      parts.get(part).method_32101(u, v).method_32106(mirror).method_32098(x, y, z, w, h, d, new class_5605(inflate));
   }

   public static class_5607 chest() {
      begin();
      cube(BODY, 16, 32, false, -4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 0.6F);
      cube(RIGHT_ARM, 0, 26, false, -3.5F, 2.0F, -2.5F, 5.0F, 1.0F, 5.0F, 0.35F);
      cube(RIGHT_ARM, 2, 27, false, -2.8F, -2.7F, -2.0F, 4.0F, 1.0F, 4.0F, 0.35F);
      cube(RIGHT_ARM, 40, 32, false, -3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.6F);
      cube(LEFT_ARM, 2, 27, false, -1.2F, -2.7F, -2.0F, 4.0F, 1.0F, 4.0F, 0.35F);
      cube(LEFT_ARM, 48, 48, false, -1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.6F);
      cube(LEFT_ARM, 0, 26, true, -1.5F, 2.0F, -2.5F, 5.0F, 1.0F, 5.0F, 0.35F);
      return finish();
   }

   public static class_5607 legs() {
      begin();
      cube(BODY, 16, 16, false, -4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 0.35F);
      cube(RIGHT_LEG, 21, 42, false, -1.0F, 3.75F, -2.2F, 2.0F, 2.0F, 1.0F, 0.35F);
      cube(RIGHT_LEG, 16, 48, true, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.35F);
      cube(RIGHT_LEG, 0, 32, false, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.6F);
      cube(LEFT_LEG, 16, 48, false, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.35F);
      cube(LEFT_LEG, 21, 42, false, -1.0F, 3.75F, -2.2F, 2.0F, 2.0F, 1.0F, 0.35F);
      cube(LEFT_LEG, 0, 48, false, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.6F);
      return finish();
   }

   private static void begin() {
      parts = new EnumMap<>(Jp.class);

      for (Jp var3 : Jp.values()) {
         parts.put(var3, class_5606.method_32108());
      }
   }

   public static class_5607 boots() {
      begin();
      cube(RIGHT_LEG, 0, 32, false, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.95F);
      cube(LEFT_LEG, 0, 48, false, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.95F);
      return finish();
   }

   public static class_5607 helmet() {
      begin();
      cube(HEAD, 0, 5, false, -1.0F, -9.0F, -5.0F, 2.0F, 1.0F, 10.0F, 0.35F);
      cube(HEAD, 24, 0, false, -1.0F, -8.0F, -5.0F, 2.0F, 2.0F, 1.0F, 0.35F);
      cube(HEAD, 0, 0, false, -1.0F, -8.0F, 4.0F, 2.0F, 8.0F, 1.0F, 0.35F);
      cube(HEAD, 32, 0, false, -4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.85F);
      return finish();
   }
}
