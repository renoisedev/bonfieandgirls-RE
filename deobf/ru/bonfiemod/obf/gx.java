package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class gx extends iX {
   public gx(int entityId) {
      super("bonfie.admin.cat.scenes", speakerName(entityId), "bonfie.admin.cat.scenes.sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(6, 260);
      this.row("bonfie.admin.birthday.title", new class_1799(class_1802.field_17534), b -> this.field_22787.method_1507(new gY(this.entityId)));
      this.row("bonfie.admin.survival.title", new class_1799(class_1802.field_8557), b -> this.field_22787.method_1507(new jQ(this.entityId)));
      this.row("bonfie.admin.effects.title", new class_1799(class_1802.field_8574), b -> this.field_22787.method_1507(new hI(this.entityId)));
      this.row("bonfie.novel.director", new class_1799(class_1802.field_8674), b -> this.field_22787.method_1507(new iI(this.entityId)));
      this.row("bonfie.admin_screen.12", new class_1799(class_1802.field_8207), b -> {
         gy.send(this.entityId, (byte)7, (byte)0);
         this.method_25419();
      });
      this.row("bonfie.admin_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gy(this.entityId)));
   }
}
