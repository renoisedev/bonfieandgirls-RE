package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.class_1294;
import net.minecraft.class_1792;
import net.minecraft.class_1866;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_3619;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4174.class_4175;

public final class Ku {
   public static final Kn BLACK_ROSEHIP_TEA = drink("black_rosehip_tea", 10767666, new Km(class_1294.field_5917, 180), new Km(class_1294.field_5907, 90));
   public static final class_1792 GREEN_TEA_LEAVES = ingredient("green_tea_leaves", "tooltip.bonfie.tea.brew");
   public static final class_1792 ROSEHIP = planting("rosehip", Ku.ROSEHIP_BUSH);
   public static final Kp ROSEHIP_BUSH = plant("rosehip_bush", "rosehip");
   public static final Kp TEA_BUSH = plant("tea_bush", "tea");
   public static final Kn GREEN_ROSEHIP_TEA = drink("green_rosehip_tea", 14064710, new Km(class_1294.field_5904, 120), new Km(class_1294.field_5924, 12));
   public static final Kn BLACK_MINT_TEA = drink("black_mint_tea", 9008444, new Km(class_1294.field_5917, 180), new Km(class_1294.field_5906, 90));
   public static final class_1792 TEA_SEEDS = planting("tea_seeds", TEA_BUSH);
   public static final class_1792 BLACK_TEA_LEAVES = ingredient("black_tea_leaves", "tooltip.bonfie.tea.brew");
   public static final Kn MINT_TEA = drink("mint_tea", 9352568, new Km(class_1294.field_5906, 90), new Km(class_1294.field_5925, 120));
   public static final Kn BLACK_TEA = drink("black_tea", 10574372, new Km(class_1294.field_5917, 180));
   public static final class_1792 MINT_SPRIG = planting("mint_sprig", Ku.MINT);
   public static final Ko DRYING_RACK = (Ko)class_2378.method_10230(
      class_7923.field_41175,
      id("tea_drying_rack"),
      new Ko(FabricBlockSettings.copyOf(class_2246.field_10161).strength(1.5F).nonOpaque().pistonBehavior(class_3619.field_15972))
   );
   public static final class_1792 TEA_DRYING_RACK = (class_1792)class_2378.method_10230(
      class_7923.field_41178, id("tea_drying_rack"), new Kr(DRYING_RACK, new class_1793())
   );
   public static final class_1792 FRESH_TEA_LEAVES = ingredient("fresh_tea_leaves", "tooltip.bonfie.tea.fresh");
   public static final class_1792 TEA_CUP = (class_1792)class_2378.method_10230(
      class_7923.field_41178, id("tea_cup"), new Kt(new class_1793().method_7889(16), "tooltip.bonfie.tea.brew")
   );
   public static final List<Kn> DRINKS = List.of(
      Ku.GREEN_TEA, BLACK_TEA, MINT_TEA, Ku.ROSEHIP_TEA, Ku.GREEN_MINT_TEA, BLACK_MINT_TEA, GREEN_ROSEHIP_TEA, BLACK_ROSEHIP_TEA, Ku.FOREST_TEA
   );
   public static final Kp MINT = plant("wild_mint", "mint");
   public static final Kn ROSEHIP_TEA = drink("rosehip_tea", 12799549, new Km(class_1294.field_5924, 12), new Km(class_1294.field_5907, 60));
   public static final Kn GREEN_MINT_TEA = drink("green_mint_tea", 10140501, new Km(class_1294.field_5904, 120), new Km(class_1294.field_5925, 180));
   public static final class_1866<Kl> BREWING = (class_1866<Kl>)class_2378.method_10230(class_7923.field_41189, id("tea_brewing"), new class_1866(Kl::new));
   public static final Kn GREEN_TEA = drink("green_tea", 11844688, new Km(class_1294.field_5904, 120));
   public static final Kn FOREST_TEA = drink(
      "forest_tea",
      11763012,
      new Km(class_1294.field_5904, 90),
      new Km(class_1294.field_5917, 90),
      new Km(class_1294.field_5924, 10),
      new Km(class_1294.field_5925, 120)
   );

   public static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   public static void register() {
      for (class_2248 var1 : List.of(TEA_BUSH, MINT, ROSEHIP_BUSH)) {
         FlammableBlockRegistry.getDefaultInstance().add(var1, 60, 100);
      }

      FlammableBlockRegistry.getDefaultInstance().add(DRYING_RACK, 5, 20);

      for (class_1792 var3 : List.of(TEA_SEEDS, MINT_SPRIG, ROSEHIP, FRESH_TEA_LEAVES, GREEN_TEA_LEAVES, BLACK_TEA_LEAVES)) {
         CompostingChanceRegistry.INSTANCE.add(var3, 0.5F);
      }

      ItemGroupEvents.modifyEntriesEvent(Iu.KEY).register((ModifyEntries)entries -> {
         for (class_1792 var2 : List.of(TEA_SEEDS, MINT_SPRIG, ROSEHIP, FRESH_TEA_LEAVES, GREEN_TEA_LEAVES, BLACK_TEA_LEAVES, TEA_DRYING_RACK, TEA_CUP)) {
            entries.method_45421(var2);
         }

         DRINKS.forEach(entries::method_45421);
      });
      Kq.register();
   }

   private static class_1792 ingredient(String id, String hint) {
      return (class_1792)class_2378.method_10230(class_7923.field_41178, id(id), new Kt(new class_1793(), hint));
   }

   private static Kn drink(String id, int color, Km... benefits) {
      return (Kn)class_2378.method_10230(
         class_7923.field_41178,
         id(id),
         new Kn(
            new class_1793().method_7889(16).method_19265(new class_4175().method_19238(1).method_19237(0.2F).method_19240().method_19242()), color, benefits
         )
      );
   }

   private static class_1792 planting(String id, class_2248 block) {
      return (class_1792)class_2378.method_10230(class_7923.field_41178, id(id), new Ks(block, new class_1793(), block));
   }

   private Ku() {
   }

   private static Kp plant(String id, String kind) {
      return (Kp)class_2378.method_10230(
         class_7923.field_41175, id(id), new Kp(kind, FabricBlockSettings.copyOf(class_2246.field_10293).nonOpaque().pistonBehavior(class_3619.field_15971))
      );
   }
}
