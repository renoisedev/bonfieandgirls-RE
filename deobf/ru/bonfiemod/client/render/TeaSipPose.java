package ru.bonfiemod.client.render;

import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_3532;
import ru.bonfiemod.obf.Kn;

public final class TeaSipPose {
   public static final float LIFT = 6.0F;
   public static final float TILT = 34.0F;
   public static final float SIP = 12.0F;
   public static final float SIP_PERIOD = 8.0F;

   private TeaSipPose() {
   }

   public static boolean drinking(class_1309 entity, class_1306 arm) {
      if (entity.method_6115() && entity.method_6030().method_7909() instanceof Kn) {
         class_1306 var2 = entity.method_6058() == class_1268.field_5808 ? entity.method_6068() : entity.method_6068().method_5928();
         return var2 == arm;
      } else {
         return false;
      }
   }

   public static float usedTicks(class_1309 entity, float tickDelta) {
      return entity.method_6048() + tickDelta;
   }

   public static float lift(float used) {
      float var1 = class_3532.method_15363(used / 6.0F, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static float sip(float used) {
      if (used < 6.0F) {
         return 0.0F;
      } else {
         float var1 = (used - 6.0F) % 8.0F / 8.0F;
         return var1 < 0.3F
            ? class_3532.method_15374(var1 / 0.3F * (float) (Math.PI / 2))
            : class_3532.method_15362((var1 - 0.3F) / 0.7F * (float) (Math.PI / 2));
      }
   }
}
