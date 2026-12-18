package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.class_1747;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2465;
import net.minecraft.class_2498;
import net.minecraft.class_2591;
import net.minecraft.class_2960;
import net.minecraft.class_3619;
import net.minecraft.class_7923;
import net.minecraft.class_8177;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4970.class_2251;
import net.minecraft.class_1792;
import net.minecraft.class_2769;
import net.minecraft.class_4970;
import ru.bonfiemod.obf.CB;
import ru.bonfiemod.obf.CH;
import ru.bonfiemod.obf.KI;
import ru.bonfiemod.obf.Lr;
import ru.bonfiemod.obf.Lw;
import ru.bonfiemod.obf.aN;
import ru.bonfiemod.obf.aP;
import ru.bonfiemod.obf.aQ;
import ru.bonfiemod.obf.aT;
import ru.bonfiemod.obf.aU;
import ru.bonfiemod.obf.aV;
import ru.bonfiemod.obf.bH;
import ru.bonfiemod.obf.ba;
import ru.bonfiemod.obf.bb;
import ru.bonfiemod.obf.bd;
import ru.bonfiemod.obf.bm;
import ru.bonfiemod.obf.bn;
import ru.bonfiemod.obf.bo;
import ru.bonfiemod.obf.bp;
import ru.bonfiemod.obf.bq;
import ru.bonfiemod.obf.bu;
import ru.bonfiemod.obf.bw;
import ru.bonfiemod.obf.bx;
import ru.bonfiemod.obf.by;

