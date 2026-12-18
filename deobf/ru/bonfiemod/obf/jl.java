package ru.bonfiemod.obf;

import java.util.UUID;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public final class jl extends iX {
   private final UUID girlId;
   private final class_437 parent;
   private final String girlName;

   private void send(byte action) {
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10797(this.girlId);
      var2.writeByte(action);
      ClientPlayNetworking.send(Ev.REMOTE_ACTION, var2);
   }

   protected void method_25426() {
      this.beginPanel(8, 272);
      this.row(
         class_2561.method_43469("bonfie.ui.row_sniper", new Object[]{class_2561.method_43471("bonfie.remote.toggle")}),
         new class_1799(CH.SNIPER_MODULE),
         b -> this.send((byte)3)
      );
      this.row(
         class_2561.method_43469("bonfie.ui.row_ranged", new Object[]{class_2561.method_43471("bonfie.remote.toggle")}),
         new class_1799(class_1802.field_8639),
         b -> this.send((byte)4)
      );
      this.row(
         class_2561.method_43469("bonfie.ui.row_loot", new Object[]{class_2561.method_43471("bonfie.remote.toggle")}),
         new class_1799(class_1802.field_8239),
         b -> this.send((byte)5)
      );
      this.row("bonfie.follow_policy.1", new class_1799(class_1802.field_8539), b -> this.send((byte)6));
      this.row("bonfie.follow_policy.2", new class_1799(class_1802.field_8371), b -> this.send((byte)7));
      this.row("bonfie.follow_policy.3", new class_1799(class_1802.field_22022), b -> this.send((byte)8));
      this.row("bonfie.ui.row_missile_control", new class_1799(class_1802.field_8450), b -> this.send((byte)9));
      this.row("bonfie.remote.combat_back", new class_1799(class_1802.field_8107), b -> this.field_22787.method_1507(this.parent));
   }

   public jl(UUID girlId, String girlName, class_437 parent) {
      super(
         class_2561.method_43469("bonfie.remote.combat_title", new Object[]{class_2561.method_43471(girlNamex)}),
         class_2561.method_43471("bonfie.remote.combat_heading"),
         class_2561.method_43471("bonfie.remote.combat_hint"),
         -1
      );
      this.girlId = girlIdx;
      this.girlName = girlNamex;
      this.parent = parentx;
   }
}
