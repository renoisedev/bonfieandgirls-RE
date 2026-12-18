package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;

public final class cd {
   private static final String[] ELIZA_LINES = new String[]{
      "bonfie.eliza.join.1", "bonfie.eliza.join.2", "bonfie.eliza.join.3", "bonfie.eliza.join.4", "bonfie.eliza.join.5", "bonfie.eliza.join.6"
   };
   private static final long AWAY_WORTH_MENTION_MS = 1800000L;
   private static final String[] MAKIMA_LINES = new String[]{
      "bonfie.makima.join.1", "bonfie.makima.join.2", "bonfie.makima.join.3", "bonfie.makima.join.4", "bonfie.makima.join.5", "bonfie.makima.join.6"
   };
   private static final double GREET_RANGE = 24.0;
   private static final String[] RUBIE_LINES = new String[]{
      "bonfie.rubie.join.1", "bonfie.rubie.join.2", "bonfie.rubie.join.3", "bonfie.rubie.join.4", "bonfie.rubie.join.5", "bonfie.rubie.join.6"
   };
   private static final String[] FFOXY_LINES = new String[]{
      "bonfie.ffoxy.join.1", "bonfie.ffoxy.join.2", "bonfie.ffoxy.join.3", "bonfie.ffoxy.join.4", "bonfie.ffoxy.join.5", "bonfie.ffoxy.join.6"
   };
   private static final String[] CHIKU_LINES = new String[]{
      "bonfie.join_greetings.7",
      "bonfie.join_greetings.8",
      "bonfie.join_greetings.9",
      "bonfie.join_greetings.10",
      "bonfie.join_greetings.11",
      "bonfie.join_greetings.12"
   };
   private static final String[] LUCIA_LINES = new String[]{
      "bonfie.lucia.join.1", "bonfie.lucia.join.2", "bonfie.lucia.join.3", "bonfie.lucia.join.4", "bonfie.lucia.join.5", "bonfie.lucia.join.6"
   };
   private static final String[] ARI_LINES = new String[]{
      "bonfie.ari.join.1", "bonfie.ari.join.2", "bonfie.ari.join.3", "bonfie.ari.join.4", "bonfie.ari.join.5", "bonfie.ari.join.6"
   };
   private static final int GREET_DELAY_TICKS = 60;
   private static final String[] TANGLE_LINES = new String[]{
      "bonfie.tangle.join.1", "bonfie.tangle.join.2", "bonfie.tangle.join.3", "bonfie.tangle.join.4", "bonfie.tangle.join.5", "bonfie.tangle.join.6"
   };
   private static final String[] ELORA_LINES = new String[]{
      "bonfie.elora.join.1", "bonfie.elora.join.2", "bonfie.elora.join.3", "bonfie.elora.join.4", "bonfie.elora.join.5", "bonfie.elora.join.6"
   };
   private static final String[] POPPI_LINES = new String[]{
      "bonfie.poppi.join.1", "bonfie.poppi.join.2", "bonfie.poppi.join.3", "bonfie.poppi.join.4", "bonfie.poppi.join.5", "bonfie.poppi.join.6"
   };
   private static final String[] BALLORA_LINES = new String[]{
      "bonfie.ballora.join.1", "bonfie.ballora.join.2", "bonfie.ballora.join.3", "bonfie.ballora.join.4", "bonfie.ballora.join.5", "bonfie.ballora.join.6"
   };
   private static final String[] MALO_LINES = new String[]{
      "bonfie.malo.join.1", "bonfie.malo.join.2", "bonfie.malo.join.3", "bonfie.malo.join.4", "bonfie.malo.join.5", "bonfie.malo.join.6"
   };
   private static final String[] NILE_LINES = new String[]{
      "bonfie.nile.join.1", "bonfie.nile.join.2", "bonfie.nile.join.3", "bonfie.nile.join.4", "bonfie.nile.join.5", "bonfie.nile.join.6"
   };
   private static final String[] FFREDDY_LINES = new String[]{
      "bonfie.ffreddy.join.1", "bonfie.ffreddy.join.2", "bonfie.ffreddy.join.3", "bonfie.ffreddy.join.4", "bonfie.ffreddy.join.5", "bonfie.ffreddy.join.6"
   };
   private static final Map<UUID, Long> QUIET_UNTIL = new HashMap<>();
   private static final String[] SAMMY_LINES = new String[]{
      "bonfie.sammy.join.1", "bonfie.sammy.join.2", "bonfie.sammy.join.3", "bonfie.sammy.join.4", "bonfie.sammy.join.5", "bonfie.sammy.join.6"
   };
   private static final int CHECK_INTERVAL = 10;
   private static final String[] FRENNI_LINES = new String[]{
      "bonfie.join_greetings.19",
      "bonfie.join_greetings.20",
      "bonfie.join_greetings.21",
      "bonfie.join_greetings.22",
      "bonfie.join_greetings.23",
      "bonfie.join_greetings.24"
   };
   private static final String[] TSIRA_LINES = new String[]{
      "bonfie.tsira.join.1", "bonfie.tsira.join.2", "bonfie.tsira.join.3", "bonfie.tsira.join.4", "bonfie.tsira.join.5", "bonfie.tsira.join.6"
   };
   private static final String[] LOLBIT_LINES = new String[]{
      "bonfie.lolbit.join.1", "bonfie.lolbit.join.2", "bonfie.lolbit.join.3", "bonfie.lolbit.join.4", "bonfie.lolbit.join.5", "bonfie.lolbit.join.6"
   };
   private static final String[] FLUTTERSHY_LINES = new String[]{
      "bonfie.fluttershy.join.1",
      "bonfie.fluttershy.join.2",
      "bonfie.fluttershy.join.3",
      "bonfie.fluttershy.join.4",
      "bonfie.fluttershy.join.5",
      "bonfie.fluttershy.join.6"
   };
   private static final String[] ANKHA_LINES = new String[]{
      "bonfie.ankha.join.1", "bonfie.ankha.join.2", "bonfie.ankha.join.3", "bonfie.ankha.join.4", "bonfie.ankha.join.5", "bonfie.ankha.join.6"
   };
   private static final String[] VILMA_LINES = new String[]{
      "bonfie.vilma.join.1", "bonfie.vilma.join.2", "bonfie.vilma.join.3", "bonfie.vilma.join.4", "bonfie.vilma.join.5", "bonfie.vilma.join.6"
   };
   private static final String[] GOLDIE_LINES = new String[]{
      "bonfie.goldie.join.1", "bonfie.goldie.join.2", "bonfie.goldie.join.3", "bonfie.goldie.join.4", "bonfie.goldie.join.5", "bonfie.goldie.join.6"
   };
   private static final String[] RENAMON_LINES = new String[]{
      "bonfie.renamon.join.1", "bonfie.renamon.join.2", "bonfie.renamon.join.3", "bonfie.renamon.join.4", "bonfie.renamon.join.5", "bonfie.renamon.join.6"
   };
   private static final String[] FEXA_LINES = new String[]{
      "bonfie.join_greetings.13",
      "bonfie.join_greetings.14",
      "bonfie.join_greetings.15",
      "bonfie.join_greetings.16",
      "bonfie.join_greetings.17",
      "bonfie.join_greetings.18"
   };
   private static final Map<UUID, Long> PENDING = new HashMap<>();
   private static final String[] SIERA_LINES = new String[]{
      "bonfie.siera.join.1", "bonfie.siera.join.2", "bonfie.siera.join.3", "bonfie.siera.join.4", "bonfie.siera.join.5", "bonfie.siera.join.6"
   };
   private static final String[] RORRE_LINES = new String[]{
      "bonfie.rorre.join.1", "bonfie.rorre.join.2", "bonfie.rorre.join.3", "bonfie.rorre.join.4", "bonfie.rorre.join.5", "bonfie.rorre.join.6"
   };
   private static final String[] MIKO_LINES = new String[]{
      "bonfie.miko.join.1", "bonfie.miko.join.2", "bonfie.miko.join.3", "bonfie.miko.join.4", "bonfie.miko.join.5", "bonfie.miko.join.6"
   };
   private static final String[] ENNI_LINES = new String[]{
      "bonfie.enni.join.1", "bonfie.enni.join.2", "bonfie.enni.join.3", "bonfie.enni.join.4", "bonfie.enni.join.5", "bonfie.enni.join.6"
   };
   private static final String[] FEMMI_LINES = new String[]{
      "bonfie.femmi.join.1", "bonfie.femmi.join.2", "bonfie.femmi.join.3", "bonfie.femmi.join.4", "bonfie.femmi.join.5", "bonfie.femmi.join.6"
   };
   private static final String[] BONFIE_LINES = new String[]{
      "bonfie.join_greetings.1",
      "bonfie.join_greetings.2",
      "bonfie.join_greetings.3",
      "bonfie.join_greetings.4",
      "bonfie.join_greetings.5",
      "bonfie.join_greetings.6"
   };
   private static final String[] ROXY_LINES = new String[]{
      "bonfie.roxy.join.1", "bonfie.roxy.join.2", "bonfie.roxy.join.3", "bonfie.roxy.join.4", "bonfie.roxy.join.5", "bonfie.roxy.join.6"
   };
   private static final String[] MARIE_LINES = new String[]{
      "bonfie.join_greetings.25",
      "bonfie.join_greetings.26",
      "bonfie.join_greetings.27",
      "bonfie.join_greetings.28",
      "bonfie.join_greetings.29",
      "bonfie.join_greetings.30"
   };
   private static final String[] CELESTIA_LINES = new String[]{
      "bonfie.celestia.join.1",
      "bonfie.celestia.join.2",
      "bonfie.celestia.join.3",
      "bonfie.celestia.join.4",
      "bonfie.celestia.join.5",
      "bonfie.celestia.join.6"
   };

