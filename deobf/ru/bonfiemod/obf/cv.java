package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.BeforeRender;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_744;
import net.minecraft.class_746;

public final class cv {
   private static int sequence;
   private static Gm previousState;
   private static GirlEntity previousGirl;
   private static int heartbeat;
   private static class_746 lockedPlayer;
   private static boolean stopSent;
   private static byte heldAction;

   public static void cancelHeldInput() {
      if (heldAction != 0 && previousGirl != null && previousState != null) {
         send(previousGirl, previousState, (byte)0, false, false);
      }

      heldAction = 0;
      heartbeat = 0;
   }

   private static boolean transitionActive(GirlEntity girl, float delta) {
      Gm var2 = Gn.snapshot(girl);
      if (var2 == null) {
         return false;
      } else {
         class_2487 var3 = girl.getAuthoredRestState();
         double var4 = (double)girl.method_37908().method_8510() + delta;

         return switch (var2.phase()) {
            case 1 -> true;
            case 2, 3 -> var3.method_10545("transition_reveal_start") && var4 - var3.method_10537("transition_reveal_start") < 8.0;
            case 4 -> var4 - var2.started() < Gn.phaseTicks(var2.kind(), var2.phase(), var2.action());
            case 5 -> var3.method_10545("transition_fade_start");
            default -> false;
         };
      }
   }

   public static boolean transitionActive() {
      GirlEntity var0 = partner();
      float var1 = class_310.method_1551().method_1488();
      return du.transitionDarkness(var1) > 0.0F || var0 != null && transitionActive(var0, var1);
   }

