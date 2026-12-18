package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class gw extends iX {
   public gw(int entityId) {
      super("bonfie.admin.cat.scales", speakerName(entityId), "bonfie.admin.cat.scales.sub", entityId);
   }

   protected void method_25426() {
      boolean var1 = companionVariant(this.entityId) == CompanionVariant.VILMA;
      this.beginPanel(var1 ? 10 : 7, 260);
      if (var1) {
         this.row("bonfie.admin.springy.up", new class_1799(class_1802.field_8725), b -> this.sendString(Ev.REQUEST_ACTION, "vilma_admin_up"));
         this.row("bonfie.admin.springy.down", new class_1799(class_1802.field_8103), b -> this.sendString(Ev.REQUEST_ACTION, "vilma_admin_down"));
         this.row("bonfie.admin.springy.kill", new class_1799(class_1802.field_8475), b -> this.sendString(Ev.REQUEST_ACTION, "vilma_admin_kill"));
      }

      this.row("bonfie.admin_screen.3", new class_1799(class_1802.field_17525), b -> gy.send(this.entityId, (byte)0, (byte)0));
      this.row("bonfie.admin_screen.6", new class_1799(class_1802.field_17515), b -> gy.send(this.entityId, (byte)3, (byte)0));
      this.row("bonfie.admin_screen.4", new class_1799(class_1802.field_8880), b -> gy.send(this.entityId, (byte)1, (byte)0));
      this.row("bonfie.admin_screen.7", new class_1799(class_1802.field_8689), b -> gy.send(this.entityId, (byte)4, (byte)0));
      this.row("bonfie.admin_screen.5", new class_1799(class_1802.field_8288), b -> gy.send(this.entityId, (byte)2, (byte)0));
      this.row("bonfie.admin_screen.8", new class_1799(class_1802.field_8367), b -> gy.send(this.entityId, (byte)5, (byte)0));
      this.row("bonfie.admin_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gy(this.entityId)));
   }
}
