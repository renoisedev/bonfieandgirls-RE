package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class kt extends iX {
   protected void method_25426() {
      this.beginPanel(2, 224);
      this.row("bonfie.modules.open", new class_1799(CH.SNIPER_MODULE), b -> this.sendEmpty(Ev.OPEN_MODULES));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
   }

   public kt(int entityId) {
      super("bonfie.upgrades.title", speakerName(entityId), "bonfie.upgrades.subtitle", entityId);
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jI(this.entityId));
      }
   }
}
