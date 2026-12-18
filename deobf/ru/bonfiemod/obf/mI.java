package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1860;
import net.minecraft.class_1863;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_3956;
import net.minecraft.class_5455;
import net.minecraft.class_7923;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class mI {
   private static final Map<String, String> GIRL_GROUPS = girlGroups();
   private static final List<String> FIRST = List.of(
      "repair_kit",
      "wrench",
      "thermal_paste",
      "reinforced_iron",
      "robot_eye",
      "robot_reactor",
      "robot_ai",
      "robot_arm",
      "robot_leg",
      "robot_heart",
      "robot_head",
      "robot_body",
      "robot_assembled",
      "control_remote",
      "chest_sorter",
      "area_selector",
      "guidebook",
      "prismatite_ingot",
      "tea_drying_rack",
      "tea_cup",
      "tea_brewing",
      "legendary_alloy",
      "legendary_processor",
      "legendary_core",
      "legendary_upgrade",
      "ring_band",
      "ring_gem",
      "devotion_ring",
      "oak_tall_door"
   );
   private static final String MAIN = "main";
   private static final Comparator<mG> ORDER = Comparator.comparingInt(mI::priority).thenComparing(mG::item).thenComparing(mG::recipe);

   private static String girlOf(String item) {
      return switch (item) {
         case "bear_ears", "bear_tail" -> "frenni";
         case "puppet_mask", "heart_sensor" -> "marie";
         case "golden_bear_ears", "eye_lamps" -> "goldie";
         case "tiger_ears", "tiger_tail" -> "sammy";
         default -> {
            int var3 = item.indexOf(95);
            String var4 = var3 < 0 ? item : item.substring(0, var3);
            String var5 = item.substring(item.lastIndexOf(95) + 1);
            yield GIRL_GROUPS.containsKey(var4) ? var4 : (GIRL_GROUPS.containsKey(var5) ? var5 : null);
         }
      };
   }

   private static void addRecipes(List<mB> blocks, List<mG> recipes) {
      recipes.stream().sorted(ORDER).forEach(craft -> blocks.add(new mB(mE.RECIPE, craft.recipe())));
   }

   private static void addSection(List<mD> chapters, mH section, Map<mH, List<mG>> sections) {
      List var3 = (List)sections.get(section);
      if (var3 != null) {
         ArrayList var4 = new ArrayList();
         var4.add(new mB(mE.HEADING, section.titleKey));
         section.notes.forEach(key -> var4.add(new mB(mE.PARAGRAPH, key)));
         addRecipes(var4, var3);
         chapters.add(new mD(section.id, new class_1799(section.icon), List.copyOf(var4), section.titleKey));
      }
   }

   public static List<mD> chapters(class_1863 manager, class_5455 registries) {
      HashMap var2 = new HashMap();
      EnumMap var3 = new EnumMap<>(mH.class);

      for (class_1860 var5 : manager.method_8126()) {
         if (var5.method_17716() == class_3956.field_17545 && var5.method_8114().method_12836().equals("bonfie")) {
            class_1799 var6 = var5.method_8110(registries);
            class_2960 var7 = class_7923.field_41178.method_10221(var6.method_7909());
            String var8 = var5.method_8114().method_12832();
            String var9 = var7.method_12836().equals("bonfie") ? var7.method_12832() : var8;
            mG var10 = new mG(var8, var9, var6);
            String var11 = girlOf(var9);
            if (var11 == null) {
               var3.computeIfAbsent(sectionOf(var10), key -> new ArrayList<>()).add(var10);
            } else {
               var2.computeIfAbsent(var11, key -> new ArrayList<>()).add(var10);
            }
         }
      }

      ArrayList var12 = new ArrayList();
      addSection(var12, mH.REPAIR, var3);
      addGirls(var12, var2);

      for (mH var16 : mH.values()) {
         if (var16 != mH.REPAIR) {
            addSection(var12, var16, var3);
         }
      }

      return List.copyOf(var12);
   }

   private mI() {
   }

   private static mH sectionOf(mG craft) {
      String var1 = craft.item();
      if (var1.startsWith("robot_") || var1.equals("repair_kit") || var1.equals("wrench") || var1.equals("thermal_paste") || var1.equals("reinforced_iron")) {
         return mH.REPAIR;
      } else if (var1.startsWith("virtual_")
         || var1.startsWith("tea_")
         || var1.equals("prismatite_ingot")
         || var1.equals("cloud_step_charm")
         || var1.equals("golden_pear")
         || var1.contains("_dye_from_")) {
         return mH.VIRTUAL;
      } else if (!var1.startsWith("legendary_") && !var1.endsWith("_module")) {
         if (var1.startsWith("birthday_")
            || var1.startsWith("festive_")
            || var1.startsWith("ring_")
            || List.of("devotion_ring", "calendar", "confetti_popper", "party_whistle", "firework_bundle").contains(var1)
            || craft.result().method_7909().method_19263()) {
            return mH.GIFTS;
         } else if (var1.endsWith("_tall_door")) {
            return mH.DOORS;
         } else {
            return craft.result().method_7909() instanceof class_1747 ? mH.BUILDING : mH.USEFUL;
         }
      } else {
         return mH.EQUIPMENT;
      }
   }

   private static Map<String, String> girlGroups() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("bonfie", "main");

      for (CompanionVariant var4 : CompanionVariant.values()) {
         var0.put(var4.getId(), var4.dlcId() == null ? "main" : var4.dlcId());
      }

      return Collections.unmodifiableMap(var0);
   }

   private static void addGirls(List<mD> chapters, Map<String, List<mG>> girls) {
      LinkedHashMap var2 = new LinkedHashMap();
      GIRL_GROUPS.forEach((girl, group) -> {
         List var4 = (List)girls.get(girl);
         if (var4 != null) {
            List var5 = var2.computeIfAbsent(group, key -> new ArrayList());
            var5.add(new mB(mE.HEADING, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(girl)));
            addRecipes(var5, var4);
         }
      });
      var2.forEach(
         (group, recipes) -> {
            boolean var3 = group.equals("main");
            String var4 = var3
               ? "bonfie.guide.craft.main_girls"
               : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.dlc.catalog.",".name">(
                  group.equals("lucia") ? "lira" : group
               );
            ArrayList var5 = new ArrayList(recipes.size() + 1);
            var5.add(new mB(mE.HEADING, var4));
            var5.addAll(recipes);
            chapters.add(
               new mD(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","craft_girls_">(group),
                  new class_1799((class_1935)(var3 ? CH.BONFIE_SPAWN_EGG : class_1802.field_8448)),
                  List.copyOf(var5),
                  var4
               )
            );
         }
      );
   }

   private static int priority(mG craft) {
      int var1 = FIRST.indexOf(craft.item());
      if (var1 >= 0) {
         return var1;
      } else {
         String var2 = craft.item();
         if (var2.endsWith("_material")) {
            return FIRST.size();
         } else if (var2.endsWith("_feature")) {
            return FIRST.size() + 1;
         } else if (var2.endsWith("_spawn_egg")) {
            return FIRST.size() + 2;
         } else {
            return var2.endsWith("_software") ? FIRST.size() + 3 : FIRST.size() + 4;
         }
      }
   }
}
