package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3675;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class oA {
   private static class_304 borrowedSneak;
   private static String borrowedSneakKey;
   private static long breathSent = Long.MIN_VALUE;
   private static oz pendingDash;
   private static class_304 ascend;
   private static xY trackedGirl;
   private static long lastSent = Long.MIN_VALUE;
   private static boolean breathHeld;
   private static long lastJump = Long.MIN_VALUE;
   private static boolean physicalSneak;
   private static class_304 dash;
   private static class_304 descendArrow;
   public static final String DASH_KEY = "key.bonfie.nyx_dash";
   private static int lastVertical;
   private static boolean lastSuspended;
   private static boolean jumpHeld;
   private static boolean lastManual;
   private static class_304 descend;

   private static boolean handleDashPress(class_310 client, boolean pressed) {
      if (client.field_1724 != null
         && client.field_1687 != null
         && client.field_1755 == null
         && client.method_18506() == null
         && client.method_1569()
         && client.field_1729.method_1613()
         && !dg.isSteering()
         && client.field_1724.method_5805()
         && !client.field_1690.field_1832.method_1434()
         && client.field_1724.method_5854() instanceof xY var2
         && FD.isNyx(var2)
         && var2.method_5642() == client.field_1724
         && !var2.isCarryingInArms()
         && ClientPlayNetworking.canSend(FD.DASH_INPUT)) {
         byte var6 = var2.nyxFlightState();
         if (!FD.canDash(var6)) {
            return FD.isDash(var6);
         } else {
            if (pressed) {
               class_315 var4 = client.field_1690;
               int var5 = FG.dashDirection(
                  var4.field_1894.method_1434(), var4.field_1881.method_1434(), var4.field_1913.method_1434(), var4.field_1849.method_1434()
               );
               pendingDash = new oz(var2, var5);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static void init() {
      ascend = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.nyx_ascend", class_307.field_1668, 265, "key.category.bonfie"));
      descendArrow = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.nyx_descend_arrow", class_307.field_1668, 264, "key.category.bonfie"));
      descend = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.nyx_descend", class_307.field_1668, 341, "key.category.bonfie"));
      dash = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.nyx_dash", class_307.field_1672, 2, "key.category.bonfie"));
      class_304.method_1426();
      ClientTickEvents.START_CLIENT_TICK.register(oA::restoreDismountInput);
      ClientTickEvents.END_CLIENT_TICK
         .register(
            (EndTick)client -> {
               oz var1 = pendingDash;
               pendingDash = null;
               if (client.field_1724 != null
                  && client.field_1687 != null
                  && client.field_1724.method_5854() instanceof xY var2
                  && FD.isNyx(var2)
                  && !var2.isCarryingInArms()) {
                  if (trackedGirl != var2) {
                     trackedGirl = var2;
                     jumpHeld = false;
                     lastJump = Long.MIN_VALUE;
                  }

                  long var13 = client.field_1687.method_8510();
                  FF var5 = FG.resolve(
                     client.field_1755 != null || dg.isSteering() || !client.method_1569() || !client.field_1724.method_5805(),
                     client.field_1690.field_1832.method_1434(),
                     conflictsWithDismount(client),
                     client.field_1690.field_1903.method_1434(),
                     ascend.method_1434(),
                     descend.method_1434() || descendArrow.method_1434(),
                     var2.nyxFlight().active()
                  );
                  boolean var6 = var5.suspended();
                  boolean var7 = !var6
                     && client.method_1569()
                     && client.field_1724.method_5805()
                     && !client.field_1690.field_1832.method_1434()
                     && dw.bulletHeld();
                  if (var7 != breathHeld || breathSent == Long.MIN_VALUE || var13 - breathSent >= 5L) {
                     class_2540 var8 = PacketByteBufs.create();
                     var8.writeBoolean(var7);
                     ClientPlayNetworking.send(yZ.INPUT, var8);
                     breathHeld = var7;
                     breathSent = var13;
                  }

                  boolean var14 = var5.jump();
                  boolean var9 = false;
                  if (var6) {
                     lastJump = Long.MIN_VALUE;
                  }

                  if (var14 && !jumpHeld) {
                     var9 = lastJump != Long.MIN_VALUE && var13 - lastJump >= 0L && var13 - lastJump <= 7L;
                     lastJump = var9 ? Long.MIN_VALUE : var13;
                  }

                  jumpHeld = var14;
                  int var10 = var5.vertical();
                  boolean var11 = var5.manual();
                  var2.nyxFlight().localControls(var10, var11, var6);
                  if (var9 || var10 != lastVertical || var11 != lastManual || var6 != lastSuspended || lastSent == Long.MIN_VALUE || var13 - lastSent >= 5L) {
                     class_2540 var12 = PacketByteBufs.create();
                     var12.writeBoolean(var9);
                     var12.writeByte(var10);
                     var12.writeBoolean(var11);
                     var12.writeBoolean(var6);
                     ClientPlayNetworking.send(FD.INPUT, var12);
                     lastVertical = var10;
                     lastManual = var11;
                     lastSuspended = var6;
                     lastSent = var13;
                  }

                  if (var1 != null
                     && var1.girl() == var2
                     && !var6
                     && client.method_18506() == null
                     && !client.field_1690.field_1832.method_1434()
                     && FD.canDash(var2.nyxFlightState())) {
                     class_2540 var15 = PacketByteBufs.create();
                     var15.writeByte(var1.direction());
                     ClientPlayNetworking.send(FD.DASH_INPUT, var15);
                  }

                  drainVerticalKeys();
               } else {
                  jumpHeld = false;
                  lastJump = Long.MIN_VALUE;
                  lastSent = Long.MIN_VALUE;
                  lastVertical = 0;
                  lastManual = false;
                  lastSuspended = false;
                  breathHeld = false;
                  breathSent = Long.MIN_VALUE;
                  trackedGirl = null;
                  drainVerticalKeys();
               }
            }
         );
   }

   private oA() {
   }

   public static boolean onKeyboardDash(class_310 client, int key, int scanCode, boolean pressed) {
      return dash != null && !dash.method_1415() && dash.method_1417(key, scanCode) && handleDashPress(client, pressed);
   }

   public static class_2561 flightDescendBoundKey() {
      return (class_2561)(descend == null ? class_2561.method_43471("key.keyboard.left.control") : descend.method_16007());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void restoreDismountInput(class_310 client) {
      if (!conflictsWithDismount(client)) {
         if (borrowedSneak != null) {
            borrowedSneak.method_23481(false);
         }

         borrowedSneak = null;
         borrowedSneakKey = null;
         physicalSneak = false;
      } else {
         String var1;
         boolean var10000;
         label41: {
            label40: {
               var1 = client.field_1690.field_1832.method_1428();
               class_306 var2 = class_3675.method_15981(var1);
               long var3 = client.method_22683().method_4490();
               if (client.field_1755 == null && client.method_1569()) {
                  switch (var2.method_1442()) {
                     case field_1668:
                        if (class_3675.method_15987(var3, var2.method_1444())) {
                           break label40;
                        }
                        break;
                     case field_1672:
                        if (GLFW.glfwGetMouseButton(var3, var2.method_1444()) == 1) {
                           break label40;
                        }
                        break;
                     default:
                        if (client.field_1690.field_1832.method_1434()) {
                           break label40;
                        }
                  }
               }

               var10000 = false;
               break label41;
            }

            var10000 = true;
         }

         boolean var5 = var10000;
         if (borrowedSneak != client.field_1690.field_1832 || !var1.equals(borrowedSneakKey) || var5 != physicalSneak) {
            client.field_1690.field_1832.method_23481(var5);
         }

         borrowedSneak = client.field_1690.field_1832;
         borrowedSneakKey = var1;
         physicalSneak = var5;
      }
   }

   private static boolean conflictsWithDismount(class_310 client) {
      String var1 = client.field_1690.field_1832.method_1428();
      return "key.keyboard.unknown".equals(var1)
         ? false
         : var1.equals(ascend.method_1428()) || var1.equals(descend.method_1428()) || var1.equals(descendArrow.method_1428());
   }

   public static boolean onMouseDash(class_310 client, int button) {
      return dash != null && dash.method_1433(button) && handleDashPress(client, true);
   }

   public static class_2561 flightUpBoundKey() {
      return (class_2561)(ascend == null ? class_2561.method_43471("key.keyboard.up") : ascend.method_16007());
   }

   public static class_2561 flightDownBoundKey() {
      return (class_2561)(descendArrow == null ? class_2561.method_43471("key.keyboard.down") : descendArrow.method_16007());
   }

   public static class_2561 dashBoundKey() {
      return (class_2561)(dash == null ? class_2561.method_43471("key.mouse.middle") : dash.method_16007());
   }

   private static void drainVerticalKeys() {
      while (ascend.method_1436()) {
      }

      while (descendArrow.method_1436()) {
      }

      while (descend.method_1436()) {
      }
   }
}
