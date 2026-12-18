package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public class gv extends iX {
   public gv(int entityId) {
      super("bonfie.admin.cat.body", speakerName(entityId), "bonfie.admin.cat.body.sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(6, 260);
      this.row("bonfie.admin_screen.13", new class_1799(class_1802.field_8620), b -> gy.send(this.entityId, (byte)8, (byte)0));
      this.row("bonfie.admin_screen.14", new class_1799(class_1802.field_8773), b -> gy.send(this.entityId, (byte)9, (byte)0));
      this.row("bonfie.admin_screen.15", new class_1799(class_1802.field_8725), b -> gy.send(this.entityId, (byte)10, (byte)0));
      this.row("bonfie.admin_screen.16", new class_1799(class_1802.field_8793), b -> gy.send(this.entityId, (byte)11, (byte)0));
      this.row(
         class_2561.method_43471("bonfie.admin.no_discharge")
            .method_27693(": ")
            .method_10852(class_2561.method_43471(dd.isDrainFrozen() ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")),
         new class_1799(class_1802.field_27051),
         b -> gy.send(this.entityId, (byte)43, (byte)0)
      );
      this.row("bonfie.admin_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gy(this.entityId)));
   }
}
