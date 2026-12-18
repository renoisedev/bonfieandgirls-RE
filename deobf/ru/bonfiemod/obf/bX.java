package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1297;
import net.minecraft.class_161;
import net.minecraft.class_185;
import net.minecraft.class_189;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.memory.MemoryKind;

public final class bX {
   private static final String[] ARI_CHALLENGE = new String[]{
      "bonfie.ari.advancement.challenge.1", "bonfie.ari.advancement.challenge.2", "bonfie.ari.advancement.challenge.3"
   };
   private static final String[] ENNI_NORMAL = new String[]{
      "bonfie.enni.advancement.normal.1", "bonfie.enni.advancement.normal.2", "bonfie.enni.advancement.normal.3", "bonfie.enni.advancement.normal.4"
   };
   private static final Random RANDOM = new Random();
   private static final String[] LUCIA_CHALLENGE = new String[]{
      "bonfie.lucia.advancement.challenge.1", "bonfie.lucia.advancement.challenge.2", "bonfie.lucia.advancement.challenge.3"
   };
   private static final String[] MALO_NORMAL = new String[]{
      "bonfie.malo.advancement.normal.1", "bonfie.malo.advancement.normal.2", "bonfie.malo.advancement.normal.3", "bonfie.malo.advancement.normal.4"
   };
   private static final String[] ELORA_CHALLENGE = new String[]{
      "bonfie.elora.advancement.challenge.1", "bonfie.elora.advancement.challenge.2", "bonfie.elora.advancement.challenge.3"
   };
   private static final String[] ANKHA_NORMAL = new String[]{
      "bonfie.ankha.advancement.normal.1", "bonfie.ankha.advancement.normal.2", "bonfie.ankha.advancement.normal.3", "bonfie.ankha.advancement.normal.4"
   };
   private static final String[] GOLDIE_NORMAL = new String[]{
      "bonfie.goldie.advancement.normal.1", "bonfie.goldie.advancement.normal.2", "bonfie.goldie.advancement.normal.3", "bonfie.goldie.advancement.normal.4"
   };
   private static final String[] FEMMI_NORMAL = new String[]{
      "bonfie.femmi.advancement.normal.1", "bonfie.femmi.advancement.normal.2", "bonfie.femmi.advancement.normal.3", "bonfie.femmi.advancement.normal.4"
   };
   private static final String[] FEXA_CHALLENGE = new String[]{
      "bonfie.advancement_reactions.28", "bonfie.advancement_reactions.29", "bonfie.advancement_reactions.30", "bonfie.advancement_reactions.31"
   };
   private static final String[] FRENNI_CHALLENGE = new String[]{
      "bonfie.advancement_reactions.37", "bonfie.advancement_reactions.38", "bonfie.advancement_reactions.39", "bonfie.advancement_reactions.40"
   };
   private static final String[] ANKHA_CHALLENGE = new String[]{
      "bonfie.ankha.advancement.challenge.1", "bonfie.ankha.advancement.challenge.2", "bonfie.ankha.advancement.challenge.3"
   };
   private static final String[] FLUTTERSHY_NORMAL = new String[]{
      "bonfie.fluttershy.advancement.normal.1",
      "bonfie.fluttershy.advancement.normal.2",
      "bonfie.fluttershy.advancement.normal.3",
      "bonfie.fluttershy.advancement.normal.4"
   };
   private static final String[] RUBIE_NORMAL = new String[]{
      "bonfie.rubie.advancement.normal.1", "bonfie.rubie.advancement.normal.2", "bonfie.rubie.advancement.normal.3", "bonfie.rubie.advancement.normal.4"
   };
   private static final String[] BONFIE_NORMAL = new String[]{
      "bonfie.advancement_reactions.1",
      "bonfie.advancement_reactions.2",
      "bonfie.advancement_reactions.3",
      "bonfie.advancement_reactions.4",
      "bonfie.advancement_reactions.5",
      "bonfie.advancement_reactions.6",
      "bonfie.advancement_reactions.7",
      "bonfie.advancement_reactions.8"
   };
   private static final String[] LOLBIT_NORMAL = new String[]{
      "bonfie.lolbit.advancement.normal.1", "bonfie.lolbit.advancement.normal.2", "bonfie.lolbit.advancement.normal.3", "bonfie.lolbit.advancement.normal.4"
   };
   private static final String[] ELORA_NORMAL = new String[]{
      "bonfie.elora.advancement.normal.1", "bonfie.elora.advancement.normal.2", "bonfie.elora.advancement.normal.3", "bonfie.elora.advancement.normal.4"
   };
   private static final String[] CELESTIA_CHALLENGE = new String[]{
      "bonfie.celestia.advancement.challenge.1", "bonfie.celestia.advancement.challenge.2", "bonfie.celestia.advancement.challenge.3"
   };
   private static final String[] ARI_NORMAL = new String[]{
      "bonfie.ari.advancement.normal.1", "bonfie.ari.advancement.normal.2", "bonfie.ari.advancement.normal.3", "bonfie.ari.advancement.normal.4"
   };
   private static final String[] RORRE_NORMAL = new String[]{
      "bonfie.rorre.advancement.normal.1", "bonfie.rorre.advancement.normal.2", "bonfie.rorre.advancement.normal.3", "bonfie.rorre.advancement.normal.4"
   };
   private static final String[] SIERA_NORMAL = new String[]{
      "bonfie.siera.advancement.normal.1", "bonfie.siera.advancement.normal.2", "bonfie.siera.advancement.normal.3", "bonfie.siera.advancement.normal.4"
   };
   private static final String[] MARIE_NORMAL = new String[]{
      "bonfie.advancement_reactions.41",
      "bonfie.advancement_reactions.42",
      "bonfie.advancement_reactions.43",
      "bonfie.advancement_reactions.44",
      "bonfie.advancement_reactions.45"
   };
   private static final String[] BONFIE_CHALLENGE = new String[]{
      "bonfie.advancement_reactions.9",
      "bonfie.advancement_reactions.10",
      "bonfie.advancement_reactions.11",
      "bonfie.advancement_reactions.12",
      "bonfie.advancement_reactions.13"
   };
   private static final String[] SAMMY_NORMAL = new String[]{
      "bonfie.sammy.advancement.normal.1", "bonfie.sammy.advancement.normal.2", "bonfie.sammy.advancement.normal.3", "bonfie.sammy.advancement.normal.4"
   };
   private static final String[] FFREDDY_NORMAL = new String[]{
      "bonfie.ffreddy.advancement.normal.1",
      "bonfie.ffreddy.advancement.normal.2",
      "bonfie.ffreddy.advancement.normal.3",
      "bonfie.ffreddy.advancement.normal.4"
   };
   private static final String[] ELIZA_CHALLENGE = new String[]{
      "bonfie.eliza.advancement.challenge.1", "bonfie.eliza.advancement.challenge.2", "bonfie.eliza.advancement.challenge.3"
   };
   private static final String[] ROXY_NORMAL = new String[]{
      "bonfie.roxy.advancement.normal.1", "bonfie.roxy.advancement.normal.2", "bonfie.roxy.advancement.normal.3", "bonfie.roxy.advancement.normal.4"
   };
   private static final String[] CELESTIA_NORMAL = new String[]{
      "bonfie.celestia.advancement.normal.1",
      "bonfie.celestia.advancement.normal.2",
      "bonfie.celestia.advancement.normal.3",
      "bonfie.celestia.advancement.normal.4"
   };
   private static final String[] RENAMON_NORMAL = new String[]{
      "bonfie.renamon.advancement.normal.1",
      "bonfie.renamon.advancement.normal.2",
      "bonfie.renamon.advancement.normal.3",
      "bonfie.renamon.advancement.normal.4"
   };
   private static final String[] SIERA_CHALLENGE = new String[]{
      "bonfie.siera.advancement.challenge.1", "bonfie.siera.advancement.challenge.2", "bonfie.siera.advancement.challenge.3"
   };
   private static final String[] RORRE_CHALLENGE = new String[]{
      "bonfie.rorre.advancement.challenge.1", "bonfie.rorre.advancement.challenge.2", "bonfie.rorre.advancement.challenge.3"
   };
   private static final String[] LUCIA_NORMAL = new String[]{
      "bonfie.lucia.advancement.normal.1", "bonfie.lucia.advancement.normal.2", "bonfie.lucia.advancement.normal.3", "bonfie.lucia.advancement.normal.4"
   };
   private static final Map<UUID, Set<class_2960>> SEEN = new HashMap<>();
   private static final String[] MIKO_NORMAL = new String[]{
      "bonfie.miko.advancement.normal.1", "bonfie.miko.advancement.normal.2", "bonfie.miko.advancement.normal.3", "bonfie.miko.advancement.normal.4"
   };
   private static final String[] CHIKU_CHALLENGE = new String[]{
      "bonfie.advancement_reactions.19", "bonfie.advancement_reactions.20", "bonfie.advancement_reactions.21", "bonfie.advancement_reactions.22"
   };
   private static final String[] GOLDIE_CHALLENGE = new String[]{
      "bonfie.goldie.advancement.challenge.1", "bonfie.goldie.advancement.challenge.2", "bonfie.goldie.advancement.challenge.3"
   };
   private static final String[] TANGLE_CHALLENGE = new String[]{
      "bonfie.tangle.advancement.challenge.1", "bonfie.tangle.advancement.challenge.2", "bonfie.tangle.advancement.challenge.3"
   };
   private static final String[] FFOXY_NORMAL = new String[]{
      "bonfie.ffoxy.advancement.normal.1", "bonfie.ffoxy.advancement.normal.2", "bonfie.ffoxy.advancement.normal.3", "bonfie.ffoxy.advancement.normal.4"
   };
   private static final String[] CHIKU_NORMAL = new String[]{
      "bonfie.advancement_reactions.14",
      "bonfie.advancement_reactions.15",
      "bonfie.advancement_reactions.16",
      "bonfie.advancement_reactions.17",
      "bonfie.advancement_reactions.18"
   };
   private static final String[] FEXA_NORMAL = new String[]{
      "bonfie.advancement_reactions.23",
      "bonfie.advancement_reactions.24",
      "bonfie.advancement_reactions.25",
      "bonfie.advancement_reactions.26",
      "bonfie.advancement_reactions.27"
   };
   private static final String[] MARIE_CHALLENGE = new String[]{
      "bonfie.advancement_reactions.46", "bonfie.advancement_reactions.47", "bonfie.advancement_reactions.48", "bonfie.advancement_reactions.49"
   };
   private static final String[] TSIRA_CHALLENGE = new String[]{
      "bonfie.tsira.advancement.challenge.1", "bonfie.tsira.advancement.challenge.2", "bonfie.tsira.advancement.challenge.3"
   };
   private static final String[] VILMA_NORMAL = new String[]{
      "bonfie.vilma.advancement.normal.1", "bonfie.vilma.advancement.normal.2", "bonfie.vilma.advancement.normal.3", "bonfie.vilma.advancement.normal.4"
   };
   private static final String[] SAMMY_CHALLENGE = new String[]{
      "bonfie.sammy.advancement.challenge.1", "bonfie.sammy.advancement.challenge.2", "bonfie.sammy.advancement.challenge.3"
   };
   private static final String[] NILE_NORMAL = new String[]{
      "bonfie.nile.advancement.normal.1", "bonfie.nile.advancement.normal.2", "bonfie.nile.advancement.normal.3", "bonfie.nile.advancement.normal.4"
   };
   private static final int TICK_INTERVAL = 20;
   private static final String[] BALLORA_NORMAL = new String[]{
      "bonfie.ballora.advancement.normal.1",
      "bonfie.ballora.advancement.normal.2",
      "bonfie.ballora.advancement.normal.3",
      "bonfie.ballora.advancement.normal.4"
   };
   private static final String[] ROXY_CHALLENGE = new String[]{
      "bonfie.roxy.advancement.challenge.1", "bonfie.roxy.advancement.challenge.2", "bonfie.roxy.advancement.challenge.3"
   };
   private static final String[] ENNI_CHALLENGE = new String[]{
      "bonfie.enni.advancement.challenge.1", "bonfie.enni.advancement.challenge.2", "bonfie.enni.advancement.challenge.3"
   };
   private static final String[] RUBIE_CHALLENGE = new String[]{
      "bonfie.rubie.advancement.challenge.1", "bonfie.rubie.advancement.challenge.2", "bonfie.rubie.advancement.challenge.3"
   };
   private static final String[] MAKIMA_NORMAL = new String[]{
      "bonfie.makima.advancement.normal.1", "bonfie.makima.advancement.normal.2", "bonfie.makima.advancement.normal.3", "bonfie.makima.advancement.normal.4"
   };
   private static final String[] VILMA_CHALLENGE = new String[]{
      "bonfie.vilma.advancement.challenge.1", "bonfie.vilma.advancement.challenge.2", "bonfie.vilma.advancement.challenge.3"
   };
   private static final String[] FRENNI_NORMAL = new String[]{
      "bonfie.advancement_reactions.32",
      "bonfie.advancement_reactions.33",
      "bonfie.advancement_reactions.34",
      "bonfie.advancement_reactions.35",
      "bonfie.advancement_reactions.36"
   };
   private static final String[] ELIZA_NORMAL = new String[]{
      "bonfie.eliza.advancement.normal.1", "bonfie.eliza.advancement.normal.2", "bonfie.eliza.advancement.normal.3", "bonfie.eliza.advancement.normal.4"
   };
   private static final String[] FLUTTERSHY_CHALLENGE = new String[]{
      "bonfie.fluttershy.advancement.challenge.1", "bonfie.fluttershy.advancement.challenge.2", "bonfie.fluttershy.advancement.challenge.3"
   };
   private static final String[] TSIRA_NORMAL = new String[]{
      "bonfie.tsira.advancement.normal.1", "bonfie.tsira.advancement.normal.2", "bonfie.tsira.advancement.normal.3", "bonfie.tsira.advancement.normal.4"
   };
   private static final String[] POPPI_CHALLENGE = new String[]{
      "bonfie.poppi.advancement.challenge.1", "bonfie.poppi.advancement.challenge.2", "bonfie.poppi.advancement.challenge.3"
   };
   private static final String[] BALLORA_CHALLENGE = new String[]{
      "bonfie.ballora.advancement.challenge.1", "bonfie.ballora.advancement.challenge.2", "bonfie.ballora.advancement.challenge.3"
   };
   private static final String[] RENAMON_CHALLENGE = new String[]{
      "bonfie.renamon.advancement.challenge.1", "bonfie.renamon.advancement.challenge.2", "bonfie.renamon.advancement.challenge.3"
   };
   private static final String[] MALO_CHALLENGE = new String[]{
      "bonfie.malo.advancement.challenge.1", "bonfie.malo.advancement.challenge.2", "bonfie.malo.advancement.challenge.3"
   };
   private static final String[] FFREDDY_CHALLENGE = new String[]{
      "bonfie.ffreddy.advancement.challenge.1", "bonfie.ffreddy.advancement.challenge.2", "bonfie.ffreddy.advancement.challenge.3"
   };
   private static final String[] LOLBIT_CHALLENGE = new String[]{
      "bonfie.lolbit.advancement.challenge.1", "bonfie.lolbit.advancement.challenge.2", "bonfie.lolbit.advancement.challenge.3"
   };
   private static final String[] TANGLE_NORMAL = new String[]{
      "bonfie.tangle.advancement.normal.1", "bonfie.tangle.advancement.normal.2", "bonfie.tangle.advancement.normal.3", "bonfie.tangle.advancement.normal.4"
   };
   private static final String[] MIKO_CHALLENGE = new String[]{
      "bonfie.miko.advancement.challenge.1", "bonfie.miko.advancement.challenge.2", "bonfie.miko.advancement.challenge.3"
   };
   private static final String[] NILE_CHALLENGE = new String[]{
      "bonfie.nile.advancement.challenge.1", "bonfie.nile.advancement.challenge.2", "bonfie.nile.advancement.challenge.3"
   };
   private static final String[] FEMMI_CHALLENGE = new String[]{
      "bonfie.femmi.advancement.challenge.1", "bonfie.femmi.advancement.challenge.2", "bonfie.femmi.advancement.challenge.3"
   };
   private static final String[] FFOXY_CHALLENGE = new String[]{
      "bonfie.ffoxy.advancement.challenge.1", "bonfie.ffoxy.advancement.challenge.2", "bonfie.ffoxy.advancement.challenge.3"
   };
   private static final String[] MAKIMA_CHALLENGE = new String[]{
      "bonfie.makima.advancement.challenge.1", "bonfie.makima.advancement.challenge.2", "bonfie.makima.advancement.challenge.3"
   };
   private static final String[] POPPI_NORMAL = new String[]{
      "bonfie.poppi.advancement.normal.1", "bonfie.poppi.advancement.normal.2", "bonfie.poppi.advancement.normal.3", "bonfie.poppi.advancement.normal.4"
   };
   private static final double REACT_RANGE_SQ = 4096.0;

