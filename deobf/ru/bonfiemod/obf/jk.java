package ru.bonfiemod.obf;

import java.util.UUID;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public class jk extends iX {
   private final UUID girlId;
   private final class_437 parent;
   private final String girlName;

   private void send(byte action) {
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10797(this.girlId);
      var2.writeByte(action);
      ClientPlayNetworking.send(Ev.REMOTE_ACTION, var2);
      this.method_25419();
   }

   protected void method_25426() {
      this.beginPanel(5, 248);
      this.row("bonfie.remote_action_screen.2", new class_1799(class_1802.field_8634), b -> this.send((byte)0));
      this.row("bonfie.remote_action_screen.3", new class_1799(class_1802.field_8719), b -> this.send((byte)1));
      this.row("bonfie.remote_action_screen.4", new class_1799(class_1802.field_8077), b -> this.send((byte)2));
      this.row(
         "bonfie.remote_action_screen.combat",
         new class_1799(class_1802.field_8371),
         b -> this.field_22787.method_1507(new jl(this.girlId, this.girlName, this))
      );
      this.row("bonfie.remote_action_screen.5", new class_1799(class_1802.field_8107), b -> this.field_22787.method_1507(this.parent));
   }

   public jk(UUID girlId, String girlName, class_437 parent) {
      super(
         class_2561.method_43469("bonfie.ui.remote_title", new Object[]{class_2561.method_43471(girlNamex)}),
         class_2561.method_43471(girlNamex),
         class_2561.method_43471("bonfie.remote_action_screen.1"),
         -1
      );
      this.parent = parentx;
      this.girlName = girlNamex;
      this.girlId = girlIdx;
   }
}
