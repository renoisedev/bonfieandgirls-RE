package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import net.minecraft.class_1297;
import net.minecraft.class_2960;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.cB;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.xU;
import ru.bonfiemod.obf.xY;

public final class cC {
   static final Map<Integer, cB> STATES = new HashMap<>();

   public static cB state(int entityId) {
      return STATES.get(entityId);
   }

   cC() {
   }

   public static void request(int n, String string) {
        class_1297 class_12972;
        class_310 class_3102 = class_310.method_1551();
        if (class_3102.field_1687 == null || !((class_12972 = class_3102.field_1687.method_8469(n)) instanceof xY)) {
            return;
        }
        xY xY2 = (xY)class_12972;
        class_2540 class_25402 = PacketByteBufs.create();
        class_25402.writeInt(n);
        class_25402.method_10814((String)((Object)(((String)xY2.girlAssetId()) + "_" + (string))));
        ClientPlayNetworking.send(Ev.REQUEST_ACTION, class_25402);
    }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(
         xU.STATE,
         (client, handler, buffer, sender) -> {
            cB var4 = new cB(
               buffer.readInt(),
               buffer.method_10800(16),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               buffer.readInt(),
               System.nanoTime()
            );
            client.execute(() -> STATES.put(var4.entityId(), var4));
         }
      );
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> STATES.clear());
      HudRenderCallback.EVENT
         .register(
            (HudRenderCallback)(context, delta) -> {
               class_310 var2 = class_310.method_1551();
               if (var2.field_1724 != null && var2.field_1687 != null && var2.field_1755 == null) {
                  int var3 = var2.method_22683().method_4502() / 2 + 35;

                  for (cB var5 : STATES.values()) {
                     if (!var5.kind().equals("none")
                        && !(var5.remaining() - var5.since() <= 0.0F)
                        && var2.field_1687.method_8469(var5.entityId()) instanceof xY var6) {
                        iV var16 = iX.paletteFor(var6.getVariant());
                        class_5250 var9 = null;
                        class_5250 var8;
                        float var10;
                        if (var5.kind().equals("tag") && var5.phase() == 0) {
                           var8 = class_2561.method_43469("bonfie.poppi.hud.hide.count", new Object[]{Math.max(1, (int)Math.ceil(var5.nextNow() / 20.0F))});
                           var9 = class_2561.method_43471("bonfie.circus.hud.tag");
                           var10 = var5.elapsedNow() / 160.0F;
                        } else if (var5.kind().equals("tag")) {
                           int var11 = Math.max(0, (int)Math.ceil((var5.remaining() - var5.since()) / 20.0F));

                           class_124 var12 = switch (var5.cue()) {
                              case 1 -> class_124.field_1075;
                              case 2 -> class_124.field_1065;
                              case 3 -> class_124.field_1061;
                              default -> class_124.field_1078;
                           };

                           var8 = class_2561.method_43469("bonfie.poppi.hud.hide.seek", new Object[]{class_2561.method_43471(switch (var5.cue()) {
                              case 1 -> "bonfie.poppi.hud.temp.1";
                              case 2 -> "bonfie.poppi.hud.temp.2";
                              case 3 -> "bonfie.poppi.hud.temp.3";
                              default -> "bonfie.poppi.hud.temp.0";
                           }).method_27695(new class_124[]{var12, class_124.field_1067}), var11});
                           var9 = class_2561.method_43471("bonfie.poppi.hud.hide.rule");
                           var10 = 1.0F - (var5.remaining() - var5.since()) / 1200.0F;
                        } else if (var5.kind().equals("teach")) {
                           var8 = class_2561.method_43469(
                              "bonfie.poppi.hud.teach",
                              new Object[]{var5.successes(), 10, Math.max(0, (int)Math.ceil((var5.remaining() - var5.since()) / 20.0F))}
                           );
                           var9 = class_2561.method_43471("bonfie.poppi.hud.teach.rule");
                           var10 = var5.elapsedNow() / Math.max(1, var5.elapsed() + var5.remaining());
                        } else {
                           String var17 = var5.kind().equals("mirror") ? "mirror" + var5.cue() : var5.kind();
                           var8 = class_2561.method_43471(
                              "bonfie.circus.hud." + (var17)
                           );
                           var10 = var5.elapsedNow() / Math.max(1, var5.elapsed() + var5.remaining());
                        }

                        int var18 = Math.max(var2.field_1772.method_27525(var8), var9 == null ? 0 : var2.field_1772.method_27525(var9));
                        int var19 = Math.min(var2.method_22683().method_4486() - 16, var18 + 36);
                        int var13 = (var2.method_22683().method_4486() - var19) / 2;
                        int var14 = var9 == null ? 28 : 39;
                        context.method_25294(var13, var3, var13 + var19, var3 + var14, -636087524);
                        context.method_25294(var13, var3, var13 + 3, var3 + var14, var16.accent());
                        context.method_27534(var2.field_1772, var8, var13 + var19 / 2, var3 + 5, var16.title());
                        if (var9 != null) {
                           context.method_27534(var2.field_1772, var9, var13 + var19 / 2, var3 + 17, -4673340);
                        }

                        int var15 = (int)((var19 - 16) * Math.max(0.0F, Math.min(1.0F, var10)));
                        context.method_25294(var13 + 8, var3 + var14 - 9, var13 + 8 + var15, var3 + var14 - 7, var16.accent());
                        var3 += var14 + 4;
                     }
                  }
               }
            }
         );
   }
}
