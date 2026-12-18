package ru.bonfiemod.obf;

import java.util.LinkedHashSet;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.server.MinecraftServer;
import org.joml.Vector3f;
import ru.bonfiemod.world.BodyFactory;
import ru.bonfiemod.world.BodyFactoryState;

public final class Lc {
   private static void tickNearPlayer(MinecraftServer server, class_3218 world, class_3222 player) {
      long var3 = server.method_3780();
      if (var3 % 100L == 0L) {
         world.method_43128(null, player.method_23317(), player.method_23318(), player.method_23321(), Hn.INNER_HUM, class_3419.field_15256, 0.2F, 0.62F);
      }

      if ((var3 + player.method_5628() * 17L) % 80L == 0L) {
         class_3414 var5 = switch (world.method_8409().method_43048(6)) {
            case 0 -> class_3417.field_15134;
            case 1 -> class_3417.field_15102;
            case 2 -> class_3417.field_15045;
            case 3 -> class_3417.field_14632;
            case 4 -> class_3417.field_14988;
            default -> class_3417.field_16865;
         };
         world.method_43128(
            null,
            player.method_23317() + world.method_8409().method_43048(13) - 6.0,
            player.method_23318() + world.method_8409().method_43048(9) - 4.0,
            player.method_23321() + world.method_8409().method_43048(13) - 6.0,
            var5,
            class_3419.field_15256,
            0.45F,
            0.55F + world.method_8409().method_43057() * 0.5F
         );
      }

      if (var3 % 12L == 0L) {
         float[] var6 = Lu.COLORS[Lu.indexForPath(world.method_27983().method_29177().method_12832())];
         world.method_14199(
            new class_2390(new Vector3f(var6[0], var6[1], var6[2]), 1.4F),
            player.method_23317() + world.method_8409().method_43058() * 10.0 - 5.0,
            player.method_23318() + world.method_8409().method_43058() * 5.0,
            player.method_23321() + world.method_8409().method_43058() * 10.0 - 5.0,
            2,
            0.25,
            0.25,
            0.25,
            0.01
         );
      }
   }

   private static void tickWorld(MinecraftServer server, class_3218 world) {
      long var2 = server.method_3780();
      BodyFactoryState var4 = BodyFactoryState.get(world);
      boolean var5 = var2 / 12L % 2L == 0L;
      if (var2 % 12L == 0L) {
         for (class_2338 var9 : Lj.heartCores()) {
            pulse(world, var9, bs.MECHANICAL_HEART, var5);
            world.method_14199(class_2398.field_29644, var9.method_10263() + 0.5, var9.method_10264() + 0.5, var9.method_10260() + 0.5, 6, 0.4, 0.4, 0.4, 0.02);
         }
      }

      if (var2 % 24L == 0L && Lj.heartCores().length > 0) {
         world.method_8396(null, Lj.heartCores()[0], Hn.INNER_HEARTBEAT, class_3419.field_15256, 1.8F, 0.78F);
      }

      if (var2 % 10L == 0L) {
         boolean var13 = var2 / 10L % 2L == 0L;

         for (class_2338 var10 : Lj.reactorCores()) {
            pulse(world, var10, bs.REACTOR_CORE, var13);
         }

         class_2338 var16 = Lj.reactorCores()[0];
         world.method_14199(class_2398.field_11207, var16.method_10263() + 0.5, var16.method_10264() + 0.5, var16.method_10260() + 0.5, 4, 1.5, 1.2, 1.5, 0.01);
      }

      if (var2 % 120L == 0L) {
         world.method_8396(null, Lj.reactorCores()[0], Hn.INNER_RUMBLE, class_3419.field_15256, 2.2F, 0.72F);
      }

      boolean var14 = var4.operationMultiplier(System.currentTimeMillis()) > 0.0;

      for (BodyFactory var22 : BodyFactory.values()) {
         for (int var11 = 0; var11 < 2; var11++) {
            if (var14 && var4.data(var22, var11).repaired()) {
               class_2338 var12 = Lj.terminal(var22, var11);
               if ((var2 + var22.ordinal() * 17L + var11 * 40L) % 100L == 0L) {
                  world.method_8396(null, var12, Hn.INNER_COOLANT, class_3419.field_15245, 0.55F, 0.8F + var11 * 0.08F);
               }
            }
         }
      }
   }

   private static void pulse(class_3218 world, class_2338 pos, class_2248 expected, boolean active) {
      class_2680 var4 = world.method_8320(pos);
      if (var4.method_27852(expected) && var4.method_28498(bw.ACTIVE) && (Boolean)var4.method_11654(bw.ACTIVE) != active) {
         world.method_8652(pos, (class_2680)var4.method_11657(bw.ACTIVE, active), 2);
      }
   }

   public static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         long var1 = System.currentTimeMillis();

         for (class_3218 var4 : server.method_3738()) {
            if (Lj.isBody(var4)) {
               BodyFactoryState.get(var4).advance(var1);
            }
         }
      }

      LinkedHashSet var5 = new LinkedHashSet();

      for (class_3222 var7 : server.method_3760().method_14571()) {
         if (Lj.isInside(var7)) {
            class_3218 var9 = (class_3218)var7.method_37908();
            var5.add(var9);
            tickNearPlayer(server, var9, var7);
         }
      }

      for (class_3218 var8 : var5) {
         tickWorld(server, var8);
      }
   }

   private Lc() {
   }
}
