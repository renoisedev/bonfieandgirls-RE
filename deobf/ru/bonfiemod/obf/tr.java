package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1642;
import net.minecraft.class_5819;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class tr {
   private static final String[] SAMMY_COMBAT = new String[]{
      "bonfie.sammy.combat.1",
      "bonfie.sammy.combat.2",
      "bonfie.sammy.combat.3",
      "bonfie.sammy.combat.4",
      "bonfie.sammy.combat.5",
      "bonfie.sammy.combat.6",
      "bonfie.sammy.combat.7",
      "bonfie.sammy.combat.8",
      "bonfie.sammy.combat.9",
      "bonfie.sammy.combat.10",
      "bonfie.sammy.combat.11",
      "bonfie.sammy.combat.12"
   };
   private static final String[] GOLDIE_COMBAT = new String[]{
      "bonfie.goldie.combat.1",
      "bonfie.goldie.combat.2",
      "bonfie.goldie.combat.3",
      "bonfie.goldie.combat.4",
      "bonfie.goldie.combat.5",
      "bonfie.goldie.combat.6",
      "bonfie.goldie.combat.7",
      "bonfie.goldie.combat.8",
      "bonfie.goldie.combat.9",
      "bonfie.goldie.combat.10",
      "bonfie.goldie.combat.11",
      "bonfie.goldie.combat.12"
   };
   private static final String[] ARI_COMBAT = new String[]{
      "bonfie.ari.combat.1",
      "bonfie.ari.combat.2",
      "bonfie.ari.combat.3",
      "bonfie.ari.combat.4",
      "bonfie.ari.combat.5",
      "bonfie.ari.combat.6",
      "bonfie.ari.combat.7",
      "bonfie.ari.combat.8",
      "bonfie.ari.combat.9",
      "bonfie.ari.combat.10",
      "bonfie.ari.combat.11",
      "bonfie.ari.combat.12"
   };
   private static final Set<class_1299<?>> PEACEFUL = Set.of(
      class_1299.field_6085,
      class_1299.field_6132,
      class_1299.field_6115,
      class_1299.field_6077,
      class_1299.field_6147,
      class_1299.field_6074,
      class_1299.field_6093,
      class_1299.field_6140,
      class_1299.field_16281,
      class_1299.field_6081,
      class_1299.field_6055,
      class_1299.field_20346,
      class_1299.field_17713
   );
   private static final String[] FEMMI_COMBAT = new String[]{
      "bonfie.femmi.combat.1",
      "bonfie.femmi.combat.2",
      "bonfie.femmi.combat.3",
      "bonfie.femmi.combat.4",
      "bonfie.femmi.combat.5",
      "bonfie.femmi.combat.6",
      "bonfie.femmi.combat.7",
      "bonfie.femmi.combat.8",
      "bonfie.femmi.combat.9",
      "bonfie.femmi.combat.10",
      "bonfie.femmi.combat.11",
      "bonfie.femmi.combat.12"
   };
   private static final String[] SIERA_COMBAT = new String[]{
      "bonfie.siera.combat.1",
      "bonfie.siera.combat.2",
      "bonfie.siera.combat.3",
      "bonfie.siera.combat.4",
      "bonfie.siera.combat.5",
      "bonfie.siera.combat.6",
      "bonfie.siera.combat.7",
      "bonfie.siera.combat.8",
      "bonfie.siera.combat.9",
      "bonfie.siera.combat.10",
      "bonfie.siera.combat.11",
      "bonfie.siera.combat.12"
   };
   private static final String[] TANGLE_COMBAT = new String[]{
      "bonfie.tangle.combat.1",
      "bonfie.tangle.combat.2",
      "bonfie.tangle.combat.3",
      "bonfie.tangle.combat.4",
      "bonfie.tangle.combat.5",
      "bonfie.tangle.combat.6",
      "bonfie.tangle.combat.7",
      "bonfie.tangle.combat.8",
      "bonfie.tangle.combat.9",
      "bonfie.tangle.combat.10",
      "bonfie.tangle.combat.11",
      "bonfie.tangle.combat.12"
   };
   private static final String[] ELIZA_COMBAT = new String[]{
      "bonfie.eliza.combat.1",
      "bonfie.eliza.combat.2",
      "bonfie.eliza.combat.3",
      "bonfie.eliza.combat.4",
      "bonfie.eliza.combat.5",
      "bonfie.eliza.combat.6",
      "bonfie.eliza.combat.7",
      "bonfie.eliza.combat.8",
      "bonfie.eliza.combat.9",
      "bonfie.eliza.combat.10",
      "bonfie.eliza.combat.11",
      "bonfie.eliza.combat.12"
   };
   private static final String[] NILE_COMBAT = new String[]{
      "bonfie.nile.combat.1",
      "bonfie.nile.combat.2",
      "bonfie.nile.combat.3",
      "bonfie.nile.combat.4",
      "bonfie.nile.combat.5",
      "bonfie.nile.combat.6",
      "bonfie.nile.combat.7",
      "bonfie.nile.combat.8",
      "bonfie.nile.combat.9",
      "bonfie.nile.combat.10",
      "bonfie.nile.combat.11",
      "bonfie.nile.combat.12"
   };
   private static final String[] FFOXY_COMBAT = new String[]{
      "bonfie.ffoxy.combat.1",
      "bonfie.ffoxy.combat.2",
      "bonfie.ffoxy.combat.3",
      "bonfie.ffoxy.combat.4",
      "bonfie.ffoxy.combat.5",
      "bonfie.ffoxy.combat.6",
      "bonfie.ffoxy.combat.7",
      "bonfie.ffoxy.combat.8",
      "bonfie.ffoxy.combat.9",
      "bonfie.ffoxy.combat.10",
      "bonfie.ffoxy.combat.11",
      "bonfie.ffoxy.combat.12"
   };
   private static final String[] TSIRA_COMBAT = new String[]{
      "bonfie.tsira.combat.1",
      "bonfie.tsira.combat.2",
      "bonfie.tsira.combat.3",
      "bonfie.tsira.combat.4",
      "bonfie.tsira.combat.5",
      "bonfie.tsira.combat.6",
      "bonfie.tsira.combat.7",
      "bonfie.tsira.combat.8",
      "bonfie.tsira.combat.9",
      "bonfie.tsira.combat.10",
      "bonfie.tsira.combat.11",
      "bonfie.tsira.combat.12"
   };
   private static final String[] ELORA_COMBAT = new String[]{
      "bonfie.elora.combat.1",
      "bonfie.elora.combat.2",
      "bonfie.elora.combat.3",
      "bonfie.elora.combat.4",
      "bonfie.elora.combat.5",
      "bonfie.elora.combat.6",
      "bonfie.elora.combat.7",
      "bonfie.elora.combat.8",
      "bonfie.elora.combat.9",
      "bonfie.elora.combat.10",
      "bonfie.elora.combat.11",
      "bonfie.elora.combat.12"
   };
   private static final String[] POPPI_COMBAT = new String[]{
      "bonfie.poppi.combat.1",
      "bonfie.poppi.combat.2",
      "bonfie.poppi.combat.3",
      "bonfie.poppi.combat.4",
      "bonfie.poppi.combat.5",
      "bonfie.poppi.combat.6",
      "bonfie.poppi.combat.7",
      "bonfie.poppi.combat.8",
      "bonfie.poppi.combat.9",
      "bonfie.poppi.combat.10",
      "bonfie.poppi.combat.11",
      "bonfie.poppi.combat.12"
   };
   private static final Map<class_1299<?>, String[][]> LINES = new HashMap<>();
   private static final String[][] BABY_ZOMBIE = byGirl(
      new String[]{"bonfie.combat_lines.685", "bonfie.combat_lines.686", "bonfie.combat_lines.687"},
      new String[]{"bonfie.combat_lines.688", "bonfie.combat_lines.689", "bonfie.combat_lines.690"},
      new String[]{"bonfie.combat_lines.691", "bonfie.combat_lines.692", "bonfie.combat_lines.693"},
      new String[]{"bonfie.combat_lines.694", "bonfie.combat_lines.695", "bonfie.combat_lines.696"},
      new String[]{"bonfie.combat_lines.868", "bonfie.combat_lines.869", "bonfie.combat_lines.870"}
   );
   private static final String[] MALO_COMBAT = new String[]{
      "bonfie.malo.combat.1",
      "bonfie.malo.combat.2",
      "bonfie.malo.combat.3",
      "bonfie.malo.combat.4",
      "bonfie.malo.combat.5",
      "bonfie.malo.combat.6",
      "bonfie.malo.combat.7",
      "bonfie.malo.combat.8",
      "bonfie.malo.combat.9",
      "bonfie.malo.combat.10",
      "bonfie.malo.combat.11",
      "bonfie.malo.combat.12"
   };
   private static final String[] VILMA_COMBAT = new String[]{
      "bonfie.vilma.combat.1",
      "bonfie.vilma.combat.2",
      "bonfie.vilma.combat.3",
      "bonfie.vilma.combat.4",
      "bonfie.vilma.combat.5",
      "bonfie.vilma.combat.6",
      "bonfie.vilma.combat.7",
      "bonfie.vilma.combat.8",
      "bonfie.vilma.combat.9",
      "bonfie.vilma.combat.10",
      "bonfie.vilma.combat.11",
      "bonfie.vilma.combat.12"
   };
   private static final String[] ANKHA_COMBAT = new String[]{
      "bonfie.ankha.combat.1",
      "bonfie.ankha.combat.2",
      "bonfie.ankha.combat.3",
      "bonfie.ankha.combat.4",
      "bonfie.ankha.combat.5",
      "bonfie.ankha.combat.6",
      "bonfie.ankha.combat.7",
      "bonfie.ankha.combat.8",
      "bonfie.ankha.combat.9",
      "bonfie.ankha.combat.10",
      "bonfie.ankha.combat.11",
      "bonfie.ankha.combat.12"
   };
   private static final String[] FFREDDY_COMBAT = new String[]{
      "bonfie.ffreddy.combat.1",
      "bonfie.ffreddy.combat.2",
      "bonfie.ffreddy.combat.3",
      "bonfie.ffreddy.combat.4",
      "bonfie.ffreddy.combat.5",
      "bonfie.ffreddy.combat.6",
      "bonfie.ffreddy.combat.7",
      "bonfie.ffreddy.combat.8",
      "bonfie.ffreddy.combat.9",
      "bonfie.ffreddy.combat.10",
      "bonfie.ffreddy.combat.11",
      "bonfie.ffreddy.combat.12"
   };
   private static final String[] MIKO_COMBAT = new String[]{
      "bonfie.miko.combat.1",
      "bonfie.miko.combat.2",
      "bonfie.miko.combat.3",
      "bonfie.miko.combat.4",
      "bonfie.miko.combat.5",
      "bonfie.miko.combat.6",
      "bonfie.miko.combat.7",
      "bonfie.miko.combat.8",
      "bonfie.miko.combat.9",
      "bonfie.miko.combat.10",
      "bonfie.miko.combat.11",
      "bonfie.miko.combat.12"
   };
   private static final String[] ROXY_COMBAT = new String[]{
      "bonfie.roxy.combat.1",
      "bonfie.roxy.combat.2",
      "bonfie.roxy.combat.3",
      "bonfie.roxy.combat.4",
      "bonfie.roxy.combat.5",
      "bonfie.roxy.combat.6",
      "bonfie.roxy.combat.7",
      "bonfie.roxy.combat.8",
      "bonfie.roxy.combat.9",
      "bonfie.roxy.combat.10",
      "bonfie.roxy.combat.11",
      "bonfie.roxy.combat.12"
   };
   private static final String[] RUBIE_COMBAT = new String[]{
      "bonfie.rubie.combat.1",
      "bonfie.rubie.combat.2",
      "bonfie.rubie.combat.3",
      "bonfie.rubie.combat.4",
      "bonfie.rubie.combat.5",
      "bonfie.rubie.combat.6",
      "bonfie.rubie.combat.7",
      "bonfie.rubie.combat.8",
      "bonfie.rubie.combat.9",
      "bonfie.rubie.combat.10",
      "bonfie.rubie.combat.11",
      "bonfie.rubie.combat.12"
   };
   private static final String[] LUCIA_COMBAT = new String[]{
      "bonfie.lucia.combat.1",
      "bonfie.lucia.combat.2",
      "bonfie.lucia.combat.3",
      "bonfie.lucia.combat.4",
      "bonfie.lucia.combat.5",
      "bonfie.lucia.combat.6",
      "bonfie.lucia.combat.7",
      "bonfie.lucia.combat.8",
      "bonfie.lucia.combat.9",
      "bonfie.lucia.combat.10",
      "bonfie.lucia.combat.11",
      "bonfie.lucia.combat.12"
   };
   private static final String[] RORRE_COMBAT = new String[]{
      "bonfie.rorre.combat.1",
      "bonfie.rorre.combat.2",
      "bonfie.rorre.combat.3",
      "bonfie.rorre.combat.4",
      "bonfie.rorre.combat.5",
      "bonfie.rorre.combat.6",
      "bonfie.rorre.combat.7",
      "bonfie.rorre.combat.8",
      "bonfie.rorre.combat.9",
      "bonfie.rorre.combat.10",
      "bonfie.rorre.combat.11",
      "bonfie.rorre.combat.12"
   };
   private static final String[] RENAMON_COMBAT = new String[]{
      "bonfie.renamon.combat.1",
      "bonfie.renamon.combat.2",
      "bonfie.renamon.combat.3",
      "bonfie.renamon.combat.4",
      "bonfie.renamon.combat.5",
      "bonfie.renamon.combat.6",
      "bonfie.renamon.combat.7",
      "bonfie.renamon.combat.8",
      "bonfie.renamon.combat.9",
      "bonfie.renamon.combat.10",
      "bonfie.renamon.combat.11",
      "bonfie.renamon.combat.12"
   };
   private static final String[] CELESTIA_COMBAT = new String[]{
      "bonfie.celestia.combat.1",
      "bonfie.celestia.combat.2",
      "bonfie.celestia.combat.3",
      "bonfie.celestia.combat.4",
      "bonfie.celestia.combat.5",
      "bonfie.celestia.combat.6",
      "bonfie.celestia.combat.7",
      "bonfie.celestia.combat.8",
      "bonfie.celestia.combat.9",
      "bonfie.celestia.combat.10",
      "bonfie.celestia.combat.11",
      "bonfie.celestia.combat.12"
   };
   private static final String[] MAKIMA_COMBAT = new String[]{
      "bonfie.makima.combat.1",
      "bonfie.makima.combat.2",
      "bonfie.makima.combat.3",
      "bonfie.makima.combat.4",
      "bonfie.makima.combat.5",
      "bonfie.makima.combat.6",
      "bonfie.makima.combat.7",
      "bonfie.makima.combat.8",
      "bonfie.makima.combat.9",
      "bonfie.makima.combat.10",
      "bonfie.makima.combat.11",
      "bonfie.makima.combat.12"
   };
   private static final String[] ENNI_COMBAT = new String[]{
      "bonfie.enni.combat.1",
      "bonfie.enni.combat.2",
      "bonfie.enni.combat.3",
      "bonfie.enni.combat.4",
      "bonfie.enni.combat.5",
      "bonfie.enni.combat.6",
      "bonfie.enni.combat.7",
      "bonfie.enni.combat.8",
      "bonfie.enni.combat.9",
      "bonfie.enni.combat.10",
      "bonfie.enni.combat.11",
      "bonfie.enni.combat.12"
   };
   private static final String[] FLUTTERSHY_COMBAT = new String[]{
      "bonfie.fluttershy.combat.1",
      "bonfie.fluttershy.combat.2",
      "bonfie.fluttershy.combat.3",
      "bonfie.fluttershy.combat.4",
      "bonfie.fluttershy.combat.5",
      "bonfie.fluttershy.combat.6",
      "bonfie.fluttershy.combat.7",
      "bonfie.fluttershy.combat.8",
      "bonfie.fluttershy.combat.9",
      "bonfie.fluttershy.combat.10",
      "bonfie.fluttershy.combat.11",
      "bonfie.fluttershy.combat.12"
   };
   private static final String[] BALLORA_COMBAT = new String[]{
      "bonfie.ballora.combat.1",
      "bonfie.ballora.combat.2",
      "bonfie.ballora.combat.3",
      "bonfie.ballora.combat.4",
      "bonfie.ballora.combat.5",
      "bonfie.ballora.combat.6",
      "bonfie.ballora.combat.7",
      "bonfie.ballora.combat.8",
      "bonfie.ballora.combat.9",
      "bonfie.ballora.combat.10",
      "bonfie.ballora.combat.11",
      "bonfie.ballora.combat.12"
   };
   private static final String[] LOLBIT_COMBAT = new String[]{
      "bonfie.lolbit.combat.1",
      "bonfie.lolbit.combat.2",
      "bonfie.lolbit.combat.3",
      "bonfie.lolbit.combat.4",
      "bonfie.lolbit.combat.5",
      "bonfie.lolbit.combat.6",
      "bonfie.lolbit.combat.7",
      "bonfie.lolbit.combat.8",
      "bonfie.lolbit.combat.9",
      "bonfie.lolbit.combat.10",
      "bonfie.lolbit.combat.11",
      "bonfie.lolbit.combat.12"
   };

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static int indexOf(CompanionVariant variant) {
      if (variant == null) {
         return 0;
      } else {
         return switch (tq.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[variant.ordinal()]) {
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 3;
            case 4 -> 4;
            case 5 -> 2;
            case 6 -> 2;
            case 7 -> 2;
            case 8 -> 2;
            case 9 -> 2;
            case 10 -> 2;
            case 11 -> 2;
            case 12 -> 2;
            case 13 -> 2;
            case 14 -> 2;
            case 15 -> 2;
            case 16 -> 2;
            case 17, 18, 19 -> 2;
            case 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35 -> 2;
            default -> throw new IncompatibleClassChangeError();
         };
      }
   }

   public static boolean isPeaceful(class_1299<?> type) {
      return PEACEFUL.contains(type);
   }

   private static String[][] byGirl(String[] bonfie, String[] chiku, String[] fexa, String[] frenni, String[] marie) {
      return new String[][]{bonfie, chiku, fexa, frenni, marie};
   }

   public static boolean knows(class_1309 entity) {
      return entity != null && LINES.containsKey(entity.method_5864());
   }

   static {
      put(
         class_1299.field_6051,
         new String[]{"bonfie.combat_lines.1", "bonfie.combat_lines.2", "bonfie.combat_lines.3", "bonfie.combat_lines.4", "bonfie.combat_lines.5"},
         new String[]{"bonfie.combat_lines.6", "bonfie.combat_lines.7", "bonfie.combat_lines.8", "bonfie.combat_lines.9", "bonfie.combat_lines.10"},
         new String[]{"bonfie.combat_lines.11", "bonfie.combat_lines.12", "bonfie.combat_lines.13", "bonfie.combat_lines.14", "bonfie.combat_lines.15"},
         new String[]{"bonfie.combat_lines.16", "bonfie.combat_lines.17", "bonfie.combat_lines.18", "bonfie.combat_lines.19", "bonfie.combat_lines.20"},
         new String[]{"bonfie.combat_lines.697", "bonfie.combat_lines.698", "bonfie.combat_lines.699", "bonfie.combat_lines.700", "bonfie.combat_lines.701"}
      );
      put(
         class_1299.field_6046,
         new String[]{"bonfie.combat_lines.21", "bonfie.combat_lines.22", "bonfie.combat_lines.23", "bonfie.combat_lines.24", "bonfie.combat_lines.25"},
         new String[]{"bonfie.combat_lines.26", "bonfie.combat_lines.27", "bonfie.combat_lines.28", "bonfie.combat_lines.29", "bonfie.combat_lines.30"},
         new String[]{"bonfie.combat_lines.31", "bonfie.combat_lines.32", "bonfie.combat_lines.33", "bonfie.combat_lines.34", "bonfie.combat_lines.35"},
         new String[]{"bonfie.combat_lines.36", "bonfie.combat_lines.37", "bonfie.combat_lines.38", "bonfie.combat_lines.39", "bonfie.combat_lines.40"},
         new String[]{"bonfie.combat_lines.702", "bonfie.combat_lines.703", "bonfie.combat_lines.704", "bonfie.combat_lines.705", "bonfie.combat_lines.706"}
      );
      put(
         class_1299.field_6137,
         new String[]{"bonfie.combat_lines.41", "bonfie.combat_lines.42", "bonfie.combat_lines.43", "bonfie.combat_lines.44", "bonfie.combat_lines.45"},
         new String[]{"bonfie.combat_lines.46", "bonfie.combat_lines.47", "bonfie.combat_lines.48", "bonfie.combat_lines.49", "bonfie.combat_lines.50"},
         new String[]{"bonfie.combat_lines.51", "bonfie.combat_lines.52", "bonfie.combat_lines.53", "bonfie.combat_lines.54", "bonfie.combat_lines.55"},
         new String[]{"bonfie.combat_lines.56", "bonfie.combat_lines.57", "bonfie.combat_lines.58", "bonfie.combat_lines.59", "bonfie.combat_lines.60"},
         new String[]{"bonfie.combat_lines.707", "bonfie.combat_lines.708", "bonfie.combat_lines.709", "bonfie.combat_lines.710", "bonfie.combat_lines.711"}
      );
      put(
         class_1299.field_6076,
         new String[]{"bonfie.combat_lines.61", "bonfie.combat_lines.62", "bonfie.combat_lines.63", "bonfie.combat_lines.64", "bonfie.combat_lines.65"},
         new String[]{"bonfie.combat_lines.66", "bonfie.combat_lines.67", "bonfie.combat_lines.68", "bonfie.combat_lines.69", "bonfie.combat_lines.70"},
         new String[]{"bonfie.combat_lines.71", "bonfie.combat_lines.72", "bonfie.combat_lines.73", "bonfie.combat_lines.74", "bonfie.combat_lines.75"},
         new String[]{"bonfie.combat_lines.76", "bonfie.combat_lines.77", "bonfie.combat_lines.78", "bonfie.combat_lines.79", "bonfie.combat_lines.80"},
         new String[]{"bonfie.combat_lines.712", "bonfie.combat_lines.713", "bonfie.combat_lines.714", "bonfie.combat_lines.715", "bonfie.combat_lines.716"}
      );
      put(
         class_1299.field_6071,
         new String[]{"bonfie.combat_lines.81", "bonfie.combat_lines.82", "bonfie.combat_lines.83", "bonfie.combat_lines.84", "bonfie.combat_lines.85"},
         new String[]{"bonfie.combat_lines.86", "bonfie.combat_lines.87", "bonfie.combat_lines.88", "bonfie.combat_lines.89", "bonfie.combat_lines.90"},
         new String[]{"bonfie.combat_lines.91", "bonfie.combat_lines.92", "bonfie.combat_lines.93", "bonfie.combat_lines.94", "bonfie.combat_lines.95"},
         new String[]{"bonfie.combat_lines.96", "bonfie.combat_lines.97", "bonfie.combat_lines.98", "bonfie.combat_lines.99", "bonfie.combat_lines.100"},
         new String[]{"bonfie.combat_lines.717", "bonfie.combat_lines.718", "bonfie.combat_lines.719", "bonfie.combat_lines.720", "bonfie.combat_lines.721"}
      );
      put(
         class_1299.field_6091,
         new String[]{"bonfie.combat_lines.101", "bonfie.combat_lines.102", "bonfie.combat_lines.103", "bonfie.combat_lines.104", "bonfie.combat_lines.105"},
         new String[]{"bonfie.combat_lines.106", "bonfie.combat_lines.107", "bonfie.combat_lines.108", "bonfie.combat_lines.109", "bonfie.combat_lines.110"},
         new String[]{"bonfie.combat_lines.111", "bonfie.combat_lines.112", "bonfie.combat_lines.113", "bonfie.combat_lines.114", "bonfie.combat_lines.115"},
         new String[]{"bonfie.combat_lines.116", "bonfie.combat_lines.117", "bonfie.combat_lines.118", "bonfie.combat_lines.119", "bonfie.combat_lines.120"},
         new String[]{"bonfie.combat_lines.722", "bonfie.combat_lines.723", "bonfie.combat_lines.724", "bonfie.combat_lines.725", "bonfie.combat_lines.726"}
      );
      put(
         class_1299.field_6098,
         new String[]{"bonfie.combat_lines.121", "bonfie.combat_lines.122", "bonfie.combat_lines.123", "bonfie.combat_lines.124", "bonfie.combat_lines.125"},
         new String[]{"bonfie.combat_lines.126", "bonfie.combat_lines.127", "bonfie.combat_lines.128", "bonfie.combat_lines.129", "bonfie.combat_lines.130"},
         new String[]{"bonfie.combat_lines.131", "bonfie.combat_lines.132", "bonfie.combat_lines.133", "bonfie.combat_lines.134", "bonfie.combat_lines.135"},
         new String[]{"bonfie.combat_lines.136", "bonfie.combat_lines.137", "bonfie.combat_lines.138", "bonfie.combat_lines.139", "bonfie.combat_lines.140"},
         new String[]{"bonfie.combat_lines.727", "bonfie.combat_lines.728", "bonfie.combat_lines.729", "bonfie.combat_lines.730", "bonfie.combat_lines.731"}
      );
      put(
         class_1299.field_6123,
         new String[]{"bonfie.combat_lines.141", "bonfie.combat_lines.142", "bonfie.combat_lines.143", "bonfie.combat_lines.144", "bonfie.combat_lines.145"},
         new String[]{"bonfie.combat_lines.146", "bonfie.combat_lines.147", "bonfie.combat_lines.148", "bonfie.combat_lines.149", "bonfie.combat_lines.150"},
         new String[]{"bonfie.combat_lines.151", "bonfie.combat_lines.152", "bonfie.combat_lines.153", "bonfie.combat_lines.154", "bonfie.combat_lines.155"},
         new String[]{"bonfie.combat_lines.156", "bonfie.combat_lines.157", "bonfie.combat_lines.158", "bonfie.combat_lines.159", "bonfie.combat_lines.160"},
         new String[]{"bonfie.combat_lines.732", "bonfie.combat_lines.733", "bonfie.combat_lines.734", "bonfie.combat_lines.735", "bonfie.combat_lines.736"}
      );
      put(
         class_1299.field_6054,
         new String[]{"bonfie.combat_lines.161", "bonfie.combat_lines.162", "bonfie.combat_lines.163", "bonfie.combat_lines.164", "bonfie.combat_lines.165"},
         new String[]{"bonfie.combat_lines.166", "bonfie.combat_lines.167", "bonfie.combat_lines.168", "bonfie.combat_lines.169", "bonfie.combat_lines.170"},
         new String[]{"bonfie.combat_lines.171", "bonfie.combat_lines.172", "bonfie.combat_lines.173", "bonfie.combat_lines.174", "bonfie.combat_lines.175"},
         new String[]{"bonfie.combat_lines.176", "bonfie.combat_lines.177", "bonfie.combat_lines.178", "bonfie.combat_lines.179", "bonfie.combat_lines.180"},
         new String[]{"bonfie.combat_lines.737", "bonfie.combat_lines.738", "bonfie.combat_lines.739", "bonfie.combat_lines.740", "bonfie.combat_lines.741"}
      );
      put(
         class_1299.field_6079,
         new String[]{"bonfie.combat_lines.181", "bonfie.combat_lines.182", "bonfie.combat_lines.183", "bonfie.combat_lines.184", "bonfie.combat_lines.185"},
         new String[]{"bonfie.combat_lines.186", "bonfie.combat_lines.187", "bonfie.combat_lines.188", "bonfie.combat_lines.189", "bonfie.combat_lines.190"},
         new String[]{"bonfie.combat_lines.191", "bonfie.combat_lines.192", "bonfie.combat_lines.193", "bonfie.combat_lines.194", "bonfie.combat_lines.195"},
         new String[]{"bonfie.combat_lines.196", "bonfie.combat_lines.197", "bonfie.combat_lines.198", "bonfie.combat_lines.199", "bonfie.combat_lines.200"},
         new String[]{"bonfie.combat_lines.742", "bonfie.combat_lines.743", "bonfie.combat_lines.744", "bonfie.combat_lines.745", "bonfie.combat_lines.746"}
      );
      put(
         class_1299.field_6084,
         new String[]{"bonfie.combat_lines.201", "bonfie.combat_lines.202", "bonfie.combat_lines.203", "bonfie.combat_lines.204", "bonfie.combat_lines.205"},
         new String[]{"bonfie.combat_lines.206", "bonfie.combat_lines.207", "bonfie.combat_lines.208", "bonfie.combat_lines.209", "bonfie.combat_lines.210"},
         new String[]{"bonfie.combat_lines.211", "bonfie.combat_lines.212", "bonfie.combat_lines.213", "bonfie.combat_lines.214", "bonfie.combat_lines.215"},
         new String[]{"bonfie.combat_lines.216", "bonfie.combat_lines.217", "bonfie.combat_lines.218", "bonfie.combat_lines.219", "bonfie.combat_lines.220"},
         new String[]{"bonfie.combat_lines.747", "bonfie.combat_lines.748", "bonfie.combat_lines.749", "bonfie.combat_lines.750", "bonfie.combat_lines.751"}
      );
      put(
         class_1299.field_6105,
         new String[]{"bonfie.combat_lines.221", "bonfie.combat_lines.222", "bonfie.combat_lines.223", "bonfie.combat_lines.224", "bonfie.combat_lines.225"},
         new String[]{"bonfie.combat_lines.226", "bonfie.combat_lines.227", "bonfie.combat_lines.228", "bonfie.combat_lines.229", "bonfie.combat_lines.230"},
         new String[]{"bonfie.combat_lines.231", "bonfie.combat_lines.232", "bonfie.combat_lines.233", "bonfie.combat_lines.234", "bonfie.combat_lines.235"},
         new String[]{"bonfie.combat_lines.236", "bonfie.combat_lines.237", "bonfie.combat_lines.238", "bonfie.combat_lines.239", "bonfie.combat_lines.240"},
         new String[]{"bonfie.combat_lines.752", "bonfie.combat_lines.753", "bonfie.combat_lines.754", "bonfie.combat_lines.755", "bonfie.combat_lines.756"}
      );
      put(
         class_1299.field_6117,
         new String[]{"bonfie.combat_lines.241", "bonfie.combat_lines.242", "bonfie.combat_lines.243", "bonfie.combat_lines.244", "bonfie.combat_lines.245"},
         new String[]{"bonfie.combat_lines.246", "bonfie.combat_lines.247", "bonfie.combat_lines.248", "bonfie.combat_lines.249", "bonfie.combat_lines.250"},
         new String[]{"bonfie.combat_lines.251", "bonfie.combat_lines.252", "bonfie.combat_lines.253", "bonfie.combat_lines.254", "bonfie.combat_lines.255"},
         new String[]{"bonfie.combat_lines.256", "bonfie.combat_lines.257", "bonfie.combat_lines.258", "bonfie.combat_lines.259", "bonfie.combat_lines.260"},
         new String[]{"bonfie.combat_lines.757", "bonfie.combat_lines.758", "bonfie.combat_lines.759", "bonfie.combat_lines.760", "bonfie.combat_lines.761"}
      );
      put(
         class_1299.field_6134,
         new String[]{"bonfie.combat_lines.261", "bonfie.combat_lines.262", "bonfie.combat_lines.263", "bonfie.combat_lines.264", "bonfie.combat_lines.265"},
         new String[]{"bonfie.combat_lines.266", "bonfie.combat_lines.267", "bonfie.combat_lines.268", "bonfie.combat_lines.269", "bonfie.combat_lines.270"},
         new String[]{"bonfie.combat_lines.271", "bonfie.combat_lines.272", "bonfie.combat_lines.273", "bonfie.combat_lines.274", "bonfie.combat_lines.275"},
         new String[]{"bonfie.combat_lines.276", "bonfie.combat_lines.277", "bonfie.combat_lines.278", "bonfie.combat_lines.279", "bonfie.combat_lines.280"},
         new String[]{"bonfie.combat_lines.762", "bonfie.combat_lines.763", "bonfie.combat_lines.764", "bonfie.combat_lines.765", "bonfie.combat_lines.766"}
      );
      put(
         class_1299.field_6050,
         new String[]{"bonfie.combat_lines.281", "bonfie.combat_lines.282", "bonfie.combat_lines.283", "bonfie.combat_lines.284", "bonfie.combat_lines.285"},
         new String[]{"bonfie.combat_lines.286", "bonfie.combat_lines.287", "bonfie.combat_lines.288", "bonfie.combat_lines.289", "bonfie.combat_lines.290"},
         new String[]{"bonfie.combat_lines.291", "bonfie.combat_lines.292", "bonfie.combat_lines.293", "bonfie.combat_lines.294", "bonfie.combat_lines.295"},
         new String[]{"bonfie.combat_lines.296", "bonfie.combat_lines.297", "bonfie.combat_lines.298", "bonfie.combat_lines.299", "bonfie.combat_lines.300"},
         new String[]{"bonfie.combat_lines.767", "bonfie.combat_lines.768", "bonfie.combat_lines.769", "bonfie.combat_lines.770", "bonfie.combat_lines.771"}
      );
      put(
         class_1299.field_22281,
         new String[]{"bonfie.combat_lines.301", "bonfie.combat_lines.302", "bonfie.combat_lines.303", "bonfie.combat_lines.304", "bonfie.combat_lines.305"},
         new String[]{"bonfie.combat_lines.306", "bonfie.combat_lines.307", "bonfie.combat_lines.308", "bonfie.combat_lines.309", "bonfie.combat_lines.310"},
         new String[]{"bonfie.combat_lines.311", "bonfie.combat_lines.312", "bonfie.combat_lines.313", "bonfie.combat_lines.314", "bonfie.combat_lines.315"},
         new String[]{"bonfie.combat_lines.316", "bonfie.combat_lines.317", "bonfie.combat_lines.318", "bonfie.combat_lines.319", "bonfie.combat_lines.320"},
         new String[]{"bonfie.combat_lines.772", "bonfie.combat_lines.773", "bonfie.combat_lines.774", "bonfie.combat_lines.775", "bonfie.combat_lines.776"}
      );
      put(
         class_1299.field_6069,
         new String[]{"bonfie.combat_lines.321", "bonfie.combat_lines.322", "bonfie.combat_lines.323", "bonfie.combat_lines.324", "bonfie.combat_lines.325"},
         new String[]{"bonfie.combat_lines.326", "bonfie.combat_lines.327", "bonfie.combat_lines.328", "bonfie.combat_lines.329", "bonfie.combat_lines.330"},
         new String[]{"bonfie.combat_lines.331", "bonfie.combat_lines.332", "bonfie.combat_lines.333", "bonfie.combat_lines.334", "bonfie.combat_lines.335"},
         new String[]{"bonfie.combat_lines.336", "bonfie.combat_lines.337", "bonfie.combat_lines.338", "bonfie.combat_lines.339", "bonfie.combat_lines.340"},
         new String[]{"bonfie.combat_lines.777", "bonfie.combat_lines.778", "bonfie.combat_lines.779", "bonfie.combat_lines.780", "bonfie.combat_lines.781"}
      );
      put(
         class_1299.field_6145,
         new String[]{"bonfie.combat_lines.341", "bonfie.combat_lines.342", "bonfie.combat_lines.343", "bonfie.combat_lines.344", "bonfie.combat_lines.345"},
         new String[]{"bonfie.combat_lines.346", "bonfie.combat_lines.347", "bonfie.combat_lines.348", "bonfie.combat_lines.349", "bonfie.combat_lines.350"},
         new String[]{"bonfie.combat_lines.351", "bonfie.combat_lines.352", "bonfie.combat_lines.353", "bonfie.combat_lines.354", "bonfie.combat_lines.355"},
         new String[]{"bonfie.combat_lines.356", "bonfie.combat_lines.357", "bonfie.combat_lines.358", "bonfie.combat_lines.359", "bonfie.combat_lines.360"},
         new String[]{"bonfie.combat_lines.782", "bonfie.combat_lines.783", "bonfie.combat_lines.784", "bonfie.combat_lines.785", "bonfie.combat_lines.786"}
      );
      put(
         class_1299.field_6125,
         new String[]{"bonfie.combat_lines.361", "bonfie.combat_lines.362", "bonfie.combat_lines.363", "bonfie.combat_lines.364", "bonfie.combat_lines.365"},
         new String[]{"bonfie.combat_lines.366", "bonfie.combat_lines.367", "bonfie.combat_lines.368", "bonfie.combat_lines.369", "bonfie.combat_lines.370"},
         new String[]{"bonfie.combat_lines.371", "bonfie.combat_lines.372", "bonfie.combat_lines.373", "bonfie.combat_lines.374", "bonfie.combat_lines.375"},
         new String[]{"bonfie.combat_lines.376", "bonfie.combat_lines.377", "bonfie.combat_lines.378", "bonfie.combat_lines.379", "bonfie.combat_lines.380"},
         new String[]{"bonfie.combat_lines.787", "bonfie.combat_lines.788", "bonfie.combat_lines.789", "bonfie.combat_lines.790", "bonfie.combat_lines.791"}
      );
      put(
         class_1299.field_38095,
         new String[]{"bonfie.combat_lines.381", "bonfie.combat_lines.382", "bonfie.combat_lines.383", "bonfie.combat_lines.384", "bonfie.combat_lines.385"},
         new String[]{"bonfie.combat_lines.386", "bonfie.combat_lines.387", "bonfie.combat_lines.388", "bonfie.combat_lines.389", "bonfie.combat_lines.390"},
         new String[]{"bonfie.combat_lines.391", "bonfie.combat_lines.392", "bonfie.combat_lines.393", "bonfie.combat_lines.394", "bonfie.combat_lines.395"},
         new String[]{"bonfie.combat_lines.396", "bonfie.combat_lines.397", "bonfie.combat_lines.398", "bonfie.combat_lines.399", "bonfie.combat_lines.400"},
         new String[]{"bonfie.combat_lines.792", "bonfie.combat_lines.793", "bonfie.combat_lines.794", "bonfie.combat_lines.795", "bonfie.combat_lines.796"}
      );
      put(
         class_1299.field_6078,
         new String[]{"bonfie.combat_lines.401", "bonfie.combat_lines.402", "bonfie.combat_lines.403", "bonfie.combat_lines.404", "bonfie.combat_lines.405"},
         new String[]{"bonfie.combat_lines.406", "bonfie.combat_lines.407", "bonfie.combat_lines.408", "bonfie.combat_lines.409", "bonfie.combat_lines.410"},
         new String[]{"bonfie.combat_lines.411", "bonfie.combat_lines.412", "bonfie.combat_lines.413", "bonfie.combat_lines.414", "bonfie.combat_lines.415"},
         new String[]{"bonfie.combat_lines.416", "bonfie.combat_lines.417", "bonfie.combat_lines.418", "bonfie.combat_lines.419", "bonfie.combat_lines.420"},
         new String[]{"bonfie.combat_lines.797", "bonfie.combat_lines.798", "bonfie.combat_lines.799", "bonfie.combat_lines.800", "bonfie.combat_lines.801"}
      );
      put(
         class_1299.field_6119,
         new String[]{"bonfie.combat_lines.421", "bonfie.combat_lines.422", "bonfie.combat_lines.423"},
         new String[]{"bonfie.combat_lines.424", "bonfie.combat_lines.425", "bonfie.combat_lines.426"},
         new String[]{"bonfie.combat_lines.427", "bonfie.combat_lines.428", "bonfie.combat_lines.429"},
         new String[]{"bonfie.combat_lines.430", "bonfie.combat_lines.431", "bonfie.combat_lines.432"},
         new String[]{"bonfie.combat_lines.802", "bonfie.combat_lines.803", "bonfie.combat_lines.804"}
      );
      put(
         class_1299.field_6116,
         new String[]{"bonfie.combat_lines.433", "bonfie.combat_lines.434", "bonfie.combat_lines.435"},
         new String[]{"bonfie.combat_lines.436", "bonfie.combat_lines.437", "bonfie.combat_lines.438"},
         new String[]{"bonfie.combat_lines.439", "bonfie.combat_lines.440", "bonfie.combat_lines.441"},
         new String[]{"bonfie.combat_lines.442", "bonfie.combat_lines.443", "bonfie.combat_lines.444"},
         new String[]{"bonfie.combat_lines.805", "bonfie.combat_lines.806", "bonfie.combat_lines.807"}
      );
      put(
         class_1299.field_6090,
         new String[]{"bonfie.combat_lines.445", "bonfie.combat_lines.446", "bonfie.combat_lines.447"},
         new String[]{"bonfie.combat_lines.448", "bonfie.combat_lines.449", "bonfie.combat_lines.450"},
         new String[]{"bonfie.combat_lines.451", "bonfie.combat_lines.452", "bonfie.combat_lines.453"},
         new String[]{"bonfie.combat_lines.454", "bonfie.combat_lines.455", "bonfie.combat_lines.456"},
         new String[]{"bonfie.combat_lines.808", "bonfie.combat_lines.809", "bonfie.combat_lines.810"}
      );
      put(
         class_1299.field_6107,
         new String[]{"bonfie.combat_lines.457", "bonfie.combat_lines.458", "bonfie.combat_lines.459"},
         new String[]{"bonfie.combat_lines.460", "bonfie.combat_lines.461", "bonfie.combat_lines.462"},
         new String[]{"bonfie.combat_lines.463", "bonfie.combat_lines.464", "bonfie.combat_lines.465"},
         new String[]{"bonfie.combat_lines.466", "bonfie.combat_lines.467", "bonfie.combat_lines.468"},
         new String[]{"bonfie.combat_lines.811", "bonfie.combat_lines.812", "bonfie.combat_lines.813"}
      );
      put(
         class_1299.field_6102,
         new String[]{"bonfie.combat_lines.469", "bonfie.combat_lines.470", "bonfie.combat_lines.471"},
         new String[]{"bonfie.combat_lines.472", "bonfie.combat_lines.473", "bonfie.combat_lines.474"},
         new String[]{"bonfie.combat_lines.475", "bonfie.combat_lines.476", "bonfie.combat_lines.477"},
         new String[]{"bonfie.combat_lines.478", "bonfie.combat_lines.479", "bonfie.combat_lines.480"},
         new String[]{"bonfie.combat_lines.814", "bonfie.combat_lines.815", "bonfie.combat_lines.816"}
      );
      put(
         class_1299.field_21973,
         new String[]{"bonfie.combat_lines.481", "bonfie.combat_lines.482", "bonfie.combat_lines.483"},
         new String[]{"bonfie.combat_lines.484", "bonfie.combat_lines.485", "bonfie.combat_lines.486"},
         new String[]{"bonfie.combat_lines.487", "bonfie.combat_lines.488", "bonfie.combat_lines.489"},
         new String[]{"bonfie.combat_lines.490", "bonfie.combat_lines.491", "bonfie.combat_lines.492"},
         new String[]{"bonfie.combat_lines.817", "bonfie.combat_lines.818", "bonfie.combat_lines.819"}
      );
      put(
         class_1299.field_23696,
         new String[]{"bonfie.combat_lines.493", "bonfie.combat_lines.494", "bonfie.combat_lines.495"},
         new String[]{"bonfie.combat_lines.496", "bonfie.combat_lines.497", "bonfie.combat_lines.498"},
         new String[]{"bonfie.combat_lines.499", "bonfie.combat_lines.500", "bonfie.combat_lines.501"},
         new String[]{"bonfie.combat_lines.502", "bonfie.combat_lines.503", "bonfie.combat_lines.504"},
         new String[]{"bonfie.combat_lines.820", "bonfie.combat_lines.821", "bonfie.combat_lines.822"}
      );
      put(
         class_1299.field_6109,
         new String[]{"bonfie.combat_lines.505", "bonfie.combat_lines.506", "bonfie.combat_lines.507"},
         new String[]{"bonfie.combat_lines.508", "bonfie.combat_lines.509", "bonfie.combat_lines.510"},
         new String[]{"bonfie.combat_lines.511", "bonfie.combat_lines.512", "bonfie.combat_lines.513"},
         new String[]{"bonfie.combat_lines.514", "bonfie.combat_lines.515", "bonfie.combat_lines.516"},
         new String[]{"bonfie.combat_lines.823", "bonfie.combat_lines.824", "bonfie.combat_lines.825"}
      );
      put(
         class_1299.field_6128,
         new String[]{"bonfie.combat_lines.517", "bonfie.combat_lines.518", "bonfie.combat_lines.519"},
         new String[]{"bonfie.combat_lines.520", "bonfie.combat_lines.521", "bonfie.combat_lines.522"},
         new String[]{"bonfie.combat_lines.523", "bonfie.combat_lines.524", "bonfie.combat_lines.525"},
         new String[]{"bonfie.combat_lines.526", "bonfie.combat_lines.527", "bonfie.combat_lines.528"},
         new String[]{"bonfie.combat_lines.826", "bonfie.combat_lines.827", "bonfie.combat_lines.828"}
      );
      put(
         class_1299.field_6085,
         new String[]{"bonfie.combat_lines.529", "bonfie.combat_lines.530", "bonfie.combat_lines.531"},
         new String[]{"bonfie.combat_lines.532", "bonfie.combat_lines.533", "bonfie.combat_lines.534"},
         new String[]{"bonfie.combat_lines.535", "bonfie.combat_lines.536", "bonfie.combat_lines.537"},
         new String[]{"bonfie.combat_lines.538", "bonfie.combat_lines.539", "bonfie.combat_lines.540"},
         new String[]{"bonfie.combat_lines.829", "bonfie.combat_lines.830", "bonfie.combat_lines.831"}
      );
      put(
         class_1299.field_6132,
         new String[]{"bonfie.combat_lines.541", "bonfie.combat_lines.542", "bonfie.combat_lines.543"},
         new String[]{"bonfie.combat_lines.544", "bonfie.combat_lines.545", "bonfie.combat_lines.546"},
         new String[]{"bonfie.combat_lines.547", "bonfie.combat_lines.548", "bonfie.combat_lines.549"},
         new String[]{"bonfie.combat_lines.550", "bonfie.combat_lines.551", "bonfie.combat_lines.552"},
         new String[]{"bonfie.combat_lines.832", "bonfie.combat_lines.833", "bonfie.combat_lines.834"}
      );
      put(
         class_1299.field_6115,
         new String[]{"bonfie.combat_lines.553", "bonfie.combat_lines.554", "bonfie.combat_lines.555"},
         new String[]{"bonfie.combat_lines.556", "bonfie.combat_lines.557", "bonfie.combat_lines.558"},
         new String[]{"bonfie.combat_lines.559", "bonfie.combat_lines.560", "bonfie.combat_lines.561"},
         new String[]{"bonfie.combat_lines.562", "bonfie.combat_lines.563", "bonfie.combat_lines.564"},
         new String[]{"bonfie.combat_lines.835", "bonfie.combat_lines.836", "bonfie.combat_lines.837"}
      );
      put(
         class_1299.field_6077,
         new String[]{"bonfie.combat_lines.565", "bonfie.combat_lines.566", "bonfie.combat_lines.567"},
         new String[]{"bonfie.combat_lines.568", "bonfie.combat_lines.569", "bonfie.combat_lines.570"},
         new String[]{"bonfie.combat_lines.571", "bonfie.combat_lines.572", "bonfie.combat_lines.573"},
         new String[]{"bonfie.combat_lines.574", "bonfie.combat_lines.575", "bonfie.combat_lines.576"},
         new String[]{"bonfie.combat_lines.838", "bonfie.combat_lines.839", "bonfie.combat_lines.840"}
      );
      put(
         class_1299.field_6147,
         new String[]{"bonfie.combat_lines.577", "bonfie.combat_lines.578", "bonfie.combat_lines.579"},
         new String[]{"bonfie.combat_lines.580", "bonfie.combat_lines.581", "bonfie.combat_lines.582"},
         new String[]{"bonfie.combat_lines.583", "bonfie.combat_lines.584", "bonfie.combat_lines.585"},
         new String[]{"bonfie.combat_lines.586", "bonfie.combat_lines.587", "bonfie.combat_lines.588"},
         new String[]{"bonfie.combat_lines.841", "bonfie.combat_lines.842", "bonfie.combat_lines.843"}
      );
      put(
         class_1299.field_6074,
         new String[]{"bonfie.combat_lines.589", "bonfie.combat_lines.590", "bonfie.combat_lines.591"},
         new String[]{"bonfie.combat_lines.592", "bonfie.combat_lines.593", "bonfie.combat_lines.594"},
         new String[]{"bonfie.combat_lines.595", "bonfie.combat_lines.596", "bonfie.combat_lines.597"},
         new String[]{"bonfie.combat_lines.598", "bonfie.combat_lines.599", "bonfie.combat_lines.600"},
         new String[]{"bonfie.combat_lines.844", "bonfie.combat_lines.845", "bonfie.combat_lines.846"}
      );
      put(
         class_1299.field_6093,
         new String[]{"bonfie.combat_lines.601", "bonfie.combat_lines.602", "bonfie.combat_lines.603"},
         new String[]{"bonfie.combat_lines.604", "bonfie.combat_lines.605", "bonfie.combat_lines.606"},
         new String[]{"bonfie.combat_lines.607", "bonfie.combat_lines.608", "bonfie.combat_lines.609"},
         new String[]{"bonfie.combat_lines.610", "bonfie.combat_lines.611", "bonfie.combat_lines.612"},
         new String[]{"bonfie.combat_lines.847", "bonfie.combat_lines.848", "bonfie.combat_lines.849"}
      );
      put(
         class_1299.field_6140,
         new String[]{"bonfie.combat_lines.613", "bonfie.combat_lines.614", "bonfie.combat_lines.615"},
         new String[]{"bonfie.combat_lines.616", "bonfie.combat_lines.617", "bonfie.combat_lines.618"},
         new String[]{"bonfie.combat_lines.619", "bonfie.combat_lines.620", "bonfie.combat_lines.621"},
         new String[]{"bonfie.combat_lines.622", "bonfie.combat_lines.623", "bonfie.combat_lines.624"},
         new String[]{"bonfie.combat_lines.850", "bonfie.combat_lines.851", "bonfie.combat_lines.852"}
      );
      put(
         class_1299.field_16281,
         new String[]{"bonfie.combat_lines.625", "bonfie.combat_lines.626", "bonfie.combat_lines.627"},
         new String[]{"bonfie.combat_lines.628", "bonfie.combat_lines.629", "bonfie.combat_lines.630"},
         new String[]{"bonfie.combat_lines.631", "bonfie.combat_lines.632", "bonfie.combat_lines.633"},
         new String[]{"bonfie.combat_lines.634", "bonfie.combat_lines.635", "bonfie.combat_lines.636"},
         new String[]{"bonfie.combat_lines.853", "bonfie.combat_lines.854", "bonfie.combat_lines.855"}
      );
      put(
         class_1299.field_6081,
         new String[]{"bonfie.combat_lines.637", "bonfie.combat_lines.638", "bonfie.combat_lines.639"},
         new String[]{"bonfie.combat_lines.640", "bonfie.combat_lines.641", "bonfie.combat_lines.642"},
         new String[]{"bonfie.combat_lines.643", "bonfie.combat_lines.644", "bonfie.combat_lines.645"},
         new String[]{"bonfie.combat_lines.646", "bonfie.combat_lines.647", "bonfie.combat_lines.648"},
         new String[]{"bonfie.combat_lines.856", "bonfie.combat_lines.857", "bonfie.combat_lines.858"}
      );
      put(
         class_1299.field_6055,
         new String[]{"bonfie.combat_lines.649", "bonfie.combat_lines.650", "bonfie.combat_lines.651"},
         new String[]{"bonfie.combat_lines.652", "bonfie.combat_lines.653", "bonfie.combat_lines.654"},
         new String[]{"bonfie.combat_lines.655", "bonfie.combat_lines.656", "bonfie.combat_lines.657"},
         new String[]{"bonfie.combat_lines.658", "bonfie.combat_lines.659", "bonfie.combat_lines.660"},
         new String[]{"bonfie.combat_lines.859", "bonfie.combat_lines.860", "bonfie.combat_lines.861"}
      );
      put(
         class_1299.field_20346,
         new String[]{"bonfie.combat_lines.661", "bonfie.combat_lines.662", "bonfie.combat_lines.663"},
         new String[]{"bonfie.combat_lines.664", "bonfie.combat_lines.665", "bonfie.combat_lines.666"},
         new String[]{"bonfie.combat_lines.667", "bonfie.combat_lines.668", "bonfie.combat_lines.669"},
         new String[]{"bonfie.combat_lines.670", "bonfie.combat_lines.671", "bonfie.combat_lines.672"},
         new String[]{"bonfie.combat_lines.862", "bonfie.combat_lines.863", "bonfie.combat_lines.864"}
      );
      put(
         class_1299.field_17713,
         new String[]{"bonfie.combat_lines.673", "bonfie.combat_lines.674", "bonfie.combat_lines.675"},
         new String[]{"bonfie.combat_lines.676", "bonfie.combat_lines.677", "bonfie.combat_lines.678"},
         new String[]{"bonfie.combat_lines.679", "bonfie.combat_lines.680", "bonfie.combat_lines.681"},
         new String[]{"bonfie.combat_lines.682", "bonfie.combat_lines.683", "bonfie.combat_lines.684"},
         new String[]{"bonfie.combat_lines.865", "bonfie.combat_lines.866", "bonfie.combat_lines.867"}
      );
   }

   public static String pick(class_1309 entity, CompanionVariant variant, class_5819 random) {
      if (entity == null) {
         return null;
      } else if (variant != CompanionVariant.ELORA
         && variant != CompanionVariant.RUBIE
         && variant != CompanionVariant.GOLDIE
         && variant != CompanionVariant.LUCIA
         && variant != CompanionVariant.MALO
         && variant != CompanionVariant.RENAMON
         && variant != CompanionVariant.ROXY
         && variant != CompanionVariant.MIKO
         && variant != CompanionVariant.NILE
         && variant != CompanionVariant.SAMMY
         && variant != CompanionVariant.POPPI
         && variant != CompanionVariant.CELESTIA
         && (variant == null || !variant.hasSisterKit() && !variant.isMobGirl())) {
         if (entity.method_5864() == class_1299.field_6051 && entity instanceof class_1642 var3 && var3.method_6109()) {
            String[] var4 = BABY_ZOMBIE[indexOf(variant)];
            return var4[random.method_43048(var4.length)];
         } else {
            return pick(entity.method_5864(), variant, random);
         }
      } else {
         return pick(entity.method_5864(), variant, random);
      }
   }

   private static void put(class_1299<?> type, String[] bonfie, String[] chiku, String[] fexa, String[] frenni, String[] marie) {
      LINES.put(type, new String[][]{bonfie, chiku, fexa, frenni, marie});
   }

   public static String pick(class_1299<?> type, CompanionVariant variant, class_5819 random) {
      String[][] var3 = LINES.get(type);
      if (var3 == null) {
         return null;
      } else if (variant != null && variant.isMobGirl()) {
         return variant.getId() + (random.method_43048(3) + 1);
      } else if (variant == CompanionVariant.ELORA) {
         return ELORA_COMBAT[random.method_43048(ELORA_COMBAT.length)];
      } else if (variant == CompanionVariant.LUCIA) {
         return LUCIA_COMBAT[random.method_43048(LUCIA_COMBAT.length)];
      } else if (variant == CompanionVariant.RUBIE) {
         return RUBIE_COMBAT[random.method_43048(RUBIE_COMBAT.length)];
      } else if (variant == CompanionVariant.GOLDIE) {
         return GOLDIE_COMBAT[random.method_43048(GOLDIE_COMBAT.length)];
      } else if (variant == CompanionVariant.MALO) {
         return MALO_COMBAT[random.method_43048(MALO_COMBAT.length)];
      } else if (variant == CompanionVariant.RENAMON) {
         return RENAMON_COMBAT[random.method_43048(RENAMON_COMBAT.length)];
      } else if (variant == CompanionVariant.ROXY) {
         return ROXY_COMBAT[random.method_43048(ROXY_COMBAT.length)];
      } else if (variant == CompanionVariant.MIKO) {
         return MIKO_COMBAT[random.method_43048(MIKO_COMBAT.length)];
      } else if (variant == CompanionVariant.NILE) {
         return NILE_COMBAT[random.method_43048(NILE_COMBAT.length)];
      } else if (variant == CompanionVariant.SAMMY) {
         return SAMMY_COMBAT[random.method_43048(SAMMY_COMBAT.length)];
      } else if (variant == CompanionVariant.POPPI) {
         return POPPI_COMBAT[random.method_43048(POPPI_COMBAT.length)];
      } else if (variant == CompanionVariant.CELESTIA) {
         return CELESTIA_COMBAT[random.method_43048(CELESTIA_COMBAT.length)];
      } else if (variant == CompanionVariant.BALLORA) {
         return BALLORA_COMBAT[random.method_43048(BALLORA_COMBAT.length)];
      } else if (variant == CompanionVariant.FFREDDY) {
         return FFREDDY_COMBAT[random.method_43048(FFREDDY_COMBAT.length)];
      } else if (variant == CompanionVariant.FFOXY) {
         return FFOXY_COMBAT[random.method_43048(FFOXY_COMBAT.length)];
      } else if (variant == CompanionVariant.LOLBIT) {
         return LOLBIT_COMBAT[random.method_43048(LOLBIT_COMBAT.length)];
      } else if (variant == CompanionVariant.TANGLE) {
         return TANGLE_COMBAT[random.method_43048(TANGLE_COMBAT.length)];
      } else if (variant == CompanionVariant.ANKHA) {
         return ANKHA_COMBAT[random.method_43048(ANKHA_COMBAT.length)];
      } else if (variant == CompanionVariant.VILMA) {
         return VILMA_COMBAT[random.method_43048(VILMA_COMBAT.length)];
      } else if (variant == CompanionVariant.ELIZA) {
         return ELIZA_COMBAT[random.method_43048(ELIZA_COMBAT.length)];
      } else if (variant == CompanionVariant.ENNI) {
         return ENNI_COMBAT[random.method_43048(ENNI_COMBAT.length)];
      } else if (variant == CompanionVariant.FLUTTERSHY) {
         return FLUTTERSHY_COMBAT[random.method_43048(FLUTTERSHY_COMBAT.length)];
      } else if (variant == CompanionVariant.RORRE) {
         return RORRE_COMBAT[random.method_43048(RORRE_COMBAT.length)];
      } else if (variant == CompanionVariant.TSIRA) {
         return TSIRA_COMBAT[random.method_43048(TSIRA_COMBAT.length)];
      } else if (variant == CompanionVariant.ARI) {
         return ARI_COMBAT[random.method_43048(ARI_COMBAT.length)];
      } else if (variant == CompanionVariant.SIERA) {
         return SIERA_COMBAT[random.method_43048(SIERA_COMBAT.length)];
      } else if (variant == CompanionVariant.MAKIMA) {
         return MAKIMA_COMBAT[random.method_43048(MAKIMA_COMBAT.length)];
      } else if (variant == CompanionVariant.FEMMI) {
         return FEMMI_COMBAT[random.method_43048(FEMMI_COMBAT.length)];
      } else {
         String[] var4 = var3[indexOf(variant)];
         return var4[random.method_43048(var4.length)];
      }
   }

   private tr() {
   }
}
