package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1802;

enum mH {
   DOORS("craft_doors", "bonfie.guide.craft.doors", class_1802.field_8691, "bonfie.guide.craft.doors1", "bonfie.guide.craft.doors2"),
   USEFUL("craft_useful", "bonfie.guide.craft.useful_title", CH.CONTROL_REMOTE),
   GIFTS("craft_gifts", "bonfie.guide.craft.gifts_title", class_1802.field_17534, "bonfie.guide.craft.rings1", "bonfie.guide.craft.party1"),
   BUILDING("craft_building", "bonfie.guide.craft.building_title", class_1802.field_20390),
   REPAIR("craft_repair", "bonfie.guide.craft.repair_title", CH.REPAIR_KIT, "bonfie.guide.craft.parts1", "bonfie.guide.craft.armor1"),
   EQUIPMENT("craft_equipment", "bonfie.guide.craft.equipment_title", CH.LEGENDARY_UPGRADE, "bonfie.guide.craft.legendary1", "bonfie.guide.craft.modules1"),
   VIRTUAL("craft_virtual", "bonfie.guide.craft.virtual_title", class_1802.field_8634, "bonfie.guide.craft.virtual_intro");
   private final class_1792 icon;
   private final String titleKey;
   private final List<String> notes;
   // $VF: synthetic field
   private static final mH[] $VALUES = $values();
   private final String id;

   private mH(String var3, String var4, class_1792 var5, String... var6) {
      this.id = var3;
      this.titleKey = var4;
      this.icon = var5;
      this.notes = List.of(var6);
   }
}
