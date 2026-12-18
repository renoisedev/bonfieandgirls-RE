package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class gu extends iX {
   public gu(int entityId) {
      super("bonfie.admin.cat.anim", speakerName(entityId), "bonfie.admin.cat.anim.sub", entityId);
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }

   protected void method_25426() {
      this.beginPanel(4, 260);
      this.row("bonfie.director.admin_row", new class_1799(class_1802.field_8674), b -> {
         if ((this.field_22787.field_1687 == null ? null : this.field_22787.field_1687.method_8469(this.entityId)) instanceof GirlEntity var3) {
            fh.open(var3);
         }
      });
      this.row("bonfie.admin_screen.10", new class_1799(class_1802.field_8694), b -> this.field_22787.method_1507(new gT(this.entityId)));
      this.row("bonfie.admin_screen.18", new class_1799(class_1802.field_8530), b -> this.field_22787.method_1507(new hn(this.entityId)));
      this.row("bonfie.admin_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gy(this.entityId)));
   }
}
