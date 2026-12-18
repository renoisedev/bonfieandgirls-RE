package ru.bonfiemod.virtual.fauna;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.class_124;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1311;
import net.minecraft.class_1785;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1826;
import net.minecraft.class_1836;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3612;
import net.minecraft.class_4048;
import net.minecraft.class_4081;
import net.minecraft.class_5134;
import net.minecraft.class_7923;
import net.minecraft.class_1299.class_4049;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4174.class_4175;
import ru.bonfiemod.obf.IN;
import ru.bonfiemod.obf.IO;
import ru.bonfiemod.obf.IS;
import ru.bonfiemod.obf.IT;
import ru.bonfiemod.obf.IU;
import ru.bonfiemod.obf.IV;
import ru.bonfiemod.obf.IW;
import ru.bonfiemod.obf.IX;
import ru.bonfiemod.obf.IY;
import ru.bonfiemod.obf.Iu;
import ru.bonfiemod.obf.Ja;
import ru.bonfiemod.obf.Je;
import ru.bonfiemod.obf.Jg;
import ru.bonfiemod.obf.Jh;
import ru.bonfiemod.obf.Ji;
import ru.bonfiemod.obf.Jo;

public final class VirtualFauna implements ModInitializer {
   public static final Map<Ja, class_1299<? extends IY>> TYPES = new EnumMap<>(Ja.class);
   public static final Map<Ja, class_1792> EGGS = new EnumMap<>(Ja.class);
   private static final Map<String, class_3414> SOUNDS = new LinkedHashMap<>();
   public static final class_1299<IU> AZURE_SWALLOW = bird(Ja.AZURE_SWALLOW);
   public static final class_1299<IU> PEARL_FINCH = bird(Ja.PEARL_FINCH);
   public static final class_1299<IU> AMETHYST_JAY = bird(Ja.AMETHYST_JAY);
   public static final class_1299<IT> JADE_BEETLE = register(Ja.JADE_BEETLE, (type, world) -> new IT(type, world, Ja.JADE_BEETLE));
   public static final class_1299<IT> AMBER_BEETLE = register(Ja.AMBER_BEETLE, (type, world) -> new IT(type, world, Ja.AMBER_BEETLE));
   public static final class_1299<IX> LAGOON_DUCK = register(Ja.LAGOON_DUCK, IX::new);
   public static final class_1299<IW> PEARL_CRAB = register(Ja.PEARL_CRAB, IW::new);
   public static final class_1299<IO> LAGOON_SHRIMP = register(Ja.LAGOON_SHRIMP, (type, world) -> new IO(type, world, Ja.LAGOON_SHRIMP));
   public static final class_1299<IO> SHIMMER_SALMON = register(Ja.SHIMMER_SALMON, (type, world) -> new IO(type, world, Ja.SHIMMER_SALMON));
   public static final class_1299<IS> BROWN_BEAR = register(Ja.BROWN_BEAR, IS::new);
   public static final class_1299<IV> VIRTUAL_BUTTERFLY = register(Ja.VIRTUAL_BUTTERFLY, IV::new);
   public static final class_1299<Ji> VIRTUAL_WOODPECKER = register(Ja.VIRTUAL_WOODPECKER, Ji::new);
   public static final class_1299<Je> ROSE_RABBIT = register(Ja.ROSE_RABBIT, Je::new);
   public static final class_1299<Jg> GARDEN_SNAIL = register(Ja.GARDEN_SNAIL, Jg::new);
   public static final class_3414 WOODPECKER_PECK = (class_3414)class_2378.method_10230(
      class_7923.field_41172, id("fauna.virtual_woodpecker.peck"), class_3414.method_47908(id("fauna.virtual_woodpecker.peck"))
   );
   public static final class_1291 PRISMATIC_BREATH = (class_1291)class_2378.method_10230(
      class_7923.field_41174, id("prismatic_breath"), new VirtualFauna.PrismEffect(true)
   );
   public static final class_1291 GENTLE_CURRENT = (class_1291)class_2378.method_10230(
      class_7923.field_41174,
      id("gentle_current"),
      new VirtualFauna.PrismEffect(false).method_5566(class_5134.field_23719, "E559C6C4-DC3B-41B5-A567-1EAB6688AC72", 0.1, class_1323.field_6331)
   );
   public static final class_1792 RAW_DUCK = food("raw_duck", 3, 0.3F);
   public static final class_1792 COOKED_DUCK = food("cooked_duck", 7, 0.8F);
   public static final class_1792 RAW_CRAB = food("raw_crab", 2, 0.2F);
   public static final class_1792 COOKED_CRAB = food("cooked_crab", 6, 0.7F);
   public static final class_1792 RAW_SHRIMP = food("raw_shrimp", 2, 0.2F);
   public static final class_1792 COOKED_SHRIMP = food("cooked_shrimp", 5, 0.7F);
   public static final class_1792 RAW_SHIMMER_SALMON = salmon("raw_shimmer_salmon", false);
   public static final class_1792 COOKED_SHIMMER_SALMON = salmon("cooked_shimmer_salmon", true);
   public static final class_1792 SHRIMP_BUCKET = (class_1792)class_2378.method_10230(
      class_7923.field_41178,
      id("lagoon_shrimp_bucket"),
      new class_1785(LAGOON_SHRIMP, class_3612.field_15910, class_3417.field_14912, new class_1793().method_7889(1))
   );
   public static final class_1792 SALMON_BUCKET = (class_1792)class_2378.method_10230(
      class_7923.field_41178,
      id("shimmer_salmon_bucket"),
      new class_1785(SHIMMER_SALMON, class_3612.field_15910, class_3417.field_14912, new class_1793().method_7889(1))
   );
   public static final class_1792 RAW_ROSE_RABBIT = rabbitFood("raw_rose_rabbit", false);
   public static final class_1792 COOKED_ROSE_RABBIT = rabbitFood("cooked_rose_rabbit", true);
   public static final class_1792 ROSE_RABBIT_PELT = (class_1792)class_2378.method_10230(
      class_7923.field_41178, id("rose_rabbit_pelt"), new class_1792(new class_1793())
   );
   public static final class_1792 CLOUD_STEP_CHARM = (class_1792)class_2378.method_10230(class_7923.field_41178, id("cloud_step_charm"), new IN());

