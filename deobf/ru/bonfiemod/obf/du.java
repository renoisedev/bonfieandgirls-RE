package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.Start;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3264;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import net.minecraft.class_5498;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import ru.bonfiemod.client.render.RomanticPlayerRig;
import ru.bonfiemod.client.render.RomanticPreviews;

public final class du {
   private static class_5498 perspective;
   private static class_304 menu;
   private static long nonce;
   private static long dispatchedNonce;
   private static final class_744 FROZEN = new class_744();
   private static class_744 input;
   private static long cinemaStart;
   private static boolean cancelSent;
   private static class_243 cameraStart;
   private static boolean hudHidden;
   private static dR camera;

   public static boolean acceptsAuthoredInput(String kind) {
      GV var1 = state();
      return var1 == null || var1.phase() != 6 || var1.selected().equals(kind);
   }

   public static boolean configurationAlive(int girlId, long nonce) {
      class_310 var3 = class_310.method_1551();
      GV var4 = state();
      return noncex > 0L
         && var3.field_1724 != null
         && var3.field_1687 != null
         && var4 != null
         && var4.girlId() == girlId
         && var4.playerId() == var3.field_1724.method_5628()
         && var4.nonce() == noncex
         && GW.menuAvailable(var4)
         && var3.field_1687.method_8469(girlId) instanceof GirlEntity var5
         && var5.method_6171(var3.field_1724);
   }

   public static void openMenu() {
      class_310 var0 = class_310.method_1551();
      GV var1 = state();
      if (GW.menuAvailable(var1)) {
         clearActions(var0);
         var0.method_1507(new lS(var1.girlId()));
      }
   }

   public static void choose(String selected) {
      GV var1 = state();
      if (var1 != null) {
         clearActions(class_310.method_1551());
         class_2540 var2 = PacketByteBufs.create();
         var2.writeInt(var1.girlId());
         var2.writeLong(var1.nonce());
         var2.method_10788(selected, 24);
         ClientPlayNetworking.send(GW.CONTROL, var2);
      }
   }

   public static boolean active() {
      return state() != null;
   }

   public static void init() {
      menu = KeyBindingHelper.registerKeyBinding(new class_304("bonfie.romantic.key", class_307.field_1668, 82, "bonfie.romantic.category"));
      ClientPlayNetworking.registerGlobalReceiver(GW.STATE, (client, handler, buffer, sender) -> {
         GV var4 = GV.read(buffer);
         client.execute(() -> {
            GW.receive(var4);
            if (client.field_1724 != null && var4.playerId() == client.field_1724.method_5628()) {
               if (GW.ownsActors(var4)) {
                  activate(client, var4);
               } else {
                  restore(client);
                  if (var4.phase() < 0) {
                     if (client.field_1755 instanceof lS) {
                        client.method_1507(null);
                     }

                     cancelSent = false;
                  } else if (var4.phase() == 6 && dispatchedNonce != var4.nonce()) {
                     dispatchedNonce = var4.nonce();
                     cv.prepareSwitch();
                     cZ.prepareSwitch();
                     cT.prepareSwitch();
                     if (oP.active()) {
                        oP.stop(client, false);
                     }

                     dispatch(var4.girlId(), GQ.byId(var4.selected()));
                  }

                  cZ.refreshPreparedInput(client);
               }
            }
         });
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> client.execute(() -> {
         restore(client);
         GW.clearClient();
         RomanticPreviews.clear();
         dispatchedNonce = 0L;
         cancelSent = false;
      }));
      ClientTickEvents.START_CLIENT_TICK.register(du::tick);
      WorldRenderEvents.START.register((Start)context -> frame(context.tickDelta()));
      WorldRenderEvents.END.register((End)context -> overlay());
      HudRenderCallback.EVENT
         .register(
            (HudRenderCallback)(context, delta) -> {
               class_310 var2 = class_310.method_1551();
               GV var3 = state();
               if (var2.field_1724 != null
                  && var2.field_1755 == null
                  && !var2.field_1690.field_1842
                  && var3 != null
                  && var3.phase() == 4
                  && !(transitionDarkness(delta) > 0.0F)) {
                  context.method_27534(
                     var2.field_1772,
                     class_2561.method_43469("bonfie.romantic.prompt", new Object[]{menu.method_16007(), var2.field_1690.field_1832.method_16007()}),
                     context.method_51421() / 2,
                     context.method_51443() - 91,
                     -1394740
                  );
               }
            }
         );
      RomanticPlayerRig.init();
      ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new ds());
   }

   public static float transitionDarkness(float delta) {
      class_310 var1 = class_310.method_1551();
      GV var2 = state();
      if (var2 != null && var1.field_1687 != null) {
         double var3 = Math.max(0.0F, (float)(var1.field_1687.method_8510() - var2.started()) + delta);

         return switch (var2.phase()) {
            case 0, 5 -> (float)smooth(Math.min(1.0, var3 / 6.0));
            case 1, 4 -> 1.0F - (float)smooth(Math.min(1.0, var3 / 8.0));
            default -> 0.0F;
            case 6 -> 1.0F;
         };
      } else {
         return 0.0F;
      }
   }

