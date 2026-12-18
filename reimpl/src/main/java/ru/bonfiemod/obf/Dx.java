package ru.bonfiemod.obf;

import net.minecraft.class_3222;
import ru.bonfiemod.minigame.StakeItem;

public class Dx {
   public final StakeItem item;
   public final int amount;
   public final int winnings;
   public Dx(StakeItem item, int amount, int winnings) { this.item = item; this.amount = amount; this.winnings = winnings; }
   public StakeItem item() { return this.item; }
   public int amount() { return this.amount; }
   public int winnings() { return this.winnings; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Dx)) return false; Dx o = (Dx) other; return java.util.Objects.equals(item, o.item) && amount == o.amount && winnings == o.winnings; }
   @Override public int hashCode() { return java.util.Objects.hash(item, amount, winnings); }
   @Override public String toString() { return "Dx[" + "item=" + item + ", " + "amount=" + amount + ", " + "winnings=" + winnings + "]"; }

   public int payout(int outcome) {
      return outcome == 1 ? this.winnings : 0;
   }

   public boolean covered(class_3222 player) {
      return DB.count(player, this.item) >= this.amount;
   }
}