   private bX() {
   }

   private static String[] lines(GirlEntity girl, boolean challenge) {
      CompanionVariant var2 = girl instanceof xY var3 ? var3.getVariant() : null;
      if (var2 == null) {
         return challenge ? BONFIE_CHALLENGE : BONFIE_NORMAL;
      } else {
         return switch (var2) {
            case CHIKU -> challenge ? CHIKU_CHALLENGE : CHIKU_NORMAL;
            case FEXA -> challenge ? FEXA_CHALLENGE : FEXA_NORMAL;
            case FRENNI -> challenge ? FRENNI_CHALLENGE : FRENNI_NORMAL;
            case MARIE -> challenge ? MARIE_CHALLENGE : MARIE_NORMAL;
            case ELORA -> challenge ? ELORA_CHALLENGE : ELORA_NORMAL;
            case LUCIA -> challenge ? LUCIA_CHALLENGE : LUCIA_NORMAL;
            case RUBIE -> challenge ? RUBIE_CHALLENGE : RUBIE_NORMAL;
            case GOLDIE -> challenge ? GOLDIE_CHALLENGE : GOLDIE_NORMAL;
            case MALO -> challenge ? MALO_CHALLENGE : MALO_NORMAL;
            case RENAMON -> challenge ? RENAMON_CHALLENGE : RENAMON_NORMAL;
            case ROXY -> challenge ? ROXY_CHALLENGE : ROXY_NORMAL;
            case MIKO -> challenge ? MIKO_CHALLENGE : MIKO_NORMAL;
            case NILE -> challenge ? NILE_CHALLENGE : NILE_NORMAL;
            case SAMMY -> challenge ? SAMMY_CHALLENGE : SAMMY_NORMAL;
            case POPPI -> challenge ? POPPI_CHALLENGE : POPPI_NORMAL;
            case CELESTIA -> challenge ? CELESTIA_CHALLENGE : CELESTIA_NORMAL;
            case BALLORA -> challenge ? BALLORA_CHALLENGE : BALLORA_NORMAL;
            case FFREDDY -> challenge ? FFREDDY_CHALLENGE : FFREDDY_NORMAL;
            case FFOXY -> challenge ? FFOXY_CHALLENGE : FFOXY_NORMAL;
            case LOLBIT -> challenge ? LOLBIT_CHALLENGE : LOLBIT_NORMAL;
            case ANKHA -> challenge ? ANKHA_CHALLENGE : ANKHA_NORMAL;
            case VILMA -> challenge ? VILMA_CHALLENGE : VILMA_NORMAL;
            case ELIZA -> challenge ? ELIZA_CHALLENGE : ELIZA_NORMAL;
            case ENNI -> challenge ? ENNI_CHALLENGE : ENNI_NORMAL;
            case FLUTTERSHY -> challenge ? FLUTTERSHY_CHALLENGE : FLUTTERSHY_NORMAL;
            case RORRE -> challenge ? RORRE_CHALLENGE : RORRE_NORMAL;
            case TSIRA -> challenge ? TSIRA_CHALLENGE : TSIRA_NORMAL;
            case ARI -> challenge ? ARI_CHALLENGE : ARI_NORMAL;
            case SIERA -> challenge ? SIERA_CHALLENGE : SIERA_NORMAL;
            case FEMMI -> challenge ? FEMMI_CHALLENGE : FEMMI_NORMAL;
            case MAKIMA -> challenge ? MAKIMA_CHALLENGE : MAKIMA_NORMAL;
            case TANGLE -> challenge ? TANGLE_CHALLENGE : TANGLE_NORMAL;
            case NYX -> new String[]{challenge ? "bonfie.mob.nyx.advancement.challenge" : "bonfie.mob.nyx.advancement.normal"};
            case SKELLIGA -> new String[]{challenge ? "bonfie.mob.skelliga.advancement.challenge" : "bonfie.mob.skelliga.advancement.normal"};
            case KABOOM -> new String[]{challenge ? "bonfie.mob.kaboom.advancement.challenge" : "bonfie.mob.kaboom.advancement.normal"};
         };
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(bX::tick);
   }

   private static GirlEntity nearestGirl(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         GirlEntity var10 = null;
         double var3 = 4096.0;

         for (class_1297 var6 : var1.method_27909()) {
            if (var6 instanceof GirlEntity var7 && var7.method_5805() && var7.method_6181() && var7.method_35057() == player) {
               double var8 = var7.method_5858(player);
               if (var8 <= var3) {
                  var3 = var8;
                  var10 = var7;
               }
            }
         }

         return var10;
      } else {
         return null;
      }
   }

