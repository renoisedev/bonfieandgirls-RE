package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.home.RoomStatus;

public final class BF {
   public static boolean removeKind(class_3222 player, int kindId) {
      MinecraftServer var2 = player.method_5682();
      if (var2 == null) {
         return false;
      } else {
         BL var3 = BL.get(var2);
         if (!var3.layoutOf(player).removeKind(kindId)) {
            return false;
         } else {
            var3.touch();
            return true;
         }
      }
   }

   public static void reset(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null) {
         BL var2 = BL.get(var1);
         var2.layoutOf(player).clear();
         BK.cancel(player);
         var2.touch();
      }
   }

   public static void applyStatus(class_3222 player, int[] roomIds, RoomStatus status) {
      MinecraftServer var3 = player.method_5682();
      if (var3 != null) {
         BL var4 = BL.get(var3);
         BI var5 = var4.layoutOf(player);

         for (int var9 : roomIds) {
            BM var10 = var5.room(var9);
            if (var10 != null) {
               var10.setStatus(status);
            }
         }

         var4.touch();
         if (status != RoomStatus.UNSET && roomIds.length > 0) {
            b.homeRoom(player);
         }
      }
   }

   public static void renameRoom(class_3222 player, int roomId, String name) {
      MinecraftServer var3 = player.method_5682();
      if (var3 != null) {
         BL var4 = BL.get(var3);
         BM var5 = var4.layoutOf(player).room(roomId);
         if (var5 != null) {
            var5.setName(name.length() > 48 ? name.substring(0, 48) : name);
            var4.touch();
         }
      }
   }

   public static void mergeRooms(class_3222 player, int firstId, int secondId) {
      MinecraftServer var3 = player.method_5682();
      if (var3 != null) {
         BL var4 = BL.get(var3);
         BI var5 = var4.layoutOf(player);
         BM var6 = var5.room(firstId);
         BM var7 = var5.room(secondId);
         if (var6 != null && var7 != null && var6 != var7) {
            class_2338 var8 = new class_2338(
               Math.min(var6.min().method_10263(), var7.min().method_10263()),
               Math.min(var6.min().method_10264(), var7.min().method_10264()),
               Math.min(var6.min().method_10260(), var7.min().method_10260())
            );
            class_2338 var9 = new class_2338(
               Math.max(var6.max().method_10263(), var7.max().method_10263()),
               Math.max(var6.max().method_10264(), var7.max().method_10264()),
               Math.max(var6.max().method_10260(), var7.max().method_10260())
            );
            int var10 = var9.method_10263() - var8.method_10263() + 1;
            int var11 = var9.method_10260() - var8.method_10260() + 1;
            byte[] var12 = new byte[(var10 * var11 + 7) / 8];
            int var13 = 0;

            for (int var14 = 0; var14 < var11; var14++) {
               for (int var15 = 0; var15 < var10; var15++) {
                  int var16 = var8.method_10263() + var15;
                  int var17 = var8.method_10260() + var14;
                  if (var6.covers(var16, var17) || var7.covers(var16, var17)) {
                     int var18 = var14 * var10 + var15;
                     var12[var18 >> 3] = (byte)(var12[var18 >> 3] | (byte)(1 << (var18 & 7)));
                     var13++;
                  }
               }
            }

            RoomStatus var19 = var6.status() != RoomStatus.UNSET ? var6.status() : var7.status();
            String var20 = !var6.name().isEmpty() ? var6.name() : var7.name();
            class_2338 var21 = var6.center();
            BM var22 = new BM(var6.id(), var20, var19, Math.min(var6.floor(), var7.floor()), var8, var9, var21, var12, Math.max(1, var13));
            List var23 = var5.rooms();
            var23.set(var23.indexOf(var6), var22);
            var23.remove(var7);
            var4.touch();
         }
      }
   }

   public static void confirmSelection(class_3222 player, GirlEntity girl, class_1799 stack) {
      if (In.isVirtual(player.method_37908())) {
         player.method_7353(class_2561.method_43471("bonfie.virtual.no_home_layout").method_27692(class_124.field_1054), false);
      } else {
         class_2338 var3 = BX.pos(stack, false);
         class_2338 var4 = BX.pos(stack, true);
         if (var3 != null && var4 != null) {
            String var5 = BX.problemWith(var3, var4);
            if (var5 != null) {
               int var9 = Math.abs(var3.method_10263() - var4.method_10263()) + 1;
               int var10 = Math.abs(var3.method_10260() - var4.method_10260()) + 1;
               player.method_7353(class_2561.method_43469(var5, new Object[]{var9, var10}).method_27692(class_124.field_1061), false);
            } else if (BK.isScanning(player)) {
               player.method_7353(class_2561.method_43471("bonfie.home.scan.busy").method_27692(class_124.field_1061), false);
            } else {
               MinecraftServer var6 = player.method_5682();
               if (var6 != null) {
                  class_2338 var7 = new class_2338(
                     Math.min(var3.method_10263(), var4.method_10263()),
                     Math.min(var3.method_10264(), var4.method_10264()),
                     Math.min(var3.method_10260(), var4.method_10260())
                  );
                  class_2338 var8 = new class_2338(
                     Math.max(var3.method_10263(), var4.method_10263()),
                     Math.max(var3.method_10264(), var4.method_10264()),
                     Math.max(var3.method_10260(), var4.method_10260())
                  );
                  if (BL.get(var6).overlapsOther(player.method_5667(), var7, var8)) {
                     player.method_7353(class_2561.method_43471("bonfie.home.selector.overlap").method_27692(class_124.field_1054), false);
                  }

                  girl.setHomePos(player.method_24515());
                  BK.start(player, var3, var4, girl.method_5628());
               }
            }
         } else {
            player.method_7353(class_2561.method_43471("bonfie.home.selector.need_both").method_27692(class_124.field_1061), false);
         }
      }
   }

   public static void renameHome(class_3222 player, String name) {
      MinecraftServer var2 = player.method_5682();
      if (var2 != null) {
         BL var3 = BL.get(var2);
         var3.layoutOf(player).setName(name.length() > 48 ? name.substring(0, 48) : name);
         var3.touch();
      }
   }

   public static void applyKind(class_3222 player, int[] roomIds, int kindId) {
      MinecraftServer var3 = player.method_5682();
      if (var3 != null) {
         BL var4 = BL.get(var3);
         BI var5 = var4.layoutOf(player);
         if (kindId <= 0 || var5.kind(kindId) != null) {
            for (int var9 : roomIds) {
               BM var10 = var5.room(var9);
               if (var10 != null) {
                  var10.setKindId(Math.max(0, kindId));
               }
            }

            var4.touch();
            if (kindId > 0 && roomIds.length > 0) {
               b.homeRoom(player);
            }
         }
      }
   }

   private BF() {
   }

   public static void removeRoom(class_3222 player, int roomId) {
      MinecraftServer var2 = player.method_5682();
      if (var2 != null) {
         BL var3 = BL.get(var2);
         var3.layoutOf(player).removeRoom(roomId);
         var3.touch();
      }
   }

   public static BO addKind(class_3222 player, String name, int color, boolean work, BonfieCareTask task) {
      MinecraftServer var5 = player.method_5682();
      if (var5 == null) {
         return null;
      } else {
         BL var6 = BL.get(var5);
         BO var7 = var6.layoutOf(player).addKind(name, color, work, task);
         if (var7 != null) {
            var6.touch();
         }

         return var7;
      }
   }

   public static int autoAssign(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null && player.method_37908() instanceof class_3218 var2) {
         BL var9 = BL.get(var1);
         BI var4 = var9.layoutOf(player);
         int var5 = 0;

         for (BM var7 : var4.rooms()) {
            if (var7.status() == RoomStatus.UNSET) {
               RoomStatus var8 = BN.guess(var2, var7);
               if (var8 != RoomStatus.UNSET) {
                  var7.setStatus(var8);
                  var5++;
               }
            }
         }

         if (var5 > 0) {
            var9.touch();
         }

         return var5;
      } else {
         return 0;
      }
   }
}
