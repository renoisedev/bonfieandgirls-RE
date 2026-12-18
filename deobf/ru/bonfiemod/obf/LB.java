package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2540;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_2338.class_2339;

public final class LB {
   public static final int TUNER = 7;
   public static final int KINDS = 11;
   public static final int PLANTS = 6;
   public static final int WEB = 1;
   public static final int OVERHEAT = 4;
   public static final int DUST = 0;
   public static final int PATCH = 8;
   public static final int CHIP = 3;
   public static final int TANGLE = 2;
   public static final int BATTERY = 5;
   public static final int LOAD = 10;
   public static final int FUSES = 9;

   private LB() {
   }

   public static void refresh(class_3218 world) {
      if (!world.method_18456().isEmpty()) {
         int[] var1 = count(world);

         for (class_3222 var3 : world.method_18456()) {
            send(var3, var1);
         }
      }
   }

   public static int[] count(class_3218 world) {
      int[] var1 = new int[11];
      class_2339 var2 = new class_2339();

      for (int var3 = 10; var3 <= 17; var3++) {
         for (int var4 = 1; var4 < 63; var4++) {
            for (int var5 = 1; var5 < 63; var5++) {
               class_2680 var6 = world.method_8320(var2.method_10103(var4, var3, var5));
               if (!var6.method_26215()) {
                  if (var6.method_27852(bs.DUST_PILE)) {
                     var1[0]++;
                  } else if (var6.method_27852(bs.GLOWING_WEB)) {
                     var1[1]++;
                  } else if (var6.method_27852(bs.TANGLED_WIRE)) {
                     var1[2]++;
                  } else if (var6.method_27852(bs.DAMAGED_CHIP)) {
                     var1[3]++;
                  } else if (var6.method_27852(bs.OVERHEATED_CORE)) {
                     var1[4]++;
                  } else if (var6.method_27852(bs.DISCHARGED_BATTERY)) {
                     var1[5]++;
                  } else if (var6.method_27852(bs.TUNER_BLOCK)) {
                     var1[7]++;
                  } else if (var6.method_27852(bs.PATCH_BLOCK)) {
                     var1[8]++;
                  } else if (var6.method_27852(bs.FUSE_BLOCK)) {
                     var1[9]++;
                  } else if (var6.method_27852(bs.LOAD_BLOCK)) {
                     var1[10]++;
                  } else if (var6.method_26204() instanceof bd && (Boolean)var6.method_11654(bd.WILTED)) {
                     var1[6]++;
                  }
               }
            }
         }
      }

      return var1;
   }

   public static void send(class_3222 player, int[] counts) {
      int var2 = player.method_37908() instanceof class_3218 var3 && LD.isInner(var3) ? Lr.shownDurability(var3) : -1;
      send(player, counts, var2);
   }

   public static void clear(class_3222 player) {
      send(player, new int[11], -1);
   }

   public static void send(class_3222 player, int[] counts, int durability) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10806(counts);
      var3.writeInt(durability);
      ServerPlayNetworking.send(player, Ev.INNER_TASKS, var3);
   }
}