   private static void check(MinecraftServer server, class_3222 player) {
      Object var2 = SEEN.get(player.method_5667());
      boolean var3 = var2 == null;
      if (var3) {
         var2 = new HashSet();
         SEEN.put(player.method_5667(), (Set<class_2960>)var2);
      }

      class_161 var4 = null;

      for (class_161 var6 : server.method_3851().method_12893()) {
         class_185 var7 = var6.method_686();
         if (var7 != null && !g.is(var6.method_688()) && var7.method_808()) {
            if (!player.method_14236().method_12882(var6).method_740()) {
               var2.remove(var6.method_688());
            } else if (var2.add(var6.method_688()) && !var3 && (var4 == null || weight(var7) > weight(var4.method_686()))) {
               var4 = var6;
            }
         }
      }

      if (var4 != null) {
         GirlEntity var10 = nearestGirl(player);
         if (var10 != null) {
            class_185 var11 = var4.method_686();
            boolean var12 = var11.method_815() == class_189.field_1250;
            String[] var8 = lines(var10, var12);
            String var9 = co.pick(
               var10,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","advancement/">(var12 ? "challenge" : "normal"),
               var8
            );
            if (var12) {
               var10.remember(MemoryKind.ACHIEVEMENT);
            }

            if (var4.method_688().equals(new class_2960("minecraft", "story/mine_diamond"))) {
               var10.remember(MemoryKind.FIRST_DIAMOND);
            }

            var10.sayTo(player, format(var9, var11.method_811()), SpeechPriority.REACTION, "advancement");
            zr.onAdvancement(player, var11.method_811());
            var10.triggerSurpriseFace(35);
            var10.requestAction(var12 ? "laugh" : "nod_smile");
            var10.playGiggleSound();
            Ed.onPositiveInteraction(var10, var12 ? 4.0F : 1.5F);
         }
      }
   }

   private static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            check(server, var2);
         }
      }
   }

   private static class_2561 format(String templateKey, class_2561 title) {
      return class_2561.method_43469(templateKey, new Object[]{class_2561.method_43470("«").method_10852(title).method_10852(class_2561.method_43470("»"))});
   }

   private static int weight(class_185 display) {
      return switch (display.method_815()) {
         case field_1250 -> 2;
         case field_1249 -> 1;
         default -> 0;
      };
   }
}