   public static boolean switching() {
      GV var0 = state();
      return var0 != null && (var0.phase() == 5 || var0.phase() == 6);
   }

   private static void frame(float delta) {
      class_310 var1 = class_310.method_1551();
      GV var2 = state();
      if (camera != null && var2 != null && var1.field_1687 != null && var1.field_1687.method_8469(var2.girlId()) instanceof GirlEntity var3) {
         double var23 = Math.max(0.0F, (float)(var1.field_1687.method_8510() - cinemaStart) + delta);
         double var6 = smooth(Math.min(1.0, var23 / 60.0));
         class_243 var8 = var2.playerAt().method_1020(var2.origin()).method_1029();
         class_243 var9 = new class_243(var8.field_1350, 0.0, -var8.field_1352);
         double var10 = GR.faceHeight(var3);
         class_243 var12 = var2.origin().method_1019(var2.playerAt()).method_1021(0.5).method_1031(0.0, var10 * 0.7, 0.0);
         class_243 var13 = var12.method_1019(var9.method_1021(3.25)).method_1019(var8.method_1021(0.4)).method_1031(0.0, 1.3, 0.0);
         class_243 var14 = var2.playerAt().method_1019(var9.method_1021(1.45)).method_1019(var8.method_1021(0.75)).method_1031(0.0, var10 + 0.38, 0.0);
         class_243 var15 = var12.method_35590(var2.origin().method_1031(0.0, var10, 0.0), var6 * 0.65);
         class_243 var16 = var13.method_35590(var14, var6);
         double var17 = smooth(Math.min(1.0, var23 / 18.0));
         var16 = cameraStart.method_35590(var16, var17);
         class_3965 var19 = var1.field_1687.method_17742(new class_3959(var15, var16, class_3960.field_17558, class_242.field_1348, var3));
         if (var19.method_17783() != class_240.field_1333) {
            var16 = var19.method_17784().method_35590(var15, 0.12);
         }

         class_243 var20 = var15.method_1020(var16);
         float var21 = (float)Math.toDegrees(Math.atan2(-var20.field_1352, var20.field_1350));
         float var22 = (float)(-Math.toDegrees(Math.atan2(var20.field_1351, Math.sqrt(var20.method_37268()))));
         camera.snap(var16, var21, var22);
         var1.field_1724.field_6283 = var1.field_1724.field_6220 = class_3532.method_15393(var2.yaw() + 180.0F);
         var1.field_1724.field_6241 = var1.field_1724.field_6259 = var1.field_1724.field_6283;
      }
   }

   private static double smooth(double value) {
      return value * value * (3.0 - 2.0 * value);
   }

   private static boolean activate(class_310 client, GV state) {
      if (client.field_1687 == null || client.field_1724 == null || !GW.ownsActors(state) || state.playerId() != client.field_1724.method_5628()) {
         return false;
      } else if (camera != null && nonce == state.nonce()) {
         return true;
      } else {
         restore(client);
         perspective = client.field_1690.method_31044();
         hudHidden = client.field_1690.field_1842;
         cameraStart = client.field_1773.method_19418().method_19326();
         camera = dR.spawn(client, cameraStart, client.field_1724.method_36454(), client.field_1724.method_36455());
         if (camera == null) {
            restore(client);
            choose("");
            return false;
         } else {
            nonce = state.nonce();
            cinemaStart = state.started();
            cancelSent = false;
            input = client.field_1724.field_3913;
            client.field_1724.field_3913 = FROZEN;
            client.field_1690.method_31043(class_5498.field_26664);
            client.field_1690.field_1842 = true;
            client.field_1724.method_5728(false);
            client.field_1724.method_18799(class_243.field_1353);
            return true;
         }
      }
   }

   public static GV state() {
      class_746 var0 = class_310.method_1551().field_1724;
      return var0 == null ? null : GW.partner(var0);
   }

   private static void restore(class_310 client) {
      if (camera != null) {
         camera.despawn(client);
         camera = null;
      }

      if (perspective != null) {
         client.field_1690.method_31043(perspective);
         client.field_1690.field_1842 = hudHidden;
         perspective = null;
      }

      if (client.field_1724 != null && input != null && client.field_1724.field_3913 == FROZEN) {
         client.field_1724.field_3913 = input;
      }

      input = null;
      nonce = 0L;
   }

   private static void dispatch(int girl, GQ activity) {
      if (activity != null) {
         class_310 var2 = class_310.method_1551();
         switch (activity) {
            case HOT:
               var2.method_1507(new if(girl));
         }
      }
   }

   public static void requestStart(int girlId) {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(girlId);
      ClientPlayNetworking.send(GW.START, var1);
   }

