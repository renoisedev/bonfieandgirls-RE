package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1531;
import net.minecraft.class_2246;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.home.RoomStatus;

public final class BN {
   static final int MIN_SCORE = 3;

   public static RoomStatus guess(class_3218 world, BM room) {
      EnumMap var2 = new EnumMap<>(RoomStatus.class);
      class_2339 var3 = new class_2339();
      int var4 = 0;

      for (int var5 = room.min().method_10264(); var5 <= room.max().method_10264(); var5++) {
         for (int var6 = room.min().method_10260(); var6 <= room.max().method_10260(); var6++) {
            for (int var7 = room.min().method_10263(); var7 <= room.max().method_10263(); var7++) {
               if (room.covers(var7, var6)) {
                  if (++var4 > 40000) {
                     break;
                  }

                  var3.method_10103(var7, var5, var6);
                  add(var2, world.method_8320(var3));
               }
            }
         }
      }

      int var10 = world.method_8390(
            class_1531.class,
            new class_238(room.min(), room.max().method_10069(1, 1, 1)),
            stand -> room.covers(stand.method_24515().method_10263(), stand.method_24515().method_10260())
         )
         .size();
      if (var10 > 0) {
         bump(var2, RoomStatus.ARMORY, 6 * Math.min(3, var10));
      }

      RoomStatus var11 = RoomStatus.UNSET;
      int var12 = 2;

      for (Entry<RoomStatus, java.lang.Integer> var9 : (Iterable<Entry<RoomStatus, java.lang.Integer>>)(var2.entrySet())) {
         if ((Integer)var9.getValue() > var12) {
            var12 = (Integer)var9.getValue();
            var11 = (RoomStatus)var9.getKey();
         }
      }

      return var11;
   }

   BN() {
   }

   static void bump(Map<RoomStatus, Integer> score, RoomStatus status, int weight) {
      score.merge(status, weight, Integer::sum);
   }

   static void add(Map<RoomStatus, Integer> score, class_2680 state) {
      if (!state.method_26215()) {
         if (state.method_26164(class_3481.field_16443)) {
            bump(score, RoomStatus.BEDROOM, 8);
         }

         if (state.method_27852(class_2246.field_16334) || state.method_26164(class_3481.field_23799)) {
            bump(score, RoomStatus.KITCHEN, 6);
         }

         if (state.method_27852(class_2246.field_10593) || state.method_27852(class_2246.field_27097)) {
            bump(score, RoomStatus.KITCHEN, 1);
            bump(score, RoomStatus.BATHROOM, 3);
         }

         if (state.method_27852(class_2246.field_9980)) {
            bump(score, RoomStatus.WORKSHOP, 6);
         }

         if (state.method_27852(class_2246.field_16329)
            || state.method_27852(class_2246.field_16337)
            || state.method_27852(class_2246.field_16336)
            || state.method_27852(class_2246.field_16331)) {
            bump(score, RoomStatus.WORKSHOP, 3);
         }

         if (state.method_27852(class_2246.field_10083)) {
            bump(score, RoomStatus.WORKSHOP, 3);
         }

         if (state.method_27852(class_2246.field_10034)
            || state.method_27852(class_2246.field_10380)
            || state.method_27852(class_2246.field_16328)
            || state.method_26164(class_3481.field_21490)) {
            bump(score, RoomStatus.PANTRY, 2);
         }

         if (state.method_27852(class_2246.field_10181)) {
            bump(score, RoomStatus.SMELTERY, 3);
         }

         if (state.method_27852(class_2246.field_16333)) {
            bump(score, RoomStatus.SMELTERY, 6);
         }

         if (state.method_27852(class_2246.field_10362)
            || state.method_27852(class_2246.field_17563)
            || state.method_27852(class_2246.field_10359)
            || state.method_26164(class_3481.field_20341)) {
            bump(score, RoomStatus.FARM, 3);
         }

         if (state.method_27852(class_2246.field_10485)) {
            bump(score, RoomStatus.ENCHANTING, 8);
         }

         if (state.method_27852(class_2246.field_10504) || state.method_27852(class_2246.field_40276)) {
            bump(score, RoomStatus.LIBRARY, 2);
            bump(score, RoomStatus.ENCHANTING, 1);
         }

         if (state.method_27852(class_2246.field_16330)) {
            bump(score, RoomStatus.LIBRARY, 4);
         }

         if (state.method_27852(class_2246.field_10333)) {
            bump(score, RoomStatus.BREWERY, 8);
         }

         if (state.method_27852(class_2246.field_10205)) {
            bump(score, RoomStatus.THRONE, 2);
         }

         if (state.method_27852(class_2246.field_10327)) {
            bump(score, RoomStatus.THRONE, 4);
         }

         if (state.method_27852(class_2246.field_10382) || state.method_27852(class_2246.field_27097)) {
            bump(score, RoomStatus.BATHROOM, 2);
         }

         if (state.method_26164(class_3481.field_15479)) {
            bump(score, RoomStatus.LIVING, 2);
         }

         if (state.method_27852(class_2246.field_10495) || state.method_26164(class_3481.field_26983)) {
            bump(score, RoomStatus.LIVING, 1);
         }

         if (state.method_26164(class_3481.field_15486)) {
            bump(score, RoomStatus.ARMORY, 2);
            bump(score, RoomStatus.WORKSHOP, 2);
         }

         if (state.method_26164(class_3481.field_16584)) {
            bump(score, RoomStatus.GARAGE, 1);
         }

         if (state.method_26164(class_3481.field_20339) || state.method_26164(class_3481.field_15462) || state.method_26164(class_3481.field_15503)) {
            bump(score, RoomStatus.GARDEN, 2);
         }
      }
   }
}
