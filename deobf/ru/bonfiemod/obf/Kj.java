package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1747;
import net.minecraft.class_1765;
import net.minecraft.class_1792;
import net.minecraft.class_1841;
import net.minecraft.class_1936;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2320;
import net.minecraft.class_2338;
import net.minecraft.class_2362;
import net.minecraft.class_2378;
import net.minecraft.class_2498;
import net.minecraft.class_2521;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2960;
import net.minecraft.class_3619;
import net.minecraft.class_3620;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import net.minecraft.class_8169;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_4970.class_2250;

public final class Kj {
   public static final class_2248 CLOUD_BUSH = register("cloud_bush", new class_2521(plant(class_3620.field_15998)));
   public static final List<class_2248> POTTED = new ArrayList<>();
   public static final class_2248 DEWDROP_FERN = block(
      "dewdrop_fern", new Kh(plant(class_3620.field_16004).replaceable(), class_2248.method_9541(2.0, 0.0, 2.0, 14.0, 13.0, 14.0))
   );
   public static final List<class_2248> SMALL_FLOWERS = List.of(Kj.HEARTBLOOM, Kj.STAR_LILY, Kj.BLUEBELLS, Kj.SUNNY_DAISY, Kj.RAINBOW_TULIP, Kj.MOON_POPPY);
   public static final class_2248 GLOWCAP_CLUSTER = block(
      "glowcap_cluster",
      new Kh(plant(class_3620.field_16026).sounds(class_2498.field_22154).luminance(state -> 6), class_2248.method_9541(3.0, 0.0, 3.0, 13.0, 12.0, 13.0))
   );
   public static final class_2248 RAINBOW_TULIP = block("rainbow_tulip", flower(class_1294.field_5926, 8, class_3620.field_15987, 0));
   public static final class_2248 SKY_LOTUS = register(
      "sky_lotus", new Kg(FabricBlockSettings.copyOf(class_2246.field_10588).mapColor(class_3620.field_16024).luminance(state -> 3))
   );
   public static final class_2248 CATTAIL = register("cattail", new Ke(plant(class_3620.field_15977)));
   public static final class_2248 MOON_POPPY = block("moon_poppy", flower(class_1294.field_5906, 6, class_3620.field_16014, 0));
   public static final class_2248 STAR_LILY = block("star_lily", flower(class_1294.field_5925, 5, class_3620.field_16022, 4));
   public static final class_2248 CRYSTAL_CLOVER = block(
      "crystal_clover", new Kf(FabricBlockSettings.copyOf(class_2246.field_42750).mapColor(class_3620.field_16026))
   );
   public static final class_2248 HEARTBLOOM = block("heartbloom", flower(class_1294.field_5924, 8, class_3620.field_16030, 0));
   public static final class_2248 SUNNY_DAISY = block("sunny_daisy", flower(class_1294.field_5922, 7, class_3620.field_16010, 0));
   public static final class_2248 BLUEBELLS = block("bluebells", flower(class_1294.field_5913, 6, class_3620.field_15984, 0));
   public static final class_2248 SUGARBERRY_SHRUB = block(
      "sugarberry_shrub", new Kh(plant(class_3620.field_16004).sounds(class_2498.field_17579), class_2248.method_9541(2.0, 0.0, 2.0, 14.0, 13.0, 14.0))
   );

   private static class_2248 block(String name, class_2248 block) {
      register(name, block);
      item(name, new class_1747(block, new class_1793()));
      return block;
   }

   private static FabricBlockSettings plant(class_3620 color) {
      return FabricBlockSettings.create()
         .mapColor(color)
         .noCollision()
         .breakInstantly()
         .sounds(class_2498.field_11535)
         .offset(class_2250.field_10657)
         .pistonBehavior(class_3619.field_15971);
   }

   private static class_2248 register(String name, class_2248 block) {
      return (class_2248)class_2378.method_10230(class_7923.field_41175, new class_2960("bonfie", name), block);
   }

   static {
      for (class_2248 var1 : SMALL_FLOWERS) {
         POTTED.add(pot(var1));
      }

      POTTED.add(pot(DEWDROP_FERN));
      POTTED.add(pot(SUGARBERRY_SHRUB));
      POTTED.add(pot(GLOWCAP_CLUSTER));
      item("cloud_bush", new class_1765(CLOUD_BUSH, new class_1793()));
      item("cattail", new class_1765(CATTAIL, new class_1793()));
      item("sky_lotus", new class_1841(SKY_LOTUS, new class_1793()));
   }

