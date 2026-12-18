package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1675;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_239.class_240;
import net.minecraft.class_327.class_6415;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;

public final class dc {
   private static class_304 placeKey;
   private static final double MARKER_REACH = 200.0;

   private static void placeMarker(class_310 client) {
      if (client.field_1724 != null && client.field_1687 != null) {
         if (!(client.field_1724.method_5854() instanceof GirlEntity)) {
            Object var1 = client.method_1560() != null ? client.method_1560() : client.field_1724;
            float var2 = client.method_1488();
            class_243 var3 = var1.method_5836(var2);
            class_243 var4 = var1.method_5828(var2);
            class_243 var5 = var3.method_1019(var4.method_1021(200.0));
            class_3965 var6 = client.field_1687.method_17742(new class_3959(var3, var5, class_3960.field_17559, class_242.field_1348, (class_1297)var1));
            double var7 = var6.method_17783() == class_240.field_1333 ? 40000.0 : var6.method_17784().method_1025(var3);
            class_238 var9 = var1.method_5829().method_18804(var4.method_1021(200.0)).method_1014(1.0);
            class_3966 var10 = class_1675.method_18075(
               (class_1297)var1,
               var3,
               var5,
               var9,
               e -> e instanceof class_1309 && e != client.field_1724 && !(e instanceof GirlEntity) && !e.method_7325() && e.method_5805(),
               var7
            );
            class_2540 var11 = PacketByteBufs.create();
            if (var10 != null && var10.method_17782() instanceof class_1309 var12) {
               var11.writeByte(1);
               var11.writeInt(var12.method_5628());
            } else {
               if (var6.method_17783() == class_240.field_1333) {
                  client.field_1724.method_7353(class_2561.method_43471("bonfie.marker_client.1"), true);
                  return;
               }

               var11.writeByte(0);
               var11.method_10807(var6.method_17777());
            }

            ClientPlayNetworking.send(Ev.PLACE_MARKER, var11);
         }
      }
   }

   public static void init() {
      placeKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.place_marker", class_307.field_1668, 71, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         while (placeKey.method_1436()) {
            placeMarker(client);
         }
      });
      WorldRenderEvents.AFTER_TRANSLUCENT.register(dc::renderMarkers);
   }

   private static void renderMarkers(WorldRenderContext ctx) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null) {
         for (class_1297 var3 : var1.field_1687.method_18112()) {
            if (var3 instanceof GirlEntity var4 && !var4.getMarkerPos().isEmpty()) {
               class_2338 var5 = var4.getMarkerPos().get();
               double var6 = Math.sqrt(var4.method_5649(var5.method_10263() + 0.5, var5.method_10264() + 0.5, var5.method_10260() + 0.5));
               int var8 = var4.isMarkerHostile() ? -43691 : -11162881;
               class_243 var9 = new class_243(var5.method_10263() + 0.5, var5.method_10264() + 2.2, var5.method_10260() + 0.5);
               drawLabel(ctx, var1, var9, class_2561.method_43469("bonfie.ui.blocks_short", new Object[]{(int)Math.round(var6)}).getString(), var8);
            }
         }
      }
   }

   private dc() {
   }

   private static void drawLabel(WorldRenderContext ctx, class_310 client, class_243 pos, String text, int color) {
      class_243 var5 = ctx.camera().method_19326();
      class_4587 var6 = ctx.matrixStack();
      var6.method_22903();
      var6.method_22904(pos.field_1352 - var5.field_1352, pos.field_1351 - var5.field_1351, pos.field_1350 - var5.field_1350);
      var6.method_22907(ctx.camera().method_23767());
      var6.method_22905(-0.025F, -0.025F, 0.025F);
      Matrix4f var7 = var6.method_23760().method_23761();
      class_327 var8 = client.field_1772;
      float var9 = -var8.method_1727(text) / 2.0F;
      class_4598 var10 = client.method_22940().method_23000();
      var8.method_27521(text, var9, 0.0F, color, false, var7, var10, class_6415.field_33994, 1073741824, 15728880);
      var10.method_22993();
      var6.method_22909();
   }
}
