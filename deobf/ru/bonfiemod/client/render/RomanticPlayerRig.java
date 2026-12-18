package ru.bonfiemod.client.render;

import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.AfterEntities;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import ru.bonfiemod.obf.GV;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.GirlEntity;

public final class RomanticPlayerRig {
   private RomanticPlayerRig() {
   }

   public static boolean hidesPlayer(class_742 player) {
      GV var1 = GW.partner(player);
      return GW.rigShown(var1);
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES
         .register(
            (AfterEntities)context -> {
               class_310 var1 = class_310.method_1551();
               if (var1.field_1687 != null && context.consumers() != null) {
                  for (class_1297 var3 : var1.field_1687.method_18112()) {
                     if (var3 instanceof GirlEntity var4 && GW.rigShown(var4)) {
                        GV var5 = GW.snapshot(var4);
                        if (var1.field_1687.method_8469(var5.playerId()) instanceof class_742 var6) {
                           double var16 = Math.max(0.0F, (float)(var1.field_1687.method_8510() - var5.started()) + context.tickDelta()) / 20.0F;
                           String var9 = var5.phase() == 1 ? "down" : (var5.phase() == 3 ? "up" : "loop");
                           if (var5.phase() == 2 || var5.phase() == 5) {
                              var16 %= 4.0;
                           }

                           RomanticPoseRenderer.Actor var10 = new RomanticPoseRenderer.Actor(
                              RomanticPoseRenderer.id("geo/lap_player" + ("slim".equals(var6.method_3121()) ? "_slim" : "") + ".geo.json"),
                              var6.method_3117(),
                              RomanticPoseRenderer.id("animations/romantic_player.animation.json"),
                              "animation.romantic_player." + var9,
                              var16,
                              false,
                              var6,
                              null,
                              0.9375F,
                              0.0,
                              0.0,
                              0.0
                           );
                           class_4587 var11 = context.matrixStack();
                           class_243 var12 = var5.playerAt().method_1020(context.camera().method_19326());
                           var11.method_22903();

                           try {
                              var11.method_22904(var12.field_1352, var12.field_1351 + 0.005, var12.field_1350);
                              var11.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var5.yaw()));
                              RomanticPoseRenderer.draw(List.of(var10), var11, context.consumers(), var1.method_1561().method_23839(var6, context.tickDelta()));
                           } finally {
                              var11.method_22909();
                           }
                        }
                     }
                  }
               }
            }
         );
   }
}
