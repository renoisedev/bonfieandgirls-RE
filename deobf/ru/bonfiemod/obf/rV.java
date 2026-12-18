package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.minigame.GameDifficulty;

public final class rV {
   private static final double PAIR_GAP = 1.6;
   private static final Map<UUID, rU> ACTIVE = new HashMap<>();

   public static boolean busy(class_3222 player) {
      rU var1 = ACTIVE.get(player.method_5667());
      return var1 != null && !var1.isOver();
   }

   public static void stop(class_3222 player) {
      rU var1 = ACTIVE.remove(player.method_5667());
      if (var1 != null) {
         var1.finish((class_3218)var1.girl().method_37908(), true);
      }
   }

   private rV() {
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (!ACTIVE.isEmpty()) {
            Iterator var1 = ACTIVE.entrySet().iterator();

            while (var1.hasNext()) {
               rU var2 = (rU)((Entry)var1.next()).getValue();
               var2.tick((class_3218)var2.girl().method_37908());
               if (var2.isOver()) {
                  var1.remove();
               }
            }
         }
      });
   }

   public static boolean playing(GirlEntity girl) {
      for (rU var2 : ACTIVE.values()) {
         if (var2.girl() == girl && !var2.isOver()) {
            return true;
         }
      }

      return false;
   }

   public static boolean start(class_3222 player, GirlEntity girl, GameDifficulty difficulty, rW song, boolean auto) {
      if (player.method_37908() instanceof class_3218 var5 && girl.method_37908() == var5) {
         CompanionVariant var19 = girl instanceof xY var7 ? var7.getVariant() : null;
         if (!song.availableTo(var19)) {
            girl.sayTo(player, "bonfie.msg.ddr_artist_only");
            return false;
         } else if (busy(player) || playing(girl) || Bn.busy(player) || Bn.playing(girl)) {
            girl.sayTo(player, "bonfie.msg.ddr_busy");
            return false;
         } else if (tM.sceneBusy(girl, player)) {
            girl.sayTo(player, "bonfie.msg.ddr_busy");
            return false;
         } else if (player.method_5858(girl) > 144.0) {
            girl.sayTo(player, "bonfie.msg.ddr_far");
            return false;
         } else {
            girl.clearPendingInteraction();
            class_243 var20 = player.method_19538().method_1020(girl.method_19538());
            float var8 = var20.method_37268() < 1.0E-4 ? girl.method_36454() : (float)Math.toDegrees(Math.atan2(-var20.field_1352, var20.field_1350));
            class_243 var9 = class_243.method_1030(0.0F, var8);
            class_243 var10 = new class_243(var9.field_1350, 0.0, -var9.field_1352);
            class_243 var11 = null;

            for (double var15 : new double[]{1.0, -1.0}) {
               class_243 var17 = girl.method_19538().method_1019(var10.method_1021(var15 * 1.6));
               class_2338 var18 = class_2338.method_49637(var17.field_1352, girl.method_23318() + 0.01, var17.field_1350);
               if (xq.canStandAt(girl, var18)) {
                  var11 = new class_243(var17.field_1352, var18.method_10264(), var17.field_1350);
                  break;
               }
            }

            girl.cancelAllTasks();
            girl.setFrozen(true);
            girl.method_5942().method_6340();
            girl.method_5808(girl.method_23317(), girl.method_23318(), girl.method_23321(), var8, 0.0F);
            girl.method_5636(var8);
            girl.method_5847(var8);
            if (var11 != null) {
               player.field_13987.method_14363(var11.field_1352, var11.field_1351, var11.field_1350, var8, 8.0F);
            }

            long var21 = var5.method_8510();
            rU var22 = new rU(player, girl, difficulty, song, var21, class_3532.method_15393(var8), auto);
            ACTIVE.put(player.method_5667(), var22);
            class_2561 var23 = rR.pick(girl, "start");
            if (var23 != null) {
               girl.sayTo(player, var23);
            }

            Ev.sendDanceBegin(player, girl.method_5628(), difficulty, song, var22.facingYaw(), auto);
            return true;
         }
      } else {
         return false;
      }
   }

   public static rU of(class_3222 player) {
      return ACTIVE.get(player.method_5667());
   }
}
