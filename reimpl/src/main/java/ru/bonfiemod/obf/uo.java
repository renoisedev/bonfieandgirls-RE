package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class uo {
   static final Map<String, List<um>> CATALOG = build();

   public static List<um> entries(String girl) {
      List<yN> var1 = yQ.entries(girl);
      return !var1.isEmpty()
         ? var1.stream()
            .map(e -> new um(e.action(), e.titleKey(), e.descriptionKey(), mobIcon(e.action()), ul.REQUEST, mobTrigger(e.action()), e.passive()))
            .toList()
         : CATALOG.getOrDefault(girl, List.of());
   }

   public static List<String> girls() {
      ArrayList<java.lang.String> var0 = new ArrayList();
      var0.add("bonfie");

      for (CompanionVariant var4 : CompanionVariant.values()) {
         var0.add(var4.getId());
      }

      return List.copyOf(var0);
   }

   static class_1792 mobIcon(String action) {
      return switch (action) {
         case "nyx_breath" -> class_1802.field_8613;
         case "nyx_stasis", "skelliga_vision" -> class_1802.field_8449;
         case "nyx_meteor" -> class_1802.field_8814;
         case "nyx_sunder" -> class_1802.field_8475;
         case "nyx_ward", "skelliga_aegis" -> class_1802.field_8255;
         case "nyx_analysis" -> class_1802.field_27070;
         case "nyx_gather" -> class_1802.field_8239;
         case "nyx_repair" -> class_1802.field_8782;
         case "skelliga_sonic" -> class_1802.field_38746;
         case "skelliga_throw" -> class_1802.field_8249;
         case "skelliga_roar" -> class_1802.field_39057;
         case "skelliga_slam" -> class_1802.field_37525;
         case "skelliga_challenge" -> class_1802.field_16315;
         case "skelliga_bodyguard" -> class_1802.field_8288;
         case "skelliga_tremor" -> class_1802.field_28101;
         case "skelliga_recovery" -> class_1802.field_8207;
         case "skelliga_mining" -> class_1802.field_8403;
         case "kaboom_charge" -> class_1802.field_8054;
         case "kaboom_burst" -> class_1802.field_8639;
         case "kaboom_rush" -> class_1802.field_8183;
         case "kaboom_emberproof" -> class_1802.field_8135;
         case "kaboom_momentum" -> class_1802.field_8153;
         case "kaboom_cook" -> class_1802.field_8732;
         case "kaboom_mine" -> class_1802.field_8626;
         case "kaboom_ash" -> class_1802.field_8324;
         default -> class_1802.field_8529;
      };
   }

   public static um entry(String girl, String action) {
      return entries(girl).stream().filter(e -> e.action().equals(action)).findFirst().orElse(null);
   }

   public static Object[][] rows(String girl) {
      return entries(girl).stream().map(e -> new Object[]{e.action(), e.titleKey(), e.hintKey(), e.icon()}).toArray(Object[][]::new);
   }

   static un mobTrigger(String action) {
      return switch (action) {
         case "nyx_breath", "skelliga_sonic", "skelliga_throw" -> un.NATIVE;
         case "nyx_stasis", "skelliga_roar", "skelliga_aegis", "skelliga_slam", "skelliga_challenge", "kaboom_burst", "kaboom_rush" -> un.DEFENCE;
         case "nyx_meteor", "nyx_sunder" -> un.COMBAT;
         case "skelliga_vision" -> un.DARKNESS;
         case "nyx_repair" -> un.REPAIR;
         default -> un.NEVER;
      };
   }

   public static boolean available(String girl) {
      if ("bonfie".equals(girl)) {
         return true;
      } else {
         for (CompanionVariant var4 : CompanionVariant.values()) {
            if (var4.getId().equals(girl)) {
               return var4.isAvailable();
            }
         }

         return false;
      }
   }

   static Map<String, List<um>> build() {
      LinkedHashMap<java.lang.String, java.util.List<um>> var0 = new LinkedHashMap();
      var0.put(
         "ballora",
         List.of(
            new um(
               "ballora_lullaby", "bonfie.request.ballora_lullaby", "bonfie.ballora.powers.hint.lullaby", class_1802.field_8065, ul.REQUEST, un.DEFENCE, false
            ),
            new um("ballora_dance", "bonfie.request.ballora_dance", "bonfie.ballora.powers.hint.dance", class_1802.field_8597, ul.REQUEST, un.NEVER, false),
            new um("ballora_cache", "bonfie.request.ballora_cache", "bonfie.ballora.powers.hint.cache", class_1802.field_8106, ul.REQUEST, un.NEVER, false),
            new um("ballora_melody", "bonfie.request.ballora_melody", "bonfie.ballora.powers.hint.melody", class_1802.field_8643, ul.REQUEST, un.NEVER, false),
            new um("ballora_scale", "bonfie.request.ballora_scale", "bonfie.ballora.powers.hint.scale", class_1802.field_27063, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "ffreddy",
         List.of(
            new um("ffreddy_party", "bonfie.request.ffreddy_party", "bonfie.ffreddy.powers.hint.party", class_1802.field_17534, ul.REQUEST, un.DEFENCE, false),
            new um("ffreddy_show", "bonfie.request.ffreddy_show", "bonfie.ffreddy.powers.hint.show", class_1802.field_8694, ul.REQUEST, un.NEVER, false),
            new um(
               "ffreddy_contest", "bonfie.request.ffreddy_contest", "bonfie.ffreddy.powers.hint.contest", class_1802.field_8557, ul.REQUEST, un.NEVER, false
            ),
            new um("ffreddy_prize", "bonfie.request.ffreddy_prize", "bonfie.ffreddy.powers.hint.prize", class_1802.field_8397, ul.REQUEST, un.NEVER, false),
            new um("ffreddy_scale", "bonfie.request.ffreddy_scale", "bonfie.ffreddy.powers.hint.scale", class_1802.field_8137, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "ffoxy",
         List.of(
            new um(
               "ffoxy_flashlight",
               "bonfie.request.ffoxy_flashlight",
               "bonfie.ffoxy.powers.hint.flashlight",
               class_1802.field_16539,
               ul.REQUEST,
               un.DARKNESS,
               false
            ),
            new um("ffoxy_hide", "bonfie.request.ffoxy_hide", "bonfie.ffoxy.powers.hint.hide", class_1802.field_27070, ul.REQUEST, un.NEVER, false),
            new um("ffoxy_curtain", "bonfie.request.ffoxy_curtain", "bonfie.ffoxy.powers.hint.curtain", class_1802.field_8586, ul.REQUEST, un.DEFENCE, false),
            new um(
               "ffoxy_spotlight", "bonfie.request.ffoxy_spotlight", "bonfie.ffoxy.powers.hint.spotlight", class_1802.field_8801, ul.REQUEST, un.COMBAT, false
            ),
            new um("ffoxy_scale", "bonfie.request.ffoxy_scale", "bonfie.ffoxy.powers.hint.scale", class_1802.field_8814, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "lolbit",
         List.of(
            new um("lolbit_deal", "bonfie.request.lolbit_deal", "bonfie.lolbit.powers.hint.deal", class_1802.field_8687, ul.REQUEST, un.NEVER, false),
            new um("lolbit_standby", "bonfie.request.lolbit_standby", "bonfie.lolbit.powers.hint.standby", class_1802.field_8619, ul.REQUEST, un.NEVER, false),
            new um("lolbit_hack", "bonfie.request.lolbit_hack", "bonfie.lolbit.powers.hint.hack", class_1802.field_8725, ul.REQUEST, un.NEVER, false),
            new um("lolbit_village", "bonfie.request.lolbit_village", "bonfie.lolbit.powers.hint.village", class_1802.field_8251, ul.REQUEST, un.NEVER, false),
            new um("lolbit_scale", "bonfie.request.lolbit_scale", "bonfie.lolbit.powers.hint.scale", class_1802.field_8537, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "ankha",
         List.of(
            new um("ankha_ra", "bonfie.request.ankha_ra", "bonfie.ankha.powers.hint.ra", class_1802.field_17525, ul.REQUEST, un.COMBAT, false),
            new um(
               "ankha_sandstorm", "bonfie.request.ankha_sandstorm", "bonfie.ankha.powers.hint.sandstorm", class_1802.field_8858, ul.REQUEST, un.DEFENCE, false
            ),
            new um("ankha_ankh", "bonfie.request.ankha_ankh", "bonfie.ankha.powers.hint.ankh", class_1802.field_8288, ul.REQUEST, un.NEVER, false),
            new um("ankha_tribute", "bonfie.request.ankha_tribute", "bonfie.ankha.powers.hint.tribute", class_1802.field_8695, ul.REQUEST, un.NEVER, false),
            new um("ankha_scale", "bonfie.request.ankha_scale", "bonfie.ankha.powers.hint.scale", class_1802.field_8494, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "vilma",
         List.of(
            new um("vilma_rite", "bonfie.request.vilma_rite", "bonfie.vilma.powers.hint.rite", class_1802.field_8791, ul.REQUEST, un.NEVER, false),
            new um("vilma_harvest", "bonfie.request.vilma_harvest", "bonfie.vilma.powers.hint.harvest", class_1802.field_8725, ul.REQUEST, un.NEVER, false),
            new um("vilma_offering", "bonfie.request.vilma_offering", "bonfie.vilma.powers.hint.offering", class_1802.field_8511, ul.REQUEST, un.NEVER, false),
            new um("vilma_scent", "bonfie.request.vilma_scent", "bonfie.vilma.powers.hint.scent", class_1802.field_8680, ul.REQUEST, un.NEVER, false),
            new um("vilma_hunt", "bonfie.request.vilma_hunt", "bonfie.vilma.powers.hint.hunt", class_1802.field_8475, ul.REQUEST, un.NEVER, false),
            new um(
               "vilma_springlock",
               "bonfie.request.vilma_springlock",
               "bonfie.vilma.powers.hint.springlock",
               class_1802.field_8249,
               ul.REQUEST,
               un.DEFENCE,
               false
            ),
            new um("vilma_return", "bonfie.request.vilma_return", "bonfie.vilma.powers.hint.return", class_1802.field_23141, ul.REQUEST, un.NEVER, false),
            new um("vilma_scale", "bonfie.request.vilma_scale", "bonfie.vilma.powers.hint.scale", class_1802.field_8144, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "eliza",
         List.of(
            new um("eliza_icecream", "bonfie.request.eliza_icecream", "bonfie.eliza.powers.hint.icecream", class_1802.field_8543, ul.REQUEST, un.DEFENCE, false),
            new um("eliza_claw", "bonfie.request.eliza_claw", "bonfie.eliza.powers.hint.claw", class_1802.field_8239, ul.REQUEST, un.NEVER, false),
            new um("eliza_show", "bonfie.request.eliza_show", "bonfie.eliza.powers.hint.show", class_1802.field_8643, ul.REQUEST, un.NEVER, false),
            new um("eliza_gather", "bonfie.request.eliza_gather", "bonfie.eliza.powers.hint.gather", class_1802.field_16315, ul.REQUEST, un.NEVER, false),
            new um("eliza_scale", "bonfie.request.eliza_scale", "bonfie.eliza.powers.hint.scale", class_1802.field_17534, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "enni",
         List.of(
            new um("enni_mask", "bonfie.request.enni_mask", "bonfie.enni.powers.hint.mask", class_1802.field_17519, ul.REQUEST, un.DEFENCE, false),
            new um("enni_wires", "bonfie.request.enni_wires", "bonfie.enni.powers.hint.wires", class_1802.field_23983, ul.REQUEST, un.DEFENCE, false),
            new um("enni_borrow", "bonfie.request.enni_borrow", "bonfie.enni.powers.hint.borrow", class_1802.field_8619, ul.REQUEST, un.RECOVERY, false),
            new um("enni_exit", "bonfie.request.enni_exit", "bonfie.enni.powers.hint.exit", class_1802.field_8121, ul.REQUEST, un.NEVER, false),
            new um("enni_scale", "bonfie.request.enni_scale", "bonfie.enni.powers.hint.scale", class_1802.field_8693, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "fluttershy",
         List.of(
            new um(
               "fluttershy_friends",
               "bonfie.request.fluttershy_friends",
               "bonfie.fluttershy.powers.hint.friends",
               class_1802.field_8179,
               ul.REQUEST,
               un.NEVER,
               false
            ),
            new um(
               "fluttershy_stare",
               "bonfie.request.fluttershy_stare",
               "bonfie.fluttershy.powers.hint.stare",
               class_1802.field_8449,
               ul.REQUEST,
               un.DEFENCE,
               false
            ),
            new um(
               "fluttershy_wings", "bonfie.request.fluttershy_wings", "bonfie.fluttershy.powers.hint.wings", class_1802.field_8153, ul.REQUEST, un.FALL, false
            ),
            new um(
               "fluttershy_care",
               "bonfie.request.fluttershy_care",
               "bonfie.fluttershy.powers.hint.care",
               class_1802.field_8071,
               ul.REQUEST,
               un.ANIMAL_CARE,
               false
            ),
            new um(
               "fluttershy_scale", "bonfie.request.fluttershy_scale", "bonfie.fluttershy.powers.hint.scale", class_1802.field_8491, ul.REQUEST, un.NEVER, false
            )
         )
      );
      var0.put(
         "rorre",
         List.of(
            new um("rorre_scan", "bonfie.request.rorre_scan", "bonfie.rorre.powers.hint.scan", class_1802.field_27070, ul.REQUEST, un.NEVER, false),
            new um("rorre_forecast", "bonfie.request.rorre_forecast", "bonfie.rorre.powers.hint.forecast", class_1802.field_8557, ul.REQUEST, un.NEVER, false),
            new um(
               "rorre_hologram", "bonfie.request.rorre_hologram", "bonfie.rorre.powers.hint.hologram", class_1802.field_27069, ul.REQUEST, un.DEFENCE, false
            ),
            new um("rorre_optimize", "bonfie.request.rorre_optimize", "bonfie.rorre.powers.hint.optimize", class_1802.field_8106, ul.REQUEST, un.NEVER, false),
            new um("rorre_scale", "bonfie.request.rorre_scale", "bonfie.rorre.powers.hint.scale", class_1802.field_27063, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "tsira",
         List.of(
            new um(
               "tsira_chameleon", "bonfie.request.tsira_chameleon", "bonfie.tsira.powers.hint.chameleon", class_1802.field_28654, ul.REQUEST, un.NEVER, false
            ),
            new um("tsira_herbs", "bonfie.request.tsira_herbs", "bonfie.tsira.powers.hint.herbs", class_1802.field_28659, ul.REQUEST, un.RECOVERY, false),
            new um("tsira_sunbath", "bonfie.request.tsira_sunbath", "bonfie.tsira.powers.hint.sunbath", class_1802.field_8354, ul.REQUEST, un.NEVER, false),
            new um("tsira_tail", "bonfie.request.tsira_tail", "bonfie.tsira.powers.hint.tail", class_1802.field_8777, ul.REQUEST, un.NEVER, false),
            new um("tsira_scale", "bonfie.request.tsira_scale", "bonfie.tsira.powers.hint.scale", class_1802.field_17346, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "femmi",
         List.of(
            new um(
               "femmi_trail_guard",
               "bonfie.request.femmi_trail_guard",
               "bonfie.femmi.powers.hint.trail_guard",
               class_1802.field_8370,
               ul.REQUEST,
               un.DEFENCE,
               false
            ),
            new um(
               "femmi_safety_line",
               "bonfie.request.femmi_safety_line",
               "bonfie.femmi.powers.hint.safety_line",
               class_1802.field_8719,
               ul.REQUEST,
               un.FALL,
               false
            ),
            new um("femmi_horn_ram", "bonfie.request.femmi_horn_ram", "bonfie.femmi.powers.hint.horn_ram", class_1802.field_39057, ul.REQUEST, un.COMBAT, false),
            new um(
               "femmi_hoof_stomp",
               "bonfie.request.femmi_hoof_stomp",
               "bonfie.femmi.powers.hint.hoof_stomp",
               class_1802.field_8660,
               ul.REQUEST,
               un.DEFENCE,
               false
            ),
            new um(
               "femmi_quarry_rhythm",
               "bonfie.request.femmi_quarry_rhythm",
               "bonfie.femmi.powers.hint.quarry_rhythm",
               class_1802.field_8403,
               ul.REQUEST,
               un.NEVER,
               false
            ),
            new um(
               "femmi_stone_listen",
               "bonfie.request.femmi_stone_listen",
               "bonfie.femmi.powers.hint.stone_listen",
               class_1802.field_33400,
               ul.REQUEST,
               un.NEVER,
               false
            ),
            new um(
               "femmi_flock_call", "bonfie.request.femmi_flock_call", "bonfie.femmi.powers.hint.flock_call", class_1802.field_8861, ul.REQUEST, un.NEVER, false
            ),
            new um(
               "femmi_camp_check",
               "bonfie.request.femmi_camp_check",
               "bonfie.femmi.powers.hint.camp_check",
               class_1802.field_17346,
               ul.REQUEST,
               un.NEVER,
               false
            ),
            new um("femmi_scale", "bonfie.request.femmi_scale", "bonfie.femmi.powers.hint.scale", class_1802.field_39057, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "makima",
         List.of(
            new um("makima_halt", "bonfie.request.makima_halt", "bonfie.makima.powers.hint.halt", class_1802.field_23983, ul.REQUEST, un.DEFENCE, false),
            new um("makima_bang", "bonfie.request.makima_bang", "bonfie.makima.powers.hint.bang", class_1802.field_8399, ul.REQUEST, un.COMBAT, false),
            new um(
               "makima_verdict", "bonfie.request.makima_verdict", "bonfie.makima.powers.hint.verdict", class_1802.field_8371, ul.REQUEST, un.FINISHER, false
            ),
            new um(
               "makima_contract", "bonfie.request.makima_contract", "bonfie.makima.powers.hint.contract", class_1802.field_8255, ul.REQUEST, un.DEFENCE, false
            ),
            new um("makima_survey", "bonfie.request.makima_survey", "bonfie.makima.powers.hint.survey", class_1802.field_27070, ul.REQUEST, un.NEVER, false),
            new um(
               "makima_formation",
               "bonfie.request.makima_formation",
               "bonfie.makima.powers.hint.formation",
               class_1802.field_16315,
               ul.REQUEST,
               un.DEFENCE,
               false
            ),
            new um(
               "makima_confiscate",
               "bonfie.request.makima_confiscate",
               "bonfie.makima.powers.hint.confiscate",
               class_1802.field_8239,
               ul.REQUEST,
               un.NEVER,
               false
            ),
            new um(
               "makima_recovery", "bonfie.request.makima_recovery", "bonfie.makima.powers.hint.recovery", class_1802.field_8463, ul.REQUEST, un.RECOVERY, false
            ),
            new um("makima_scale", "bonfie.request.makima_scale", "bonfie.makima.powers.hint.scale", class_1802.field_8529, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "nile",
         List.of(
            new um("nile_gaze", "bonfie.request.nile_gaze", "bonfie.nile.blessing.hint.gaze", class_1802.field_8449, ul.REQUEST, un.DEFENCE, false),
            new um("nile_treasure", "bonfie.request.nile_treasure", "bonfie.nile.blessing.hint.treasure", class_1802.field_33402, ul.REQUEST, un.NEVER, false),
            new um("nile_curse", "bonfie.request.nile_curse", "bonfie.nile.blessing.hint.curse", class_1802.field_17515, ul.REQUEST, un.AIMED_COMBAT, false),
            new um(
               "nile_sandstorm", "bonfie.request.nile_sandstorm", "bonfie.nile.blessing.hint.sandstorm", class_1802.field_8858, ul.REQUEST, un.DEFENCE, false
            ),
            new um("nile_gift", "bonfie.request.nile_gift", "bonfie.nile.blessing.hint.gift", class_1802.field_8324, ul.REQUEST, un.NEVER, false),
            new um(
               "nile_attention", "bonfie.request.nile_attention", "bonfie.nile.blessing.hint.attention", class_1802.field_27070, ul.REQUEST, un.NEVER, false
            )
         )
      );
      var0.put(
         "celestia",
         List.of(
            new um("celestia_home", "bonfie.request.celestia_home", "bonfie.celestia.powers.hint.home", class_1802.field_8634, ul.REQUEST, un.NEVER, false),
            new um(
               "celestia_stronghold",
               "bonfie.request.celestia_stronghold",
               "bonfie.celestia.powers.hint.stronghold",
               class_1802.field_8449,
               ul.REQUEST,
               un.NEVER,
               false
            ),
            new um(
               "celestia_gather", "bonfie.request.celestia_gather", "bonfie.celestia.powers.hint.gather", class_1802.field_8106, ul.REQUEST, un.NEVER, false
            ),
            new um("celestia_favor", "bonfie.request.celestia_favor", "bonfie.celestia.powers.hint.favor", class_1802.field_8862, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "tangle",
         List.of(
            new um("tangle_ask", "bonfie.request.tangle_ask", "bonfie.tangle.powers.hint.ask", class_1802.field_8780, ul.REQUEST, un.NEVER, false),
            new um("tangle_mend", "bonfie.request.tangle_mend", "bonfie.tangle.powers.hint.mend", class_1802.field_8620, ul.REQUEST, un.SELF_REPAIR, false),
            new um(
               "tangle_untangle", "bonfie.request.tangle_untangle", "bonfie.tangle.powers.hint.untangle", class_1802.field_8786, ul.REQUEST, un.NEVER, false
            ),
            new um("tangle_resew", "bonfie.request.tangle_resew", "bonfie.tangle.powers.hint.resew", class_1802.field_8403, ul.REQUEST, un.REPAIR, false),
            new um("tangle_stitch", "bonfie.request.tangle_stitch", "bonfie.tangle.powers.hint.stitch", class_1802.field_8276, ul.REQUEST, un.RECOVERY, false)
         )
      );
      var0.put(
         "ari",
         List.of(
            new um("ari_lockdown", "bonfie.ari.special.lockdown", "bonfie.ari.special.lockdown.desc", class_1802.field_8594, ul.REQUEST, un.NEVER, false),
            new um("ari_seal", "bonfie.ari.special.seal", "bonfie.ari.special.seal.desc", class_1802.field_27063, ul.REQUEST, un.NEVER, false),
            new um("ari_cover", "bonfie.ari.special.cover", "bonfie.ari.special.cover.desc", class_1802.field_8107, ul.REQUEST, un.COMBAT, false),
            new um("ari_trail", "bonfie.ari.special.trail", "bonfie.ari.special.trail.desc", class_1802.field_8251, ul.REQUEST, un.NEVER, false),
            new um("ari_pack", "bonfie.ari.special.pack", "bonfie.ari.special.pack.desc", class_1802.field_8606, ul.REQUEST, un.NEVER, false),
            new um("ari_watch", "bonfie.ari.special.watch", "bonfie.ari.special.watch.desc", class_1802.field_8557, ul.REQUEST, un.NEVER, false),
            new um("ari_report", "bonfie.ari.special.report", "bonfie.ari.special.report.desc", class_1802.field_8674, ul.REQUEST, un.NEVER, false),
            new um("ari_moonhowl", "bonfie.ari.special.moonhowl", "bonfie.ari.special.moonhowl.desc", class_1802.field_38746, ul.REQUEST, un.DEFENCE, false),
            new um("ari_shadowstep", "bonfie.ari.special.shadowstep", "bonfie.ari.special.shadowstep.desc", class_1802.field_8634, ul.REQUEST, un.NEVER, false)
         )
      );
      var0.put(
         "siera",
         List.of(
            new um("siera_brace", "bonfie.siera.special.brace", "bonfie.siera.special.brace.desc", class_1802.field_8255, ul.REQUEST, un.DEFENCE, false),
            new um("siera_haul", "bonfie.siera.special.haul", "bonfie.siera.special.haul.desc", class_1802.field_8106, ul.REQUEST, un.NEVER, false),
            new um("siera_hoist", "bonfie.siera.special.hoist", "bonfie.siera.special.hoist.desc", class_1802.field_8121, ul.REQUEST, un.NEVER, false),
            new um("siera_split", "bonfie.siera.special.split", "bonfie.siera.special.split.desc", class_1802.field_8403, ul.REQUEST, un.NEVER, false),
            new um("siera_shield", "bonfie.siera.special.shield", "bonfie.siera.special.shield.desc", class_1802.field_8523, ul.REQUEST, un.DEFENCE, false),
            new um("siera_breathe", "bonfie.siera.special.breathe", "bonfie.siera.special.breathe.desc", class_1802.field_17346, ul.REQUEST, un.RECOVERY, false),
            new um("siera_drill", "bonfie.siera.special.drill", "bonfie.siera.special.drill.desc", class_1802.field_8370, ul.REQUEST, un.NEVER, false),
            new um("siera_rescue", "bonfie.siera.special.rescue", "bonfie.siera.special.rescue.desc", class_1802.field_8288, ul.REQUEST, un.NEVER, false),
            new um("siera_titan", "bonfie.siera.special.titan", "bonfie.siera.special.titan.desc", class_1802.field_22028, ul.REQUEST, un.DEFENCE, false)
         )
      );
      var0.put(
         "sammy",
         List.of(
            new um("sammy_cups", "bonfie.sammy.mechanics.cups", "bonfie.sammy.mechanics.cups.hint", class_1802.field_8407, ul.CIRCUS, un.NEVER, false),
            new um("sammy_catch", "bonfie.sammy.mechanics.catch", "bonfie.sammy.mechanics.catch.hint", class_1802.field_8107, ul.CIRCUS, un.NEVER, false),
            new um("sammy_cloth", "bonfie.sammy.mechanics.cloth", "bonfie.sammy.mechanics.cloth.hint", class_1802.field_19045, ul.CIRCUS, un.NEVER, false),
            new um("sammy_rest", "bonfie.sammy.mechanics.rest", "bonfie.sammy.mechanics.rest.hint", class_1802.field_8557, ul.CIRCUS, un.NEVER, false),
            new um("sammy_mirror", "bonfie.sammy.mechanics.mirror", "bonfie.sammy.mechanics.mirror.hint", class_1802.field_8694, ul.CIRCUS, un.NEVER, false)
         )
      );
      var0.put(
         "poppi",
         List.of(
            new um("poppi_spring", "bonfie.poppi.mechanics.spring", "bonfie.poppi.mechanics.spring.hint", class_1802.field_8777, ul.CIRCUS, un.NEVER, false),
            new um("poppi_fuse", "bonfie.poppi.mechanics.fuse", "bonfie.poppi.mechanics.fuse.hint", class_1802.field_8626, ul.CIRCUS, un.NEVER, false),
            new um("poppi_tag", "bonfie.poppi.mechanics.tag", "bonfie.poppi.mechanics.tag.hint", class_1802.field_8073, ul.CIRCUS, un.NEVER, false),
            new um("poppi_switch", "bonfie.poppi.mechanics.switch", "bonfie.poppi.mechanics.switch.hint", class_1802.field_8619, ul.CIRCUS, un.NEVER, false),
            new um("poppi_meter", "bonfie.poppi.mechanics.meter", "bonfie.poppi.mechanics.meter.hint", class_1802.field_8643, ul.CIRCUS, un.NEVER, false)
         )
      );
      return Map.copyOf(var0);
   }

   uo() {
   }
}
