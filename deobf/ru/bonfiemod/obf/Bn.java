package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Bn {
   private static final float SCENE_YAW = 0.0F;
   private static final Map<UUID, Bm> ACTIVE = new HashMap<>();
   private static final double SCENE_FORWARD = 1.6;

   public static boolean start(class_3222 player, GirlEntity girl, GameDifficulty difficulty) {
      GuitarSong[] var3 = GuitarSong.forArtist(girl.girlAssetId());
      return var3.length > 0 && start(player, girl, difficulty, var3[0]);
   }

   public static void stop(class_3222 player) {
      Bm var1 = ACTIVE.remove(player.method_5667());
      if (var1 != null) {
         var1.finish((class_3218)var1.girl().method_37908(), true);
      }
   }

   public static boolean start(class_3222 player, GirlEntity girl, GameDifficulty difficulty, GuitarSong song) {
      if (player.method_37908() instanceof class_3218 var4) {
         if (!song.availableFor(girl.girlAssetId())) {
            girl.sayTo(player, "bonfie.msg.guitar_wrong_artist");
            return false;
         } else if (girl.method_37908() != var4) {
            return false;
         } else if (!busy(player) && !playing(girl) && !rV.busy(player) && !rV.playing(girl) && !tM.sceneBusy(girl, player)) {
            girl.clearPendingInteraction();
            clearStaleScenes(var4, player);
            float var14 = 0.0F;
            class_243 var6 = girl.method_19538().method_1019(class_243.method_1030(0.0F, var14).method_1021(1.6));
            long var7 = var4.method_8510();
            Bk var9 = new Bk(tU.GUITAR_SCENE, var4);
            var9.method_5808(var6.field_1352, girl.method_23318(), var6.field_1350, var14, 0.0F);
            var9.setOwnerId(player.method_5628());
            var9.copyAppearanceFrom(girl);
            var9.setSong(song);
            var9.setSongStartTick(var7);
            var4.method_8649(var9);
            Bk var10 = new Bk(tU.GUITAR_SCENE, var4);
            var10.method_5808(var6.field_1352, girl.method_23318(), var6.field_1350, var14, 0.0F);
            var10.setOwnerId(player.method_5628());
            var10.setPlayerPart(true);
            var10.setSong(song);
            var10.setSongStartTick(var7);
            var4.method_8649(var10);
            Bk var11 = new Bk(tU.GUITAR_SCENE, var4);
            var11.method_5808(var6.field_1352, girl.method_23318(), var6.field_1350, var14, 0.0F);
            var11.setOwnerId(player.method_5628());
            var11.setGuitarPart(true);
            var11.setSong(song);
            var11.setSongStartTick(var7);
            var4.method_8649(var11);
            girl.cancelAllTasks();
            girl.setFrozen(true);
            hide(girl, true);
            player.method_6092(new class_1293(class_1294.field_5905, -1, 0, false, false, false));
            Bm var12 = new Bm(player, girl, var9, var10, var11, difficulty, song, var7);
            ACTIVE.put(player.method_5667(), var12);
            class_2561 var13 = Bf.pick(girl, "start");
            if (var13 != null) {
               girl.sayTo(player, var13);
            }

            Ev.sendGuitarBegin(player, var9.method_5628(), girl.method_5628(), difficulty, song);
            return true;
         } else {
            girl.sayTo(player, "bonfie.msg.guitar_busy");
            return false;
         }
      } else {
         return false;
      }
   }

   private static void clearStaleScenes(class_3218 world, class_3222 player) {
      for (Bk var3 : world.method_8390(Bk.class, player.method_5829().method_1014(48.0), entity -> true)) {
         var3.method_31472();
      }
   }

   public static boolean busy(class_3222 player) {
      Bm var1 = ACTIVE.get(player.method_5667());
      return var1 != null && !var1.isOver();
   }

   public static boolean playing(GirlEntity girl) {
      for (Bm var2 : ACTIVE.values()) {
         if (var2.girl() == girl && !var2.isOver()) {
            return true;
         }
      }

      return false;
   }

   private Bn() {
   }

   private static void hide(GirlEntity girl, boolean hidden) {
      if (hidden) {
         girl.method_6092(new class_1293(class_1294.field_5905, -1, 0, false, false, false));
      } else {
         girl.method_6016(class_1294.field_5905);
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (!ACTIVE.isEmpty()) {
            Iterator var1 = ACTIVE.entrySet().iterator();

            while (var1.hasNext()) {
               Bm var2 = (Bm)((Entry)var1.next()).getValue();
               class_3218 var3 = (class_3218)var2.girl().method_37908();
               var2.tick(var3);
               if (var2.isOver()) {
                  var1.remove();
               }
            }
         }
      });
   }

   public static Bm of(class_3222 player) {
      return ACTIVE.get(player.method_5667());
   }
}
