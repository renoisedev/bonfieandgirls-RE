package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_5819;

final class bg {
   static void spark(class_1937 world, class_2338 pos, class_5819 random, float red, float green, float blue) {
      if (world.field_9236) {
         double var6 = pos.method_10263() + 0.5;
         double var8 = pos.method_10264() + 0.5;
         double var10 = pos.method_10260() + 0.5;

         for (int var12 = 0; var12 < 3; var12++) {
            world.method_8406(
               new EZ(red, green, blue, 0),
               var6,
               var8,
               var10,
               (random.method_43058() - 0.5) * 0.22,
               (random.method_43058() - 0.5) * 0.22,
               (random.method_43058() - 0.5) * 0.22
            );
         }

         if (random.method_43048(2) == 0) {
            world.method_8406(
               new EZ(red, green, blue, 1),
               var6 + (random.method_43058() - 0.5) * 0.4,
               var8 + (random.method_43058() - 0.5) * 0.4,
               var10 + (random.method_43058() - 0.5) * 0.4,
               (random.method_43058() - 0.5) * 0.03,
               random.method_43058() * 0.02,
               (random.method_43058() - 0.5) * 0.03
            );
         }
      }
   }

   static void blow(class_1937 world, class_2338 pos, class_2350 facing, class_5819 random, boolean smoke) {
      if (world.field_9236) {
         int var5 = smoke ? 4 : 2;
         float var6 = smoke ? 0.45F : 0.82F;
         float var7 = smoke ? 0.45F : 0.88F;
         float var8 = smoke ? 0.46F : 0.9F;
         double var9 = pos.method_10263() + 0.5 + facing.method_10148() * 0.52;
         double var11 = pos.method_10264() + 0.5 + facing.method_10164() * 0.52;
         double var13 = pos.method_10260() + 0.5 + facing.method_10165() * 0.52;

         for (int var15 = 0; var15 < 3; var15++) {
            world.method_8406(
               new EZ(var6, var7, var8, var5),
               var9 + (random.method_43058() - 0.5) * 0.2,
               var11 + (random.method_43058() - 0.5) * 0.2,
               var13 + (random.method_43058() - 0.5) * 0.2,
               facing.method_10148() * 0.05 + (random.method_43058() - 0.5) * 0.01,
               facing.method_10164() * 0.05 + 0.02,
               facing.method_10165() * 0.05 + (random.method_43058() - 0.5) * 0.01
            );
         }
      }
   }

   static void bubbles(class_1937 world, class_2338 pos, class_5819 random, float red, float green, float blue) {
      if (world.field_9236) {
         world.method_8406(
            new EZ(red, green, blue, 3),
            pos.method_10263() + 0.25 + random.method_43058() * 0.5,
            pos.method_10264() + 0.12,
            pos.method_10260() + 0.25 + random.method_43058() * 0.5,
            (random.method_43058() - 0.5) * 0.01,
            0.02,
            (random.method_43058() - 0.5) * 0.01
         );
      }
   }

   private bg() {
   }
}
