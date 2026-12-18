package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;

public class gy extends iX {
   static void send(int entityId, byte action, byte param) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(entityId);
      var3.writeByte(action);
      var3.writeByte(param);
      ClientPlayNetworking.send(Ev.ADMIN_ACTION, var3);
   }

   public gy(int entityId) {
      super("bonfie.admin_screen.1", speakerName(entityId), "bonfie.admin_screen.2", entityId);
   }

   protected void method_25426() {
      this.beginPanel(7, 250);
      this.row("bonfie.admin.cat.scales", new class_1799(class_1802.field_8880), b -> this.field_22787.method_1507(new gw(this.entityId)));
      this.row("bonfie.admin.cat.body", new class_1799(class_1802.field_8793), b -> this.field_22787.method_1507(new gv(this.entityId)));
      this.row("bonfie.admin.cat.anim", new class_1799(class_1802.field_8694), b -> this.field_22787.method_1507(new gu(this.entityId)));
      this.row("bonfie.admin.cat.scenes", new class_1799(class_1802.field_17534), b -> this.field_22787.method_1507(new gx(this.entityId)));
      this.row("bonfie.admin.super.title", new class_1799(class_1802.field_8463), b -> this.field_22787.method_1507(new jN(this.entityId)));
      this.row("bonfie.admin_screen.9", new class_1799(class_1802.field_8529), b -> {
         this.send((byte)6);
         this.method_25419();
      });
      this.row("bonfie.admin_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ju(this.entityId)));
   }

   private void send(byte action) {
      this.send(action, (byte)0);
   }

   private void send(byte action, byte param) {
      send(this.entityId, action, param);
   }
}
