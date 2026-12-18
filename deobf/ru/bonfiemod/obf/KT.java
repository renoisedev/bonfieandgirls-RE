package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1299;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_1972;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class KT {
   private static final List<KP> VILMA = girl(
      List.of(
         KP.bring("old_tape", class_1802.field_8144),
         KP.bring("spring", class_1802.field_8620),
         KP.bring("rabbit_ears", class_1802.field_8245),
         KP.situation("safe_room", KO.DEEP),
         KP.bring("fire_out", class_1802.field_8705),
         KP.visitVillage("old_pizzeria"),
         KP.visitBiome("dark_forest", class_1972.field_9475)
      )
   );
   private static final List<KP> FFOXY = girl(
      List.of(
         KP.bring("sweet_berries", class_1802.field_16998),
         KP.bring("glow_ink", class_1802.field_28410),
         KP.bring("curtain_cloth", class_1802.field_19059),
         KP.bring("stage_paint", class_1802.field_8330),
         KP.visitBiome("dark_forest", class_1972.field_9475),
         KP.visitBiome("lush_cave", class_1972.field_29218),
         KP.situation("night_roof", KO.HIGH)
      )
   );
   private static final List<KP> MARIE = girl(
      List.of(
         KP.bring("iron_block", class_1802.field_8773),
         KP.bring("netherite_scrap", class_1802.field_22021),
         KP.bring("honey_bottle", class_1802.field_20417),
         KP.bring("golden_carrot", class_1802.field_8071),
         KP.bring("shears", class_1802.field_8868),
         KP.bring("lantern", class_1802.field_16539),
         KP.bring("milk_bucket", class_1802.field_8103),
         KP.bring("totem", class_1802.field_8288),
         KP.bring("copper_block", class_1802.field_27071),
         KP.visitVillage("village"),
         KP.visitBiome("plains", class_1972.field_9451),
         KP.visitBiome("swamp", class_1972.field_9471),
         KP.visitBiome("grove", class_1972.field_34471),
         KP.visitBiome("old_growth", class_1972.field_35119),
         KP.visitBiome("stony_peaks", class_1972.field_34475),
         KP.situation("rain_together", KO.RAIN),
         KP.situation("pet_dog", KO.PET_DOG)
      )
   );
   private static final List<KP> BONFIE = girl(
      List.of(
         KP.bring("bamboo", class_1802.field_8648),
         KP.bring("cactus", class_1802.field_17520),
         KP.bring("tropical_fish", class_1802.field_8846),
         KP.bring("glow_berries", class_1802.field_28659),
         KP.bring("cake", class_1802.field_17534),
         KP.bring("firework", class_1802.field_8639),
         KP.bring("sunflower", class_1802.field_17525),
         KP.visitVillage("village"),
         KP.visitBiome("snow", class_1972.field_35117),
         KP.visitBiome("badlands", class_1972.field_9415),
         KP.visitBiome("cherry", class_1972.field_42720),
         KP.visitBiome("lush_caves", class_1972.field_29218),
         KP.visitBiome("deep_dark", class_1972.field_37543),
         KP.situation("mountain_top", KO.HIGH),
         KP.situation("rain_together", KO.RAIN),
         KP.situation("pet_dog", KO.PET_DOG),
         KP.defeat("elder_guardian", class_1299.field_6086)
      )
   );
   private static final List<KP> SIERA = girl(
      List.of(
         KP.bring("solid_bricks", class_1802.field_20395),
         KP.bring("heavy_reserve", class_1802.field_8773),
         KP.bring("work_anvil", class_1802.field_8782),
         KP.bring("after_training", class_1802.field_8176),
         KP.bring("clear_mind", class_1802.field_8103),
         KP.bring("steady_boots", class_1802.field_8370),
         KP.bring("strong_chain", class_1802.field_23983),
         KP.bring("smooth_step", class_1802.field_20389),
         KP.bring("proper_rest", class_1802.field_8789),
         KP.bring("shared_fire", class_1802.field_17346),
         KP.visitBiome("stone_shoulders", class_1972.field_34475),
         KP.visitBiome("open_horizon", class_1972.field_9449),
         KP.visitVillage("helping_hands"),
         KP.situation("high_breath", KO.HIGH),
         KP.situation("quiet_company", KO.CAMPFIRE),
         KP.defeat("shield_the_weak", class_1299.field_6105),
         KP.defeat("measured_force", class_1299.field_6134)
      )
   );
   private static final List<KP> FRENNI = girl(
      List.of(
         KP.bring("lily", class_1802.field_17514),
         KP.bring("amethyst", class_1802.field_27063),
         KP.bring("bamboo", class_1802.field_8648),
         KP.bring("music_disc", class_1802.field_8075),
         KP.bring("painting", class_1802.field_8892),
         KP.bring("enchanted_book", class_1802.field_8598),
         KP.bring("candle", class_1802.field_27024),
         KP.bring("torchflower", class_1802.field_42695),
         KP.bring("glow_berries", class_1802.field_28659),
         KP.visitVillage("village"),
         KP.visitBiome("cherry", class_1972.field_42720),
         KP.visitBiome("birch", class_1972.field_9412),
         KP.visitBiome("lush_caves", class_1972.field_29218),
         KP.visitBiome("dripstone", class_1972.field_28107),
         KP.visitBiome("meadow", class_1972.field_34470),
         KP.situation("stars_high", KO.HIGH),
         KP.situation("campfire_night", KO.CAMPFIRE)
      )
   );
   private static final List<KP> TSIRA = girl(
      List.of(
         KP.bring("warm_stone", class_1802.field_8354),
         KP.bring("herb_bundle", class_1802.field_28659),
         KP.bring("frog_friend", class_1802.field_8777),
         KP.visitBiome("swamp_home", class_1972.field_9471),
         KP.visitBiome("mangrove", class_1972.field_38748),
         KP.situation("sun_rock", KO.HIGH),
         KP.situation("campfire_nap", KO.CAMPFIRE)
      )
   );
   private static final List<KP> RORRE = girl(
      List.of(
         KP.bring("crystal", class_1802.field_27063),
         KP.bring("memory_chip", class_1802.field_8725),
         KP.bring("data_book", class_1802.field_8529),
         KP.situation("sky_link", KO.HIGH),
         KP.situation("deep_signal", KO.DEEP),
         KP.visitBiome("geode", class_1972.field_29218),
         KP.situation("human_sunset", KO.CAMPFIRE)
      )
   );
   private static final List<KP> TANGLE = girl(
      List.of(
         KP.bring("spool", class_1802.field_8276),
         KP.bring("stuffing", class_1802.field_19044),
         KP.bring("spare_button", class_1802.field_8780),
         KP.bring("seam_paint", class_1802.field_8330),
         KP.visitVillage("playmates"),
         KP.visitBiome("pink_grove", class_1972.field_42720),
         KP.situation("hang_upside", KO.HIGH)
      )
   );
   private static final List<KP> ELORA = girl(
      List.of(
         KP.bring("amethyst_cluster", class_1802.field_27069),
         KP.bring("pink_petals", class_1802.field_42696),
         KP.bring("glow_ink", class_1802.field_28410),
         KP.bring("rabbit_foot", class_1802.field_8073),
         KP.bring("spyglass", class_1802.field_27070),
         KP.bring("echo_shard", class_1802.field_38746),
         KP.bring("otherworld_disc", class_1802.field_35358),
         KP.bring("cherry_sapling", class_1802.field_42688),
         KP.bring("pink_candle", class_1802.field_27053),
         KP.visitVillage("village"),
         KP.visitBiome("cherry", class_1972.field_42720),
         KP.visitBiome("meadow", class_1972.field_34470),
         KP.visitBiome("flower_forest", class_1972.field_9414),
         KP.visitBiome("lush_caves", class_1972.field_29218),
         KP.visitBiome("grove", class_1972.field_34471),
         KP.situation("stars_high", KO.HIGH),
         KP.situation("campfire_night", KO.CAMPFIRE)
      )
   );
   private static final List<KP> FEXA = girl(
      List.of(
         KP.bring("nautilus", class_1802.field_8864),
         KP.bring("prismarine", class_1802.field_8662),
         KP.bring("ink", class_1802.field_8794),
         KP.bring("heart_of_sea", class_1802.field_8207),
         KP.bring("trident", class_1802.field_8547),
         KP.bring("scute", class_1802.field_8161),
         KP.bring("gold_block", class_1802.field_8494),
         KP.visitBiome("ocean", class_1972.field_9423),
         KP.visitBiome("mushroom", class_1972.field_9462),
         KP.visitBiome("desert", class_1972.field_9424),
         KP.visitBiome("deep_ocean", class_1972.field_9446),
         KP.visitBiome("warm_ocean", class_1972.field_9408),
         KP.visitBiome("ice_spikes", class_1972.field_9453),
         KP.situation("deep_dive", KO.DEEP),
         KP.situation("storm", KO.RAIN),
         KP.defeat("elder_guardian", class_1299.field_6086),
         KP.defeat("warden", class_1299.field_38095)
      )
   );
   private static final List<KP> FLUTTERSHY = girl(
      List.of(
         KP.bring("bunny_friend", class_1802.field_8179),
         KP.bring("bird_seed", class_1802.field_8317),
         KP.bring("flower_crown", class_1802.field_8491),
         KP.visitBiome("quiet_meadow", class_1972.field_9414),
         KP.visitBiome("cottage", class_1972.field_34470),
         KP.situation("animal_hug", KO.CAMPFIRE),
         KP.situation("butterfly_hill", KO.HIGH)
      )
   );
   private static final List<KP> POPPI = girl(
      List.of(
         KP.bring("pulse_redstone", class_1802.field_8725),
         KP.bring("practice_lever", class_1802.field_8865),
         KP.bring("spring_slime", class_1802.field_8777),
         KP.bring("practice_note", class_1802.field_8643),
         KP.visitBiome("open_track", class_1972.field_9449),
         KP.visitBiome("quiet_break", class_1972.field_34470),
         KP.situation("finish_line", KO.HIGH)
      )
   );
   private static final List<KP> ENNI = girl(
      List.of(
         KP.bring("wire_spool", class_1802.field_23983),
         KP.bring("new_face", class_1802.field_8693),
         KP.bring("party_hat", class_1802.field_8330),
         KP.bring("human_warmth", class_1802.field_8512),
         KP.situation("sky", KO.HIGH),
         KP.visitVillage("crowd"),
         KP.situation("cave_exit", KO.DEEP)
      )
   );
   private static final List<KP> ELIZA = girl(
      List.of(
         KP.bring("ice_cream", class_1802.field_8543),
         KP.bring("balloon", class_1802.field_8264),
         KP.bring("big_top", class_1802.field_19058),
         KP.bring("applause", class_1802.field_8643),
         KP.situation("spotlight", KO.HIGH),
         KP.visitVillage("circus_town"),
         KP.visitBiome("daddy", class_1972.field_35117)
      )
   );
   private static final List<KP> LOLBIT = girl(
      List.of(
         KP.bring("cash", class_1802.field_8687),
         KP.bring("wire", class_1802.field_27022),
         KP.bring("monitor", class_1802.field_8537),
         KP.bring("paint", class_1802.field_8492),
         KP.visitVillage("market"),
         KP.visitBiome("glitch_island", class_1972.field_9462),
         KP.situation("antenna", KO.HIGH)
      )
   );
   private static final List<KP> MAKIMA = girl(
      List.of(
         KP.bring("written_report", class_1802.field_8529),
         KP.visitBiome("forest_inspection", class_1972.field_9409),
         KP.bring("quiet_dinner", class_1802.field_8176),
         KP.bring("red_tulip", class_1802.field_17502),
         KP.bring("area_map", class_1802.field_8895),
         KP.bring("record_evening", class_1802.field_8144),
         KP.bring("armor_inspection", class_1802.field_8523),
         KP.bring("honey_tea", class_1802.field_20417),
         KP.visitVillage("village_visit"),
         KP.visitBiome("river_sunset", class_1972.field_9438)
      )
   );
   private static final List<KP> KABOOM = List.of(
      KP.bring("kaboom_powder", class_1802.field_8054),
      KP.bring("kaboom_firework", class_1802.field_8639),
      KP.bring("kaboom_campfire", class_1802.field_17346),
      KP.visitBiome("kaboom_flower_trip", class_1972.field_9414),
      KP.visitVillage("kaboom_good_neighbors")
   );
   private static final List<KP> LUCIA = girl(
      List.of(
         KP.bring("bone", class_1802.field_8606),
         KP.bring("rotten_flesh", class_1802.field_8511),
         KP.bring("flint", class_1802.field_8145),
         KP.bring("gunpowder", class_1802.field_8054),
         KP.bring("spider_eye", class_1802.field_8680),
         KP.bring("cooked_beef", class_1802.field_8176),
         KP.bring("bow", class_1802.field_8102),
         KP.visitBiome("taiga", class_1972.field_9420),
         KP.visitBiome("old_growth", class_1972.field_35119),
         KP.visitBiome("dark_forest", class_1972.field_9475),
         KP.visitBiome("swamp", class_1972.field_9471),
         KP.visitBiome("deep_dark", class_1972.field_37543),
         KP.visitBiome("snow", class_1972.field_35117),
         KP.situation("campfire_night", KO.CAMPFIRE),
         KP.situation("storm", KO.RAIN),
         KP.situation("pet_dog", KO.PET_DOG),
         KP.situation("deep_dive", KO.DEEP)
      )
   );
   private static final List<KP> NILE = girl(
      List.of(
         KP.bring("chiseled_sandstone", class_1802.field_8552),
         KP.bring("golden_helmet", class_1802.field_8862),
         KP.bring("spyglass", class_1802.field_27070),
         KP.bring("cooked_cod", class_1802.field_8373),
         KP.visitBiome("desert", class_1972.field_9424),
         KP.visitBiome("badlands", class_1972.field_9415),
         KP.visitBiome("warm_ocean", class_1972.field_9408),
         KP.situation("pet_cat", KO.PET_CAT),
         KP.situation("throne_high", KO.HIGH)
      )
   );
   private static final List<KP> ANKHA = girl(
      List.of(
         KP.bring("gold_tribute", class_1802.field_8494),
         KP.bring("scarab", class_1802.field_8687),
         KP.bring("papyrus", class_1802.field_17531),
         KP.visitBiome("pyramid", class_1972.field_9424),
         KP.visitBiome("nile", class_1972.field_9438),
         KP.situation("sun_throne", KO.HIGH),
         KP.visitVillage("cat_court")
      )
   );
   private static final List<KP> FFREDDY = girl(
      List.of(
         KP.bring("cake", class_1802.field_17534),
         KP.bring("lucky_paw", class_1802.field_8073),
         KP.bring("finale", class_1802.field_8639),
         KP.bring("snack_break", class_1802.field_8423),
         KP.visitVillage("full_house"),
         KP.visitBiome("flower_stage", class_1972.field_9414),
         KP.situation("after_party", KO.CAMPFIRE)
      )
   );
   private static final List<KP> FEMMI = girl(
      List.of(
         KP.bring("wheat", class_1802.field_8861),
         KP.bring("horn", class_1802.field_39057),
         KP.bring("emerald", class_1802.field_8687),
         KP.bring("bread", class_1802.field_8229),
         KP.bring("amethyst", class_1802.field_27063),
         KP.bring("leather", class_1802.field_8745),
         KP.bring("wool", class_1802.field_19044),
         KP.bring("lantern", class_1802.field_16539),
         KP.bring("berries", class_1802.field_16998),
         KP.bring("copper", class_1802.field_27022)
      )
   );
   private static final List<KP> BALLORA = girl(
      List.of(
         KP.bring("music_box", class_1802.field_8565),
         KP.bring("crystal_chime", class_1802.field_27063),
         KP.bring("blue_orchid", class_1802.field_17499),
         KP.bring("tuning", class_1802.field_8643),
         KP.visitBiome("ice_rink", class_1972.field_9453),
         KP.situation("deep_quiet", KO.DEEP),
         KP.situation("moon_stage", KO.HIGH)
      )
   );
   private static final List<KP> CHIKU = girl(
      List.of(
         KP.bring("honey", class_1802.field_20417),
         KP.bring("cocoa", class_1802.field_8116),
         KP.bring("melon", class_1802.field_8497),
         KP.bring("sweet_berries", class_1802.field_16998),
         KP.bring("pumpkin_pie", class_1802.field_8741),
         KP.bring("golden_carrot", class_1802.field_8071),
         KP.bring("mushroom_stew", class_1802.field_8208),
         KP.bring("golden_apple", class_1802.field_8463),
         KP.bring("honeycomb", class_1802.field_20414),
         KP.visitVillage("village"),
         KP.visitBiome("jungle", class_1972.field_9417),
         KP.visitBiome("flower_forest", class_1972.field_9414),
         KP.visitBiome("taiga", class_1972.field_9420),
         KP.visitBiome("savanna", class_1972.field_9449),
         KP.visitBiome("mushroom_island", class_1972.field_9462),
         KP.situation("campfire_night", KO.CAMPFIRE),
         KP.situation("pet_cat", KO.PET_CAT)
      )
   );
   private static final List<KP> GOLDIE = girl(
      List.of(
         KP.bring("glowstone_dust", class_1802.field_8601),
         KP.bring("soul_lantern", class_1802.field_22016),
         KP.bring("gold_ingot", class_1802.field_8695),
         KP.bring("amethyst_shard", class_1802.field_27063),
         KP.bring("black_wool", class_1802.field_19059),
         KP.bring("clock", class_1802.field_8557),
         KP.bring("spyglass", class_1802.field_27070),
         KP.bring("music_disc_11", class_1802.field_8731),
         KP.visitBiome("dark_forest", class_1972.field_9475),
         KP.visitBiome("deep_dark", class_1972.field_37543),
         KP.visitBiome("soul_sand_valley", class_1972.field_22076),
         KP.visitBiome("basalt_deltas", class_1972.field_23859),
         KP.visitVillage("village"),
         KP.situation("campfire_night", KO.CAMPFIRE),
         KP.situation("storm", KO.RAIN),
         KP.situation("deep_dive", KO.DEEP)
      )
   );
   private static final List<KP> SKELLIGA = List.of(
      KP.bring("skelliga_experience", class_1802.field_8287),
      KP.bring("skelliga_echo", class_1802.field_38746),
      KP.bring("skelliga_shield", class_1802.field_8255),
      KP.visitBiome("skelliga_forest_watch", class_1972.field_9475),
      KP.visitVillage("skelliga_safe_village")
   );
   private static final List<KP> SAMMY = girl(
      List.of(
         KP.bring("trick_paper", class_1802.field_8407),
         KP.bring("silk_wool", class_1802.field_19045),
         KP.bring("spotlight", class_1802.field_27024),
         KP.bring("trick_amethyst", class_1802.field_27063),
         KP.visitBiome("quiet_bamboo", class_1972.field_9440),
         KP.situation("backstage_fire", KO.CAMPFIRE),
         KP.visitVillage("small_audience")
      )
   );
   private static final List<KP> RUBIE = girl(
      List.of(
         KP.bring("golden_carrot", class_1802.field_8071),
         KP.bring("bread", class_1802.field_8229),
         KP.bring("flower_pot", class_1802.field_8074),
         KP.bring("rabbit_hide", class_1802.field_8245),
         KP.bring("hay_block", class_1802.field_17528),
         KP.bring("lantern", class_1802.field_16539),
         KP.bring("painting", class_1802.field_8892),
         KP.bring("chirp_disc", class_1802.field_8623),
         KP.visitBiome("sunflower_plains", class_1972.field_9455),
         KP.visitBiome("meadow", class_1972.field_34470),
         KP.visitBiome("birch_forest", class_1972.field_9412),
         KP.visitBiome("savanna", class_1972.field_9449),
         KP.visitVillage("village"),
         KP.situation("campfire_night", KO.CAMPFIRE),
         KP.situation("rain_together", KO.RAIN),
         KP.situation("pet_dog", KO.PET_DOG)
      )
   );
   private static final List<KP> MALO = girl(
      List.of(
         KP.bring("echo_shard", class_1802.field_38746),
         KP.bring("skeleton_skull", class_1802.field_8398),
         KP.bring("sculk", class_1802.field_37523),
         KP.bring("black_candle", class_1802.field_27062),
         KP.visitBiome("deep_dark", class_1972.field_37543),
         KP.visitBiome("dark_forest", class_1972.field_9475),
         KP.visitBiome("swamp", class_1972.field_9471),
         KP.situation("storm", KO.RAIN),
         KP.situation("deep_dive", KO.DEEP)
      )
   );
   private static final List<KP> CELESTIA = girl(
      List.of(
         KP.bring("tribute_diamond", class_1802.field_8477),
         KP.bring("tribute_emerald", class_1802.field_8733),
         KP.bring("golden_crown", class_1802.field_8862),
         KP.bring("chorus", class_1802.field_8233),
         KP.visitBiome("cherry_court", class_1972.field_42720),
         KP.visitBiome("her_end", class_1972.field_9442),
         KP.situation("throne_view", KO.HIGH),
         KP.defeat("dragon_usurper", class_1299.field_6116)
      )
   );
   private static final List<KP> NYX = List.of(
      KP.bring("nyx_pearl", class_1802.field_8634),
      KP.bring("nyx_crystal", class_1802.field_27063),
      KP.bring("nyx_soft_rest", class_1802.field_19044),
      KP.visitBiome("nyx_highlands", class_1972.field_34475),
      KP.visitVillage("nyx_quiet_stop")
   );
   private static final List<KP> ROXY = girl(
      List.of(
         KP.bring("amethyst_shard", class_1802.field_27063),
         KP.bring("note_block", class_1802.field_8643),
         KP.bring("jukebox", class_1802.field_8565),
         KP.bring("sugar", class_1802.field_8479),
         KP.visitVillage("village"),
         KP.visitBiome("badlands", class_1972.field_9415),
         KP.visitBiome("desert", class_1972.field_9424),
         KP.situation("stars_high", KO.HIGH),
         KP.situation("campfire_night", KO.CAMPFIRE)
      )
   );
   private static final List<KP> MIKO = girl(
      List.of(
         KP.bring("book", class_1802.field_8529),
         KP.bring("bell", class_1802.field_16315),
         KP.bring("lantern", class_1802.field_16539),
         KP.bring("cherry_leaves", class_1802.field_42694),
         KP.visitBiome("cherry", class_1972.field_42720),
         KP.visitBiome("flower_forest", class_1972.field_9414),
         KP.visitBiome("peaks", class_1972.field_34474),
         KP.situation("rain", KO.RAIN),
         KP.situation("view_high", KO.HIGH)
      )
   );
   private static final List<KP> ARI = girl(
      List.of(
         KP.bring("spare_arrows", class_1802.field_8107),
         KP.bring("signal_crystal", class_1802.field_27063),
         KP.bring("patrol_compass", class_1802.field_8251),
         KP.bring("field_straps", class_1802.field_8745),
         KP.bring("dry_ration", class_1802.field_8176),
         KP.bring("quiet_lamp", class_1802.field_16539),
         KP.bring("wolf_supplies", class_1802.field_8606),
         KP.bring("blank_report", class_1802.field_8674),
         KP.bring("field_clock", class_1802.field_8557),
         KP.bring("iron_reserve", class_1802.field_8620),
         KP.visitBiome("conifer_post", class_1972.field_9420),
         KP.visitBiome("snow_patrol", class_1972.field_9454),
         KP.visitVillage("safe_town"),
         KP.situation("moon_ridge", KO.HIGH),
         KP.situation("shift_fire", KO.CAMPFIRE),
         KP.defeat("silent_archer", class_1299.field_6137),
         KP.defeat("web_scout", class_1299.field_6079)
      )
   );
   private static final List<KP> RENAMON = girl(
      List.of(
         KP.bring("honey_bottle", class_1802.field_20417),
         KP.bring("cherry_sapling", class_1802.field_42688),
         KP.bring("feather", class_1802.field_8153),
         KP.bring("sweet_berries", class_1802.field_16998),
         KP.visitBiome("cherry", class_1972.field_42720),
         KP.visitBiome("taiga", class_1972.field_9420),
         KP.visitBiome("bamboo", class_1972.field_9440),
         KP.situation("campfire_night", KO.CAMPFIRE),
         KP.situation("stars_high", KO.HIGH)
      )
   );

   private static List<KP> milestones() {
      return List.of(
         KP.visitDimension("nether", class_1937.field_25180),
         KP.visitDimension("end", class_1937.field_25181),
         KP.deed("ride_music", KO.RIDE_MUSIC),
         KP.defeat("wither", class_1299.field_6119),
         KP.deed("furnish", KO.FURNISH)
      );
   }

   public static KP byId(GirlEntity girl, String id) {
      for (KP var3 : forGirl(girl)) {
         if (var3.id().equals(id)) {
            return var3;
         }
      }

      return null;
   }

   public static List<KP> forGirl(GirlEntity girl) {
      return girl instanceof xY var1 ? forVariant(var1.getVariant()) : BONFIE;
   }

   public static KP byAssetId(String assetId, String id) {
      for (KP var3 : forAssetId(assetId)) {
         if (var3.id().equals(id)) {
            return var3;
         }
      }

      return null;
   }

   private static List<KP> girl(List<KP> own) {
      ArrayList var1 = new ArrayList(own);
      var1.addAll(milestones());
      return List.copyOf(var1);
   }

   public static List<KP> forAssetId(String assetId) {
      if ("bonfie".equals(assetId)) {
         return BONFIE;
      } else {
         for (CompanionVariant var4 : CompanionVariant.values()) {
            if (var4.getId().equals(assetId)) {
               return forVariant(var4);
            }
         }

         return List.of();
      }
   }

   private static List<KP> forVariant(CompanionVariant variant) {
      return switch (variant) {
         case CHIKU -> CHIKU;
         case FEXA -> FEXA;
         case FRENNI -> FRENNI;
         case MARIE -> MARIE;
         case ELORA -> ELORA;
         case LUCIA -> LUCIA;
         case RUBIE -> RUBIE;
         case GOLDIE -> GOLDIE;
         case MALO -> MALO;
         case RENAMON -> RENAMON;
         case ROXY -> ROXY;
         case MIKO -> MIKO;
         case NILE -> NILE;
         case SAMMY -> SAMMY;
         case POPPI -> POPPI;
         case CELESTIA -> CELESTIA;
         case BALLORA -> BALLORA;
         case FFREDDY -> FFREDDY;
         case FFOXY -> FFOXY;
         case LOLBIT -> LOLBIT;
         case ANKHA -> ANKHA;
         case VILMA -> VILMA;
         case ELIZA -> ELIZA;
         case ENNI -> ENNI;
         case FLUTTERSHY -> FLUTTERSHY;
         case RORRE -> RORRE;
         case TSIRA -> TSIRA;
         case ARI -> ARI;
         case SIERA -> SIERA;
         case FEMMI -> FEMMI;
         case MAKIMA -> MAKIMA;
         case TANGLE -> TANGLE;
         case NYX -> NYX;
         case SKELLIGA -> SKELLIGA;
         case KABOOM -> KABOOM;
      };
   }

   private KT() {
   }

   public static List<List<KP>> all() {
      return List.of(
         BONFIE,
         CHIKU,
         FEXA,
         FRENNI,
         MARIE,
         ELORA,
         LUCIA,
         RUBIE,
         GOLDIE,
         MALO,
         RENAMON,
         ROXY,
         MIKO,
         NILE,
         SAMMY,
         POPPI,
         CELESTIA,
         BALLORA,
         FFREDDY,
         FFOXY,
         LOLBIT,
         TANGLE,
         ANKHA,
         VILMA,
         ELIZA,
         ENNI,
         FLUTTERSHY,
         RORRE,
         TSIRA,
         ARI,
         SIERA,
         FEMMI,
         MAKIMA,
         NYX,
         SKELLIGA,
         KABOOM
      );
   }
}
