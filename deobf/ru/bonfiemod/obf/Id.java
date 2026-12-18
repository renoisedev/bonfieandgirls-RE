package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_2680;
import net.minecraft.class_3218;

public final class Id {
   private static int roll(class_2338 p) {
      long var1 = p.method_10063() * -7046029254386353131L;
      return (int)(var1 >>> 40 & 7L);
   }

   public static void ensure(class_3218 world) {
      class_2338 var1 = In.portalBase();
      class_2338 var2 = In.terminal();
      if (world.method_8393(var1.method_10263() >> 4, var1.method_10260() >> 4) && world.method_8393(var2.method_10263() >> 4, var2.method_10260() >> 4)) {
         boolean var3 = world.method_8320(In.terminal()).method_27852(HS.TERMINAL);

         for (int var4 = 0; var4 < 2 && var3; var4++) {
            for (int var5 = 0; var5 < 3 && var3; var5++) {
               var3 = world.method_8320(var1.method_10069(var4, var5, 0)).method_27852(HS.PORTAL);
            }
         }

         for (class_2338 var7 : frame()) {
            if (!var3) {
               break;
            }

            var3 = !world.method_8320(var7).method_26215();
         }

         if (!var3) {
            build(world);
         } else {
            connect(world);
         }
      }
   }

   public static boolean isStructure(class_2338 pos) {
      class_2338 var1 = In.portalBase();
      int var2 = pos.method_10263() - var1.method_10263();
      int var3 = pos.method_10264() - var1.method_10264();
      int var4 = pos.method_10260() - var1.method_10260();
      if (var2 < -1 || var2 > 2 || var3 < -1 || var3 > 4 || var4 < -1 || var4 > 1) {
         class_2338 var5 = In.terminal();
         return pos.method_10263() == var5.method_10263()
            && pos.method_10260() == var5.method_10260()
            && (pos.method_10264() == var5.method_10264() || pos.method_10264() == var5.method_10264() - 1);
      } else {
         return var3 == 4 ? var4 == 0 && (var2 == -1 || var2 == 2) : var4 == 0 || var3 == -1;
      }
   }

   private static class_2680 frameBlock(class_2338 p) {
      return switch (roll(p)) {
         case 0, 1 -> class_2246.field_10065.method_9564();
         case 2 -> class_2246.field_10445.method_9564();
         case 3 -> class_2246.field_9989.method_9564();
         case 4 -> class_2246.field_10416.method_9564();
         default -> class_2246.field_10056.method_9564();
      };
   }

   private Id() {
   }

   private static void connect(class_3218 world) {
      class_2338 var1 = In.portalBase();
      IG var2 = (IG)HS.PORTAL;

      for (int var3 = 0; var3 < 2; var3++) {
         for (int var4 = 0; var4 < 3; var4++) {
            class_2338 var5 = var1.method_10069(var3, var4, 0);
            class_2680 var6 = world.method_8320(var5);
            class_2680 var7 = var2.connected(var6, world, var5);
            if (var6 != var7) {
               world.method_8652(var5, var7, 18);
            }
         }
      }
   }

   private static class_2338[] frame() {
      class_2338 var0 = In.portalBase();
      ArrayList var1 = new ArrayList();

      for (int var2 = -1; var2 <= 2; var2++) {
         var1.add(var0.method_10069(var2, -1, 0));
         var1.add(var0.method_10069(var2, 3, 0));
      }

      for (int var3 = 0; var3 < 3; var3++) {
         var1.add(var0.method_10069(-1, var3, 0));
         var1.add(var0.method_10069(2, var3, 0));
      }

      return var1.toArray(new class_2338[0]);
   }

   private static class_2680 wall(class_2338 p) {
      return (roll(p) < 4 ? class_2246.field_9990 : class_2246.field_10625).method_9564();
   }

   public static void build(class_3218 world) {
      class_2338 var1 = In.portalBase();

      for (class_2338 var5 : frame()) {
         world.method_8652(var5, frameBlock(var5), 3);
      }

      world.method_8652(var1.method_10069(-1, 4, 0), wall(var1.method_10069(-1, 4, 0)), 3);
      world.method_8652(var1.method_10069(2, 4, 0), wall(var1.method_10069(2, 4, 0)), 3);

      for (int var6 = 0; var6 < 2; var6++) {
         for (int var9 = 0; var9 < 3; var9++) {
            world.method_8652(var1.method_10069(var6, var9, 0), HS.PORTAL.method_9564(), 18);
         }
      }

      connect(world);

      for (int var7 = -1; var7 <= 2; var7++) {
         for (byte var10 = -1; var10 <= 1; var10 += 2) {
            class_2338 var11 = var1.method_10069(var7, -1, var10);
            world.method_8652(var11, frameBlock(var11), 3);
         }
      }

      class_2338 var8 = In.terminal();
      world.method_8652(var8.method_10074(), class_2246.field_10065.method_9564(), 3);
      world.method_8652(var8, (class_2680)HS.TERMINAL.method_9564().method_11657(class_2383.field_11177, class_2350.field_11035), 3);
      world.method_8652(var8.method_10084(), class_2246.field_10124.method_9564(), 3);
   }
}
