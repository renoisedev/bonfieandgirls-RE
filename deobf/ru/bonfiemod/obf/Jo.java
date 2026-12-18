package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1741;
import net.minecraft.class_1743;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1794;
import net.minecraft.class_1810;
import net.minecraft.class_1814;
import net.minecraft.class_1821;
import net.minecraft.class_1832;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2431;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_6019;
import net.minecraft.class_7923;
import net.minecraft.class_1738.class_8051;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4970.class_2251;

public final class Jo {
   private static boolean initialized;
   public static final class_1792 VIRTUAL_AXE = item("virtual_axe", new class_1743(Jo.TOOL_MATERIAL, 5.0F, -3.0F, settings()));
   public static final class_1792 VIRTUAL_BOOTS = item("virtual_boots", new Jk(class_8051.field_41937));
   public static final class_1792 VIRTUAL_HELMET = item("virtual_helmet", new Jk(class_8051.field_41934));
   public static final class_1792 VIRTUAL_HOE = item("virtual_hoe", new class_1794(Jo.TOOL_MATERIAL, -5, 0.0F, settings()));
   public static final class_2248 DEEPSLATE_PRISMATITE_ORE = ore("deepslate_prismatite_ore", class_2246.field_28888, 6.0F);
   public static final class_1832 TOOL_MATERIAL = new Jn();
   public static final class_1792 VIRTUAL_LEGGINGS = item("virtual_leggings", new Jk(class_8051.field_41936));
   public static final class_1792 VIRTUAL_SHOVEL = item("virtual_shovel", new class_1821(TOOL_MATERIAL, 1.5F, -3.0F, settings()));
   public static final class_1792 VIRTUAL_SWORD = item("virtual_sword", new Jm());
   public static final class_1792 PRISM_SHARD = item("prism_shard", new class_1792(new class_1793().method_7894(class_1814.field_8907)));
   public static final class_1792 VIRTUAL_CHESTPLATE = item("virtual_chestplate", new Jk(class_8051.field_41935));
   public static final class_1792 PRISMATITE_INGOT = item(
      "prismatite_ingot", new class_1792(new class_1793().method_7894(class_1814.field_8903).method_24359())
   );
   public static final class_1792 VIRTUAL_PICKAXE = item("virtual_pickaxe", new class_1810(TOOL_MATERIAL, 1, -2.8F, settings()));
   public static final class_1741 ARMOR_MATERIAL = new Jl();
   public static final class_2248 PRISMATITE_ORE = ore("prismatite_ore", class_2246.field_10340, 4.5F);

   private static class_2248 ore(String name, class_2248 host, float strength) {
      class_2248 var3 = (class_2248)class_2378.method_10230(
         class_7923.field_41175,
         id(name),
         new class_2431(class_2251.method_9630(host).method_9629(strength, 6.0F).method_29292(), class_6019.method_35017(4, 8))
      );
      item(name, new class_1747(var3, new class_1793()));
      return var3;
   }

   private Jo() {
   }

   private static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   private static class_1793 settings() {
      return new class_1793().method_24359().method_7894(class_1814.field_8903);
   }

   public static void init() {
      if (!initialized) {
         initialized = true;
         ItemGroupEvents.modifyEntriesEvent(Iu.KEY)
            .register(
               (ModifyEntries)entries -> {
                  for (class_1792 var4 : new class_1792[]{
                     PRISMATITE_ORE.method_8389(),
                     DEEPSLATE_PRISMATITE_ORE.method_8389(),
                     PRISM_SHARD,
                     PRISMATITE_INGOT,
                     VIRTUAL_HELMET,
                     VIRTUAL_CHESTPLATE,
                     VIRTUAL_LEGGINGS,
                     VIRTUAL_BOOTS,
                     VIRTUAL_SWORD,
                     VIRTUAL_PICKAXE,
                     VIRTUAL_AXE,
                     VIRTUAL_SHOVEL,
                     VIRTUAL_HOE
                  }) {
                     entries.method_45421(var4);
                  }
               }
            );
         ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
            if (server.method_3780() % 20 == 0) {
               for (class_3222 var2 : server.method_3760().method_14571()) {
                  if (hasFullSet(var2)) {
                     applySetBonus(var2);
                  }
               }
            }
         });
      }
   }

   private static class_1792 item(String name, class_1792 item) {
      return (class_1792)class_2378.method_10230(class_7923.field_41178, id(name), item);
   }

   public static void applySetBonus(class_1309 entity) {
      for (class_1291 var4 : new class_1291[]{class_1294.field_5907, class_1294.field_5904, class_1294.field_5917, class_1294.field_5925}) {
         entity.method_6092(new class_1293(var4, var4 == class_1294.field_5925 ? 320 : 60, 0, true, false, true));
      }
   }

   public static boolean hasFullSet(class_1309 entity) {
      return entity.method_6118(class_1304.field_6169).method_31574(VIRTUAL_HELMET)
         && entity.method_6118(class_1304.field_6174).method_31574(VIRTUAL_CHESTPLATE)
         && entity.method_6118(class_1304.field_6172).method_31574(VIRTUAL_LEGGINGS)
         && entity.method_6118(class_1304.field_6166).method_31574(VIRTUAL_BOOTS);
   }
}
