package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class hI extends iX {
   protected void method_25426() {
      this.beginPanel(10, 250);
      this.row("bonfie.admin.effects.intervention", new class_1799(class_1802.field_8523), b -> gy.send(this.entityId, (byte)31, (byte)0));
      this.row("bonfie.admin.effects.happiness", new class_1799(class_1802.field_17525), b -> gy.send(this.entityId, (byte)32, (byte)0));
      this.row("bonfie.admin.effects.enchanted", new class_1799(class_1802.field_8330), b -> gy.send(this.entityId, (byte)33, (byte)0));
      this.row("bonfie.admin.effects.hacked", new class_1799(class_1802.field_8791), b -> {
         gy.send(this.entityId, (byte)34, (byte)0);
         this.method_25419();
      });
      this.row("bonfie.admin.effects.relaxed", new class_1799(class_1802.field_8705), b -> gy.send(this.entityId, (byte)44, (byte)0));
      this.row("bonfie.admin.effects.soul_peace", new class_1799(class_1802.field_8207), b -> gy.send(this.entityId, (byte)45, (byte)0));
      this.row("bonfie.admin.effects.hearth_keeper", new class_1799(class_1802.field_17346), b -> gy.send(this.entityId, (byte)46, (byte)0));
      this.row("bonfie.admin.effects.fame", new class_1799(class_1802.field_8687), b -> gy.send(this.entityId, (byte)35, (byte)0));
      this.row("bonfie.admin.effects.springy", new class_1799(class_1802.field_8399), b -> this.field_22787.method_1507(new jJ(this.entityId)));
      this.row("bonfie.admin.birthday.back", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gy(this.entityId)));
   }

   public hI(int entityId) {
      super("bonfie.admin.effects.title", speakerName(entityId), "bonfie.admin.effects.subtitle", entityId);
   }
}
