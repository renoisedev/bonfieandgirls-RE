package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2540;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;

public final class Ly {
   public static final int TOP = 8;
   public static final int LINES = 4;
   private static final int REWARD = 2;
   private static final Map<UUID, Lx> SESSIONS = new HashMap<>();

   public static void close(class_3222 player) {
      SESSIONS.remove(player.method_5667());
   }

   private Ly() {
   }

   public static void move(class_3222 player, int move) {
      Lx var2 = SESSIONS.get(player.method_5667());
      if (var2 != null) {
         if (var2.kind == Lw.FUSES) {
            if (move < 0 || move >= 4) {
               return;
            }

            flipFuses(var2.data, move);
         } else if (var2.kind == Lw.LOAD) {
            if (move < 0 || move >= 4) {
               return;
            }

            if (var2.data[move] <= 0) {
               return;
            }

            var2.data[move]--;
            var2.data[(move + 1) % 4]++;
         } else if (var2.kind == Lw.TUNER) {
            int var3 = move / 2;
            if (var3 < 0 || var3 >= 4) {
               return;
            }

            int var4 = move % 2 == 1 ? 1 : -1;
            var2.data[var3] = Math.max(0, Math.min(8, var2.data[var3] + var4));
         } else {
            int var5 = move / 4;
            int var7 = move % 4;
            if (var5 < 0 || var5 >= 4 || var7 < 0 || var7 >= 4) {
               return;
            }

            if (var2.data[4 + var5] == 1) {
               return;
            }

            if (var2.data[var7] != var5) {
               player.method_37908()
                  .method_8396(null, player.method_24515(), (class_3414)class_3417.field_18310.comp_349(), class_3419.field_15245, 0.6F, 0.7F);
               send(player, var2);
               return;
            }

            var2.data[4 + var5] = 1;
         }

         player.method_37908().method_8396(null, player.method_24515(), (class_3414)class_3417.field_18311.comp_349(), class_3419.field_15245, 0.5F, 1.4F);
         if (solved(var2)) {
            SESSIONS.remove(player.method_5667());
            if (var2.panel != null) {
               player.method_37908().method_8652(var2.panel, var2.kind == Lw.PATCH ? bs.WIRE_BLOCK.method_9564() : class_2246.field_10124.method_9564(), 2);
            }

            class_3218 var6 = (class_3218)player.method_37908();
            Lr.reward(var6, player, 2, eventOf(var2.kind));
            ServerPlayNetworking.send(player, Ev.INNER_PUZZLE_DONE, PacketByteBufs.create());
         } else {
            send(player, var2);
         }
      }
   }

   private static String eventOf(Lw kind) {
      return switch (kind) {
         case TUNER -> "tuner";
         case PATCH -> "patch";
         case FUSES -> "fuses";
         case LOAD -> "load";
      };
   }

   private static void flipFuses(int[] data, int i) {
      for (int var2 = -1; var2 <= 1; var2++) {
         int var3 = i + var2;
         if (var3 >= 0 && var3 < 4) {
            data[var3] = data[var3] == 0 ? 1 : 0;
         }
      }
   }

   private static boolean solved(Lx s) {
      if (s.kind == Lw.FUSES) {
         return allOn(s.data);
      } else if (s.kind == Lw.LOAD) {
         return level(s.data);
      } else if (s.kind == Lw.TUNER) {
         for (int var2 = 0; var2 < 4; var2++) {
            if (s.data[var2] != s.data[4 + var2]) {
               return false;
            }
         }

         return true;
      } else {
         for (int var1 = 0; var1 < 4; var1++) {
            if (s.data[4 + var1] == 0) {
               return false;
            }
         }

         return true;
      }
   }

   private static void send(class_3222 player, Lx s) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeByte(s.kind.ordinal());
      var2.method_10806(s.data);
      ServerPlayNetworking.send(player, Ev.INNER_PUZZLE, var2);
   }

   private static boolean level(int[] data) {
      for (int var1 = 1; var1 < 4; var1++) {
         if (data[var1] != data[0]) {
            return false;
         }
      }

      return true;
   }

   public static void open(class_3222 player, Lw kind, class_2338 panel) {
      Lx var3 = new Lx();
      var3.kind = kind;
      var3.panel = panel;
      class_5819 var4 = player.method_37908().method_8409();
      if (kind == Lw.TUNER) {
         var3.data = new int[8];

         for (int var5 = 0; var5 < 4; var5++) {
            var3.data[var5] = var4.method_43048(9);

            int var6;
            do {
               var6 = var4.method_43048(9);
            } while (var6 == var3.data[var5]);

            var3.data[4 + var5] = var6;
         }
      } else {
         var3.data = new int[8];
         ArrayList var11 = new ArrayList();

         for (int var15 = 0; var15 < 4; var15++) {
            var11.add(var15);
         }

         boolean var16 = true;

         while (var16) {
            for (int var7 = var11.size() - 1; var7 > 0; var7--) {
               int var8 = var4.method_43048(var7 + 1);
               Collections.swap(var11, var7, var8);
            }

            var16 = false;

            for (int var20 = 0; var20 < var11.size(); var20++) {
               if ((Integer)var11.get(var20) == var20) {
                  var16 = true;
               }
            }
         }

         for (int var21 = 0; var21 < 4; var21++) {
            var3.data[var21] = (Integer)var11.get(var21);
         }

         for (int var22 = 0; var22 < 4; var22++) {
            var3.data[4 + var22] = 0;
         }
      }

      if (kind == Lw.FUSES) {
         var3.data = new int[4];

         for (int var12 = 0; var12 < 4; var12++) {
            var3.data[var12] = 1;
         }

         for (boolean var13 = true; var13; var13 = allOn(var3.data)) {
            for (int var17 = 0; var17 < 4; var17++) {
               var3.data[var17] = 1;
            }

            int var18 = 1 + var4.method_43048(3);

            for (int var23 = 0; var23 < var18; var23++) {
               flipFuses(var3.data, var4.method_43048(4));
            }
         }
      }

      if (kind == Lw.LOAD) {
         var3.data = new int[4];
         int var14 = 2 + var4.method_43048(3);

         for (boolean var19 = true; var19; var19 = level(var3.data)) {
            for (int var24 = 0; var24 < 4; var24++) {
               var3.data[var24] = var14;
            }

            int var25 = 2 + var4.method_43048(4);

            for (int var26 = 0; var26 < var25; var26++) {
               int var9 = var4.method_43048(4);
               int var10 = (var9 + 4 - 1) % 4;
               if (var3.data[var9] > 0) {
                  var3.data[var9]--;
                  var3.data[var10]++;
               }
            }
         }
      }

      SESSIONS.put(player.method_5667(), var3);
      send(player, var3);
   }

   private static boolean allOn(int[] data) {
      for (int var1 = 0; var1 < 4; var1++) {
         if (data[var1] == 0) {
            return false;
         }
      }

      return true;
   }
}