   public static class_2680 meadowFlower(class_5819 r) {
      int var1 = r.method_43048(12);
      class_2248 var2 = var1 < 3
         ? HEARTBLOOM
         : (var1 < 6 ? SUNNY_DAISY : (var1 < 8 ? RAINBOW_TULIP : (var1 < 10 ? BLUEBELLS : (var1 < 11 ? STAR_LILY : MOON_POPPY))));
      return var2.method_9564();
   }

   public static void register() {
      FlammableBlockRegistry var0 = FlammableBlockRegistry.getDefaultInstance();
      CompostingChanceRegistry var1 = CompostingChanceRegistry.INSTANCE;

      for (class_2248 var3 : SMALL_FLOWERS) {
         var0.add(var3, 60, 100);
         var1.add(var3, 0.65F);
      }

      for (class_2248 var5 : new class_2248[]{CLOUD_BUSH, CRYSTAL_CLOVER, DEWDROP_FERN, SUGARBERRY_SHRUB, CATTAIL}) {
         var0.add(var5, 60, 100);
      }

      var1.add(CLOUD_BUSH, 0.65F);
      var1.add(CRYSTAL_CLOVER, 0.3F);
      var1.add(DEWDROP_FERN, 0.65F);
      var1.add(SUGARBERRY_SHRUB, 0.3F);
      var1.add(GLOWCAP_CLUSTER, 0.65F);
      var1.add(CATTAIL, 0.5F);
      var1.add(SKY_LOTUS, 0.65F);
   }

   public static class_2680 tallPlant(class_5819 r) {
      return CLOUD_BUSH.method_9564();
   }

   public static class_2680 waterPlant(class_5819 r) {
      return SKY_LOTUS.method_9564();
   }

   public static List<class_2248> cutoutBlocks() {
      ArrayList var0 = new ArrayList<>(SMALL_FLOWERS);
      var0.addAll(List.of(CLOUD_BUSH, CRYSTAL_CLOVER, DEWDROP_FERN, SUGARBERRY_SHRUB, GLOWCAP_CLUSTER, CATTAIL, SKY_LOTUS));
      var0.addAll(POTTED);
      return var0;
   }

   private static void item(String name, class_1792 item) {
      class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", name), item);
   }

   private Kj() {
   }

   public static boolean placeTall(class_1936 world, class_2338 pos, class_2248 block) {
      class_2680 var3 = block.method_9564();
      class_2680 var4 = world.method_8320(pos);
      boolean var5 = block == CATTAIL && var4.method_27852(class_2246.field_10382) && var4.method_26227().method_15771();
      if (!var4.method_26215() && !var5) {
         return false;
      } else if (world.method_8320(pos.method_10084()).method_26215() && var3.method_26184(world, pos)) {
         class_2320.method_10021(world, var3, pos, 2);
         return true;
      } else {
         return false;
      }
   }

   private static class_2248 flower(class_1291 stew, int seconds, class_3620 color, int light) {
      FabricBlockSettings var4 = plant(color);
      if (light > 0) {
         var4.luminance(state -> light);
      }

      return new Ki(stew, seconds, var4);
   }

   public static boolean place(class_1936 world, class_2338 pos, class_2680 state) {
      if (isTall(state)) {
         return placeTall(world, pos, state.method_26204());
      } else if (world.method_8320(pos).method_26215() && state.method_26184(world, pos)) {
         world.method_8652(pos, state, 2);
         return true;
      } else {
         return false;
      }
   }

   public static class_2680 cloverPatch(class_5819 r) {
      return (class_2680)((class_2680)CRYSTAL_CLOVER.method_9564().method_11657(class_8169.field_42764, class_2353.field_11062.method_10183(r)))
         .method_11657(class_2741.field_42835, 1 + r.method_43048(4));
   }

   public static boolean isTall(class_2680 state) {
      return state.method_26204() instanceof class_2320;
   }

   public static class_2680 shorePlant(class_5819 r) {
      return (r.method_43048(4) == 0 ? DEWDROP_FERN : CATTAIL).method_9564();
   }

   private static class_2248 pot(class_2248 plant) {
      String var1 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","potted_">(
         class_7923.field_41175.method_10221(plant).method_12832()
      );
      int var2 = plant.method_9564().method_26213();
      FabricBlockSettings var3 = FabricBlockSettings.copyOf(class_2246.field_10151);
      if (var2 > 0) {
         var3.luminance(state -> var2);
      }

      return register(var1, new class_2362(plant, var3));
   }

   public static class_2680 forestPlant(class_5819 r) {
      int var1 = r.method_43048(10);
      class_2248 var2 = var1 < 4 ? DEWDROP_FERN : (var1 < 6 ? SUGARBERRY_SHRUB : (var1 < 8 ? BLUEBELLS : (var1 < 9 ? GLOWCAP_CLUSTER : MOON_POPPY)));
      return var2.method_9564();
   }
}