   private static class_1299<IU> bird(Ja kind) {
      return register(kind, (type, world) -> new IU(type, world, kind));
   }

   private static <T extends IY> class_1299<T> register(Ja kind, class_4049<T> factory) {
      class_1299 var2 = (class_1299)class_2378.method_10230(
         class_7923.field_41177,
         id(kind.id),
         FabricEntityTypeBuilder.create(kind.aquatic() ? class_1311.field_24460 : class_1311.field_6294, factory)
            .dimensions(class_4048.method_18385(kind.width, kind.height))
            .trackRangeChunks(8)
            .trackedUpdateRate(2)
            .build()
      );
      TYPES.put(kind, var2);
      FabricDefaultAttributeRegistry.register(var2, IY.attributes(kind));
      EGGS.put(
         kind,
         (class_1792)class_2378.method_10230(
            class_7923.field_41178, id(kind.id + "_spawn_egg"), new class_1826(var2, kind.primary, kind.secondary, new class_1793())
         )
      );

      for (String var6 : new String[]{"ambient", "hurt", "death", "move", "alarm"}) {
         String var7 = "fauna." + kind.id + "." + var6;
         SOUNDS.put(var7, (class_3414)class_2378.method_10230(class_7923.field_41172, id(var7), class_3414.method_47908(id(var7))));
      }

      return var2;
   }

   public static class_3414 sound(Ja kind, String action) {
      return kind == Ja.VIRTUAL_WOODPECKER && action.equals("peck") ? WOODPECKER_PECK : SOUNDS.get("fauna." + kind.id + "." + action);
   }

   public static class_1792 bucket(Ja kind) {
      return kind == Ja.LAGOON_SHRIMP ? SHRIMP_BUCKET : SALMON_BUCKET;
   }

   public static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   private static class_1792 food(String name, int hunger, float saturation) {
      return (class_1792)class_2378.method_10230(
         class_7923.field_41178,
         id(name),
         new class_1792(new class_1793().method_19265(new class_4175().method_19238(hunger).method_19237(saturation).method_19236().method_19242()))
      );
   }

