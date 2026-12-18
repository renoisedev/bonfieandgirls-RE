package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1813;
import net.minecraft.class_1814;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7706;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4174.class_4175;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.software.GirlSoftware;
import ru.bonfiemod.guitar.GuitarSong;

public final class CH {
   public static final Cw ARI_SOFTWARE = software("ari");
   public static final Cq FFREDDY_FEATURE = assembly("ffreddy", Cp.FEATURE);
   public static final Cq MIKO_FEATURE = assembly("miko", Cp.FEATURE);
   public static final Cq BALLORA_FEATURE = assembly("ballora", Cp.FEATURE);
   public static final class_1792 ROBOT_ASSEMBLED = registerItem("robot_assembled");
   public static final Cq CHIKU_FEATURE = assembly("chiku", Cp.FEATURE);
   public static final Cq FLUTTERSHY_MATERIAL = assembly("fluttershy", Cp.MATERIAL);
   public static final class_1792 CARE_RAG = registerItem("care_rag");
   public static final Cx NYX_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "nyx_spawn_egg"), new Cx(tU.NYX, 2564917, 12223466, "nyx", new class_1793())
   );
   public static final class_1792 LEGENDARY_UPGRADE = (class_1792)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "legendary_upgrade"),
      new CC(new class_1793().method_7889(1).method_24359().method_7894(class_1814.field_8904))
   );
   public static final Cv RUBIE_PLUSH = plush("rubie");
   public static final Cx FEXA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "fexa_spawn_egg"), new Cx(tU.FEXA, 13125455, 15918037, "fexa", new class_1793())
   );
   public static final Cx ENNI_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "enni_spawn_egg"), new Cx(tU.ENNI, 9208996, 15261904, "enni", new class_1793())
   );
   public static final Cu FLAMETHROWER_MODULE = registerModule("flamethrower_module", Ct.FLAMETHROWER);
   public static final Cx VILMA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "vilma_spawn_egg"), new Cx(tU.VILMA, 8292932, 3812898, "vilma", new class_1793())
   );
   public static final Cx SIERA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "siera_spawn_egg"), new Cx(tU.SIERA, 7360680, 12625892, "siera", new class_1793())
   );
   public static final Cx ROXY_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "roxy_spawn_egg"), new Cx(tU.ROXY, 12362213, 5898398, "roxy", new class_1793())
   );
   public static final class_1792 AREA_SELECTOR = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "area_selector"), new BX(new class_1793().method_7889(1))
   );
   public static final Cq LUCIA_FEATURE = assembly("lucia", Cp.FEATURE);
   public static final Cq SKELLIGA_FEATURE = assembly("skelliga", Cp.FEATURE);
   public static final Cw RENAMON_SOFTWARE = software("renamon");
   public static final Ce BIRTHDAY_HAT_PURPLE = birthdayHat("birthday_hat_purple", Cd.PURPLE);
   public static final Cx CHIKU_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "chiku_spawn_egg"), new Cx(tU.CHIKU, 16245370, 15238460, "chiku", new class_1793())
   );
   public static final Cq MARIE_FEATURE = assembly("marie", Cp.FEATURE);
   public static final Cw LUCIA_SOFTWARE = software("lucia");
   public static final Cq FEXA_MATERIAL = assembly("fexa", Cp.MATERIAL);
   public static final Cw TSIRA_SOFTWARE = software("tsira");
   public static final Cw MARIE_SOFTWARE = software("marie");
   public static final Cq TSIRA_MATERIAL = assembly("tsira", Cp.MATERIAL);
   public static final Cq TANGLE_MATERIAL = assembly("tangle", Cp.MATERIAL);
   public static final class_1792 REPAIR_KIT = registerItem("repair_kit");
   public static final Cv ARI_PLUSH = plush("ari");
   public static final Cq RENAMON_FEATURE = assembly("renamon", Cp.FEATURE);
   public static final Cv SIERA_PLUSH = plush("siera");
   public static final class_1792 CALENDAR = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "calendar"), new Ch(new class_1793().method_7889(1))
   );
   public static final class_1813 GUITAR_BUNNY_BLAST_DISC = (class_1813)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "guitar_bunny_blast_disc"),
      new Cz(10, Hn.MUSIC_DISC_BUNNY_BLAST, new class_1793().method_7889(1).method_7894(class_1814.field_8903), 390, false)
   );
   public static final class_1761 MIND_BLOCKS_GROUP = (class_1761)class_2378.method_39197(
      class_7923.field_44687,
      CH.MIND_BLOCKS_KEY,
      FabricItemGroup.builder()
         .method_47320(() -> new class_1799(bs.ROBOT_HULL_BONFIE))
         .method_47321(class_2561.method_43471("itemGroup.bonfie.mind_blocks"))
         .method_47324()
   );
   public static final Cw CELESTIA_SOFTWARE = software("celestia");
   public static final BV MEMORY_RING = (BV)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "memory_ring"), new BV(BU.RING, new class_1793().method_7889(1))
   );
   public static final Cx ANKHA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "ankha_spawn_egg"), new Cx(tU.ANKHA, 15909198, 3037864, "ankha", new class_1793())
   );
   private static final Map<GuitarSong, class_1813> GUITAR_EXTRA_DISCS = registerGuitarDiscs();
   public static final Cq GOLDIE_FEATURE = assembly("goldie", Cp.FEATURE);
   public static final Cw CHIKU_SOFTWARE = software("chiku");
   public static final Cv FFOXY_PLUSH = plush("ffoxy");
   public static final Cv NILE_PLUSH = plush("nile");
   public static final Cv ANKHA_PLUSH = plush("ankha");
   public static final Cq MIKO_MATERIAL = assembly("miko", Cp.MATERIAL);
   public static final Cq FLUTTERSHY_FEATURE = assembly("fluttershy", Cp.FEATURE);
   public static final Cw ANKHA_SOFTWARE = software("ankha");
   public static final Cx FRENNI_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "frenni_spawn_egg"), new Cx(tU.FRENNI, 9067067, 14727562, "frenni", new class_1793())
   );
   public static final Cu UNIVERSAL_MODULE = registerModule("universal_module", Ct.UNIVERSAL);
   public static final class_1792 CHEST_SORTER = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "chest_sorter"), new Ci(new class_1793().method_7889(1))
   );
   public static final Cq ELORA_FEATURE = assembly("elora", Cp.FEATURE);
   public static final Cx TANGLE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "tangle_spawn_egg"), new Cx(tU.TANGLE, 16183026, 14702236, "tangle", new class_1793())
   );
   public static final class_1792 CELESTIA_WINE_BOTTLE = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "celestia_wine_bottle"), new class_1792(new class_1793().method_7889(16))
   );
   public static final class_1792 CHRONICLE_BOOK = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "chronicle_book"), new Cj(new class_1793().method_7889(1))
   );
   public static final Cx SAMMY_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "sammy_spawn_egg"), new Cx(tU.SAMMY, 8469801, 15316828, "sammy", new class_1793())
   );
   public static final Cv ELORA_PLUSH = plush("elora");
   public static final class_1813 GUITAR_GASMIC_DISC = (class_1813)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "guitar_gasmic_disc"),
      new Cz(13, Hn.MUSIC_DISC_GUTAR_GASMIC, new class_1793().method_7889(1).method_7894(class_1814.field_8903), 159, false)
   );
   public static final Cx POPPI_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "poppi_spawn_egg"), new Cx(tU.POPPI, 15984084, 14762573, "poppi", new class_1793())
   );
   public static final Cv KABOOM_PLUSH = plush("kaboom");
   public static final class_1792 CARE_BROOM = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "care_broom"), new Cg(new class_1793().method_7889(1))
   );
   public static final Cv ROXY_PLUSH = plush("roxy");
   public static final Cq SIERA_MATERIAL = assembly("siera", Cp.MATERIAL);
   public static final Cw VILMA_SOFTWARE = software("vilma");
   public static final class_5321<class_1761> MIND_BLOCKS_KEY = class_5321.method_29179(
      class_7923.field_44687.method_30517(), new class_2960("bonfie", "mind_blocks")
   );
   public static final Cx RUBIE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "rubie_spawn_egg"), new Cx(tU.RUBIE, 1905941, 10971241, "rubie", new class_1793())
   );
   public static final Cv MIKO_PLUSH = plush("miko");
   public static final class_1792 RING_BAND = registerItem("ring_band");
   public static final Cw FRENNI_SOFTWARE = software("frenni");
   public static final Cv BALLORA_PLUSH = plush("ballora");
   public static final Cq ROXY_MATERIAL = assembly("roxy", Cp.MATERIAL);
   public static final class_1792 RING_GEM = registerItem("ring_gem");
   public static final Ce BIRTHDAY_HAT_YELLOW = birthdayHat("birthday_hat_yellow", Cd.YELLOW);
   public static final Cv ELIZA_PLUSH = plush("eliza");
   public static final Cx FLUTTERSHY_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "fluttershy_spawn_egg"), new Cx(tU.FLUTTERSHY, 16179834, 16230608, "fluttershy", new class_1793())
   );
   public static final Cq FFOXY_FEATURE = assembly("ffoxy", Cp.FEATURE);
   public static final Ca PARTY_WHISTLE = birthdayGift("party_whistle", BZ.WHISTLE);
   public static final Cq RENAMON_MATERIAL = assembly("renamon", Cp.MATERIAL);
   public static final Cq VILMA_MATERIAL = assembly("vilma", Cp.MATERIAL);
   public static final Cv ENNI_PLUSH = plush("enni");
   public static final Cx KABOOM_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "kaboom_spawn_egg"), new Cx(tU.KABOOM, 7712073, 14282900, "kaboom", new class_1793())
   );
   public static final Cv VILMA_PLUSH = plush("vilma");
   public static final Cv FLUTTERSHY_PLUSH = plush("fluttershy");
   public static final Cv FRENNI_PLUSH = plush("frenni");
   public static final Cv RORRE_PLUSH = plush("rorre");
   public static final Cw ELIZA_SOFTWARE = software("eliza");
   public static final class_1813 GUITAR_SOULMATE_DISC = (class_1813)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "guitar_soulmate_disc"),
      new Cz(14, Hn.MUSIC_DISC_MY_SOULMATE, new class_1793().method_7889(1).method_7894(class_1814.field_8903), 184, false)
   );
   public static final Cq MALO_FEATURE = assembly("malo", Cp.FEATURE);
   public static final Cv BONFIE_PLUSH = plush("bonfie");
   public static final Cw SKELLIGA_SOFTWARE = software("skelliga");
   public static final Cq MARIE_MATERIAL = assembly("marie", Cp.MATERIAL);
   public static final Cu LOOT_MODULE = registerModule("loot_module", Ct.LOOT);
   public static final class_1792 CELESTIA_WINE_GLASS = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "celestia_wine_glass"), new class_1792(new class_1793().method_7889(16))
   );
   public static final Cq FFOXY_MATERIAL = assembly("ffoxy", Cp.MATERIAL);
   public static final Cq MALO_MATERIAL = assembly("malo", Cp.MATERIAL);
   public static final Cq KABOOM_MATERIAL = assembly("kaboom", Cp.MATERIAL);
   public static final Cv FEXA_PLUSH = plush("fexa");
   public static final Cx MIKO_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "miko_spawn_egg"), new Cx(tU.MIKO, 15899306, 10490900, "miko", new class_1793())
   );
   public static final Ca CONFETTI_POPPER = birthdayGift("confetti_popper", BZ.POPPER);
   public static final class_1792 GUIDEBOOK = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "guidebook"), new Cy(new class_1793().method_7889(1))
   );
   public static final Cw FFREDDY_SOFTWARE = software("ffreddy");
   public static final class_1813 GUITAR_RABBIT_HOLE_DISC = (class_1813)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "guitar_rabbit_hole_disc"),
      new Cz(15, Hn.MUSIC_DISC_INTO_RABBIT_HOLE, new class_1793().method_7889(1).method_7894(class_1814.field_8903), 148, false)
   );
   public static final Cx LUCIA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "lucia_spawn_egg"), new Cx(tU.LUCIA, 2761762, 4089098, "lucia", new class_1793())
   );
   public static final Cx TSIRA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "tsira_spawn_egg"), new Cx(tU.TSIRA, 6070344, 14264368, "tsira", new class_1793())
   );
   public static final class_1792 BIRTHDAY_GEM = registerItem("birthday_gem");
   public static final Cx ARI_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "ari_spawn_egg"), new Cx(tU.ARI, 5734287, 14541804, "ari", new class_1793())
   );
   public static final Cv SAMMY_PLUSH = plush("sammy");
   public static final class_5321<class_1761> PARTS_KEY = class_5321.method_29179(class_7923.field_44687.method_30517(), new class_2960("bonfie", "parts"));
   public static final Cq ELIZA_FEATURE = assembly("eliza", Cp.FEATURE);
   public static final class_1792 ROBOT_EYE = registerItem("robot_eye");
   public static final Cq TSIRA_FEATURE = assembly("tsira", Cp.FEATURE);
   public static final Cq GOLDIE_MATERIAL = assembly("goldie", Cp.MATERIAL);
   public static final Cv MALO_PLUSH = plush("malo");
   public static final Cq ELIZA_MATERIAL = assembly("eliza", Cp.MATERIAL);
   public static final Cv LOLBIT_PLUSH = plush("lolbit");
   public static final Cx ELORA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "elora_spawn_egg"), new Cx(tU.ELORA, 15194338, 12873371, "elora", new class_1793())
   );
   public static final class_1792 ROBOT_HEART = registerItem("robot_heart");
   public static final class_1792 WATERING_CAN = registerItem("watering_can", new class_1793().method_7889(1).method_7895(21));
   public static final Cq SKELLIGA_MATERIAL = assembly("skelliga", Cp.MATERIAL);
   public static final Cw NILE_SOFTWARE = software("nile");
   public static final Cq ELORA_MATERIAL = assembly("elora", Cp.MATERIAL);
   public static final Cx NILE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "nile_spawn_egg"), new Cx(tU.NILE, 4930915, 15909424, "nile", new class_1793())
   );
   public static final Cq ARI_MATERIAL = assembly("ari", Cp.MATERIAL);
   public static final Cq FEXA_FEATURE = assembly("fexa", Cp.FEATURE);
   public static final Cw NYX_SOFTWARE = software("nyx");
   public static final Cq FEMMI_FEATURE = assembly("femmi", Cp.FEATURE);
   public static final Cq ENNI_MATERIAL = assembly("enni", Cp.MATERIAL);
   public static final Cq SIERA_FEATURE = assembly("siera", Cp.FEATURE);
   public static final Cw POPPI_SOFTWARE = software("poppi");
   public static final Cq KABOOM_FEATURE = assembly("kaboom", Cp.FEATURE);
   public static final Cu SNIPER_MODULE = (Cu)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "sniper_module"), new Cu(Ct.SNIPER, new class_1793())
   );
   public static final class_1813 GUITAR_NEVER_LEAVE_DISC = (class_1813)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "guitar_never_leave_disc"),
      new Cz(11, Hn.MUSIC_DISC_NEVER_LEAVE, new class_1793().method_7889(1).method_7894(class_1814.field_8903), 263, false)
   );
   public static final Ce BIRTHDAY_HAT_BLUE = birthdayHat("birthday_hat_blue", Cd.BLUE);
   public static final Cq CELESTIA_FEATURE = assembly("celestia", Cp.FEATURE);
   public static final class_1761 PARTS_GROUP = (class_1761)class_2378.method_39197(
      class_7923.field_44687,
      PARTS_KEY,
      FabricItemGroup.builder()
         .method_47320(() -> new class_1799(CH.ROBOT_HEAD))
         .method_47321(class_2561.method_43471("itemGroup.bonfie.parts"))
         .method_47324()
   );
   public static final Cq CELESTIA_MATERIAL = assembly("celestia", Cp.MATERIAL);
   public static final Cv GOLDIE_PLUSH = plush("goldie");
   public static final Cq NYX_MATERIAL = assembly("nyx", Cp.MATERIAL);
   public static final Cq RORRE_MATERIAL = assembly("rorre", Cp.MATERIAL);
   public static final CD MALO_PHONE = (CD)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "malo_phone"), new CD(new class_1793().method_7889(1))
   );
   public static final Cu FORCE_SHIELD_MODULE = registerModule("force_shield_module", Ct.FORCE_SHIELD);
   public static final class_1792 ROBOT_ARM = registerItem("robot_arm");
   public static final Cw LOLBIT_SOFTWARE = software("lolbit");
   public static final class_1792 THERMAL_PASTE = registerItem("thermal_paste", new class_1793().method_7889(1).method_7895(12));
   public static final Cv SKELLIGA_PLUSH = plush("skelliga");
   public static final Cq TANGLE_FEATURE = assembly("tangle", Cp.FEATURE);
   public static final Cq NILE_FEATURE = assembly("nile", Cp.FEATURE);
   public static final Cq BONFIE_FEATURE = assembly("bonfie", Cp.FEATURE);
   public static final Cx MARIE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "marie_spawn_egg"), new Cx(tU.MARIE, 1973794, 13646406, "marie", new class_1793())
   );
   public static final Cw RUBIE_SOFTWARE = software("rubie");
   public static final Cx RENAMON_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "renamon_spawn_egg"), new Cx(tU.RENAMON, 16304232, 7882888, "renamon", new class_1793())
   );
   public static final Cq ARI_FEATURE = assembly("ari", Cp.FEATURE);
   public static final Cq SAMMY_MATERIAL = assembly("sammy", Cp.MATERIAL);
   public static final Cw ENNI_SOFTWARE = software("enni");
   public static final Cq CHIKU_MATERIAL = assembly("chiku", Cp.MATERIAL);
   public static final Cx LOLBIT_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "lolbit_spawn_egg"), new Cx(tU.LOLBIT, 15760675, 2826042, "lolbit", new class_1793())
   );
   public static final Cq LOLBIT_MATERIAL = assembly("lolbit", Cp.MATERIAL);
   public static final Cx MAKIMA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "makima_spawn_egg"), new Cx(tU.MAKIMA, 11949122, 15259578, "makima", new class_1793())
   );
   public static final class_1792 ROBOT_AI = registerItem("robot_ai");
   public static final class_1792 DEVOTION_RING = registerItem("devotion_ring");
   public static final Cw FFOXY_SOFTWARE = software("ffoxy");
   public static final Cx FFOXY_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "ffoxy_spawn_egg"), new Cx(tU.FFOXY, 16052464, 15888294, "ffoxy", new class_1793())
   );
   public static final class_1792 ROBOT_REACTOR = registerItem("robot_reactor");
   public static final Cq LUCIA_MATERIAL = assembly("lucia", Cp.MATERIAL);
   public static final Cv POPPI_PLUSH = plush("poppi");
   public static final Cx BONFIE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "bonfie_spawn_egg"), new Cx(tU.BONFIE, 16238297, 11880795, "bonfie", new class_1793())
   );
   public static final Cq RUBIE_MATERIAL = assembly("rubie", Cp.MATERIAL);
   public static final class_1792 AIR_FRESHENER = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "air_freshener"), new BW(new class_1793().method_7889(1).method_7895(21))
   );
   public static final class_1792 LEGENDARY_CORE = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "legendary_core"), new class_1792(new class_1793().method_24359().method_7894(class_1814.field_8904))
   );
   public static final Ce BIRTHDAY_HAT_GREEN = birthdayHat("birthday_hat_green", Cd.GREEN);
   public static final Cq RORRE_FEATURE = assembly("rorre", Cp.FEATURE);
   public static final Cw FEMMI_SOFTWARE = software("femmi");
   public static final class_1792 LEGENDARY_ALLOY = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "legendary_alloy"), new class_1792(new class_1793().method_24359().method_7894(class_1814.field_8904))
   );
   public static final Cw KABOOM_SOFTWARE = software("kaboom");
   public static final class_1792 WRENCH = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "wrench"), new CK(new class_1793().method_7889(1).method_7895(46))
   );
   public static final Cx FEMMI_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "femmi_spawn_egg"), new Cx(tU.FEMMI, 15260098, 6376250, "femmi", new class_1793())
   );
   public static final Ca BIRTHDAY_CANDY = birthdayGift("birthday_candy", BZ.CANDY);
   public static final Cq RUBIE_FEATURE = assembly("rubie", Cp.FEATURE);
   public static final Cv CELESTIA_PLUSH = plush("celestia");
   public static final Cw MAKIMA_SOFTWARE = software("makima");
   public static final Cx ELIZA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "eliza_spawn_egg"), new Cx(tU.ELIZA, 16052460, 15221071, "eliza", new class_1793())
   );
   public static final Cv MARIE_PLUSH = plush("marie");
   public static final class_1813 GUITAR_MY_HEART_DISC = (class_1813)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "guitar_my_heart_disc"),
      new Cz(12, Hn.MUSIC_DISC_MY_HEART, new class_1793().method_7889(1).method_7894(class_1814.field_8903), 277, false)
   );
   public static final Cq NYX_FEATURE = assembly("nyx", Cp.FEATURE);
   public static final Cq FEMMI_MATERIAL = assembly("femmi", Cp.MATERIAL);
   public static final Cq MAKIMA_FEATURE = assembly("makima", Cp.FEATURE);
   public static final Cq ANKHA_FEATURE = assembly("ankha", Cp.FEATURE);
   public static final Cq ANKHA_MATERIAL = assembly("ankha", Cp.MATERIAL);
   public static final Cw FLUTTERSHY_SOFTWARE = software("fluttershy");
   public static final Cw MALO_SOFTWARE = software("malo");
   public static final Cq FRENNI_FEATURE = assembly("frenni", Cp.FEATURE);
   public static final Cv FEMMI_PLUSH = plush("femmi");
   public static final class_1792 ROBOT_HEAD = registerItem("robot_head");
   public static final Cw SIERA_SOFTWARE = software("siera");
   public static final Ce BIRTHDAY_HAT_RED = birthdayHat("birthday_hat_red", Cd.RED);
   public static final Cx BALLORA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "ballora_spawn_egg"), new Cx(tU.BALLORA, 4149150, 13095935, "ballora", new class_1793())
   );
   public static final Ca FESTIVE_CHOCOLATE = birthdayGift("festive_chocolate", BZ.CHOCOLATE);
   public static final Cx SKELLIGA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "skelliga_spawn_egg"), new Cx(tU.SKELLIGA, 1322549, 5425346, "skelliga", new class_1793())
   );
   public static final Cv FFREDDY_PLUSH = plush("ffreddy");
   public static final Cq BONFIE_MATERIAL = assembly("bonfie", Cp.MATERIAL);
   public static final Cw MIKO_SOFTWARE = software("miko");
   public static final class_1792 LEGENDARY_PROCESSOR = (class_1792)class_2378.method_10230(
      class_7923.field_41178,
      new class_2960("bonfie", "legendary_processor"),
      new class_1792(new class_1793().method_24359().method_7894(class_1814.field_8904))
   );
   public static final Cw BONFIE_SOFTWARE = software("bonfie");
   public static final Cq VILMA_FEATURE = assembly("vilma", Cp.FEATURE);
   public static final Cw ELORA_SOFTWARE = software("elora");
   public static final Cv MAKIMA_PLUSH = plush("makima");
   public static final Cq FFREDDY_MATERIAL = assembly("ffreddy", Cp.MATERIAL);
   public static final Cq POPPI_FEATURE = assembly("poppi", Cp.FEATURE);
   public static final Cq LOLBIT_FEATURE = assembly("lolbit", Cp.FEATURE);
   public static final Cw RORRE_SOFTWARE = software("rorre");
   public static final Cq MAKIMA_MATERIAL = assembly("makima", Cp.MATERIAL);
   public static final Cx GOLDIE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "goldie_spawn_egg"), new Cx(tU.GOLDIE, 15119138, 1710623, "goldie", new class_1793())
   );
   public static final Cw TANGLE_SOFTWARE = software("tangle");
   public static final Cw GOLDIE_SOFTWARE = software("goldie");
   public static final class_1792 FESTIVE_CAKE = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "festive_cake"), new Cn(new class_1793().method_7889(1))
   );
   public static final Cw ROXY_SOFTWARE = software("roxy");
   public static final Cv LUCIA_PLUSH = plush("lucia");
   public static final Cw SAMMY_SOFTWARE = software("sammy");
   public static final Cx FFREDDY_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "ffreddy_spawn_egg"), new Cx(tU.FFREDDY, 15920885, 14172556, "ffreddy", new class_1793())
   );
   public static final Cq POPPI_MATERIAL = assembly("poppi", Cp.MATERIAL);
   public static final Cu FAST_ROCKETS_MODULE = registerModule("fast_rockets_module", Ct.FAST_ROCKETS);
   public static final Cw FEXA_SOFTWARE = software("fexa");
   public static final Cv NYX_PLUSH = plush("nyx");
   public static final Cx CELESTIA_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "celestia_spawn_egg"), new Cx(tU.CELESTIA, 1446688, 12803058, "celestia", new class_1793())
   );
   public static final Cv RENAMON_PLUSH = plush("renamon");
   public static final Cv TSIRA_PLUSH = plush("tsira");
   public static final Cx MALO_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "malo_spawn_egg"), new Cx(tU.MALO, 2631720, 16283656, "malo", new class_1793())
   );
   public static final Cx RORRE_SPAWN_EGG = (Cx)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "rorre_spawn_egg"), new Cx(tU.RORRE, 14543863, 11836656, "rorre", new class_1793())
   );
   public static final Cq NILE_MATERIAL = assembly("nile", Cp.MATERIAL);
   public static final Cq FRENNI_MATERIAL = assembly("frenni", Cp.MATERIAL);
   public static final Cq SAMMY_FEATURE = assembly("sammy", Cp.FEATURE);
   public static final BV ETERNAL_AMULET = (BV)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "eternal_amulet"), new BV(BU.AMULET, new class_1793().method_7889(1))
   );
   public static final Cq BALLORA_MATERIAL = assembly("ballora", Cp.MATERIAL);
   public static final class_1792 ROBOT_LEG = registerItem("robot_leg");
   public static final Cv TANGLE_PLUSH = plush("tangle");
   public static final Cq ENNI_FEATURE = assembly("enni", Cp.FEATURE);
   public static final class_1792 ROBOT_BODY = registerItem("robot_body");
   public static final class_1792 CONTROL_REMOTE = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "control_remote"), new Cl(new class_1793().method_7889(1))
   );
   public static final Cq ROXY_FEATURE = assembly("roxy", Cp.FEATURE);
   public static final Ca FESTIVE_TEA = birthdayGift("festive_tea", BZ.TEA);
   public static final Cv CHIKU_PLUSH = plush("chiku");
   public static final Cw BALLORA_SOFTWARE = software("ballora");
   public static final class_1792 MEMORY_DIARY = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "memory_diary"), new CE(new class_1793().method_7889(1))
   );

   private static Cu registerModule(String name, Ct kind) {
      return (Cu)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), new Cu(kind, new class_1793()));
   }

   private static Map<GuitarSong, class_1813> registerGuitarDiscs() {
      EnumMap var0 = new EnumMap<>(GuitarSong.class);

      for (GuitarSong var4 : GuitarSong.values()) {
         if (var4.expansionSong() || var4 == GuitarSong.SOULMATE_HARD) {
            class_2960 var5 = new class_2960(
               "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","guitar_","_disc">(var4.id())
            );
            var0.put(
               var4,
               (class_1813)class_2378.method_10230(
                  class_7923.field_41178,
                  var5,
                  new Cz(
                     1 + var4.ordinal() % 15,
                     Hn.guitarDiscSound(var4.id()),
                     new class_1793().method_7889(1).method_7894(class_1814.field_8903),
                     (var4.notes().songMs + 999) / 1000,
                     "roxy".equals(var4.performerId())
                  )
               )
            );
         }
      }

      return var0;
   }

   public static Cv plushItem(String girlId) {
      return switch (girlId) {
         case "chiku" -> CHIKU_PLUSH;
         case "fexa" -> FEXA_PLUSH;
         case "frenni" -> FRENNI_PLUSH;
         case "marie" -> MARIE_PLUSH;
         case "elora" -> ELORA_PLUSH;
         case "lucia" -> LUCIA_PLUSH;
         case "rubie" -> RUBIE_PLUSH;
         case "goldie" -> GOLDIE_PLUSH;
         case "malo" -> MALO_PLUSH;
         case "renamon" -> RENAMON_PLUSH;
         case "roxy" -> ROXY_PLUSH;
         case "miko" -> MIKO_PLUSH;
         case "nile" -> NILE_PLUSH;
         case "sammy" -> SAMMY_PLUSH;
         case "poppi" -> POPPI_PLUSH;
         case "celestia" -> CELESTIA_PLUSH;
         case "ballora" -> BALLORA_PLUSH;
         case "ffreddy" -> FFREDDY_PLUSH;
         case "ffoxy" -> FFOXY_PLUSH;
         case "lolbit" -> LOLBIT_PLUSH;
         case "ankha" -> ANKHA_PLUSH;
         case "vilma" -> VILMA_PLUSH;
         case "eliza" -> ELIZA_PLUSH;
         case "enni" -> ENNI_PLUSH;
         case "fluttershy" -> FLUTTERSHY_PLUSH;
         case "rorre" -> RORRE_PLUSH;
         case "tsira" -> TSIRA_PLUSH;
         case "ari" -> ARI_PLUSH;
         case "siera" -> SIERA_PLUSH;
         case "makima" -> MAKIMA_PLUSH;
         case "femmi" -> FEMMI_PLUSH;
         case "nyx" -> NYX_PLUSH;
         case "skelliga" -> SKELLIGA_PLUSH;
         case "kaboom" -> KABOOM_PLUSH;
         case "tangle" -> TANGLE_PLUSH;
         default -> BONFIE_PLUSH;
      };
   }

   private static Ce birthdayHat(String name, Cd color) {
      return (Ce)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), new Ce(color, new class_1793()));
   }

   public static void register() {
      Cs.registerDrops();
      ItemGroupEvents.modifyEntriesEvent(class_7706.field_40205).register((ModifyEntries)entries -> {
         entries.method_45421(BONFIE_SPAWN_EGG);
         entries.method_45421(CHIKU_SPAWN_EGG);
         entries.method_45421(FEXA_SPAWN_EGG);
         entries.method_45421(FRENNI_SPAWN_EGG);
         entries.method_45421(MARIE_SPAWN_EGG);
         entries.method_45421(ELORA_SPAWN_EGG);
         if (CompanionVariant.LUCIA.isAvailable()) {
            entries.method_45421(LUCIA_SPAWN_EGG);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RUBIE_SPAWN_EGG);
         }

         entries.method_45421(GOLDIE_SPAWN_EGG);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(MALO_SPAWN_EGG);
         }

         if (CompanionVariant.RENAMON.isAvailable()) {
            entries.method_45421(RENAMON_SPAWN_EGG);
         }

         if (CompanionVariant.ROXY.isAvailable()) {
            entries.method_45421(ROXY_SPAWN_EGG);
         }

         if (CompanionVariant.MIKO.isAvailable()) {
            entries.method_45421(MIKO_SPAWN_EGG);
         }

         if (CompanionVariant.NILE.isAvailable()) {
            entries.method_45421(NILE_SPAWN_EGG);
         }

         if (CompanionVariant.SAMMY.isAvailable()) {
            entries.method_45421(SAMMY_SPAWN_EGG);
         }

         if (CompanionVariant.POPPI.isAvailable()) {
            entries.method_45421(POPPI_SPAWN_EGG);
         }

         if (CompanionVariant.CELESTIA.isAvailable()) {
            entries.method_45421(CELESTIA_SPAWN_EGG);
         }

         if (CompanionVariant.BALLORA.isAvailable()) {
            entries.method_45421(BALLORA_SPAWN_EGG);
         }

         if (CompanionVariant.FFREDDY.isAvailable()) {
            entries.method_45421(FFREDDY_SPAWN_EGG);
         }

         if (CompanionVariant.FFOXY.isAvailable()) {
            entries.method_45421(FFOXY_SPAWN_EGG);
         }

         if (CompanionVariant.LOLBIT.isAvailable()) {
            entries.method_45421(LOLBIT_SPAWN_EGG);
         }

         if (CompanionVariant.ANKHA.isAvailable()) {
            entries.method_45421(ANKHA_SPAWN_EGG);
         }

         if (CompanionVariant.VILMA.isAvailable()) {
            entries.method_45421(VILMA_SPAWN_EGG);
         }

         if (CompanionVariant.ELIZA.isAvailable()) {
            entries.method_45421(ELIZA_SPAWN_EGG);
         }

         if (CompanionVariant.ENNI.isAvailable()) {
            entries.method_45421(ENNI_SPAWN_EGG);
         }

         if (CompanionVariant.FLUTTERSHY.isAvailable()) {
            entries.method_45421(FLUTTERSHY_SPAWN_EGG);
         }

         if (CompanionVariant.RORRE.isAvailable()) {
            entries.method_45421(RORRE_SPAWN_EGG);
         }

         if (CompanionVariant.TSIRA.isAvailable()) {
            entries.method_45421(TSIRA_SPAWN_EGG);
         }

         if (CompanionVariant.ARI.isAvailable()) {
            entries.method_45421(ARI_SPAWN_EGG);
         }

         if (CompanionVariant.SIERA.isAvailable()) {
            entries.method_45421(SIERA_SPAWN_EGG);
         }

         if (CompanionVariant.MAKIMA.isAvailable()) {
            entries.method_45421(MAKIMA_SPAWN_EGG);
         }

         if (CompanionVariant.FEMMI.isAvailable()) {
            entries.method_45421(FEMMI_SPAWN_EGG);
         }

         if (CompanionVariant.NYX.isAvailable()) {
            entries.method_45421(NYX_SPAWN_EGG);
         }

         if (CompanionVariant.SKELLIGA.isAvailable()) {
            entries.method_45421(SKELLIGA_SPAWN_EGG);
         }

         if (CompanionVariant.KABOOM.isAvailable()) {
            entries.method_45421(KABOOM_SPAWN_EGG);
         }

         if (CompanionVariant.TANGLE.isAvailable()) {
            entries.method_45421(TANGLE_SPAWN_EGG);
         }
      });
      ItemGroupEvents.modifyEntriesEvent(class_7706.field_41060).register((ModifyEntries)entries -> {
         entries.addAfter(class_1802.field_8806, new class_1935[]{GUITAR_GASMIC_DISC});
         entries.addAfter(GUITAR_GASMIC_DISC, new class_1935[]{GUITAR_SOULMATE_DISC});
         entries.addAfter(GUITAR_SOULMATE_DISC, new class_1935[]{GUITAR_RABBIT_HOLE_DISC});
         entries.addAfter(GUITAR_RABBIT_HOLE_DISC, new class_1935[]{GUITAR_MY_HEART_DISC});
         entries.addAfter(GUITAR_MY_HEART_DISC, new class_1935[]{GUITAR_NEVER_LEAVE_DISC});
         entries.addAfter(GUITAR_NEVER_LEAVE_DISC, new class_1935[]{GUITAR_BUNNY_BLAST_DISC});
         class_1813 var1 = GUITAR_BUNNY_BLAST_DISC;

         for (class_1813 var3 : availableExtraGuitarDiscs()) {
            entries.addAfter(var1, new class_1935[]{var3});
            var1 = var3;
         }
      });
      ItemGroupEvents.modifyEntriesEvent(class_7706.field_40195).register((ModifyEntries)entries -> {
         for (int var1 = 0; var1 < 11; var1++) {
            entries.method_45421(bs.TALL_DOORS[var1]);
         }
      });
      ItemGroupEvents.modifyEntriesEvent(PARTS_KEY).register((ModifyEntries)entries -> {
         entries.method_45421(GUIDEBOOK);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(MALO_PHONE);
         }

         entries.method_45421(MEMORY_DIARY);
         entries.method_45421(CHRONICLE_BOOK);
         entries.method_45421(MEMORY_RING);
         entries.method_45421(ETERNAL_AMULET);
         entries.method_45421(CALENDAR);
         entries.method_45421(BIRTHDAY_CANDY);
         entries.method_45421(FESTIVE_CHOCOLATE);
         entries.method_45421(CONFETTI_POPPER);
         entries.method_45421(PARTY_WHISTLE);
         entries.method_45421(FESTIVE_TEA);
         entries.method_45421(FESTIVE_CAKE);
         entries.method_45421(BONFIE_PLUSH);
         entries.method_45421(CHIKU_PLUSH);
         entries.method_45421(FEXA_PLUSH);
         entries.method_45421(FRENNI_PLUSH);
         entries.method_45421(MARIE_PLUSH);
         entries.method_45421(ELORA_PLUSH);
         if (CompanionVariant.LUCIA.isAvailable()) {
            entries.method_45421(LUCIA_PLUSH);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RUBIE_PLUSH);
         }

         entries.method_45421(GOLDIE_PLUSH);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(MALO_PLUSH);
         }

         if (CompanionVariant.RENAMON.isAvailable()) {
            entries.method_45421(RENAMON_PLUSH);
         }

         if (CompanionVariant.ROXY.isAvailable()) {
            entries.method_45421(ROXY_PLUSH);
         }

         if (CompanionVariant.MIKO.isAvailable()) {
            entries.method_45421(MIKO_PLUSH);
         }

         if (CompanionVariant.NILE.isAvailable()) {
            entries.method_45421(NILE_PLUSH);
         }

         if (CompanionVariant.SAMMY.isAvailable()) {
            entries.method_45421(SAMMY_PLUSH);
         }

         if (CompanionVariant.POPPI.isAvailable()) {
            entries.method_45421(POPPI_PLUSH);
         }

         if (CompanionVariant.CELESTIA.isAvailable()) {
            entries.method_45421(CELESTIA_PLUSH);
         }

         if (CompanionVariant.BALLORA.isAvailable()) {
            entries.method_45421(BALLORA_PLUSH);
         }

         if (CompanionVariant.FFREDDY.isAvailable()) {
            entries.method_45421(FFREDDY_PLUSH);
         }

         if (CompanionVariant.FFOXY.isAvailable()) {
            entries.method_45421(FFOXY_PLUSH);
         }

         if (CompanionVariant.LOLBIT.isAvailable()) {
            entries.method_45421(LOLBIT_PLUSH);
         }

         if (CompanionVariant.ANKHA.isAvailable()) {
            entries.method_45421(ANKHA_PLUSH);
         }

         if (CompanionVariant.VILMA.isAvailable()) {
            entries.method_45421(VILMA_PLUSH);
         }

         if (CompanionVariant.ELIZA.isAvailable()) {
            entries.method_45421(ELIZA_PLUSH);
         }

         if (CompanionVariant.ENNI.isAvailable()) {
            entries.method_45421(ENNI_PLUSH);
         }

         if (CompanionVariant.FLUTTERSHY.isAvailable()) {
            entries.method_45421(FLUTTERSHY_PLUSH);
         }

         if (CompanionVariant.RORRE.isAvailable()) {
            entries.method_45421(RORRE_PLUSH);
         }

         if (CompanionVariant.TSIRA.isAvailable()) {
            entries.method_45421(TSIRA_PLUSH);
         }

         if (CompanionVariant.ARI.isAvailable()) {
            entries.method_45421(ARI_PLUSH);
         }

         if (CompanionVariant.SIERA.isAvailable()) {
            entries.method_45421(SIERA_PLUSH);
         }

         if (CompanionVariant.MAKIMA.isAvailable()) {
            entries.method_45421(MAKIMA_PLUSH);
         }

         if (CompanionVariant.FEMMI.isAvailable()) {
            entries.method_45421(FEMMI_PLUSH);
         }

         if (CompanionVariant.NYX.isAvailable()) {
            entries.method_45421(NYX_PLUSH);
         }

         if (CompanionVariant.SKELLIGA.isAvailable()) {
            entries.method_45421(SKELLIGA_PLUSH);
         }

         if (CompanionVariant.KABOOM.isAvailable()) {
            entries.method_45421(KABOOM_PLUSH);
         }

         if (CompanionVariant.TANGLE.isAvailable()) {
            entries.method_45421(TANGLE_PLUSH);
         }

         entries.method_45421(BONFIE_SOFTWARE);
         entries.method_45421(LEGENDARY_ALLOY);
         entries.method_45421(LEGENDARY_CORE);
         entries.method_45421(LEGENDARY_PROCESSOR);
         entries.method_45421(LEGENDARY_UPGRADE);
         entries.method_45421(CHIKU_SOFTWARE);
         entries.method_45421(FEXA_SOFTWARE);
         entries.method_45421(FRENNI_SOFTWARE);
         entries.method_45421(MARIE_SOFTWARE);
         entries.method_45421(ELORA_SOFTWARE);
         if (CompanionVariant.LUCIA.isAvailable()) {
            entries.method_45421(LUCIA_SOFTWARE);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RUBIE_SOFTWARE);
         }

         entries.method_45421(GOLDIE_SOFTWARE);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(MALO_SOFTWARE);
         }

         if (CompanionVariant.RENAMON.isAvailable()) {
            entries.method_45421(RENAMON_SOFTWARE);
         }

         if (CompanionVariant.ROXY.isAvailable()) {
            entries.method_45421(ROXY_SOFTWARE);
         }

         if (CompanionVariant.MIKO.isAvailable()) {
            entries.method_45421(MIKO_SOFTWARE);
         }

         if (CompanionVariant.NILE.isAvailable()) {
            entries.method_45421(NILE_SOFTWARE);
         }

         if (CompanionVariant.SAMMY.isAvailable()) {
            entries.method_45421(SAMMY_SOFTWARE);
         }

         if (CompanionVariant.POPPI.isAvailable()) {
            entries.method_45421(POPPI_SOFTWARE);
         }

         if (CompanionVariant.CELESTIA.isAvailable()) {
            entries.method_45421(CELESTIA_SOFTWARE);
            entries.method_45421(CELESTIA_WINE_GLASS);
            entries.method_45421(CELESTIA_WINE_BOTTLE);
         }

         if (CompanionVariant.BALLORA.isAvailable()) {
            entries.method_45421(BALLORA_SOFTWARE);
         }

         if (CompanionVariant.FFREDDY.isAvailable()) {
            entries.method_45421(FFREDDY_SOFTWARE);
         }

         if (CompanionVariant.FFOXY.isAvailable()) {
            entries.method_45421(FFOXY_SOFTWARE);
         }

         if (CompanionVariant.LOLBIT.isAvailable()) {
            entries.method_45421(LOLBIT_SOFTWARE);
         }

         if (CompanionVariant.ANKHA.isAvailable()) {
            entries.method_45421(ANKHA_SOFTWARE);
         }

         if (CompanionVariant.VILMA.isAvailable()) {
            entries.method_45421(VILMA_SOFTWARE);
         }

         if (CompanionVariant.ELIZA.isAvailable()) {
            entries.method_45421(ELIZA_SOFTWARE);
         }

         if (CompanionVariant.ENNI.isAvailable()) {
            entries.method_45421(ENNI_SOFTWARE);
         }

         if (CompanionVariant.FLUTTERSHY.isAvailable()) {
            entries.method_45421(FLUTTERSHY_SOFTWARE);
         }

         if (CompanionVariant.RORRE.isAvailable()) {
            entries.method_45421(RORRE_SOFTWARE);
         }

         if (CompanionVariant.TSIRA.isAvailable()) {
            entries.method_45421(TSIRA_SOFTWARE);
         }

         if (CompanionVariant.ARI.isAvailable()) {
            entries.method_45421(ARI_SOFTWARE);
         }

         if (CompanionVariant.SIERA.isAvailable()) {
            entries.method_45421(SIERA_SOFTWARE);
         }

         if (CompanionVariant.MAKIMA.isAvailable()) {
            entries.method_45421(MAKIMA_SOFTWARE);
         }

         if (CompanionVariant.FEMMI.isAvailable()) {
            entries.method_45421(FEMMI_SOFTWARE);
         }

         if (CompanionVariant.NYX.isAvailable()) {
            entries.method_45421(NYX_SOFTWARE);
         }

         if (CompanionVariant.SKELLIGA.isAvailable()) {
            entries.method_45421(SKELLIGA_SOFTWARE);
         }

         if (CompanionVariant.KABOOM.isAvailable()) {
            entries.method_45421(KABOOM_SOFTWARE);
         }

         if (CompanionVariant.TANGLE.isAvailable()) {
            entries.method_45421(TANGLE_SOFTWARE);
         }

         entries.method_45421(bs.FIREWORK_BUNDLE);
         entries.method_45421(BIRTHDAY_GEM);
         entries.method_45421(BIRTHDAY_HAT_RED);
         entries.method_45421(BIRTHDAY_HAT_BLUE);
         entries.method_45421(BIRTHDAY_HAT_GREEN);
         entries.method_45421(BIRTHDAY_HAT_YELLOW);
         entries.method_45421(BIRTHDAY_HAT_PURPLE);
         entries.method_45421(ROBOT_HEAD);
         entries.method_45421(ROBOT_BODY);
         entries.method_45421(ROBOT_ARM);
         entries.method_45421(ROBOT_LEG);
         entries.method_45421(ROBOT_HEART);
         entries.method_45421(ROBOT_EYE);
         entries.method_45421(ROBOT_REACTOR);
         entries.method_45421(ROBOT_AI);
         entries.method_45421(ROBOT_ASSEMBLED);
         Cs.ALL.forEach((name, part) -> {
            if (!name.startsWith("tiger_") || CompanionVariant.SAMMY.isAvailable()) {
               if (!name.startsWith("malo_") || CompanionVariant.MALO.isAvailable()) {
                  entries.method_45421(part);
               }
            }
         });
         entries.method_45421(BONFIE_MATERIAL);
         entries.method_45421(BONFIE_FEATURE);
         entries.method_45421(CHIKU_MATERIAL);
         entries.method_45421(CHIKU_FEATURE);
         entries.method_45421(FEXA_MATERIAL);
         entries.method_45421(FEXA_FEATURE);
         entries.method_45421(FRENNI_MATERIAL);
         entries.method_45421(FRENNI_FEATURE);
         entries.method_45421(MARIE_MATERIAL);
         entries.method_45421(MARIE_FEATURE);
         entries.method_45421(ELORA_MATERIAL);
         entries.method_45421(ELORA_FEATURE);
         if (CompanionVariant.LUCIA.isAvailable()) {
            entries.method_45421(LUCIA_MATERIAL);
            entries.method_45421(LUCIA_FEATURE);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RUBIE_MATERIAL);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RUBIE_FEATURE);
         }

         entries.method_45421(GOLDIE_MATERIAL);
         entries.method_45421(GOLDIE_FEATURE);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(MALO_MATERIAL);
            entries.method_45421(MALO_FEATURE);
         }

         if (CompanionVariant.RENAMON.isAvailable()) {
            entries.method_45421(RENAMON_MATERIAL);
            entries.method_45421(RENAMON_FEATURE);
         }

         if (CompanionVariant.ROXY.isAvailable()) {
            entries.method_45421(ROXY_MATERIAL);
            entries.method_45421(ROXY_FEATURE);
         }

         if (CompanionVariant.MIKO.isAvailable()) {
            entries.method_45421(MIKO_MATERIAL);
            entries.method_45421(MIKO_FEATURE);
         }

         if (CompanionVariant.NILE.isAvailable()) {
            entries.method_45421(NILE_MATERIAL);
            entries.method_45421(NILE_FEATURE);
         }

         if (CompanionVariant.SAMMY.isAvailable()) {
            entries.method_45421(SAMMY_MATERIAL);
            entries.method_45421(SAMMY_FEATURE);
         }

         if (CompanionVariant.POPPI.isAvailable()) {
            entries.method_45421(POPPI_MATERIAL);
            entries.method_45421(POPPI_FEATURE);
         }

         if (CompanionVariant.CELESTIA.isAvailable()) {
            entries.method_45421(CELESTIA_MATERIAL);
            entries.method_45421(CELESTIA_FEATURE);
         }

         if (CompanionVariant.BALLORA.isAvailable()) {
            entries.method_45421(BALLORA_MATERIAL);
            entries.method_45421(BALLORA_FEATURE);
         }

         if (CompanionVariant.FFREDDY.isAvailable()) {
            entries.method_45421(FFREDDY_MATERIAL);
            entries.method_45421(FFREDDY_FEATURE);
         }

         if (CompanionVariant.FFOXY.isAvailable()) {
            entries.method_45421(FFOXY_MATERIAL);
            entries.method_45421(FFOXY_FEATURE);
         }

         if (CompanionVariant.LOLBIT.isAvailable()) {
            entries.method_45421(LOLBIT_MATERIAL);
            entries.method_45421(LOLBIT_FEATURE);
         }

         if (CompanionVariant.ANKHA.isAvailable()) {
            entries.method_45421(ANKHA_MATERIAL);
            entries.method_45421(ANKHA_FEATURE);
         }

         if (CompanionVariant.VILMA.isAvailable()) {
            entries.method_45421(VILMA_MATERIAL);
            entries.method_45421(VILMA_FEATURE);
         }

         if (CompanionVariant.ELIZA.isAvailable()) {
            entries.method_45421(ELIZA_MATERIAL);
            entries.method_45421(ELIZA_FEATURE);
         }

         if (CompanionVariant.ENNI.isAvailable()) {
            entries.method_45421(ENNI_MATERIAL);
            entries.method_45421(ENNI_FEATURE);
         }

         if (CompanionVariant.FLUTTERSHY.isAvailable()) {
            entries.method_45421(FLUTTERSHY_MATERIAL);
            entries.method_45421(FLUTTERSHY_FEATURE);
         }

         if (CompanionVariant.RORRE.isAvailable()) {
            entries.method_45421(RORRE_MATERIAL);
            entries.method_45421(RORRE_FEATURE);
         }

         if (CompanionVariant.TSIRA.isAvailable()) {
            entries.method_45421(TSIRA_MATERIAL);
            entries.method_45421(TSIRA_FEATURE);
         }

         if (CompanionVariant.ARI.isAvailable()) {
            entries.method_45421(ARI_MATERIAL);
            entries.method_45421(ARI_FEATURE);
         }

         if (CompanionVariant.SIERA.isAvailable()) {
            entries.method_45421(SIERA_MATERIAL);
            entries.method_45421(SIERA_FEATURE);
         }

         if (CompanionVariant.MAKIMA.isAvailable()) {
            entries.method_45421(MAKIMA_MATERIAL);
            entries.method_45421(MAKIMA_FEATURE);
         }

         if (CompanionVariant.FEMMI.isAvailable()) {
            entries.method_45421(FEMMI_MATERIAL);
            entries.method_45421(FEMMI_FEATURE);
         }

         if (CompanionVariant.NYX.isAvailable()) {
            entries.method_45421(NYX_MATERIAL);
            entries.method_45421(NYX_FEATURE);
         }

         if (CompanionVariant.SKELLIGA.isAvailable()) {
            entries.method_45421(SKELLIGA_MATERIAL);
            entries.method_45421(SKELLIGA_FEATURE);
         }

         if (CompanionVariant.KABOOM.isAvailable()) {
            entries.method_45421(KABOOM_MATERIAL);
            entries.method_45421(KABOOM_FEATURE);
         }

         if (CompanionVariant.TANGLE.isAvailable()) {
            entries.method_45421(TANGLE_MATERIAL);
            entries.method_45421(TANGLE_FEATURE);
         }

         entries.method_45421(REPAIR_KIT);
         entries.method_45421(WRENCH);
         entries.method_45421(CARE_RAG);
         entries.method_45421(CARE_BROOM);
         entries.method_45421(WATERING_CAN);
         entries.method_45421(THERMAL_PASTE);
         entries.method_45421(AIR_FRESHENER);
         entries.method_45421(CONTROL_REMOTE);
         entries.method_45421(AREA_SELECTOR);
         entries.method_45421(CHEST_SORTER);
         entries.method_45421(GUITAR_GASMIC_DISC);
         entries.method_45421(GUITAR_SOULMATE_DISC);
         entries.method_45421(GUITAR_RABBIT_HOLE_DISC);
         entries.method_45421(GUITAR_MY_HEART_DISC);
         entries.method_45421(GUITAR_NEVER_LEAVE_DISC);
         entries.method_45421(GUITAR_BUNNY_BLAST_DISC);
         availableExtraGuitarDiscs().forEach(entries::method_45421);
         entries.method_45421(bs.REINFORCED_IRON);
         entries.method_45421(BONFIE_SPAWN_EGG);
         entries.method_45421(CHIKU_SPAWN_EGG);
         entries.method_45421(FEXA_SPAWN_EGG);
         entries.method_45421(FRENNI_SPAWN_EGG);
         entries.method_45421(MARIE_SPAWN_EGG);
         entries.method_45421(ELORA_SPAWN_EGG);
         if (CompanionVariant.LUCIA.isAvailable()) {
            entries.method_45421(LUCIA_SPAWN_EGG);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RUBIE_SPAWN_EGG);
         }

         entries.method_45421(GOLDIE_SPAWN_EGG);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(MALO_SPAWN_EGG);
         }

         if (CompanionVariant.RENAMON.isAvailable()) {
            entries.method_45421(RENAMON_SPAWN_EGG);
         }

         if (CompanionVariant.ROXY.isAvailable()) {
            entries.method_45421(ROXY_SPAWN_EGG);
         }

         if (CompanionVariant.MIKO.isAvailable()) {
            entries.method_45421(MIKO_SPAWN_EGG);
         }

         if (CompanionVariant.NILE.isAvailable()) {
            entries.method_45421(NILE_SPAWN_EGG);
         }

         if (CompanionVariant.SAMMY.isAvailable()) {
            entries.method_45421(SAMMY_SPAWN_EGG);
         }

         if (CompanionVariant.POPPI.isAvailable()) {
            entries.method_45421(POPPI_SPAWN_EGG);
         }

         if (CompanionVariant.CELESTIA.isAvailable()) {
            entries.method_45421(CELESTIA_SPAWN_EGG);
         }

         if (CompanionVariant.BALLORA.isAvailable()) {
            entries.method_45421(BALLORA_SPAWN_EGG);
         }

         if (CompanionVariant.FFREDDY.isAvailable()) {
            entries.method_45421(FFREDDY_SPAWN_EGG);
         }

         if (CompanionVariant.FFOXY.isAvailable()) {
            entries.method_45421(FFOXY_SPAWN_EGG);
         }

         if (CompanionVariant.LOLBIT.isAvailable()) {
            entries.method_45421(LOLBIT_SPAWN_EGG);
         }

         if (CompanionVariant.ANKHA.isAvailable()) {
            entries.method_45421(ANKHA_SPAWN_EGG);
         }

         if (CompanionVariant.VILMA.isAvailable()) {
            entries.method_45421(VILMA_SPAWN_EGG);
         }

         if (CompanionVariant.ELIZA.isAvailable()) {
            entries.method_45421(ELIZA_SPAWN_EGG);
         }

         if (CompanionVariant.ENNI.isAvailable()) {
            entries.method_45421(ENNI_SPAWN_EGG);
         }

         if (CompanionVariant.FLUTTERSHY.isAvailable()) {
            entries.method_45421(FLUTTERSHY_SPAWN_EGG);
         }

         if (CompanionVariant.RORRE.isAvailable()) {
            entries.method_45421(RORRE_SPAWN_EGG);
         }

         if (CompanionVariant.TSIRA.isAvailable()) {
            entries.method_45421(TSIRA_SPAWN_EGG);
         }

         if (CompanionVariant.ARI.isAvailable()) {
            entries.method_45421(ARI_SPAWN_EGG);
         }

         if (CompanionVariant.SIERA.isAvailable()) {
            entries.method_45421(SIERA_SPAWN_EGG);
         }

         if (CompanionVariant.MAKIMA.isAvailable()) {
            entries.method_45421(MAKIMA_SPAWN_EGG);
         }

         if (CompanionVariant.FEMMI.isAvailable()) {
            entries.method_45421(FEMMI_SPAWN_EGG);
         }

         if (CompanionVariant.NYX.isAvailable()) {
            entries.method_45421(NYX_SPAWN_EGG);
         }

         if (CompanionVariant.SKELLIGA.isAvailable()) {
            entries.method_45421(SKELLIGA_SPAWN_EGG);
         }

         if (CompanionVariant.KABOOM.isAvailable()) {
            entries.method_45421(KABOOM_SPAWN_EGG);
         }

         if (CompanionVariant.TANGLE.isAvailable()) {
            entries.method_45421(TANGLE_SPAWN_EGG);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(RING_BAND);
            entries.method_45421(RING_GEM);
            entries.method_45421(DEVOTION_RING);
         }

         entries.method_45421(SNIPER_MODULE);
         entries.method_45421(LOOT_MODULE);
         entries.method_45421(FLAMETHROWER_MODULE);
         entries.method_45421(FAST_ROCKETS_MODULE);
         entries.method_45421(FORCE_SHIELD_MODULE);
         entries.method_45421(UNIVERSAL_MODULE);
      });
      ItemGroupEvents.modifyEntriesEvent(MIND_BLOCKS_KEY).register((ModifyEntries)entries -> {
         entries.method_45421(bs.ROBOT_HULL_BONFIE);
         entries.method_45421(bs.ROBOT_HULL_CHIKU);
         entries.method_45421(bs.ROBOT_HULL_FEXA);
         entries.method_45421(bs.ROBOT_HULL_FRENNI);
         entries.method_45421(bs.ROBOT_HULL_MARIE);
         entries.method_45421(bs.ROBOT_HULL_ELORA);
         if (CompanionVariant.LUCIA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_LUCIA);
         }

         if (CompanionVariant.RUBIE.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_RUBIE);
         }

         entries.method_45421(bs.ROBOT_HULL_GOLDIE);
         if (CompanionVariant.MALO.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_MALO);
         }

         if (CompanionVariant.RENAMON.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_RENAMON);
         }

         if (CompanionVariant.ROXY.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_ROXY);
         }

         if (CompanionVariant.MIKO.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_MIKO);
         }

         if (CompanionVariant.NILE.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_NILE);
         }

         if (CompanionVariant.SAMMY.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_SAMMY);
         }

         if (CompanionVariant.POPPI.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_POPPI);
         }

         if (CompanionVariant.CELESTIA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_CELESTIA);
         }

         if (CompanionVariant.BALLORA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_BALLORA);
         }

         if (CompanionVariant.FFREDDY.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_FFREDDY);
         }

         if (CompanionVariant.FFOXY.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_FFOXY);
         }

         if (CompanionVariant.LOLBIT.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_LOLBIT);
         }

         if (CompanionVariant.ANKHA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_ANKHA);
         }

         if (CompanionVariant.VILMA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_VILMA);
         }

         if (CompanionVariant.ELIZA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_ELIZA);
         }

         if (CompanionVariant.ENNI.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_ENNI);
         }

         if (CompanionVariant.FLUTTERSHY.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_FLUTTERSHY);
         }

         if (CompanionVariant.RORRE.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_RORRE);
         }

         if (CompanionVariant.TSIRA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_TSIRA);
         }

         if (CompanionVariant.ARI.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_ARI);
         }

         if (CompanionVariant.SIERA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_SIERA);
         }

         if (CompanionVariant.MAKIMA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_MAKIMA);
         }

         if (CompanionVariant.FEMMI.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_FEMMI);
         }

         if (CompanionVariant.NYX.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_NYX);
         }

         if (CompanionVariant.SKELLIGA.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_SKELLIGA);
         }

         if (CompanionVariant.KABOOM.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_KABOOM);
         }

         if (CompanionVariant.TANGLE.isAvailable()) {
            entries.method_45421(bs.ROBOT_HULL_TANGLE);
         }

         entries.method_45421(bs.ROBOT_PLATE);
         entries.method_45421(bs.ROBOT_PANEL);
         entries.method_45421(bs.WIRE_BLOCK);
         entries.method_45421(bs.MICROCHIP_BLOCK);
         entries.method_45421(bs.CIRCUIT_BOARD_BLOCK);
         entries.method_45421(bs.ROBOT_ARMOR_BLOCK);
         entries.method_45421(bs.GLOWING_WIRE);
         entries.method_45421(bs.MICROCHIP_BLOCK_BLUE);
         entries.method_45421(bs.MICROCHIP_BLOCK_RED);
         entries.method_45421(bs.COPPER_CABLE);
         entries.method_45421(bs.MEMORY_BANK);
         entries.method_45421(bs.COOLANT_TANK);
         entries.method_45421(bs.HEAT_SINK);
         entries.method_45421(bs.CONTROL_PANEL);
         entries.method_45421(bs.MOTHERBOARD_BLOCK);
         entries.method_45421(bs.RAM_STICK);
         entries.method_45421(bs.TRANSISTOR);
         entries.method_45421(bs.CAPACITOR);
         entries.method_45421(bs.BATTERY_CELL);
         entries.method_45421(bs.MACHINE_CASING);
         entries.method_45421(bs.INDUSTRIAL_PIPE);
         entries.method_45421(bs.MACHINE_DRIVE);
         entries.method_45421(bs.EXHAUST_VENT);
         entries.method_45421(bs.FACTORY_CONTROL);
         entries.method_45421(bs.REACTOR_CORE);
         entries.method_45421(bs.MECHANICAL_HEART);
         entries.method_45421(bs.BODY_TELEPORTER);

         for (class_2248 var2 : bk.ALL) {
            entries.method_45421(var2);
         }

         entries.method_45421(bs.GLOBAL_TERMINAL);
         entries.method_45421(bs.CYBER_CHEST);
         entries.method_45421(bs.CYBER_BARREL);

         for (class_2248 var4 : bs.PLANTS) {
            entries.method_45421(var4);
         }

         entries.method_45421(bs.MUSIC_CENTER);
         entries.method_45421(bs.TUNER_BLOCK);
         entries.method_45421(bs.PATCH_BLOCK);
      });
   }

   public static Ce birthdayHatFor(int trackedColor) {
      return switch (trackedColor) {
         case 1 -> BIRTHDAY_HAT_RED;
         case 2 -> BIRTHDAY_HAT_BLUE;
         case 3 -> BIRTHDAY_HAT_GREEN;
         case 4 -> BIRTHDAY_HAT_YELLOW;
         case 5 -> BIRTHDAY_HAT_PURPLE;
         default -> null;
      };
   }

   private CH() {
   }

   private static Ca birthdayGift(String name, BZ kind) {
      class_1793 var2 = new class_1793();
      switch (kind) {
         case CANDY:
            var2.method_19265(new class_4175().method_19238(2).method_19237(0.3F).method_19241().method_19240().method_19242());
            break;
         case CHOCOLATE:
            var2.method_19265(new class_4175().method_19238(4).method_19237(0.5F).method_19240().method_19242());
            break;
         case TEA:
            var2.method_19265(new class_4175().method_19238(3).method_19237(0.4F).method_19240().method_19242());
      }

      return (Ca)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), new Ca(kind, var2));
   }

   public static class_1813 guitarDisc(GuitarSong song) {
      return switch (song) {
         case GASMIC -> GUITAR_GASMIC_DISC;
         case SOULMATE -> GUITAR_SOULMATE_DISC;
         case RABBIT_HOLE_HARD -> GUITAR_RABBIT_HOLE_DISC;
         case MY_HEART -> GUITAR_MY_HEART_DISC;
         case NEVER_LEAVE -> GUITAR_NEVER_LEAVE_DISC;
         case BUNNY_BLAST -> GUITAR_BUNNY_BLAST_DISC;
         default -> (class_1813)GUITAR_EXTRA_DISCS.get(song);
      };
   }

   public static Cw softwareItem(String girlId) {
      return switch (girlId) {
         case "chiku" -> CHIKU_SOFTWARE;
         case "fexa" -> FEXA_SOFTWARE;
         case "frenni" -> FRENNI_SOFTWARE;
         case "marie" -> MARIE_SOFTWARE;
         case "elora" -> ELORA_SOFTWARE;
         case "lucia" -> LUCIA_SOFTWARE;
         case "rubie" -> RUBIE_SOFTWARE;
         case "goldie" -> GOLDIE_SOFTWARE;
         case "malo" -> MALO_SOFTWARE;
         case "renamon" -> RENAMON_SOFTWARE;
         case "roxy" -> ROXY_SOFTWARE;
         case "miko" -> MIKO_SOFTWARE;
         case "nile" -> NILE_SOFTWARE;
         case "sammy" -> SAMMY_SOFTWARE;
         case "poppi" -> POPPI_SOFTWARE;
         case "celestia" -> CELESTIA_SOFTWARE;
         case "ballora" -> BALLORA_SOFTWARE;
         case "ffreddy" -> FFREDDY_SOFTWARE;
         case "ffoxy" -> FFOXY_SOFTWARE;
         case "lolbit" -> LOLBIT_SOFTWARE;
         case "ankha" -> ANKHA_SOFTWARE;
         case "vilma" -> VILMA_SOFTWARE;
         case "eliza" -> ELIZA_SOFTWARE;
         case "enni" -> ENNI_SOFTWARE;
         case "fluttershy" -> FLUTTERSHY_SOFTWARE;
         case "rorre" -> RORRE_SOFTWARE;
         case "tsira" -> TSIRA_SOFTWARE;
         case "ari" -> ARI_SOFTWARE;
         case "siera" -> SIERA_SOFTWARE;
         case "makima" -> MAKIMA_SOFTWARE;
         case "femmi" -> FEMMI_SOFTWARE;
         case "nyx" -> NYX_SOFTWARE;
         case "skelliga" -> SKELLIGA_SOFTWARE;
         case "kaboom" -> KABOOM_SOFTWARE;
         case "tangle" -> TANGLE_SOFTWARE;
         default -> BONFIE_SOFTWARE;
      };
   }

   private static Cq assembly(String girlId, Cp kind) {
      String var2 = kind == Cp.MATERIAL ? "_material" : "_feature";
      return (Cq)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", girlId + var2), new Cq(girlId, kind, new class_1793()));
   }

   private static List<class_1813> availableExtraGuitarDiscs() {
      return GUITAR_EXTRA_DISCS.entrySet()
         .stream()
         .filter(entry -> !"roxy".equals(entry.getKey().performerId()) || CompanionVariant.ROXY.isAvailable())
         .map(Entry::getValue)
         .toList();
   }

   private static Cv plush(String girlId) {
      return (Cv)class_2378.method_10230(
         class_7923.field_41178,
         new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_plush">(girlId)),
         new Cv(bs.plushBlock(girlId), girlId, new class_1793())
      );
   }

   private static Cw software(String girlId) {
      return (Cw)class_2378.method_10230(
         class_7923.field_41178,
         new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_software">(girlId)),
         new Cw(girlId, GirlSoftware.latest(), new class_1793())
      );
   }

   private static class_1792 registerItem(String name, class_1793 settings) {
      return (class_1792)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), new class_1792(settings));
   }

   private static class_1792 registerItem(String name) {
      return registerItem(name, new class_1793());
   }
}
