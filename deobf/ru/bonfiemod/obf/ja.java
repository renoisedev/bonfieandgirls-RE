package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

public class ja extends iX {
   private void sendCharge(boolean here) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      var2.writeBoolean(here);
      ClientPlayNetworking.send(Ev.SET_CHARGE, var2);
   }

   protected void method_25426() {
      boolean var1 = dd.isChargeSet();
      this.beginPanel(var1 ? 7 : 6, 240);
      this.row("bonfie.home.setup.open", new class_1799(class_1802.field_23256), b -> this.field_22787.method_1507(new ic(this.entityId)));
      this.row(
         class_2561.method_43469(
            "bonfie.ui.row_charge_point", new Object[]{class_2561.method_43471(var1 ? "bonfie.place_screen.charge_set" : "bonfie.place_screen.charge_none")}
         ),
         new class_1799(class_1802.field_8793),
         b -> this.sendCharge(true)
      );
      if (var1) {
         this.row("bonfie.place_screen.charge_clear", new class_1799(class_1802.field_8077), b -> this.sendCharge(false));
      }

      this.row("bonfie.place_screen.4", new class_1799(class_1802.field_8403), b -> this.field_22787.method_1507(new jA(this.entityId, (byte)0, this)));
      this.row("bonfie.place_screen.5", new class_1799(class_1802.field_8583), b -> this.field_22787.method_1507(new jA(this.entityId, (byte)1, this)));
      this.row("bonfie.menu_screen.12", new class_1799(class_1802.field_38747), b -> {
         this.sendEmpty(Ev.GO_HOME);
         this.method_25419();
      });
      this.row("bonfie.place_screen.6", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
   }

   public ja(int entityId) {
      super("bonfie.place_screen.1", speakerName(entityId), "bonfie.place_screen.2", entityId);
   }
}
