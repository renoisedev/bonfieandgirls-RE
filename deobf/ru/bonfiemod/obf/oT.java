package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;

public final class oT {
   private static final int HOLD_TIMEOUT = 80;
   private static final int DARKEN_TICKS = 20;
   private static final int BLACK_TICKS = 20;
   private static oS phase = oS.IDLE;
   private static Runnable pendingEnd;
   private static int ticks;
   private static Runnable pendingRequest;
   private static final int REVEAL_TICKS = 30;

   public static void sceneStopped() {
      if (phase != oS.IDLE) {
         reset();
      }
   }

   public static boolean darkening() {
      return phase == oS.DARKEN;
   }

   public static void sceneStarted() {
      if (phase == oS.HOLD || phase == oS.DARKEN) {
         pendingRequest = null;
         phase = oS.START_BLACK;
         ticks = 0;
      }
   }

   public static boolean request(Runnable sendRequest) {
      if (phase == oS.IDLE && sendRequest != null) {
         phase = oS.DARKEN;
         ticks = 0;
         pendingRequest = sendRequest;
         return true;
      } else {
         return false;
      }
   }

   public static void cancelDarkening() {
      if (phase == oS.DARKEN) {
         reset();
      }
   }

   private static void draw(class_332 context, int width, int height, float tickDelta) {
      float var4 = switch (phase) {
         case DARKEN -> smooth((ticks + tickDelta) / 20.0F);
         case HOLD, START_BLACK, END_BLACK -> 1.0F;
         case REVEAL -> 1.0F - smooth((ticks + tickDelta) / 30.0F);
         case END_DARKEN -> smooth((ticks + tickDelta) / 20.0F);
         case END_REVEAL -> 1.0F - smooth((ticks + tickDelta) / 30.0F);
         default -> 0.0F;
      };
      int var5 = Math.round(class_3532.method_15363(var4, 0.0F, 1.0F) * 255.0F);
      if (var5 > 0) {
         context.method_25294(0, 0, width, height, var5 << 24 | 131077);
      }
   }

   private static void tick(class_310 client) {
      if (phase != oS.IDLE) {
         if (client.field_1724 != null && client.field_1687 != null) {
            ticks++;
            if (phase == oS.DARKEN && ticks >= 20) {
               phase = oS.HOLD;
               ticks = 0;
               Runnable var2 = pendingRequest;
               pendingRequest = null;
               if (var2 != null) {
                  var2.run();
               }
            } else if (phase == oS.HOLD && ticks >= 80) {
               phase = oS.REVEAL;
               ticks = 0;
            } else if (phase == oS.START_BLACK && ticks >= 20) {
               phase = oS.REVEAL;
               ticks = 0;
            } else if (phase == oS.REVEAL && ticks >= 30) {
               reset();
            } else if (phase == oS.END_DARKEN && ticks >= 20) {
               Runnable var1 = pendingEnd;
               pendingEnd = null;
               phase = oS.END_BLACK;
               ticks = 0;
               if (var1 != null) {
                  var1.run();
               }
            } else if (phase == oS.END_BLACK && ticks >= 20) {
               phase = oS.END_REVEAL;
               ticks = 0;
            } else if (phase == oS.END_REVEAL && ticks >= 30) {
               reset();
            }
         } else {
            reset();
         }
      }
   }

   public static void drawOverScreen(class_332 context, int width, int height, float tickDelta) {
      if (active()) {
         draw(context, width, height, tickDelta);
      }
   }

   public static boolean active() {
      return phase != oS.IDLE;
   }

   private static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(oT::tick);
      HudRenderCallback.EVENT.register((HudRenderCallback)(context, tickDelta) -> {
         class_310 var2 = class_310.method_1551();
         if (active() && !var2.field_1690.field_1842 && !(var2.field_1755 instanceof if)) {
            draw(context, var2.method_22683().method_4486(), var2.method_22683().method_4502(), tickDelta);
         }
      });
      WorldRenderEvents.END.register((End)worldContext -> {
         class_310 var1 = class_310.method_1551();
         if (active() && var1.field_1690.field_1842) {
            dT.draw(var1, (context, width, height) -> draw(context, width, height, var1.method_1488()));
         }
      });
   }

   public static boolean sceneEnding(Runnable releaseCamera) {
      if (phase == oS.IDLE && releaseCamera != null) {
         pendingEnd = releaseCamera;
         phase = oS.END_DARKEN;
         ticks = 0;
         return true;
      } else {
         return false;
      }
   }

   private static void reset() {
      phase = oS.IDLE;
      ticks = 0;
      pendingRequest = null;
      pendingEnd = null;
   }

   private oT() {
   }
}