public final class bs {
   public static final class_2248 REINFORCED_IRON = placeable(
      "reinforced_iron", new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533))
   );
   public static final class_2248[] GIRL_PLUSHES = registerGirlPlushes();
   public static final class_2248 FIREWORK_BUNDLE = placeable(
      "firework_bundle", new bn(class_2251.method_9630(class_2246.field_10446).method_9626(class_2498.field_11543).method_22488().method_9632(0.3F))
   );
   public static final class_2248 FESTIVE_CAKE = registerWithoutItem(
      "festive_cake", new bm(class_2251.method_9630(class_2246.field_10183).method_9631(state -> 3))
   );
   static final Object[][] DOOR_WOODS = new Object[][]{
      {"oak", class_2246.field_10149, class_8177.field_42823},
      {"spruce", class_2246.field_10521, class_8177.field_42824},
      {"birch", class_2246.field_10352, class_8177.field_42825},
      {"jungle", class_2246.field_10627, class_8177.field_42828},
      {"acacia", class_2246.field_10232, class_8177.field_42826},
      {"dark_oak", class_2246.field_10403, class_8177.field_42829},
      {"mangrove", class_2246.field_37566, class_8177.field_42832},
      {"cherry", class_2246.field_42748, class_8177.field_42827},
      {"bamboo", class_2246.field_40291, class_8177.field_42833},
      {"crimson", class_2246.field_22102, class_8177.field_42830},
      {"warped", class_2246.field_22103, class_8177.field_42831},
      {"heartwood", KI.HEARTWOOD.door, KI.HEARTWOOD.setType},
      {"azure_willow", KI.AZURE_WILLOW.door, KI.AZURE_WILLOW.setType},
      {"amber", KI.AMBER.door, KI.AMBER.setType},
      {"pear", KI.PEAR.door, KI.PEAR.setType},
      {"apple", KI.APPLE.door, KI.APPLE.setType}
   };
   public static final class_2248[] TALL_DOORS = registerTallDoors();
   public static final class_2248 ROBOT_HULL_BONFIE = register("robot_hull_bonfie", hull());
   public static final class_2248 ROBOT_HULL_FEXA = register("robot_hull_fexa", hull());
   public static final class_2248 ROBOT_HULL_CHIKU = register("robot_hull_chiku", hull());
   public static final class_2248 ROBOT_HULL_FRENNI = register("robot_hull_frenni", hull());
   public static final class_2248 ROBOT_HULL_MARIE = register("robot_hull_marie", hull());
   public static final class_2248 ROBOT_HULL_ELORA = register("robot_hull_elora", hull());
   public static final class_2248 ROBOT_HULL_LUCIA = register("robot_hull_lucia", hull());
   public static final class_2248 ROBOT_HULL_RUBIE = register("robot_hull_rubie", hull());
   public static final class_2248 ROBOT_HULL_GOLDIE = register("robot_hull_goldie", hull());
   public static final class_2248 ROBOT_HULL_MALO = register("robot_hull_malo", hull());
   public static final class_2248 ROBOT_HULL_RENAMON = register("robot_hull_renamon", hull());
   public static final class_2248 ROBOT_HULL_ROXY = register("robot_hull_roxy", hull());
   public static final class_2248 ROBOT_HULL_MIKO = register("robot_hull_miko", hull());
   public static final class_2248 ROBOT_HULL_NILE = register("robot_hull_nile", hull());
   public static final class_2248 ROBOT_HULL_SAMMY = register("robot_hull_sammy", hull());
   public static final class_2248 ROBOT_HULL_POPPI = register("robot_hull_poppi", hull());
   public static final class_2248 ROBOT_HULL_CELESTIA = register("robot_hull_celestia", hull());
   public static final class_2248 ROBOT_HULL_BALLORA = register("robot_hull_ballora", hull());
   public static final class_2248 ROBOT_HULL_FFREDDY = register("robot_hull_ffreddy", hull());
   public static final class_2248 ROBOT_HULL_FFOXY = register("robot_hull_ffoxy", hull());
   public static final class_2248 ROBOT_HULL_LOLBIT = register("robot_hull_lolbit", hull());
   public static final class_2248 ROBOT_HULL_ANKHA = register("robot_hull_ankha", hull());
   public static final class_2248 ROBOT_HULL_VILMA = register("robot_hull_vilma", hull());
   public static final class_2248 ROBOT_HULL_ELIZA = register("robot_hull_eliza", hull());
   public static final class_2248 ROBOT_HULL_ENNI = register("robot_hull_enni", hull());
   public static final class_2248 ROBOT_HULL_FLUTTERSHY = register("robot_hull_fluttershy", hull());
   public static final class_2248 ROBOT_HULL_RORRE = register("robot_hull_rorre", hull());
   public static final class_2248 ROBOT_HULL_TSIRA = register("robot_hull_tsira", hull());
   public static final class_2248 ROBOT_HULL_ARI = register("robot_hull_ari", hull());
   public static final class_2248 ROBOT_HULL_SIERA = register("robot_hull_siera", hull());
   public static final class_2248 ROBOT_HULL_MAKIMA = register("robot_hull_makima", hull());
   public static final class_2248 ROBOT_HULL_NYX = register("robot_hull_nyx", hull());
   public static final class_2248 ROBOT_HULL_SKELLIGA = register("robot_hull_skelliga", hull());
   public static final class_2248 ROBOT_HULL_KABOOM = register("robot_hull_kaboom", hull());
   public static final class_2248 ROBOT_HULL_FEMMI = register("robot_hull_femmi", hull());
   public static final class_2248 ROBOT_HULL_TANGLE = register("robot_hull_tangle", hull());
   public static final class_2248 BODY_PORTAL_FRAME = register(
      "body_portal_frame", new class_2248(class_2251.method_9630(class_2246.field_10540).method_9629(-1.0F, 3600000.0F).method_9631(state -> 3))
   );
   public static final class_2248 BODY_PORTAL = register(
      "body_portal",
      new aP(class_2251.method_9630(class_2246.field_10316).method_9629(-1.0F, 3600000.0F).method_9634().method_9631(state -> 11).method_42327())
   );
   public static final class_2248 ROBOT_PLATE = register("robot_plate", hull());
   public static final class_2248 ROBOT_PANEL = register("robot_panel", hull());
   public static final class_2248 WIRE_BLOCK = register("wire_block", hull());
   public static final class_2248 MICROCHIP_BLOCK = register("microchip_block", hull());
   public static final class_2248 CIRCUIT_BOARD_BLOCK = register("circuit_board_block", hull());
   public static final class_2248 ROBOT_ARMOR_BLOCK = register("robot_armor_block", hull());
   public static final class_2248 GLOWING_WIRE = register(
      "glowing_wire", new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 10))
   );
   public static final class_2248 MICROCHIP_BLOCK_BLUE = register("microchip_block_blue", hull());
   public static final class_2248 MICROCHIP_BLOCK_RED = register("microchip_block_red", hull());
   public static final class_2248 COPPER_CABLE = register(
      "copper_cable", new class_2465(class_2251.method_9630(class_2246.field_27119).method_9626(class_2498.field_27204))
   );
   public static final class_2248 MEMORY_BANK = register(
      "memory_bank", new class_2465(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 4))
   );
   public static final class_2248 COOLANT_TANK = register(
      "coolant_tank", new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11537).method_9631(state -> 6))
   );
   public static final class_2248 HEAT_SINK = register("heat_sink", hull());
   public static final class_2248 MOTHERBOARD_BLOCK = register("motherboard_block", hull());
   public static final class_2248 BATTERY_CELL = register(
      "battery_cell", new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 5))
   );
   public static final class_2248 MACHINE_CASING = register(
      "machine_casing", new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_22150))
   );
   public static final class_2248 INDUSTRIAL_PIPE = register(
      "industrial_pipe", new class_2465(class_2251.method_9630(class_2246.field_27119).method_9626(class_2498.field_27204))
   );
   public static final class_2248 MACHINE_DRIVE = register(
      "machine_drive",
      new bw(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> state.method_11654(bw.ACTIVE) ? 9 : 2))
   );
   public static final class_2248 EXHAUST_VENT = register(
      "exhaust_vent", new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533))
   );
   public static final class_2248 BODY_TELEPORTER = register(
      "body_teleporter", new aQ(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_22150).method_9631(state -> 10))
   );
   public static final class_2248 GLOBAL_TERMINAL = register(
      "global_terminal", new bp(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 10))
   );
   public static final class_2248 FACTORY_CONTROL = register(
      "factory_control", new aN(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 8))
   );
   public static final class_2248 REACTOR_CORE = register(
      "girl_reactor_core",
      new bw(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_27197).method_9631(state -> state.method_11654(bw.ACTIVE) ? 15 : 7))
   );
   public static final class_2248 MECHANICAL_HEART = register(
      "mechanical_heart",
      new bw(class_2251.method_9630(class_2246.field_10002).method_9626(class_2498.field_11533).method_9631(state -> state.method_11654(bw.ACTIVE) ? 15 : 6))
   );
   public static final class_2248 TRANSISTOR = register(
      "transistor", new aU(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_22488(), 6.2, 0.0, 6.2, 9.8, 3.6, 9.8)
   );
   public static final class_2248 CAPACITOR = register(
      "capacitor", new aU(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_22488(), 6.5, 0.0, 6.5, 9.5, 5.4, 9.5)
   );
   public static final class_2248 RAM_STICK = register(
      "ram_stick", new by(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_22488().method_9631(state -> 3))
   );
   public static final class_2248 GIRL_HOLOGRAM = register(
      "girl_hologram",
      new bq(class_2251.method_9630(class_2246.field_10033).method_9626(class_2498.field_27197).method_22488().method_42327().method_9631(state -> 8))
   );
   public static final class_2248 DUST_PILE = register(
      "dust_pile",
      new aT(
         class_2251.method_9630(class_2246.field_28680).method_9634().method_22488().method_42327(),
         CH.CARE_RAG,
         false,
         1,
         "dust",
         (w, p) -> class_2246.field_10124.method_9564(),
         0.0,
         0.0,
         0.0,
         16.0,
         1.0,
         16.0
      )
   );
   public static final class_2248 GLOWING_WEB = register(
      "glowing_web",
      new aT(
         class_2251.method_9630(class_2246.field_10343).method_9634().method_22488().method_42327().method_9631(state -> 7),
         CH.CARE_BROOM,
         false,
         1,
         "web",
         (w, p) -> class_2246.field_10124.method_9564(),
         1.0,
         0.0,
         1.0,
         15.0,
         15.0,
         15.0
      )
   );
   public static final class_2248 TANGLED_WIRE = register(
      "tangled_wire",
      new aT(
         class_2251.method_9630(class_2246.field_10085).method_42327(),
         null,
         false,
         1,
         "tangle",
         (w, p) -> WIRE_BLOCK.method_9564(),
         0.0,
         0.0,
         0.0,
         16.0,
         16.0,
         16.0
      )
   );
   public static final class_2248 DAMAGED_CHIP = register(
      "damaged_chip",
      new aT(
         class_2251.method_9630(class_2246.field_10085).method_42327(),
         CH.REPAIR_KIT,
         false,
         2,
         "chip",
         (w, p) -> bs.MICROCHIP_BLOCK.method_9564(),
         0.0,
         0.0,
         0.0,
         16.0,
         16.0,
         16.0
      )
   );
   public static final class_2248 OVERHEATED_CORE = register(
      "overheated_core",
      new aT(
         class_2251.method_9630(class_2246.field_10085).method_42327().method_9631(state -> 15),
         CH.THERMAL_PASTE,
         true,
         3,
         "paste",
         Lr::coolCore,
         0.0,
         0.0,
         0.0,
         16.0,
         16.0,
         16.0
      )
   );
   public static final class_2248 DISCHARGED_BATTERY = register(
      "discharged_battery",
      new aT(
         class_2251.method_9630(class_2246.field_10085).method_42327(),
         class_1802.field_8725,
         true,
         1,
         "battery",
         (w, p) -> bs.BATTERY_CELL.method_9564(),
         0.0,
         0.0,
         0.0,
         16.0,
         16.0,
         16.0
      )
   );
   public static final class_2248 CYBER_ROSE = register("cyber_rose", plant(false));
   public static final class_2248 CYBER_ROSE_SMALL = register("cyber_rose_small", plant(true));
   public static final class_2248 CYBER_LILAC = register("cyber_lilac", plant(false));
   public static final class_2248 CYBER_LILAC_SMALL = register("cyber_lilac_small", plant(true));
   public static final class_2248 CYBER_PEONY = register("cyber_peony", plant(false));
   public static final class_2248 CYBER_PEONY_SMALL = register("cyber_peony_small", plant(true));
   public static final class_2248[] PLANTS = new class_2248[]{
      bs.CYBER_ROSE, CYBER_ROSE_SMALL, bs.CYBER_LILAC, CYBER_LILAC_SMALL, bs.CYBER_PEONY, bs.CYBER_PEONY_SMALL
   };
   public static final class_2248 MUSIC_CENTER = register(
      "music_center", new bu(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 6))
   );
   public static final class_2248 TUNER_BLOCK = register(
      "tuner_block", new bx(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 8), Lw.TUNER)
   );
   public static final class_2248 PATCH_BLOCK = register(
      "patch_block", new bx(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 8), Lw.PATCH)
   );
   public static final class_2248 FUSE_BLOCK = register(
      "fuse_block", new bx(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 8), Lw.FUSES)
   );
   public static final class_2248 LOAD_BLOCK = register(
      "load_block", new bx(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 8), Lw.LOAD)
   );
   public static final class_2248 CYBER_CHEST = register(
      "cyber_chest", new ba(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 4))
   );
   public static final class_2248 CYBER_BARREL = register(
      "cyber_barrel", new ba(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 4))
   );
   public static final class_2591<bb> CYBER_CONTAINER_ENTITY = (class_2591<bb>)class_2378.method_10230(
      class_7923.field_41181,
      new class_2960("bonfie", "cyber_container"),
      FabricBlockEntityTypeBuilder.create(bb::new, new class_2248[]{bs.CYBER_CHEST, CYBER_BARREL}).build()
   );
   public static final class_2248 CONTROL_PANEL = register(
      "control_panel", new aV(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533).method_9631(state -> 9))
   );
   public static final String[] GIRLS = new String[]{
      "bonfie",
      "fexa",
      "chiku",
      "frenni",
      "marie",
      "elora",
      "lucia",
      "rubie",
      "goldie",
      "malo",
      "renamon",
      "roxy",
      "miko",
      "nile",
      "sammy",
      "poppi",
      "celestia",
      "ballora",
      "ffreddy",
      "ffoxy",
      "lolbit",
      "tangle",
      "ankha",
      "vilma",
      "eliza",
      "enni",
      "fluttershy",
      "rorre",
      "tsira",
      "ari",
      "siera",
      "femmi",
      "makima",
      "nyx",
      "skelliga",
      "kaboom"
   };
   public static final class_2248[] PROCESSOR_CORE = registerGirls(
      "processor_core", () -> new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_27197).method_9631(state -> 15))
   );
   public static final class_2248[] PROCESSOR_CASING = registerGirls(
      "processor_casing", () -> new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_22150))
   );
   public static final class_2248[] CONSCIOUSNESS = registerGirls(
      "consciousness", () -> new class_2248(class_2251.method_9630(class_2246.field_10540).method_9626(class_2498.field_27197).method_9631(state -> 7))
   );
   public static final class_2248[] MIND_PORTAL = registerGirls(
      "mind_portal",
      () -> new class_2248(
         class_2251.method_9637()
            .method_9634()
            .method_42327()
            .method_9629(-1.0F, 3600000.0F)
            .method_9626(class_2498.field_11537)
            .method_9631(state -> 11)
            .method_50012(class_3619.field_15972)
      )
   );

   public static class_2248 plushBlock(String girlId) {
      for (class_2248 var4 : GIRL_PLUSHES) {
         if (var4 instanceof bo var5 && var5.getGirlId().equals(girlId)) {
            return var4;
         }
      }

      return GIRL_PLUSHES[0];
   }

   static class_2248 hull() {
      return new class_2248(class_2251.method_9630(class_2246.field_10085).method_9626(class_2498.field_11533));
   }

   static class_2248[] registerGirls(String string, Supplier<class_2248> supplier) {
        class_2248[] class_2248Array = new class_2248[GIRLS.length];
        for (int i = 0; i < GIRLS.length; ++i) {
            class_2248Array[i] = bs.register((String)((Object)(((String)string) + "_" + (GIRLS[i]))), supplier.get());
        }
        return class_2248Array;
    }

   static class_2248 registerWithoutItem(String name, class_2248 block) {
      return (class_2248)class_2378.method_10230(class_7923.field_41175, new class_2960("bonfie", name), block);
   }

   static class_2248 register(String name, class_2248 block) {
      class_2960 var2 = new class_2960("bonfie", name);
      class_2248 var3 = (class_2248)class_2378.method_10230(class_7923.field_41175, var2, block);
      class_2378.method_10230(class_7923.field_41178, var2, new CB(var3, new class_1793()));
      return var3;
   }

   public static String doorWood(int index) {
      return (String)DOOR_WOODS[index][0];
   }

   static class_2248 placeable(String name, class_2248 block) {
      class_2960 var2 = new class_2960("bonfie", name);
      class_2248 var3 = (class_2248)class_2378.method_10230(class_7923.field_41175, var2, block);
      class_2378.method_10230(class_7923.field_41178, var2, new class_1747(var3, new class_1793()));
      return var3;
   }

   static class_2248[] registerGirlPlushes() {
      String[] var0 = new String[]{
         "bonfie",
         "chiku",
         "fexa",
         "frenni",
         "marie",
         "elora",
         "lucia",
         "rubie",
         "goldie",
         "malo",
         "renamon",
         "roxy",
         "miko",
         "nile",
         "sammy",
         "poppi",
         "celestia",
         "ballora",
         "ffreddy",
         "ffoxy",
         "lolbit",
         "tangle",
         "ankha",
         "vilma",
         "eliza",
         "enni",
         "fluttershy",
         "rorre",
         "tsira",
         "ari",
         "siera",
         "femmi",
         "makima",
         "nyx",
         "skelliga",
         "kaboom"
      };
      class_2248[] var1 = new class_2248[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = registerWithoutItem(
            (var0[var2]) + "_plush",
            new bo(var0[var2], class_2251.method_9630(class_2246.field_10446).method_9626(class_2498.field_11543).method_22488())
         );
      }

      return var1;
   }

   static class_2248 plant(boolean small) {
      return new bd(
         class_2251.method_9630(class_2246.field_10449).method_9626(class_2498.field_27198).method_9631(state -> state.method_11654(bd.WILTED) ? 0 : 7), small
      );
   }

   bs() {
   }

   public static class_2248 vanillaDoor(int index) {
      return (class_2248)DOOR_WOODS[index][1];
   }

   public static int girlIndex(String girlId) {
      for (int var1 = 0; var1 < GIRLS.length; var1++) {
         if (GIRLS[var1].equals(girlId)) {
            return var1;
         }
      }

      return 0;
   }

   public static void init() {
   }

   static class_2248[] registerTallDoors() {
        class_2248[] class_2248Array = new class_2248[DOOR_WOODS.length];
        for (int i = 0; i < DOOR_WOODS.length; ++i) {
            class_2248 class_22482 = (class_2248)DOOR_WOODS[i][1];
            class_8177 class_81772 = (class_8177)DOOR_WOODS[i][2];
            class_2248Array[i] = bs.placeable((String)((Object)(((Object)DOOR_WOODS[i][0]) + "_tall_door")), (class_2248)new bH(class_4970.class_2251.method_9630((class_4970)class_22482).method_22488(), class_81772));
        }
        return class_2248Array;
    }}
