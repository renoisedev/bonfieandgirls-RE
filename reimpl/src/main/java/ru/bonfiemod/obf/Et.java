package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

class Et implements ExtendedScreenHandlerFactory {
   public final GirlEntity val$girl;
   public void writeScreenOpeningData(class_3222 ignored, class_2540 out) {
      out.writeInt(this.val$girl.method_5628());
   }

   Et(GirlEntity var1) {
      this.val$girl = var1;
   }

   public class_2561 method_5476() {
      return class_2561.method_43469("bonfie.modules.title", new Object[]{this.val$girl.girlDisplayName()});
   }

   public class_1703 createMenu(int syncId, class_1661 inventory, class_1657 ignored) {
      return new He(syncId, inventory, this.val$girl);
   }
}
