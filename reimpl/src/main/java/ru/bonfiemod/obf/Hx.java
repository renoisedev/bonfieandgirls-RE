package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

class Hx implements ExtendedScreenHandlerFactory {
   public final class_3222 player;
   public Hx(class_3222 player) { this.player = player; }
   public class_3222 player() { return this.player; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Hx)) return false; Hx o = (Hx) other; return java.util.Objects.equals(player, o.player); }
   @Override public int hashCode() { return java.util.Objects.hash(player); }
   @Override public String toString() { return "Hx[" + "player=" + player + "]"; }

   public class_1703 createMenu(int syncId, class_1661 inventory, class_1657 owner) {
      return new GY(syncId, inventory, new Hv(this.player));
   }

   public void writeScreenOpeningData(class_3222 target, class_2540 buf) {
   }

   public class_2561 method_5476() {
      return class_2561.method_43471("bonfie.accessories.title");
   }
}
