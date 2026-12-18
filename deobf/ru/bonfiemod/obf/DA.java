package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3222;
import ru.bonfiemod.minigame.GameDifficulty;

public final class DA {
   public static Dz giveFor(int improvement, GameDifficulty difficulty, class_3222 player) {
      Dz var3 = rewardFor(improvement, difficulty);
      if (var3 == null) {
         return null;
      } else {
         class_1799 var4 = new class_1799(var3.item(), var3.count());
         if (!player.method_31548().method_7394(var4)) {
            player.method_7328(var4, false);
         }

         return var3;
      }
   }

   private DA() {
   }

   public static Dz rewardFor(int improvement, GameDifficulty difficulty) {
      int var2 = (difficulty == null ? GameDifficulty.NORMAL : difficulty).ordinal() + 1;
      if (improvement >= 6000) {
         return new Dz(class_1802.field_8477, var2);
      } else if (improvement >= 3000) {
         return new Dz(class_1802.field_8687, var2);
      } else if (improvement >= 1500) {
         return new Dz(class_1802.field_8695, var2);
      } else {
         return improvement >= 600 ? new Dz(class_1802.field_8620, var2 + 1) : null;
      }
   }
}
