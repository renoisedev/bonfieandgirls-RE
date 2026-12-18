package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

class Eq implements ExtendedScreenHandlerFactory {
   public final GirlEntity val$bonfie;
   public class_1703 createMenu(int syncId, class_1661 inventory, class_1657 ignored) {
      return new Hc(syncId, inventory, this.val$bonfie);
   }

   public class_2561 method_5476() {
      return class_2561.method_43469("bonfie.ui.inventory_of", new Object[]{this.val$bonfie.girlDisplayName()});
   }

   public void writeScreenOpeningData(class_3222 ignored, class_2540 out) {
      out.writeInt(this.val$bonfie.method_5628());
      out.writeByte(this.val$bonfie.getBonfieInventory().method_5439() / 9);
      out.writeByte(this.val$bonfie.getBonfieInventory().sideSlots());
   }

   Eq(GirlEntity var1) {
      this.val$bonfie = var1;
   }
}
