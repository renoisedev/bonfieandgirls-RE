package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_1352;
import net.minecraft.class_1428;
import net.minecraft.class_1429;
import net.minecraft.class_1451;
import net.minecraft.class_1453;
import net.minecraft.class_1463;
import net.minecraft.class_1472;
import net.minecraft.class_1493;
import net.minecraft.class_1646;
import net.minecraft.class_2246;
import net.minecraft.class_2275;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3701;
import net.minecraft.class_4019;
import net.minecraft.class_7102;
import net.minecraft.class_1352.class_4134;

public class uP extends class_1352 {
   private static final int SCENE_COOLDOWN_MAX = 1800;
   private class_2338 targetPos;
   private static final int SCENE_COOLDOWN_MIN = 900;
   private int lingerTicks;
   private static final int APPROACH_TIMEOUT = 300;
   private int approachTicks;
   private int cooldown = 600;
   private final xY girl;
   private static final int BLOCK_SEARCH_RADIUS = 14;
   private boolean performed;
   private uO scene;

   private uO[] scenesFor() {
      return switch (this.girl.getVariant()) {
         case CHIKU -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.companion_wander_events_goal.1", "bonfie.companion_wander_events_goal.2"},
               g -> g.findBlock(s -> s.method_26164(class_3481.field_15480))
            ),
            new uO(
               "harvest",
               new String[]{"bonfie.companion_wander_events_goal.3", "bonfie.companion_wander_events_goal.4"},
               g -> g.findBlock(s -> s.method_26204() instanceof class_2302)
            ),
            new uO(
               "chiku_peck",
               new String[]{"bonfie.companion_wander_events_goal.5", "bonfie.companion_wander_events_goal.6"},
               g -> g.findAnimal(a -> a instanceof class_1428)
            ),
            new uO(
               "warm_hands",
               new String[]{"bonfie.companion_wander_events_goal.7", "bonfie.companion_wander_events_goal.8"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_17350) || s.method_27852(class_2246.field_23860))
            ),
            new uO(
               "chiku_taste",
               new String[]{"bonfie.companion_wander_events_goal.9", "bonfie.companion_wander_events_goal.10"},
               g -> g.findBlock(s -> s.method_26227().method_15767(class_3486.field_15517))
            ),
            new uO(
               "chiku_sniff",
               new String[]{"bonfie.companion_wander_events_goal.11", "bonfie.companion_wander_events_goal.12"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10181) || s.method_27852(class_2246.field_16334) || s.method_27852(class_2246.field_16333))
            ),
            new uO(
               "chiku_stir",
               new String[]{"bonfie.companion_wander_events_goal.13", "bonfie.companion_wander_events_goal.14"},
               g -> g.findBlock(s -> s.method_26204() instanceof class_2275)
            ),
            new uO(
               "chiku_wing_shake",
               new String[]{"bonfie.companion_wander_events_goal.15", "bonfie.companion_wander_events_goal.16"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10359))
            ),
            new uO(
               "chiku_tiptoe",
               new String[]{"bonfie.companion_wander_events_goal.17", "bonfie.companion_wander_events_goal.18"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10504))
            ),
            new uO(
               "chiku_clap",
               new String[]{"bonfie.companion_wander_events_goal.19", "bonfie.companion_wander_events_goal.20"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_9980))
            )
         };
         case FEXA -> new uO[]{
            new uO("fexa_prowl", new String[]{"bonfie.companion_wander_events_goal.21", "bonfie.companion_wander_events_goal.22"}, g -> g.pickOpenSpot()),
            new uO(
               "look_around",
               new String[]{"bonfie.companion_wander_events_goal.23", "bonfie.companion_wander_events_goal.24"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10034) || s.method_27852(class_2246.field_16328))
            ),
            new uO(
               "fexa_swagger",
               new String[]{"bonfie.companion_wander_events_goal.25", "bonfie.companion_wander_events_goal.26"},
               g -> g.findBlock(s -> s.method_26227().method_15767(class_3486.field_15517))
            ),
            new uO(
               "fexa_pounce",
               new String[]{"bonfie.companion_wander_events_goal.27", "bonfie.companion_wander_events_goal.28"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10477) || s.method_27852(class_2246.field_10491))
            ),
            new uO("fexa_ear_flick", new String[]{"bonfie.companion_wander_events_goal.29", "bonfie.companion_wander_events_goal.30"}, g -> true),
            new uO("fexa_lookout", new String[]{"bonfie.companion_wander_events_goal.31", "bonfie.companion_wander_events_goal.32"}, g -> g.pickOpenSpot()),
            new uO(
               "fexa_coin_flip",
               new String[]{"bonfie.companion_wander_events_goal.33", "bonfie.companion_wander_events_goal.34"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10205) || s.method_27852(class_2246.field_33510) || s.method_27852(class_2246.field_10571))
            ),
            new uO(
               "fexa_sharpen",
               new String[]{"bonfie.companion_wander_events_goal.35", "bonfie.companion_wander_events_goal.36"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_16337))
            ),
            new uO(
               "fexa_stomp",
               new String[]{"bonfie.companion_wander_events_goal.37", "bonfie.companion_wander_events_goal.38"},
               g -> g.findBlock(s -> s.method_26164(class_3481.field_15471))
            ),
            new uO(
               "fexa_knock",
               new String[]{"bonfie.companion_wander_events_goal.39", "bonfie.companion_wander_events_goal.40"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_16328))
            )
         };
         case FRENNI -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.companion_wander_events_goal.41", "bonfie.companion_wander_events_goal.42"},
               g -> g.findBlock(s -> s.method_26164(class_3481.field_15480))
            ),
            new uO(
               "warm_hands",
               new String[]{"bonfie.companion_wander_events_goal.43", "bonfie.companion_wander_events_goal.44"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_17350) || s.method_27852(class_2246.field_23860))
            ),
            new uO(
               "frenni_slow_nod",
               new String[]{"bonfie.companion_wander_events_goal.45", "bonfie.companion_wander_events_goal.46"},
               g -> g.findAnimal(a -> true)
            ),
            new uO(
               "frenni_sway",
               new String[]{"bonfie.companion_wander_events_goal.47", "bonfie.companion_wander_events_goal.48"},
               g -> g.findBlock(s -> s.method_26164(class_3481.field_15475))
            ),
            new uO("stargaze", new String[]{"bonfie.companion_wander_events_goal.49", "bonfie.companion_wander_events_goal.50"}, g -> g.isNight()),
            new uO(
               "frenni_bee_wave",
               new String[]{"bonfie.companion_wander_events_goal.51", "bonfie.companion_wander_events_goal.52"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_20422) || s.method_27852(class_2246.field_20421))
            ),
            new uO(
               "frenni_berry_pick",
               new String[]{"bonfie.companion_wander_events_goal.53", "bonfie.companion_wander_events_goal.54"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_16999))
            ),
            new uO(
               "frenni_listen",
               new String[]{"bonfie.companion_wander_events_goal.55", "bonfie.companion_wander_events_goal.56"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_16332))
            ),
            new uO(
               "frenni_snow_catch",
               new String[]{"bonfie.companion_wander_events_goal.57", "bonfie.companion_wander_events_goal.58"},
               g -> g.findBlock(s -> s.method_27852(class_2246.field_10477) || s.method_27852(class_2246.field_10491) || s.method_27852(class_2246.field_27879))
            ),
            new uO(
               "frenni_moss_touch",
               new String[]{"bonfie.companion_wander_events_goal.59", "bonfie.companion_wander_events_goal.60"},
               g -> g.findBlock(
                  s -> s.method_27852(class_2246.field_28681)
                     || s.method_27852(class_2246.field_28680)
                     || s.method_27852(class_2246.field_28678)
                     || s.method_27852(class_2246.field_28679)
               )
            )
         };
         case MARIE -> new uO[]{
            new uO(
               "warm_hands",
               new String[]{"bonfie.companion_wander_events_goal.61", "bonfie.companion_wander_events_goal.62"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_17350) || st.method_27852(class_2246.field_23860))
            ),
            new uO(
               "sort_items",
               new String[]{"bonfie.companion_wander_events_goal.63", "bonfie.companion_wander_events_goal.64"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.companion_wander_events_goal.65", "bonfie.companion_wander_events_goal.66"},
               g -> g.findBlock(
                  st -> st.method_27852(class_2246.field_10535)
                     || st.method_27852(class_2246.field_10105)
                     || st.method_27852(class_2246.field_10414)
                     || st.method_27852(class_2246.field_16337)
               )
            ),
            new uO(
               "smell_flower",
               new String[]{"bonfie.companion_wander_events_goal.67", "bonfie.companion_wander_events_goal.68"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO("nod_smile", new String[]{"bonfie.companion_wander_events_goal.69", "bonfie.companion_wander_events_goal.70"}, g -> g.findAnimal(a -> true)),
            new uO("stargaze", new String[]{"bonfie.companion_wander_events_goal.71", "bonfie.companion_wander_events_goal.72"}, g -> g.isNight()),
            new uO(
               "fix_dress",
               new String[]{"bonfie.companion_wander_events_goal.73", "bonfie.companion_wander_events_goal.74"},
               g -> g.findBlock(
                  st -> st.method_27852(class_2246.field_9980) || st.method_27852(class_2246.field_10083) || st.method_27852(class_2246.field_16329)
               )
            ),
            new uO(
               "stretch",
               new String[]{"bonfie.companion_wander_events_goal.75", "bonfie.companion_wander_events_goal.76"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15475))
            )
         };
         case ELORA -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.elora.wander.flower.1", "bonfie.elora.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.elora.wander.chest.1", "bonfie.elora.wander.chest.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO("head_tilt_left", new String[]{"bonfie.elora.wander.animal.1", "bonfie.elora.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.elora.wander.bell.1", "bonfie.elora.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO("stargaze", new String[]{"bonfie.elora.wander.night.1", "bonfie.elora.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.elora.wander.mirror.1", "bonfie.elora.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            )
         };
         case LUCIA -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.lucia.wander.flower.1", "bonfie.lucia.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.lucia.wander.chest.1", "bonfie.lucia.wander.chest.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO("head_tilt_left", new String[]{"bonfie.lucia.wander.animal.1", "bonfie.lucia.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.lucia.wander.bell.1", "bonfie.lucia.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO("stargaze", new String[]{"bonfie.lucia.wander.night.1", "bonfie.lucia.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.lucia.wander.mirror.1", "bonfie.lucia.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            )
         };
         case MALO -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.malo.wander.flower.1", "bonfie.malo.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.malo.wander.chest.1", "bonfie.malo.wander.chest.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO("head_tilt_left", new String[]{"bonfie.malo.wander.animal.1", "bonfie.malo.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.malo.wander.bell.1", "bonfie.malo.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO("stargaze", new String[]{"bonfie.malo.wander.night.1", "bonfie.malo.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.malo.wander.mirror.1", "bonfie.malo.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            )
         };
         case RENAMON -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.renamon.wander.flower.1", "bonfie.renamon.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.renamon.wander.chest.1", "bonfie.renamon.wander.chest.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO("head_tilt_left", new String[]{"bonfie.renamon.wander.animal.1", "bonfie.renamon.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.renamon.wander.bell.1", "bonfie.renamon.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO("stargaze", new String[]{"bonfie.renamon.wander.night.1", "bonfie.renamon.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.renamon.wander.mirror.1", "bonfie.renamon.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            )
         };
         case ROXY -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.roxy.wander.flower.1", "bonfie.roxy.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.roxy.wander.chest.1", "bonfie.roxy.wander.chest.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO("head_tilt_left", new String[]{"bonfie.roxy.wander.animal.1", "bonfie.roxy.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.roxy.wander.bell.1", "bonfie.roxy.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO("stargaze", new String[]{"bonfie.roxy.wander.night.1", "bonfie.roxy.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.roxy.wander.mirror.1", "bonfie.roxy.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            )
         };
         case MIKO -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.miko.wander.flower.1", "bonfie.miko.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.miko.wander.chest.1", "bonfie.miko.wander.chest.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10034) || st.method_27852(class_2246.field_16328))
            ),
            new uO("head_tilt_left", new String[]{"bonfie.miko.wander.animal.1", "bonfie.miko.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.miko.wander.bell.1", "bonfie.miko.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO("stargaze", new String[]{"bonfie.miko.wander.night.1", "bonfie.miko.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.miko.wander.mirror.1", "bonfie.miko.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            )
         };
         case SAMMY -> new uO[]{
            new uO(
               "examine_ground",
               new String[]{"bonfie.sammy.wander.props.1", "bonfie.sammy.wander.props.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10504))
            ),
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.sammy.wander.lights.1", "bonfie.sammy.wander.lights.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_27099))
            ),
            new uO("yawn", new String[]{"bonfie.sammy.wander.rest.1", "bonfie.sammy.wander.rest.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.sammy.wander.fabric.1", "bonfie.sammy.wander.fabric.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10095))
            )
         };
         case POPPI -> new uO[]{
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.poppi.wander.lever.1", "bonfie.poppi.wander.lever.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10363))
            ),
            new uO(
               "nod_smile",
               new String[]{"bonfie.poppi.wander.beat.1", "bonfie.poppi.wander.beat.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10179))
            ),
            new uO("look_around", new String[]{"bonfie.poppi.wander.rabbit.1", "bonfie.poppi.wander.rabbit.2"}, g -> g.findAnimal(a -> a instanceof class_1463)),
            new uO(
               "examine_ground",
               new String[]{"bonfie.poppi.wander.track.1", "bonfie.poppi.wander.track.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10091))
            )
         };
         case CELESTIA -> new uO[]{
            new uO(
               "examine_ground",
               new String[]{"bonfie.celestia.wander.ore.1", "bonfie.celestia.wander.ore.2"},
               g -> g.findBlock(
                  st -> st.method_26164(class_3481.field_23062) || st.method_26164(class_3481.field_28989) || st.method_26164(class_3481.field_29194)
               )
            ),
            new uO(
               "look_around",
               new String[]{"bonfie.celestia.wander.obsidian.1", "bonfie.celestia.wander.obsidian.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10540) || st.method_27852(class_2246.field_10443))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.celestia.wander.water.1", "bonfie.celestia.wander.water.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10382))
            ),
            new uO(
               "nod_smile",
               new String[]{"bonfie.celestia.wander.flower.1", "bonfie.celestia.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_20339))
            )
         };
         case BALLORA -> new uO[]{
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.ballora.wander.music.1", "bonfie.ballora.wander.music.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10223) || st.method_27852(class_2246.field_10179))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.ballora.wander.bell.1", "bonfie.ballora.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.ballora.wander.amethyst.1", "bonfie.ballora.wander.amethyst.2"},
               g -> g.findBlock(
                  st -> st.method_27852(class_2246.field_27159) || st.method_27852(class_2246.field_27161) || st.method_27852(class_2246.field_27160)
               )
            ),
            new uO("stargaze", new String[]{"bonfie.ballora.wander.night.1", "bonfie.ballora.wander.night.2"}, g -> g.isNight())
         };
         case FFREDDY -> new uO[]{
            new uO("nod_smile", new String[]{"bonfie.ffreddy.wander.audience.1", "bonfie.ffreddy.wander.audience.2"}, g -> g.findVillager()),
            new uO(
               "look_around",
               new String[]{"bonfie.ffreddy.wander.party.1", "bonfie.ffreddy.wander.party.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10183) || st.method_26164(class_3481.field_26983))
            ),
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.ffreddy.wander.bunny.1", "bonfie.ffreddy.wander.bunny.2"},
               g -> g.findAnimal(a -> a instanceof class_1463)
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.ffreddy.wander.campfire.1", "bonfie.ffreddy.wander.campfire.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_23799))
            )
         };
         case FFOXY -> new uO[]{
            new uO("stargaze", new String[]{"bonfie.ffoxy.wander.dark.1", "bonfie.ffoxy.wander.dark.2"}, g -> g.isNight()),
            new uO("head_tilt_left", new String[]{"bonfie.ffoxy.wander.fox.1", "bonfie.ffoxy.wander.fox.2"}, g -> g.findAnimal(a -> a instanceof class_4019)),
            new uO(
               "look_around",
               new String[]{"bonfie.ffoxy.wander.light.1", "bonfie.ffoxy.wander.light.2"},
               g -> g.findBlock(
                  st -> st.method_27852(class_2246.field_10336) || st.method_27852(class_2246.field_10099) || st.method_27852(class_2246.field_16541)
               )
            ),
            new uO(
               "smell_flower",
               new String[]{"bonfie.ffoxy.wander.berries.1", "bonfie.ffoxy.wander.berries.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16999))
            )
         };
         case LOLBIT -> new uO[]{
            new uO("nod_smile", new String[]{"bonfie.lolbit.wander.customer.1", "bonfie.lolbit.wander.customer.2"}, g -> g.findVillager()),
            new uO(
               "examine_ground",
               new String[]{"bonfie.lolbit.wander.emerald.1", "bonfie.lolbit.wander.emerald.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_29194) || st.method_27852(class_2246.field_10234))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.lolbit.wander.redstone.1", "bonfie.lolbit.wander.redstone.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10091) || st.method_27852(class_2246.field_10002))
            ),
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.lolbit.wander.observer.1", "bonfie.lolbit.wander.observer.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10282))
            )
         };
         case ANKHA -> new uO[]{
            new uO("nod_smile", new String[]{"bonfie.ankha.wander.cat.1", "bonfie.ankha.wander.cat.2"}, g -> g.findAnimal(a -> a instanceof class_1451)),
            new uO(
               "examine_ground",
               new String[]{"bonfie.ankha.wander.sand.1", "bonfie.ankha.wander.sand.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15466) || st.method_27852(class_2246.field_9979))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.ankha.wander.gold.1", "bonfie.ankha.wander.gold.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10205) || st.method_26164(class_3481.field_23062))
            ),
            new uO("stargaze", new String[]{"bonfie.ankha.wander.sun.1", "bonfie.ankha.wander.sun.2"}, g -> !g.isNight())
         };
         case VILMA -> new uO[]{
            new uO(
               "look_around",
               new String[]{"bonfie.vilma.wander.fire.1", "bonfie.vilma.wander.fire.2"},
               g -> g.findBlock(
                  st -> st.method_26164(class_3481.field_23799) || st.method_27852(class_2246.field_10036) || st.method_27852(class_2246.field_10164)
               )
            ),
            new uO(
               "head_tilt_left", new String[]{"bonfie.vilma.wander.rabbit.1", "bonfie.vilma.wander.rabbit.2"}, g -> g.findAnimal(a -> a instanceof class_1463)
            ),
            new uO("stargaze", new String[]{"bonfie.vilma.wander.dark.1", "bonfie.vilma.wander.dark.2"}, g -> g.isNight()),
            new uO(
               "examine_ground",
               new String[]{"bonfie.vilma.wander.rust.1", "bonfie.vilma.wander.rust.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10576) || st.method_27852(class_2246.field_23985))
            )
         };
         case ELIZA -> new uO[]{
            new uO("nod_smile", new String[]{"bonfie.eliza.wander.kids.1", "bonfie.eliza.wander.kids.2"}, g -> g.findVillager()),
            new uO(
               "examine_ground",
               new String[]{"bonfie.eliza.wander.snow.1", "bonfie.eliza.wander.snow.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10477) || st.method_27852(class_2246.field_10491))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.eliza.wander.cake.1", "bonfie.eliza.wander.cake.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10183))
            ),
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.eliza.wander.balloon.1", "bonfie.eliza.wander.balloon.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10314) || st.method_26164(class_3481.field_15501))
            )
         };
         case ENNI -> new uO[]{
            new uO("nod_smile", new String[]{"bonfie.enni.wander.villager.1", "bonfie.enni.wander.villager.2"}, g -> g.findVillager()),
            new uO("stargaze", new String[]{"bonfie.enni.wander.sky.1", "bonfie.enni.wander.sky.2"}, g -> !g.isNight()),
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.enni.wander.mask.1", "bonfie.enni.wander.mask.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10009) || st.method_27852(class_2246.field_10147))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.enni.wander.redstone.1", "bonfie.enni.wander.redstone.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10091) || st.method_27852(class_2246.field_10002))
            )
         };
         case FLUTTERSHY -> new uO[]{
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.fluttershy.wander.bunny.1", "bonfie.fluttershy.wander.bunny.2"},
               g -> g.findAnimal(a -> a instanceof class_1463)
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.fluttershy.wander.bird.1", "bonfie.fluttershy.wander.bird.2"},
               g -> g.findAnimal(a -> a instanceof class_1453 || a instanceof class_1428)
            ),
            new uO(
               "smell_flower",
               new String[]{"bonfie.fluttershy.wander.flowers.1", "bonfie.fluttershy.wander.flowers.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "nod_smile", new String[]{"bonfie.fluttershy.wander.lamb.1", "bonfie.fluttershy.wander.lamb.2"}, g -> g.findAnimal(a -> a instanceof class_1472)
            )
         };
         case RORRE -> new uO[]{
            new uO(
               "examine_ground",
               new String[]{"bonfie.rorre.wander.amethyst.1", "bonfie.rorre.wander.amethyst.2"},
               g -> g.findBlock(
                  st -> st.method_27852(class_2246.field_27159) || st.method_27852(class_2246.field_27161) || st.method_27852(class_2246.field_27160)
               )
            ),
            new uO("head_tilt_left", new String[]{"bonfie.rorre.wander.villager.1", "bonfie.rorre.wander.villager.2"}, g -> g.findVillager()),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.rorre.wander.redstone.1", "bonfie.rorre.wander.redstone.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10091) || st.method_27852(class_2246.field_10002))
            ),
            new uO("stargaze", new String[]{"bonfie.rorre.wander.stars.1", "bonfie.rorre.wander.stars.2"}, g -> g.isNight())
         };
         case TSIRA -> new uO[]{
            new uO("head_tilt_left", new String[]{"bonfie.tsira.wander.frog.1", "bonfie.tsira.wander.frog.2"}, g -> g.findAnimal(a -> a instanceof class_7102)),
            new uO(
               "examine_ground",
               new String[]{"bonfie.tsira.wander.water.1", "bonfie.tsira.wander.water.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10588) || st.method_27852(class_2246.field_37546))
            ),
            new uO("stargaze", new String[]{"bonfie.tsira.wander.sun.1", "bonfie.tsira.wander.sun.2"}, g -> !g.isNight()),
            new uO(
               "look_around",
               new String[]{"bonfie.tsira.wander.campfire.1", "bonfie.tsira.wander.campfire.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_23799))
            )
         };
         case ARI -> new uO[]{
            new uO(
               "ari_perimeter",
               new String[]{"bonfie.ari.wander.doors.1", "bonfie.ari.wander.doors.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15495) || st.method_26164(class_3481.field_25147))
            ),
            new uO("ari_scent", new String[]{"bonfie.ari.wander.wolves.1", "bonfie.ari.wander.wolves.2"}, g -> g.findAnimal(a -> a instanceof class_1493)),
            new uO("ari_moonward", new String[]{"bonfie.ari.wander.moon.1", "bonfie.ari.wander.moon.2"}, g -> g.isNight()),
            new uO(
               "ari_relax",
               new String[]{"bonfie.ari.wander.lantern.1", "bonfie.ari.wander.lantern.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16541))
            )
         };
         case SIERA -> new uO[]{
            new uO(
               "siera_strength",
               new String[]{"bonfie.siera.wander.anvil.1", "bonfie.siera.wander.anvil.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10535))
            ),
            new uO(
               "siera_steady",
               new String[]{"bonfie.siera.wander.stone.1", "bonfie.siera.wander.stone.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_25806))
            ),
            new uO("siera_watch", new String[]{"bonfie.siera.wander.village.1", "bonfie.siera.wander.village.2"}, g -> g.findVillager()),
            new uO(
               "siera_reassure",
               new String[]{"bonfie.siera.wander.rest.1", "bonfie.siera.wander.rest.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_23799))
            )
         };
         case FEMMI -> new uO[]{
            new uO(
               "femmi_stone_listen",
               new String[]{"bonfie.femmi.scene.stone.1", "bonfie.femmi.scene.stone.2"},
               g -> !g.girl.method_37908().method_8311(g.girl.method_24515()) && g.pickOpenSpot()
            ),
            new uO(
               "femmi_ridge_greeting",
               new String[]{"bonfie.femmi.scene.ridge.1", "bonfie.femmi.scene.ridge.2"},
               g -> g.girl.method_37908().method_8530() && g.girl.method_37908().method_8311(g.girl.method_24515()) && g.pickOpenSpot()
            ),
            new uO("femmi_camp_check", new String[]{"bonfie.femmi.scene.camp.1", "bonfie.femmi.scene.camp.2"}, g -> g.isNight()),
            new uO("femmi_flock_call", new String[]{"bonfie.femmi.scene.flock.1", "bonfie.femmi.scene.flock.2"}, g -> g.findAnimal(a -> true))
         };
         case MAKIMA -> new uO[]{
            new uO("makima_survey", new String[]{"bonfie.makima.wander.survey.1", "bonfie.makima.wander.survey.2"}, g -> g.isNight()),
            new uO(
               "makima_adjust_tie",
               new String[]{"bonfie.makima.wander.tie.1", "bonfie.makima.wander.tie.2"},
               g -> !g.girl.method_37908().method_8419() && g.pickOpenSpot()
            ),
            new uO(
               "makima_quiet_smile",
               new String[]{"bonfie.makima.wander.smile.1", "bonfie.makima.wander.smile.2"},
               g -> g.girl.getMood() >= 65.0F && g.girl.method_35057() != null && g.girl.method_5858(g.girl.method_35057()) < 64.0 && g.pickOpenSpot()
            ),
            new uO(
               "makima_greeting",
               new String[]{"bonfie.makima.wander.greeting.1", "bonfie.makima.wander.greeting.2"},
               g -> g.girl.method_35057() != null && g.girl.method_5858(g.girl.method_35057()) < 36.0 && g.pickOpenSpot()
            )
         };
         case NYX -> new uO[]{
            new uO("stargaze", new String[]{"bonfie.mob.nyx.wander.sky"}, g -> g.isNight()),
            new uO("head_tilt_left", new String[]{"bonfie.mob.nyx.wander.warmth"}, g -> g.findBlock(st -> st.method_27852(class_2246.field_17350)))
         };
         case SKELLIGA -> new uO[]{
            new uO("head_tilt_right", new String[]{"bonfie.mob.skelliga.wander.listen"}, g -> g.isNight()),
            new uO("examine_ground", new String[]{"bonfie.mob.skelliga.wander.tracks"}, g -> g.pickOpenSpot())
         };
         case KABOOM -> new uO[]{
            new uO("head_tilt_left", new String[]{"bonfie.mob.kaboom.wander.cat"}, g -> g.findAnimal(a -> a instanceof class_1451)),
            new uO(
               "stargaze", new String[]{"bonfie.mob.kaboom.wander.travel"}, g -> g.girl.method_37908().method_8311(g.girl.method_24515()) && g.pickOpenSpot()
            )
         };
         case TANGLE -> new uO[]{
            new uO(
               "examine_ground",
               new String[]{"bonfie.tangle.wander.cobweb.1", "bonfie.tangle.wander.cobweb.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10343))
            ),
            new uO(
               "head_tilt_left", new String[]{"bonfie.tangle.wander.sheep.1", "bonfie.tangle.wander.sheep.2"}, g -> g.findAnimal(a -> a instanceof class_1472)
            ),
            new uO(
               "stargaze",
               new String[]{"bonfie.tangle.wander.climb.1", "bonfie.tangle.wander.climb.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_9983) || st.method_27852(class_2246.field_10597))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.tangle.wander.bell.1", "bonfie.tangle.wander.bell.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_16332))
            )
         };
         case NILE -> new uO[]{
            new uO(
               "examine_ground",
               new String[]{"bonfie.nile.wander.gold.1", "bonfie.nile.wander.gold.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10205) || st.method_26164(class_3481.field_23062))
            ),
            new uO(
               "smell_flower",
               new String[]{"bonfie.nile.wander.sand.1", "bonfie.nile.wander.sand.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15466) || st.method_27852(class_2246.field_9979))
            ),
            new uO(
               "head_tilt_left",
               new String[]{"bonfie.nile.wander.cat.1", "bonfie.nile.wander.cat.2"},
               g -> g.findAnimal(a -> a instanceof class_1451 || a instanceof class_3701)
            ),
            new uO("stargaze", new String[]{"bonfie.nile.wander.sun.1", "bonfie.nile.wander.sun.2"}, g -> !g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.nile.wander.mirror.1", "bonfie.nile.wander.mirror.2"},
               g -> g.findBlock(st -> st.method_27852(class_2246.field_10033) || st.method_27852(class_2246.field_10285))
            ),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.nile.wander.water.1", "bonfie.nile.wander.water.2"},
               g -> g.findBlock(st -> st.method_26227().method_15767(class_3486.field_15517))
            )
         };
         case RUBIE -> new uO[]{
            new uO(
               "smell_flower",
               new String[]{"bonfie.rubie.wander.flower.1", "bonfie.rubie.wander.flower.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15480))
            ),
            new uO(
               "examine_ground",
               new String[]{"bonfie.rubie.wander.crops.1", "bonfie.rubie.wander.crops.2"},
               g -> g.findBlock(st -> st.method_26204() instanceof class_2302)
            ),
            new uO("head_tilt_left", new String[]{"bonfie.rubie.wander.animal.1", "bonfie.rubie.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO(
               "head_tilt_right",
               new String[]{"bonfie.rubie.wander.door.1", "bonfie.rubie.wander.door.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15495))
            ),
            new uO("stargaze", new String[]{"bonfie.rubie.wander.night.1", "bonfie.rubie.wander.night.2"}, g -> g.isNight()),
            new uO(
               "fix_dress",
               new String[]{"bonfie.rubie.wander.bed.1", "bonfie.rubie.wander.bed.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_16443))
            )
         };
         case GOLDIE -> new uO[]{
            new uO(
               "head_tilt_left", new String[]{"bonfie.goldie.wander.light.1", "bonfie.goldie.wander.light.2"}, g -> g.findBlock(st -> st.method_26213() > 0)
            ),
            new uO("head_tilt_right", new String[]{"bonfie.goldie.wander.dark.1", "bonfie.goldie.wander.dark.2"}, g -> g.isNight()),
            new uO("hand_flex", new String[]{"bonfie.goldie.wander.animal.1", "bonfie.goldie.wander.animal.2"}, g -> g.findAnimal(a -> true)),
            new uO("stargaze", new String[]{"bonfie.goldie.wander.sky.1", "bonfie.goldie.wander.sky.2"}, g -> g.isNight()),
            new uO(
               "fix_hair",
               new String[]{"bonfie.goldie.wander.door.1", "bonfie.goldie.wander.door.2"},
               g -> g.findBlock(st -> st.method_26164(class_3481.field_15495))
            )
         };
      };
   }

   public boolean method_6266() {
      return this.isActive() && this.scene != null && this.approachTicks < 300 && (!this.performed || this.lingerTicks > 0);
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.performed = false;
      this.lingerTicks = 0;
   }

   private boolean pickOpenSpot() {
      this.targetPos = null;
      return true;
   }

   public void method_6268() {
      if (this.scene != null) {
         if (this.performed) {
            this.lingerTicks--;
         } else {
            if (this.targetPos != null) {
               double var1 = this.girl
                  .method_5649(this.targetPos.method_10263() + 0.5, this.targetPos.method_10264() + 0.5, this.targetPos.method_10260() + 0.5);
               if (var1 > 6.5) {
                  this.approachTicks++;
                  if (this.girl.method_5942().method_6357()) {
                     this.girl
                        .method_5942()
                        .method_6337(this.targetPos.method_10263() + 0.5, this.targetPos.method_10264(), this.targetPos.method_10260() + 0.5, 0.75);
                  }

                  return;
               }

               this.girl
                  .method_5988()
                  .method_20248(this.targetPos.method_10263() + 0.5, this.targetPos.method_10264() + 0.5, this.targetPos.method_10260() + 0.5);
            }

            this.girl.method_5942().method_6340();
            this.girl.requestAction(this.scene.anim());
            String[] var3 = this.scene.lines();
            this.girl.speakToOwner(var3[this.girl.method_6051().method_43048(var3.length)], 500);
            this.performed = true;
            this.lingerTicks = 60;
         }
      }
   }

   private boolean isNight() {
      long var1 = this.girl.method_37908().method_8532() % 24000L;
      if (var1 >= 13000L && var1 <= 23000L) {
         this.targetPos = null;
         return true;
      } else {
         return false;
      }
   }

   private boolean findVillager() {
      class_238 var1 = this.girl.method_5829().method_1009(14.0, 6.0, 14.0);
      List var2 = this.girl.method_37908().method_8390(class_1646.class, var1, v -> v.method_5805());
      if (var2.isEmpty()) {
         return false;
      } else {
         this.targetPos = ((class_1646)var2.get(0)).method_24515();
         return true;
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else {
         uO[] var1 = this.scenesFor();
         uO var2 = var1[this.girl.method_6051().method_43048(var1.length)];
         this.targetPos = null;
         if (!var2.prepare().test(this)) {
            this.cooldown = 300;
            return false;
         } else {
            this.scene = var2;
            return true;
         }
      }
   }

   private boolean findAnimal(Predicate<class_1429> match) {
      class_238 var2 = this.girl.method_5829().method_1009(14.0, 6.0, 14.0);
      List var3 = this.girl.method_37908().method_8390(class_1429.class, var2, a -> a.method_5805() && match.test(a));
      if (var3.isEmpty()) {
         return false;
      } else {
         class_1429 var4 = (class_1429)var3.get(0);
         this.targetPos = var4.method_24515();
         return true;
      }
   }

   private boolean findBlock(Predicate<class_2680> match) {
      class_2338 var2 = this.girl.method_24515();
      class_2338 var3 = null;
      double var4 = Double.MAX_VALUE;

      for (class_2338 var7 : class_2338.method_10097(var2.method_10069(-14, -3, -14), var2.method_10069(14, 3, 14))) {
         if (match.test(this.girl.method_37908().method_8320(var7))) {
            double var8 = var2.method_10262(var7);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7.method_10062();
            }
         }
      }

      if (var3 == null) {
         return false;
      } else {
         this.targetPos = var3;
         return true;
      }
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.scene = null;
      this.targetPos = null;
      this.cooldown = 900 + this.girl.method_6051().method_43048(900);
   }

   private boolean isActive() {
      return !this.girl.isChoreBusy()
         && !this.girl.isLyingInBed()
         && !this.girl.method_24345()
         && !this.girl.isHeldStill()
         && this.girl.method_5968() == null
         && this.girl.isWanderLife();
   }

   public uP(xY girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