   private static void overlay() {
      class_310 var0 = class_310.method_1551();
      GV var1 = state();
      if (camera != null && var1 != null && var0.field_1687 != null && var0.field_1755 == null) {
         dT.draw(
            var0,
            (context, width, height) -> {
               int var5 = cI.isRomanticBars() ? dT.barHeight(height, 1.0) : 0;
               if (var5 > 0) {
                  dT.bars(context, width, height, var5);
               }

               if (var1.phase() == 2) {
                  int var6 = height - var5 - 49;
                  context.method_25296(width / 2 - 166, var6 - 8, width / 2 + 166, var6 + 34, -417525726, -651356373);
                  context.method_25294(width / 2 - 166, var6 - 8, width / 2 + 166, var6 - 7, -2462573);
                  context.method_27534(var0.field_1772, class_2561.method_43471("bonfie.romantic.question"), width / 2, var6, -5652);
                  context.method_27534(
                     var0.field_1772,
                     class_2561.method_43469("bonfie.romantic.prompt", new Object[]{menu.method_16007(), var0.field_1690.field_1832.method_16007()}),
                     width / 2,
                     var6 + 18,
                     -1394740
                  );
               }
            }
         );
      }
   }

   public static boolean configure(int girlId, long nonce, GQ activity, int option) {
      if ((activity == GQ.SIT || activity == GQ.THIGHS) && configurationAlive(girlId, noncex)) {
         if (activity == GQ.SIT ? tP.validSitChoice(option) : tP.validThighSettings(option)) {
            class_310 var5 = class_310.method_1551();
            if (var5.field_1687.method_8469(girlId) instanceof GirlEntity var6 && activity.unlocked(var6)) {
               clearActions(var5);
               class_2540 var8 = PacketByteBufs.create();
               var8.writeInt(girlId);
               var8.writeLong(noncex);
               var8.method_10788(activity.id, 24);
               var8.writeByte(option);
               ClientPlayNetworking.send(GW.CONFIGURE, var8);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void tick(class_310 client) {
      GV var1 = state();
      if (client.field_1687 != null && client.field_1724 != null && var1 != null) {
         if (client.field_1687.method_8469(var1.girlId()) == null) {
            restore(client);
         } else if (!GW.ownsActors(var1)) {
            if (camera != null) {
               restore(client);
            }

            if (client.field_1755 == null) {
               while (menu.method_1436()) {
                  if (GW.menuAvailable(var1)) {
                     openMenu();
                  }
               }

               if (client.field_1690.field_1832.method_1434() && !cancelSent) {
                  cancelSent = true;
                  choose("");
               }
            }
         } else if (activate(client, var1)) {
            if (client.field_1755 == null) {
               while (menu.method_1436()) {
                  if (GW.menuAvailable(var1)) {
                     openMenu();
                  }
               }

               if (client.field_1690.field_1832.method_1434() && !cancelSent) {
                  cancelSent = true;
                  choose("");
               }
            }

            client.field_1724.method_5728(false);
            client.field_1724.method_18799(class_243.field_1353);
            client.field_1690.method_31043(class_5498.field_26664);

            while (client.field_1690.field_1824.method_1436()) {
            }

            for (class_304 var5 : new class_304[]{client.field_1690.field_1886, client.field_1690.field_1904, client.field_1690.field_1871}) {
               while (var5.method_1436()) {
               }
            }
         }
      } else {
         if (camera != null) {
            restore(client);
         }
      }
   }

   public static boolean openConfiguration(int girlId, long nonce, GQ activity) {
      if ((activity == GQ.SIT || activity == GQ.THIGHS) && configurationAlive(girlId, noncex)) {
         class_310 var4 = class_310.method_1551();
         if (var4.field_1687.method_8469(girlId) instanceof GirlEntity var5 && activity.unlocked(var5)) {
            clearActions(var4);
            var4.method_1507((class_437)(activity == GQ.SIT ? new jz(girlId, noncex) : new ki(girlId, noncex)));
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private du() {
   }

   public static boolean acceptsLapInput() {
      GV var0 = state();
      if (var0 != null && var0.phase() == 6) {
         String var1 = var0.selected();
         switch (var1) {
            case "lap":
            case "sit":
            case "thighs":
            case "squish":
               break;
            default:
               return false;
         }
      }

      return true;
   }

   private static void clearActions(class_310 client) {
      cv.cancelHeldInput();

      for (class_304 var4 : new class_304[]{
         client.field_1690.field_1886, client.field_1690.field_1904, client.field_1690.field_1871, client.field_1690.field_1903
      }) {
         var4.method_23481(false);

         while (var4.method_1436()) {
         }
      }
   }

   public static boolean cameraActive() {
      return camera != null;
   }

   public static String menuKey() {
      return menu == null ? "R" : menu.method_16007().getString();
   }
}
