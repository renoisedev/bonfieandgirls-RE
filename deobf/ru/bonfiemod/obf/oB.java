package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class oB {
   private static final class_243 SEAT = new class_243(0.0, 1.24243773, 0.64692224);

   public static class_243 at(class_243 current, class_243 previous, float previousYaw, float yaw, float partialTick, class_243 local) {
      class_243 var6 = previous.method_35590(current, partialTick);
      double var7 = Math.toRadians(class_3532.method_17821(partialTick, previousYaw, yaw));
      double var9 = Math.sin(var7);
      double var11 = Math.cos(var7);
      return var6.method_1031(-var11 * local.field_1352 + var9 * local.field_1350, local.field_1351, -var9 * local.field_1352 - var11 * local.field_1350);
   }

   private oB() {
   }

   public static class_243 cameraEye(
      class_243 girl, class_243 previousGirl, float previousYaw, float yaw, float partialTick, class_243 authoredOffset, double eyeHeight
   ) {
      return at(girl, previousGirl, previousYaw, yaw, partialTick, authoredOffset).method_1031(0.0, eyeHeight, 0.0);
   }

   public static class_243 riderOffset(
      class_243 girl, class_243 previousGirl, float previousYaw, float yaw, class_243 rider, class_243 previousRider, float partialTick
   ) {
      return at(girl, previousGirl, previousYaw, yaw, partialTick, SEAT).method_1020(previousRider.method_35590(rider, partialTick));
   }
}
