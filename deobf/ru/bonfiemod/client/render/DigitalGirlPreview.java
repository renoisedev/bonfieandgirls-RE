package ru.bonfiemod.client.render;

import software.bernie.geckolib.core.object.Color;

public final class DigitalGirlPreview {
   private static final ThreadLocal<Integer> DEPTH = ThreadLocal.withInitial(() -> 0);
   private static final Color DIGITAL_COLOR = Color.ofRGBA(0.52F, 0.92F, 1.0F, 1.0F);

   private DigitalGirlPreview() {
   }

   public static void begin() {
      DEPTH.set(DEPTH.get() + 1);
   }

   public static void end() {
      int var0 = DEPTH.get() - 1;
      if (var0 <= 0) {
         DEPTH.remove();
      } else {
         DEPTH.set(var0);
      }
   }

   public static boolean active() {
      return DEPTH.get() > 0;
   }

   public static Color color() {
      return DIGITAL_COLOR;
   }
}
