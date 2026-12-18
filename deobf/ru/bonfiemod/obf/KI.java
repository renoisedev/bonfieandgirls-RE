package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2498;
import net.minecraft.class_265;
import net.minecraft.class_2960;
import net.minecraft.class_3619;
import net.minecraft.class_3620;
import net.minecraft.class_7923;
import net.minecraft.class_8169;
import net.minecraft.class_1792.class_1793;

public final class KI {
   public static final class_2248 WILLOW_STRANDS = block(
      "azure_willow_vines",
      new KJ(
         FabricBlockSettings.create()
            .mapColor(class_3620.field_16024)
            .noCollision()
            .breakInstantly()
            .sounds(class_2498.field_28692)
            .replaceable()
            .nonOpaque()
            .pistonBehavior(class_3619.field_15971)
      )
   );
   public static final class_2248 HEART_PETALS = block("heart_petals", new class_8169(like(class_2246.field_42750).mapColor(class_3620.field_16030)));
   public static final KH PEAR = new KH("pear", false, class_3620.field_16027, class_3620.field_16003, class_3620.field_16004, KE.PEAR, () -> KA.PEAR);
   public static final KH APPLE = new KH(
      "apple", false, class_3620.field_15992, class_3620.field_15981, class_3620.field_15995, KE.APPLE, () -> class_1802.field_8279
   );
   public static final List<KH> ALL = List.of(KI.HEARTWOOD, KI.AZURE_WILLOW, KI.AMBER, PEAR, APPLE);
   public static final KH AMBER = new KH("amber", false, class_3620.field_15977, class_3620.field_15987, class_3620.field_15994, KE.AMBER);
   public static final class_2248 LANTERN_FRUIT = block(
      "amber_lantern_fruit",
      new Ky(
         FabricBlockSettings.create()
            .mapColor(class_3620.field_15987)
            .noCollision()
            .strength(0.3F)
            .luminance(state -> 10)
            .sounds(class_2498.field_22139)
            .nonOpaque()
            .pistonBehavior(class_3619.field_15971),
         class_2248.method_9541(5.0, 3.0, 5.0, 11.0, 16.0, 11.0)
      )
   );
   public static final KH AZURE_WILLOW = new KH("azure_willow", false, class_3620.field_15990, class_3620.field_15976, class_3620.field_16024, KE.WILLOW);
   public static final KH HEARTWOOD = new KH("heartwood", true, class_3620.field_16003, class_3620.field_16030, class_3620.field_16030, KE.HEART);
   private static final class_265[] FRUIT_SHAPES = new class_265[]{
      class_2248.method_9541(3.0, 9.0, 3.0, 13.0, 16.0, 13.0),
      class_2248.method_9541(6.0, 10.0, 6.0, 10.0, 16.0, 10.0),
      class_2248.method_9541(5.0, 7.0, 5.0, 11.0, 16.0, 11.0),
      class_2248.method_9541(4.0, 4.0, 4.0, 12.0, 16.0, 12.0)
   };

   private static class_2248 register(String name, class_2248 block) {
      return (class_2248)class_2378.method_10230(class_7923.field_41175, new class_2960("bonfie", name), block);
   }

   private static void item(String name, class_1792 item) {
      class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), item);
   }

   private KI() {
   }

   private static class_2248 block(String name, class_2248 block) {
      register(name, block);
      item(name, new class_1747(block, new class_1793()));
      return block;
   }

   public static List<class_2248> cutoutBlocks() {
      ArrayList var0 = new ArrayList();

      for (KH var2 : ALL) {
         var0.add(var2.sapling);
         var0.add(var2.pottedSapling);
         var0.add(var2.door);
         var0.add(var2.trapdoor);
         if (var2.fruit != null) {
            var0.add(var2.fruit);
         }
      }

      var0.add(HEART_PETALS);
      var0.add(WILLOW_STRANDS);
      var0.add(LANTERN_FRUIT);
      return var0;
   }

   private static FabricBlockSettings like(class_2248 vanilla) {
      return FabricBlockSettings.copyOf(vanilla);
   }

   public static void register() {
      FlammableBlockRegistry var0 = FlammableBlockRegistry.getDefaultInstance();

      for (KH var2 : ALL) {
         StrippableBlockRegistry.register(var2.log, var2.strippedLog);
         StrippableBlockRegistry.register(var2.wood, var2.strippedWood);

         for (class_2248 var6 : new class_2248[]{var2.log, var2.strippedLog, var2.wood, var2.strippedWood}) {
            var0.add(var6, 5, 5);
         }

         for (class_2248 var10 : new class_2248[]{var2.planks, var2.slab, var2.stairs, var2.fence, var2.fenceGate}) {
            var0.add(var10, 5, 20);
         }

         var0.add(var2.leaves, 30, 60);
         CompostingChanceRegistry.INSTANCE.add(var2.leaves, 0.3F);
         CompostingChanceRegistry.INSTANCE.add(var2.sapling, 0.3F);
      }

      CompostingChanceRegistry.INSTANCE.add(KA.PEAR, 0.65F);
      var0.add(HEART_PETALS, 60, 100);
      var0.add(WILLOW_STRANDS, 15, 100);
      CompostingChanceRegistry.INSTANCE.add(HEART_PETALS, 0.3F);
      CompostingChanceRegistry.INSTANCE.add(WILLOW_STRANDS, 0.5F);
      CompostingChanceRegistry.INSTANCE.add(LANTERN_FRUIT, 0.65F);
   }
}
