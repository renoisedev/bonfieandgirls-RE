package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class jJ extends iX {
   protected void method_25426() {
      this.beginPanel(4, 250);
      this.row("bonfie.admin.effects.springy.madness", new class_1799(class_1802.field_8725), b -> gy.send(this.entityId, (byte)47, (byte)0));
      this.row("bonfie.admin.effects.springy.devastation", new class_1799(class_1802.field_8606), b -> gy.send(this.entityId, (byte)47, (byte)1));
      this.row("bonfie.admin.effects.springy.stupor", new class_1799(class_1802.field_8634), b -> gy.send(this.entityId, (byte)47, (byte)2));
      this.row("bonfie.admin.birthday.back", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new hI(this.entityId)));
   }

   public jJ(int entityId) {
      super("bonfie.admin.effects.springy", speakerName(entityId), "bonfie.admin.effects.subtitle", entityId);
   }
}