   private static class_1792 salmon(String name, boolean cooked) {
      int var2 = cooked ? 1800 : 600;
      return (class_1792)class_2378.method_10230(
         class_7923.field_41178,
         id(name),
         new VirtualFauna.SalmonFood(
            cooked,
            new class_1793()
               .method_19265(
                  new class_4175()
                     .method_19238(cooked ? 7 : 3)
                     .method_19237(cooked ? 0.9F : 0.4F)
                     .method_19239(new class_1293(PRISMATIC_BREATH, var2), 1.0F)
                     .method_19239(new class_1293(GENTLE_CURRENT, var2), 1.0F)
                     .method_19239(new class_1293(class_1294.field_5925, var2), 1.0F)
                     .method_19242()
               )
         )
      );
   }

   private static class_1792 rabbitFood(String name, boolean cooked) {
      int var2 = cooked ? 1800 : 400;
      return (class_1792)class_2378.method_10230(
         class_7923.field_41178,
         id(name),
         new class_1792(
            new class_1793()
               .method_19265(
                  new class_4175()
                     .method_19238(cooked ? 7 : 3)
                     .method_19237(cooked ? 0.8F : 0.3F)
                     .method_19236()
                     .method_19239(new class_1293(class_1294.field_5913, var2, cooked ? 1 : 0), 1.0F)
                     .method_19239(new class_1293(class_1294.field_5904, var2), 1.0F)
                     .method_19242()
               )
         )
      );
   }

   public void onInitialize() {
      ItemGroupEvents.modifyEntriesEvent(Iu.KEY)
         .register(
            (ModifyEntries)entries -> {
               EGGS.values().forEach(entries::method_45421);

               for (int var1 = 0; var1 < 5; var1++) {
                  class_1799 var2 = new class_1799((class_1935)EGGS.get(Ja.VIRTUAL_BUTTERFLY));
                  var2.method_7911("EntityTag").method_10569("ButterflyColor", var1);
                  String var3 = "item.bonfie.butterfly_color." + var1;
                  var2.method_7977(class_2561.method_43471(var3));
                  entries.method_45420(var2);
               }

               for (class_1792 var4 : new class_1792[]{
                  RAW_DUCK,
                  COOKED_DUCK,
                  RAW_CRAB,
                  COOKED_CRAB,
                  RAW_SHRIMP,
                  COOKED_SHRIMP,
                  RAW_SHIMMER_SALMON,
                  COOKED_SHIMMER_SALMON,
                  SHRIMP_BUCKET,
                  SALMON_BUCKET,
                  RAW_ROSE_RABBIT,
                  COOKED_ROSE_RABBIT,
                  ROSE_RABBIT_PELT,
                  CLOUD_STEP_CHARM
               }) {
                  entries.method_45421(var4);
               }
            }
         );
      Jo.init();
      ServerTickEvents.END_WORLD_TICK.register(Jh::tick);
   }

   private static final class PrismEffect extends class_1291 {
      private final boolean breath;

      PrismEffect(boolean breath) {
         super(class_4081.field_18271, breathx ? 10279648 : 12826599);
         this.breath = breathx;
      }

      public boolean method_5552(int duration, int amplifier) {
         return true;
      }

      public void method_5572(class_1309 entity, int amplifier) {
         if (!entity.method_37908().field_9236 && entity.method_5799()) {
            if (this.breath) {
               entity.method_5855(entity.method_5748());
            } else if (entity.field_6012 % 20 == 0) {
               entity.method_6092(new class_1293(class_1294.field_5900, 25, 0, true, false, false));
            }
         }
      }
   }

   private static final class SalmonFood extends class_1792 {
      private final boolean cooked;

      SalmonFood(boolean cooked, class_1793 settings) {
         super(settings);
         this.cooked = cookedx;
      }

      public void method_7851(class_1799 stack, class_1937 world, List<class_2561> tooltip, class_1836 context) {
         tooltip.add(class_2561.method_43471("item.bonfie.shimmer_salmon.breath").method_27692(class_124.field_1075));
         tooltip.add(class_2561.method_43469("item.bonfie.shimmer_salmon.duration", new Object[]{this.cooked ? 90 : 30}).method_27692(class_124.field_1080));
      }
   }
}