   private static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static GirlEntity partner() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null && var0.field_1687 != null ? Gn.partner(var0.field_1724) : null;
   }

   public static void renderTransition(float delta) {
      renderTransition(delta, false);
   }

   private static float reveal(double elapsed) {
      return 1.0F - smooth((float)elapsed / 8.0F);
   }

   private static void renderTransition(float delta, boolean beforeScreen) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.field_1687 != null && var2.method_18506() == null) {
         boolean var3 = var2.field_1755 != null && !(var2.field_1755 instanceof class_408);
         if (beforeScreen == var3) {
            GirlEntity var4 = partner();
            float var5 = Math.max(du.transitionDarkness(delta), var4 == null ? 0.0F : darkness(var4, delta));
            if (!(var5 <= 0.0F)) {
               dT.draw(var2, (context, width, height) -> drawDarkness(context, var5));
            }
         }
      }
   }

   public static boolean active() {
      return partner() != null;
   }

   private static void release() {
      if (heldAction != 0 && previousGirl != null && previousState != null) {
         send(previousGirl, previousState, (byte)0, false, false);
      }

      if (lockedPlayer != null && lockedPlayer.field_3913 instanceof cu var0) {
         lockedPlayer.field_3913 = var0.inner;
      }

      lockedPlayer = null;
      previousGirl = null;
      previousState = null;
      heldAction = 0;
      stopSent = false;
      heartbeat = 0;
   }

   public static void prepareSwitch() {
      release();
   }

   private static void drawDarkness(class_332 context, float darkness) {
      int var2 = Math.round(darkness * 255.0F);
      if (var2 > 0) {
         context.method_25294(0, 0, context.method_51421(), context.method_51443(), var2 << 24);
      }
   }

   public static void init() {
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)client -> {
         GirlEntity var1 = partner();
         if (var1 != null && client.field_1724 != null) {
            Gm var2 = Gn.snapshot(var1);
            if (var2 != null && du.acceptsAuthoredInput(var2.kind().id)) {
               lockedPlayer = client.field_1724;
               if (!(client.field_1724.field_3913 instanceof cu)) {
                  client.field_1724.field_3913 = new cu(client.field_1724.field_3913);
               }
            } else {
               release();
            }
         } else {
            release();
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register(cv::tick);
      HudRenderCallback.EVENT
         .register(
            (HudRenderCallback)(context, delta) -> {
               class_310 var2 = class_310.method_1551();
               GirlEntity var3 = partner();
               if (var3 != null && !var2.field_1690.field_1842 && var2.field_1755 == null) {
                  Gm var4 = Gn.snapshot(var3);
                  if (var4 != null && !transitionActive(var3, delta)) {
                     class_5250 var5 = switch (var4.kind()) {
                        case FEET -> class_2561.method_43469(
                           "bonfie.authored_rest.hint.feet",
                           new Object[]{
                              var2.field_1690.field_1886.method_16007(), var2.field_1690.field_1904.method_16007(), var2.field_1690.field_1832.method_16007()
                           }
                        );
                        case SIDE_KISS -> class_2561.method_43469(
                           "bonfie.authored_rest.hint.side_kiss",
                           new Object[]{var2.field_1690.field_1886.method_16007(), var2.field_1690.field_1832.method_16007()}
                        );
                        default -> class_2561.method_43469(
                           "bonfie.authored_rest.hint.back_hug",
                           new Object[]{var2.field_1690.field_1886.method_16007(), var2.field_1690.field_1832.method_16007()}
                        );
                     };
                     if (var4.phase() == 5) {
                        var5 = class_2561.method_43469("bonfie.authored_rest.status.approach", new Object[]{var2.field_1690.field_1832.method_16007()});
                     } else if (var4.phase() == 1) {
                        var5 = stopSent
                           ? class_2561.method_43471("bonfie.authored_rest.status.finishing")
                           : class_2561.method_43469("bonfie.authored_rest.status.enter", new Object[]{var2.field_1690.field_1832.method_16007()});
                     } else if (var4.phase() == 4) {
                        var5 = class_2561.method_43471("bonfie.authored_rest.status.exit");
                     }

                     int var6 = context.method_51421();
                     int var7 = context.method_51443();
                     List var8 = var2.field_1772.method_1728(var5, Math.max(100, var6 - 24));
                     int var9 = var7 - 49 - var8.size() * 11;
                     context.method_25294(6, var9 - 4, var6 - 6, var7 - 45, -1340863205);

                     for (int var10 = 0; var10 < var8.size(); var10++) {
                        context.method_35720(
                           var2.field_1772,
                           (class_5481)var8.get(var10),
                           (var6 - var2.field_1772.method_30880((class_5481)var8.get(var10))) / 2,
                           var9 + var10 * 11,
                           -6412
                        );
                     }
                  }
               }
            }
         );
      ScreenEvents.AFTER_INIT
         .register(
            (AfterInit)(client, screen, width, height) -> ScreenEvents.beforeRender(screen)
               .register((BeforeRender)(shown, context, mouseX, mouseY, delta) -> renderTransition(delta, true))
         );
   }

   public static boolean press(boolean use) {
      GirlEntity var1 = partner();
      if (var1 == null) {
         return false;
      } else {
         Gm var2 = Gn.snapshot(var1);
         if (var2 != null && var2.phase() == 2 && !stopSent && class_310.method_1551().field_1755 == null && !du.switching()) {
            int var3 = var2.kind() == Ge.FEET ? (use ? 2 : 1) : (!use ? (var2.kind() == Ge.BACK_HUG ? 3 : 2) : 0);
            if (var3 != 0 && heldAction != var3) {
               send(var1, var2, (byte)var3, true, false);
               boolean var4 = (use ? class_310.method_1551().field_1690.field_1904 : class_310.method_1551().field_1690.field_1886).method_1434();
               if (!var4) {
                  send(var1, var2, (byte)0, false, false);
               } else {
                  heldAction = (byte)var3;
                  heartbeat = 10;
               }
            }

            return true;
         } else {
            return true;
         }
      }
   }

   private static void send(GirlEntity girl, Gm state, byte action, boolean held, boolean stop) {
      if (class_310.method_1551().method_1562() != null) {
         class_2540 var5 = PacketByteBufs.create();
         var5.writeInt(girl.method_5628());
         var5.writeLong(state.nonce());
         var5.writeInt(++sequence);
         var5.writeByte(action);
         var5.writeBoolean(held);
         var5.writeBoolean(stop);
         ClientPlayNetworking.send(Gn.CONTROL, var5);
      }
   }

   public static float darkness(GirlEntity girl, float delta) {
      Gm var2 = Gn.snapshot(girl);
      if (var2 == null) {
         return 0.0F;
      } else {
         class_2487 var3 = girl.getAuthoredRestState();
         double var4 = (double)girl.method_37908().method_8510() + delta;
         double var6 = Math.max(0.0, var4 - var2.started());

         return switch (var2.phase()) {
            case 1 -> 1.0F;
            case 2, 3 -> var3.method_10545("transition_reveal_start") ? reveal(var4 - var3.method_10537("transition_reveal_start")) : 0.0F;
            case 4 -> {
               if (var6 < 6.0) {
                  float var8 = var3.method_10545("transition_reveal_start") ? reveal(var2.started() - var3.method_10537("transition_reveal_start")) : 1.0F;
                  yield class_3532.method_16439(smooth((float)var6 / 6.0F), var8, 1.0F);
               } else {
                  yield reveal(var6 - 6.0 - 4.0);
               }
            }
            case 5 -> var3.method_10545("transition_fade_start") ? smooth((float)(var4 - var3.method_10537("transition_fade_start")) / 6.0F) : 0.0F;
            default -> 0.0F;
         };
      }
   }

   private cv() {
   }

   private static void tick(class_310 client) {
      GirlEntity var1 = partner();
      if (var1 == null) {
         release();
      } else {
         Gm var2 = Gn.snapshot(var1);
         if (var2 == null) {
            release();
         } else {
            if (previousState == null || previousState.nonce() != var2.nonce()) {
               heldAction = 0;
               heartbeat = 0;
               stopSent = false;
            }

            previousGirl = var1;
            previousState = var2;
            class_744 var3 = client.field_1724.field_3913 instanceof cu var4 ? var4.inner : client.field_1724.field_3913;
            if (var3.field_3903 && !stopSent) {
               send(var1, var2, (byte)0, false, true);
               stopSent = true;
            }

            int var6 = 0;
            if (!stopSent && client.field_1755 == null && !du.switching() && var2.phase() != 4) {
               if (var2.kind() == Ge.FEET) {
                  if (client.field_1690.field_1904.method_1434()) {
                     var6 = 2;
                  } else if (client.field_1690.field_1886.method_1434()) {
                     var6 = 1;
                  }
               } else if (client.field_1690.field_1886.method_1434()) {
                  var6 = var2.kind() == Ge.BACK_HUG ? 3 : 2;
               }
            }

            if (var6 != heldAction || var6 != 0 && --heartbeat <= 0) {
               send(var1, var2, (byte)var6, var6 != 0, false);
               heldAction = (byte)var6;
               heartbeat = 10;
            }
         }
      }
   }
}
