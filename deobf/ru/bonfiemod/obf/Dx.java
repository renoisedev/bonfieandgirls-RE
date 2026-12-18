package ru.bonfiemod.obf;

import net.minecraft.class_3222;
import ru.bonfiemod.minigame.StakeItem;

public record Dx(StakeItem item, int amount, int winnings) {
   public int payout(int outcome) {
      return outcome == 1 ? this.winnings : 0;
   }

   public boolean covered(class_3222 player) {
      return DB.count(player, this.item) >= this.amount;
   }
}
