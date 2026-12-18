package ru.bonfiemod.obf;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndWorldTick;
import net.minecraft.class_18;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_5281;
import net.minecraft.class_5819;

public final class Kq extends class_18 {
   private static final int CLUSTER_SPREAD = 5;
   private final LongOpenHashSet visited = new LongOpenHashSet();
   private static final int CLUSTER_MIN = 5;
   private static final int CLUSTER_RADIUS = 3;
   private static final Map<class_3218, LinkedHashSet<Long>> PENDING = new IdentityHashMap<>();
   private static final int CLUSTER_CHANCE = 3;
   private long seed;

   public static int scatter(class_5281 world, Kd terrain, class_1923 chunk) {
      class_5819 var3 = class_5819.method_43049(terrain.seed() ^ chunk.method_8324() * -7046029254386353131L ^ 6072331451235451475L);
      if (var3.method_43048(3) != 0) {
         return 0;
      } else {
         Kp var4 = switch (var3.method_43048(3)) {
            case 0 -> Ku.TEA_BUSH;
            case 1 -> Ku.MINT;
            default -> Ku.ROSEHIP_BUSH;
         };

         for (int var5 = 0; var5 < 8; var5++) {
            int var6 = chunk.method_8326() + 3 + var3.method_43048(10);
            int var7 = chunk.method_8328() + 3 + var3.method_43048(10);
            if (Jw.canGrowTea(terrain, terrain.at(var6, var7), var6, var7)) {
               int var8 = 5 + var3.method_43048(5);
               int var9 = 0;

               for (int var10 = 0; var10 < var8 * 4 && var9 < var8; var10++) {
                  int var11 = var6 + var3.method_43048(7) - 3;
                  int var12 = var7 + var3.method_43048(7) - 3;
                  if (place(world, terrain, var11, var12, var4, var3)) {
                     var9++;
                  }
               }

               return var9;
            }
         }

         return 0;
      }
   }

   public static int populate(class_3218 world, class_1923 chunk) {
      if (world.method_14178().method_12129() instanceof Ju var2) {
         Kq var5 = (Kq)world.method_17983().method_17924(Kq::read, Kq::new, "bonfie_tea_patches_v2");
         Kd var4 = var2.terrain();
         if (var5.seed != var4.seed()) {
            var5.seed = var4.seed();
            var5.visited.clear();
         }

         if (!var5.visited.add(chunk.method_8324())) {
            return 0;
         } else {
            var5.method_80();
            return scatter(world, var4, chunk);
         }
      } else {
         return 0;
      }
   }

   public static void register() {
      ServerChunkEvents.CHUNK_LOAD.register((Load)(world, chunk) -> {
         if (In.isVirtual(world) && world.method_14178().method_12129() instanceof Ju) {
            PENDING.computeIfAbsent(world, ignored -> new LinkedHashSet<>()).add(chunk.method_12004().method_8324());
         }
      });
      ServerTickEvents.END_WORLD_TICK.register((EndWorldTick)world -> {
         if (world.method_8510() % 10L == 0L) {
            LinkedHashSet var1 = PENDING.get(world);
            if (var1 != null && !var1.isEmpty()) {
               Iterator var2 = var1.iterator();
               long var3 = (Long)var2.next();
               var2.remove();
               class_1923 var5 = new class_1923(var3);
               if (world.method_8393(var5.field_9181, var5.field_9180)) {
                  populate(world, var5);
               }
            }
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> PENDING.clear());
   }

   private static Kq read(class_2487 nbt) {
      Kq var1 = new Kq();
      var1.visited.addAll(new LongOpenHashSet(nbt.method_10565("Visited")));
      var1.seed = nbt.method_10537("Seed");
      return var1;
   }

   private static boolean place(class_5281 world, Kd terrain, int x, int z, Kp plant, class_5819 random) {
      Kc var6 = terrain.at(x, z);
      if (!Jw.canGrowTea(terrain, var6, x, z)) {
         return false;
      } else {
         class_2338 var7 = new class_2338(x, var6.ground + 1, z);
         if (!world.method_8320(var7.method_10074()).method_27852(class_2246.field_10219)) {
            return false;
         } else {
            class_2680 var8 = world.method_8320(var7);
            if (!var8.method_26215() && !var8.method_27852(class_2246.field_10479)) {
               return false;
            } else if (!world.method_8311(var7)) {
               return false;
            } else {
               world.method_8652(var7, plant.method_9828(random.method_43048(5) == 0 ? 2 : 3), 3);
               return true;
            }
         }
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      nbt.method_10564("Visited", this.visited.toLongArray());
      nbt.method_10544("Seed", this.seed);
      return nbt;
   }

   private Kq() {
   }
}
