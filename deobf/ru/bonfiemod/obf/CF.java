package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_4174;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4174.class_4175;

public final class CF {
   public static final class_1761 FOOD_GROUP = (class_1761)class_2378.method_39197(
      class_7923.field_44687,
      CF.FOOD_KEY,
      FabricItemGroup.builder()
         .method_47320(() -> new class_1799(CF.ULTIMATE_FOOD))
         .method_47321(class_2561.method_43471("itemGroup.bonfie.food"))
         .method_47324()
   );
   public static final class_1792 PORK_RIBS = food("pork_ribs", base(9, 0.8F).method_19236());
   public static final class_1792 PICKLED_CARROT = food("pickled_carrot", base(5, 0.5F).method_19239(quiet(class_1294.field_5925, 600, 0), 1.0F));
   public static final class_1792 BAKED_APPLES = food("baked_apples", base(6, 0.6F));
   public static final class_1792 COFFEE = drink(
      "coffee",
      new class_4175()
         .method_19238(2)
         .method_19237(0.2F)
         .method_19240()
         .method_19239(quiet(class_1294.field_5904, 1200, 0), 1.0F)
         .method_19239(quiet(class_1294.field_5917, 1200, 0), 1.0F),
      false
   );
   public static final class_1792 CHICKEN_WINGS = food("chicken_wings", base(6, 0.6F).method_19236());
   public static final class_1792 ROAST_CHICKEN = food("roast_chicken", base(8, 0.8F).method_19236());
   public static final class_1792 BEEF_CUTLET = food("beef_cutlet", base(8, 0.8F).method_19236());
   public static final class_1792 APPLE_PIE = food("apple_pie", base(8, 0.7F).method_19239(quiet(class_1294.field_5924, 100, 0), 1.0F));
   public static final class_1792 FISH_SOUP = food("fish_soup", base(8, 0.7F).method_19239(quiet(class_1294.field_5923, 600, 0), 1.0F));
   public static final class_1792 CHOPS = food("chops", base(8, 0.8F).method_19236());
   public static final class_1792 PIZZA_SLICE = food("pizza_slice", base(7, 0.7F));
   public static final class_1792 ULTIMATE_FOOD = food(
      "ultimate_food",
      new class_4175()
         .method_19238(20)
         .method_19237(1.0F)
         .method_19240()
         .method_19239(quiet(class_1294.field_5922, 3600, 0), 1.0F)
         .method_19239(quiet(class_1294.field_5907, 3600, 0), 1.0F)
         .method_19239(quiet(class_1294.field_5898, 3600, 1), 1.0F)
         .method_19239(quiet(class_1294.field_5924, 3600, 0), 1.0F)
   );
   public static final List<class_1792> ALL = new ArrayList<>();
   public static final class_1792 BERRY_JAM = food("berry_jam", base(5, 0.4F));
   public static final class_1792 NUGGETS = food("nuggets", base(6, 0.6F).method_19236());
   public static final class_1792 MELON_JUICE = drink("melon_juice", base(4, 0.3F), true);
   public static final class_1792 CHEESE_SNACK = food("cheese_snack", base(5, 0.6F).method_19241());
   public static final class_1792 BURGER = food("burger", base(10, 0.9F).method_19236().method_19239(quiet(class_1294.field_5898, 600, 0), 1.0F));
   public static final class_1792 PANCAKE = food("pancake", base(6, 0.5F));
   public static final class_1792 BERRY_CUPCAKE = food("berry_cupcake", base(6, 0.5F));
   public static final class_1792 SWEET_POTATO = food("sweet_potato", base(6, 0.6F));
   public static final class_1792 APPLE_JUICE = drink("apple_juice", base(4, 0.3F), false);
   public static final class_1792 BERRY_SMOOTHIE = drink("berry_smoothie", base(5, 0.4F).method_19239(quiet(class_1294.field_5904, 600, 0), 1.0F), true);
   public static final class_1792 CHEESE_PANCAKE = food("cheese_pancake", base(7, 0.7F));
   private static final int MIN3 = 3600;
   public static final class_5321<class_1761> FOOD_KEY = class_5321.method_29179(class_7923.field_44687.method_30517(), new class_2960("bonfie", "food"));
   public static final class_1792 STRIPS = food("strips", base(7, 0.6F).method_19236());

   private static class_4175 base(int hunger, float saturation) {
      return new class_4175().method_19238(hunger).method_19237(saturation);
   }

   private CF() {
   }

   private static class_1792 food(String name, class_4175 builder) {
      return food(name, builder.method_19242());
   }

   public static void register() {
      ItemGroupEvents.modifyEntriesEvent(FOOD_KEY).register((ModifyEntries)entries -> {
         for (class_1792 var2 : ALL) {
            entries.method_45421(var2);
         }
      });
   }

   private static class_1792 food(String name, class_4174 component) {
      class_1792 var2 = (class_1792)class_2378.method_10230(
         class_7923.field_41178, new class_2960("bonfie", name), new class_1792(new class_1793().method_19265(component))
      );
      ALL.add(var2);
      return var2;
   }

   private static class_1792 drink(String name, class_4175 builder, boolean bottle) {
      class_1792 var3 = (class_1792)class_2378.method_10230(
         class_7923.field_41178, new class_2960("bonfie", name), new Cm(new class_1793().method_19265(builder.method_19242()), bottle)
      );
      ALL.add(var3);
      return var3;
   }

   private static class_1293 quiet(class_1291 type, int duration, int amplifier) {
      return new class_1293(type, duration, amplifier, false, false, true);
   }
}
