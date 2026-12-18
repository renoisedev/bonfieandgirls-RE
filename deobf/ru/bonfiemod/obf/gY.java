package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class gY extends iX {
   protected void method_25426() {
      this.beginPanel(8, 260);
      this.row("bonfie.admin.birthday.simulate_girl", new class_1799(class_1802.field_17534), b -> gy.send(this.entityId, (byte)23, (byte)0));
      this.row("bonfie.admin.birthday.simulate_player", new class_1799(class_1802.field_8639), b -> gy.send(this.entityId, (byte)24, (byte)0));
      this.row("bonfie.admin.birthday.festivity_up", new class_1799(class_1802.field_8601), b -> gy.send(this.entityId, (byte)27, (byte)0));
      this.row("bonfie.admin.birthday.festivity_down", new class_1799(class_1802.field_8054), b -> gy.send(this.entityId, (byte)28, (byte)0));
      this.row("bonfie.admin.birthday.finish", new class_1799(class_1802.field_8557), b -> gy.send(this.entityId, (byte)29, (byte)0));
      this.row("bonfie.admin.birthday.hat", new class_1799(class_1802.field_8267), b -> gy.send(this.entityId, (byte)30, (byte)0));
      this.row("bonfie.admin.birthday.unlock_profile", new class_1799(class_1802.field_8366), b -> gy.send(this.entityId, (byte)25, (byte)0));
      this.row("bonfie.admin.birthday.reset_girls", new class_1799(class_1802.field_8077), b -> gy.send(this.entityId, (byte)26, (byte)0));
      this.row("bonfie.admin.birthday.back", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gx(this.entityId)));
   }

   public gY(int entityId) {
      super("bonfie.admin.birthday.title", speakerName(entityId), "bonfie.admin.birthday.subtitle", entityId);
   }
}
