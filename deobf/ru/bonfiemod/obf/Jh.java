package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_1928;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3730;
import net.minecraft.class_2902.class_2903;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class Jh {
   public static Ja choose(Kc c, int roll) {
      if (c.empty || c.plaza || c.volcano > 0.04) {
         return null;
      } else if (c.hasWater()) {
         if (c.waterKind != 3 && c.waterKind != 5 && c.waterKind != 4) {
            return roll < 32 ? Ja.LAGOON_DUCK : (roll < 60 ? Ja.LAGOON_SHRIMP : (roll < 80 ? Ja.SHIMMER_SALMON : Ja.PEARL_CRAB));
         } else {
            return null;
         }
      } else if (c.beach || c.waterDist < 4.0) {
         return roll < 60 ? Ja.PEARL_CRAB : Ja.LAGOON_DUCK;
      } else if (c.mountain > 0.25 && roll < 40) {
         return Ja.BROWN_BEAR;
      } else if (c.forest > 0.2 || c.cherry || c.azalea) {
         return roll < 2
            ? Ja.ROSE_RABBIT
            : (
               roll < 10
                  ? Ja.VIRTUAL_WOODPECKER
                  : (
                     roll < 25
                        ? Ja.VIRTUAL_BUTTERFLY
                        : (
                           roll < 34
                              ? Ja.GARDEN_SNAIL
                              : (
                                 roll < 53
                                    ? Ja.PEARL_FINCH
                                    : (roll < 65 ? Ja.AMETHYST_JAY : (roll < 78 ? Ja.AZURE_SWALLOW : (roll < 90 ? Ja.JADE_BEETLE : Ja.AMBER_BEETLE)))
                              )
                        )
                  )
            );
      } else if (!(c.meadow > 0.15) && !(c.swamp > 0.2)) {
         return null;
      } else {
         return roll < 3
            ? Ja.ROSE_RABBIT
            : (
               roll < 25
                  ? Ja.VIRTUAL_BUTTERFLY
                  : (
                     roll < 32
                        ? Ja.GARDEN_SNAIL
                        : (roll < 65 ? Ja.AZURE_SWALLOW : (roll < 78 ? Ja.PEARL_FINCH : (roll < 90 ? Ja.AMBER_BEETLE : Ja.JADE_BEETLE)))
                  )
            );
      }
   }

   private static boolean loadedFootprint(class_3218 world, IY animal) {
      class_238 var2 = animal.method_5829().method_1014(0.2);

      for (int var3 = (int)Math.floor(var2.field_1323) >> 4; var3 <= (int)Math.floor(var2.field_1320) >> 4; var3++) {
         for (int var4 = (int)Math.floor(var2.field_1321) >> 4; var4 <= (int)Math.floor(var2.field_1324) >> 4; var4++) {
            if (!world.method_14178().method_12123(var3, var4)) {
               return false;
            }
         }
      }

      return true;
   }

   private static int scaledCap(class_3218 world, Ja kind) {
      int var2 = HY.scaledCap(world, cap(kind));
      return kind == Ja.BROWN_BEAR ? Math.min(var2, cap(kind)) : var2;
   }

   private Jh() {
   }

   private static int cap(Ja kind) {
      return kind == Ja.ROSE_RABBIT
         ? 2
         : (kind == Ja.BROWN_BEAR ? 3 : (kind == Ja.VIRTUAL_WOODPECKER ? 4 : (kind == Ja.AMETHYST_JAY ? 6 : (kind.aquatic() ? 14 : 10))));
   }

   public static void tick(class_3218 world) {
      if (world.method_8510() % 100L == 0L
         && !world.method_18456().isEmpty()
         && In.isVirtual(world)
         && HY.allows(world, Ib.ALLOW_ANIMALS)
         && world.method_8450().method_8355(class_1928.field_19390)
         && world.method_14178().method_12129() instanceof Ju var1) {
         class_238 var22 = new class_238(-224.0, world.method_31607(), -224.0, 224.0, world.method_31600(), 224.0);
         List var3 = world.method_8390(IY.class, var22, class_1309::method_5805);
         int var4 = var3.size();
         int var5 = HY.scaledCap(world, 90);
         int var6 = HY.scaledCap(world, 7);
         if (var4 < var5) {
            EnumMap var7 = new EnumMap<>(Ja.class);
            var3.forEach(entity -> var7.merge(entity.kind, 1, Integer::sum));

            for (class_3222 var9 : world.method_18456()) {
               if (!var9.method_7325()) {
                  for (int var10 = 0; var10 < var6 && var4 < var5; var10++) {
                     double var11 = world.field_9229.method_43058() * Math.PI * 2.0;
                     double var13 = 16.0 + world.field_9229.method_43058() * 28.0;
                     int var15 = (int)Math.floor(var9.method_23317() + Math.cos(var11) * var13);
                     int var16 = (int)Math.floor(var9.method_23321() + Math.sin(var11) * var13);
                     if (Math.abs(var15) < 221 && Math.abs(var16) < 221 && world.method_14178().method_12123(var15 >> 4, var16 >> 4)) {
                        Kc var17 = var1.terrain().at(var15, var16);
                        if (!var17.empty && !var17.plaza && !(var17.volcano > 0.04)) {
                           Ja var18 = choose(var17, world.field_9229.method_43048(100));
                           if (var18 != null && var7.getOrDefault(var18, 0) < scaledCap(world, var18)) {
                              class_2338 var19 = position(world, var17, var15, var16, var18);
                              if (var19 != null) {
                                 IY var20 = (IY)VirtualFauna.TYPES.get(var18).method_5883(world);
                                 if (var20 != null) {
                                    var20.method_5808(
                                       var19.method_10263() + 0.5,
                                       var19.method_10264() + (var18.aquatic() ? 0.12 : 0.0),
                                       var19.method_10260() + 0.5,
                                       world.field_9229.method_43057() * 360.0F,
                                       0.0F
                                    );
                                    if (loadedFootprint(world, var20) && world.method_17892(var20) && world.method_18460(var20, 12.0) == null) {
                                       var20.method_5943(world, world.method_8404(var19), class_3730.field_16459, null, null);
                                       if (var20 instanceof IS var21) {
                                          var21.setDen(var19);
                                       }

                                       if (world.method_8649(var20)) {
                                          var7.merge(var18, 1, Integer::sum);
                                          var4++;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static class_2338 position(class_3218 world, Kc c, int x, int z, Ja kind) {
      if (kind == Ja.BROWN_BEAR) {
         for (int var9 = Math.min(c.caveTop, c.ground - 4); var9 > Math.max(world.method_31607() + 8, c.ground - 45); var9--) {
            class_2338 var10 = new class_2338(x, var9, z);
            if (!world.method_8311(var10)
               && world.method_8320(var10.method_10074()).method_26212(world, var10.method_10074())
               && world.method_22347(var10)
               && world.method_22347(var10.method_10084())
               && world.method_22347(var10.method_10086(2))
               && world.method_8316(var10).method_15769()) {
               return var10;
            }
         }

         return null;
      } else if (kind.aquatic() || kind == Ja.PEARL_CRAB && c.hasWater()) {
         if (c.water - c.ground < 2) {
            return null;
         } else {
            int var8 = kind == Ja.PEARL_CRAB ? c.ground + 1 : c.ground + 1 + world.field_9229.method_43048(Math.max(1, c.water - c.ground - 1));
            class_2338 var6 = new class_2338(x, var8, z);
            return world.method_8316(var6).method_15767(class_3486.field_15517) ? var6 : null;
         }
      } else if (kind == Ja.LAGOON_DUCK && c.hasWater()) {
         class_2338 var7 = new class_2338(x, c.water, z);
         return world.method_8316(var7).method_15767(class_3486.field_15517) ? var7 : null;
      } else {
         class_2338 var5 = world.method_8598(class_2903.field_13197, new class_2338(x, 0, z));
         if (kind.flying()) {
            return var5.method_10086(kind == Ja.VIRTUAL_BUTTERFLY ? 1 : 2 + world.field_9229.method_43048(4));
         } else {
            return world.method_8316(var5.method_10074()).method_15769() && !world.method_8320(var5.method_10074()).method_26164(class_3481.field_15503)
               ? var5
               : null;
         }
      }
   }
}