   private static void noteOwnerLeft(class_3222 player, MinecraftServer server) {
      long var2 = System.currentTimeMillis();

      for (class_3218 var5 : server.method_3738()) {
         for (GirlEntity var7 : var5.method_18198(class_5575.method_31795(GirlEntity.class), g -> g.method_5805() && g.method_6181() && g.method_6171(player))) {
            var7.setOwnerLeftAt(var2);
         }
      }
   }

   public static void register() {
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> {
         PENDING.put(handler.field_14140.method_5667(), server.method_3780() + 60L);
         QUIET_UNTIL.put(handler.field_14140.method_5667(), (long)server.method_3780() + quietTicks());
      });
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         PENDING.remove(handler.field_14140.method_5667());
         QUIET_UNTIL.remove(handler.field_14140.method_5667());
         Dw.forgetPlayer(handler.field_14140.method_5667());
         noteOwnerLeft(handler.field_14140, server);
      });
      ServerTickEvents.END_SERVER_TICK.register(cd::tick);
   }

   static String awayDetail(GirlEntity girl) {
      long var1 = girl.getOwnerLeftAt();
      if (var1 <= 0L) {
         return null;
      } else {
         long var3 = System.currentTimeMillis() - var1;
         if (var3 < 1800000L) {
            return null;
         } else {
            long var5 = var3 / 3600000L;
            String var7 = var5 < 1L ? "under an hour" : (var5 < 36L ? var5 + "" : Math.round(var3 / 8.64E7) + "");
            return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","he was away for "," of real time; you stayed where he left you, doing what is in current_action">(
               var7
            );
         }
      }
   }

   private static void tick(MinecraftServer server) {
      if (!PENDING.isEmpty() && server.method_3780() % 10 == 0) {
         long var1 = server.method_3780();
         Iterator var3 = PENDING.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            if (var1 >= (Long)var4.getValue()) {
               class_3222 var5 = server.method_3760().method_14602((UUID)var4.getKey());
               if (var5 != null && !greet(var5)) {
                  var4.setValue(var1 + 20L);
               } else {
                  var3.remove();
               }
            }
         }
      }
   }

   private static int quietTicks() {
      return 20 * rD.get().getJoinQuietSeconds();
   }

   private cd() {
   }

   private static GirlEntity nearestOwnedGirl(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         List var10 = var1.method_8390(
            GirlEntity.class, player.method_5829().method_1014(24.0), g -> g.method_5805() && g.method_6181() && g.method_35057() == player
         );
         GirlEntity var3 = null;
         double var4 = Double.MAX_VALUE;

         for (GirlEntity var7 : var10) {
            double var8 = var7.method_5858(player);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   public static boolean isQuietPeriod(class_1657 player) {
      if (player.method_5682() == null) {
         return false;
      } else {
         Long var1 = QUIET_UNTIL.get(player.method_5667());
         return var1 != null && player.method_5682().method_3780() < var1;
      }
   }

   private static boolean greet(class_3222 player) {
      GirlEntity var1 = nearestOwnedGirl(player);
      if (var1 == null) {
         return true;
      } else if ((var1.method_5968() == null || !var1.method_5968().method_5805())
         && !var1.isDucking()
         && !var1.isCrawlTransitioning()
         && !var1.isWorkBusy()
         && !var1.isCombatShotAnimationPlaying()
         && !(var1 instanceof xY var2 && var2.isNyxBreathing())) {
         String[] var4 = linesFor(var1);
         class_5250 var3 = class_2561.method_43471(co.pick(var1, "greet", var4));
         if (I.canOverrideGreeting(var1, player)) {
            I.override(var1, player, var3, H.of(G.JOIN_GREETING, awayDetail(var1)), SpeechPriority.RESPONSE, "greet", true);
         } else {
            co.say(var1, player, var3, SpeechPriority.RESPONSE, "greet");
         }

         var1.playTalkSound();
         var1.method_5942().method_6340();
         var1.turnToFace(player);
         if (var1.method_6051().method_43048(3) == 0) {
            var1.requestActionForced("air_kiss");
         } else if (var1.isBaseBonfie() && var1.method_6051().method_43056()) {
            var1.requestJoinGreeting();
         } else {
            var1.requestActionForced("join_greeting2");
         }

         Ed.onPositiveInteraction(var1, 5.0F);
         return true;
      } else {
         return false;
      }
   }

   private static String[] linesFor(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> CHIKU_LINES;
            case FEXA -> FEXA_LINES;
            case FRENNI -> FRENNI_LINES;
            case MARIE -> MARIE_LINES;
            case ELORA -> ELORA_LINES;
            case LUCIA -> LUCIA_LINES;
            case RUBIE -> RUBIE_LINES;
            case GOLDIE -> GOLDIE_LINES;
            case MALO -> MALO_LINES;
            case RENAMON -> RENAMON_LINES;
            case ROXY -> ROXY_LINES;
            case MIKO -> MIKO_LINES;
            case NILE -> NILE_LINES;
            case SAMMY -> SAMMY_LINES;
            case POPPI -> POPPI_LINES;
            case CELESTIA -> CELESTIA_LINES;
            case BALLORA -> BALLORA_LINES;
            case FFREDDY -> FFREDDY_LINES;
            case FFOXY -> FFOXY_LINES;
            case LOLBIT -> LOLBIT_LINES;
            case ANKHA -> ANKHA_LINES;
            case VILMA -> VILMA_LINES;
            case ELIZA -> ELIZA_LINES;
            case ENNI -> ENNI_LINES;
            case FLUTTERSHY -> FLUTTERSHY_LINES;
            case RORRE -> RORRE_LINES;
            case TSIRA -> TSIRA_LINES;
            case ARI -> ARI_LINES;
            case SIERA -> SIERA_LINES;
            case FEMMI -> FEMMI_LINES;
            case MAKIMA -> MAKIMA_LINES;
            case TANGLE -> TANGLE_LINES;
            case NYX -> new String[]{"bonfie.mob.nyx.join.1", "bonfie.mob.nyx.join.2"};
            case SKELLIGA -> new String[]{"bonfie.mob.skelliga.join.1", "bonfie.mob.skelliga.join.2"};
            case KABOOM -> new String[]{"bonfie.mob.kaboom.join.1", "bonfie.mob.kaboom.join.2"};
         };
      } else {
         return BONFIE_LINES;
      }
   }
}
