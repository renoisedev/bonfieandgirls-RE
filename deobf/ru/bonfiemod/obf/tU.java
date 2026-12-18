package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1311;
import net.minecraft.class_1317;
import net.minecraft.class_1972;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_4048;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.class_1317.class_1319;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_5483.class_1964;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class tU {
   public static final class_1299<tW> NANO_BOT = (class_1299<tW>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "nano_bot"),
      FabricEntityTypeBuilder.create(class_1311.field_17715, tW::new)
         .dimensions(class_4048.method_18385(0.78F, 0.58F))
         .trackRangeChunks(8)
         .trackedUpdateRate(2)
         .build()
   );
   public static final class_1299<xY> NILE = registerCompanion(CompanionVariant.NILE);
   public static final class_1299<xY> NYX = registerCompanion(CompanionVariant.NYX);
   public static final class_1299<xY> FRENNI = registerCompanion(CompanionVariant.FRENNI);
   public static final class_1299<xY> FEMMI = registerCompanion(CompanionVariant.FEMMI);
   public static final class_1299<xY> SIERA = registerCompanion(CompanionVariant.SIERA);
   public static final class_1299<xY> RUBIE = registerCompanion(CompanionVariant.RUBIE);
   public static final class_1299<xY> ENNI = registerCompanion(CompanionVariant.ENNI);
   public static final class_1299<GirlEntity> BONFIE = (class_1299<GirlEntity>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "bonfie"),
      FabricEntityTypeBuilder.create(class_1311.field_6294, GirlEntity::new)
         .dimensions(class_4048.method_18385(0.6F, 2.8F))
         .trackRangeChunks(10)
         .trackedUpdateRate(3)
         .build()
   );
   public static final class_1299<xY> ARI = registerCompanion(CompanionVariant.ARI);
   public static final class_1299<xY> ROXY = registerCompanion(CompanionVariant.ROXY);
   public static final class_1299<xY> ELORA = registerCompanion(CompanionVariant.ELORA);
   public static final class_1299<xY> RENAMON = registerCompanion(CompanionVariant.RENAMON);
   public static final class_1299<xY> MAKIMA = registerCompanion(CompanionVariant.MAKIMA);
   public static final class_1299<xY> GOLDIE = registerCompanion(CompanionVariant.GOLDIE);
   public static final class_1299<xY> FFREDDY = registerCompanion(CompanionVariant.FFREDDY);
   public static final class_1299<xY> CELESTIA = registerCompanion(CompanionVariant.CELESTIA);
   public static final class_1299<xY> FEXA = registerCompanion(CompanionVariant.FEXA);
   public static final class_1299<xY> CHIKU = registerCompanion(CompanionVariant.CHIKU);
   public static final class_1299<xY> MALO = registerCompanion(CompanionVariant.MALO);
   public static final class_1299<xY> LUCIA = registerCompanion(CompanionVariant.LUCIA);
   public static final class_1299<xY> MARIE = registerCompanion(CompanionVariant.MARIE);
   public static final class_1299<Bk> GUITAR_SCENE = (class_1299<Bk>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "guitar_scene"),
      FabricEntityTypeBuilder.create(class_1311.field_17715, Bk::new)
         .dimensions(class_4048.method_18385(0.6F, 2.8F))
         .trackRangeChunks(8)
         .trackedUpdateRate(1)
         .build()
   );
   public static final class_1299<xY> BALLORA = registerCompanion(CompanionVariant.BALLORA);
   public static final class_1299<xY> SAMMY = registerCompanion(CompanionVariant.SAMMY);
   public static final class_1299<xY> TSIRA = registerCompanion(CompanionVariant.TSIRA);
   public static final class_1299<xY> SKELLIGA = registerCompanion(CompanionVariant.SKELLIGA);
   public static final class_1299<FT> RIDER = (class_1299<FT>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "rider"),
      FabricEntityTypeBuilder.create(class_1311.field_17715, FT::new).dimensions(class_4048.method_18385(0.6F, 1.8F)).trackRangeChunks(8).build()
   );
   public static final class_1299<GX> RUBIE_SCENE = (class_1299<GX>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "rubie_scene"),
      FabricEntityTypeBuilder.create(class_1311.field_17715, GX::new).dimensions(class_4048.method_18385(0.6F, 2.8F)).trackRangeChunks(8).build()
   );
   public static final class_1299<Ac> HOMING_MISSILE = (class_1299<Ac>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "homing_missile"),
      FabricEntityTypeBuilder.create(class_1311.field_17715, Ac::new)
         .dimensions(class_4048.method_18385(0.4F, 0.4F))
         .trackRangeChunks(6)
         .trackedUpdateRate(2)
         .build()
   );
   public static final class_1299<xY> KABOOM = registerCompanion(CompanionVariant.KABOOM);
   public static final class_1299<xY> TANGLE = registerCompanion(CompanionVariant.TANGLE);
   public static final class_1299<xY> ANKHA = registerCompanion(CompanionVariant.ANKHA);
   public static final class_1299<tJ> GROUND_NANO_BOT = (class_1299<tJ>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "ground_nano_bot"),
      FabricEntityTypeBuilder.create(class_1311.field_17715, tJ::new)
         .dimensions(class_4048.method_18385(0.72F, 0.48F))
         .trackRangeChunks(8)
         .trackedUpdateRate(2)
         .build()
   );
   public static final class_1299<xY> FFOXY = registerCompanion(CompanionVariant.FFOXY);
   public static final class_1299<xY> VILMA = registerCompanion(CompanionVariant.VILMA);
   public static final class_1299<xY> MIKO = registerCompanion(CompanionVariant.MIKO);
   public static final class_1299<xY> POPPI = registerCompanion(CompanionVariant.POPPI);
   public static final class_1299<xY> ELIZA = registerCompanion(CompanionVariant.ELIZA);
   public static final class_1299<xY> FLUTTERSHY = registerCompanion(CompanionVariant.FLUTTERSHY);
   public static final class_1299<xY> LOLBIT = registerCompanion(CompanionVariant.LOLBIT);
   public static final class_1299<xY> RORRE = registerCompanion(CompanionVariant.RORRE);

   private static class_1299<xY> registerCompanion(CompanionVariant variant) {
      return (class_1299<xY>)class_2378.method_10230(
         class_7923.field_41177,
         new class_2960("bonfie", variant.getId()),
         FabricEntityTypeBuilder.create(class_1311.field_6294, (type, world) -> new xY(type, world, variant))
            .dimensions(class_4048.method_18385(0.6F, 2.8F))
            .trackRangeChunks(10)
            .trackedUpdateRate(3)
            .build()
      );
   }

   public static void register() {
      FabricDefaultAttributeRegistry.register(BONFIE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(CHIKU, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(FEXA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(FRENNI, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(MARIE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(ELORA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(LUCIA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(RUBIE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(GOLDIE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(MALO, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(RENAMON, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(ROXY, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(MIKO, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(NILE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(SAMMY, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(POPPI, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(CELESTIA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(BALLORA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(FFREDDY, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(FFOXY, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(LOLBIT, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(ANKHA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(VILMA, GirlEntity.createBonfieAttributes().method_26868(class_5134.field_23716, zQ.BASE_HEALTH));
      FabricDefaultAttributeRegistry.register(ELIZA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(ENNI, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(FLUTTERSHY, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(RORRE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(TSIRA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(ARI, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(MAKIMA, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(FEMMI, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(
         NYX, GirlEntity.createBonfieAttributes().method_26868(class_5134.field_23716, tC.base("nyx")).method_26868(class_5134.field_23721, 18.75)
      );
      FabricDefaultAttributeRegistry.register(
         SKELLIGA,
         GirlEntity.createBonfieAttributes()
            .method_26868(class_5134.field_23716, tC.base("skelliga"))
            .method_26868(class_5134.field_23721, 30.0)
            .method_26868(class_5134.field_23718, 1.0)
      );
      FabricDefaultAttributeRegistry.register(KABOOM, GirlEntity.createBonfieAttributes().method_26868(class_5134.field_23716, tC.base("kaboom")));
      FabricDefaultAttributeRegistry.register(SIERA, GirlEntity.createBonfieAttributes().method_26868(class_5134.field_23716, xI.SIERA_BASE_HEALTH));
      FabricDefaultAttributeRegistry.register(TANGLE, GirlEntity.createBonfieAttributes());
      FabricDefaultAttributeRegistry.register(NANO_BOT, tW.createNanoAttributes());
      FabricDefaultAttributeRegistry.register(GROUND_NANO_BOT, tJ.createAttributes());
      registerRubieSpawn();
   }

   private static void registerRubieSpawn() {
      if (!CompanionVariant.RUBIE.isShelved()) {
         class_1317.method_20637(RUBIE, class_1319.field_6317, class_2903.field_13203, class_1308::method_20636);
         BiomeModifications.create(new class_2960("bonfie", "rubie_forest_spawn"))
            .add(
               ModificationPhase.ADDITIONS,
               BiomeSelectors.includeByKey(new class_5321[]{class_1972.field_9409, class_1972.field_9412, class_1972.field_35112}),
               context -> context.getSpawnSettings().addSpawn(class_1311.field_6294, new class_1964(RUBIE, 1, 1, 1))
            );
      }
   }

   private tU() {
   }
}
