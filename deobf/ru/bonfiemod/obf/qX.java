package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_5294;
import net.minecraft.class_5294.class_5401;

public final class qX extends class_5294 {
   private static final float[] CLOUD_HEIGHT = new float[]{158.0F, 196.0F, 250.0F};

   public float method_28108() {
      HX var1 = qW.here();
      if (var1 == null) {
         return super.method_28108();
      } else {
         return var1.settings.get(Ib.CLOUDS) == 0 ? Float.NaN : CLOUD_HEIGHT[Math.min(CLOUD_HEIGHT.length - 1, var1.settings.get(Ib.CLOUD_HEIGHT))];
      }
   }

   qX() {
      super(196.0F, true, class_5401.field_25640, false, false);
   }

   public boolean method_28110(int camX, int camY) {
      return false;
   }

   public class_243 method_28112(class_243 color, float sunHeight) {
      HX var3 = qW.here();
      if (var3 == null) {
         return color.method_18805(sunHeight * 0.94 + 0.06, sunHeight * 0.94 + 0.06, sunHeight * 0.91 + 0.09);
      } else {
         class_243 var4 = class_243.method_24457(qZ.horizon(var3));
         return var4.method_18805(sunHeight * 0.94 + 0.06, sunHeight * 0.94 + 0.06, sunHeight * 0.91 + 0.09);
      }
   }
}
