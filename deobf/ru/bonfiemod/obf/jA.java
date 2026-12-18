package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public class jA extends iX {
   private final byte kind;
   private static final int[] SAWMILL_RADII = new int[]{30, 60, 120, 300};
   private static final int[] MINE_RADII = new int[]{100, 200, 300, 500};
   private final class_437 parent;

   private void send(int radiusIndex) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      var2.writeByte(this.kind);
      var2.writeByte(radiusIndex);
      ClientPlayNetworking.send(Ev.SET_WORK_SITE, var2);
   }

   protected void method_25426() {
      int[] var1 = this.kind == 1 ? SAWMILL_RADII : MINE_RADII;
      this.beginPanel(var1.length + 1, 240);

      for (int var2 = 0; var2 < var1.length; var2++) {
         int var3 = var2;
         this.row(
            class_2561.method_43469("bonfie.ui.row_site_radius", new Object[]{var1[var2]}),
            new class_1799(this.kind == 1 ? class_1802.field_17535 : class_1802.field_33400),
            b -> {
               this.send(var3);
               this.field_22787.method_1507(this.parent);
            }
         );
      }

      this.row("bonfie.place_screen.10", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(this.parent));
   }

   public jA(int entityId, byte kind, class_437 parent) {
      super(kindx == 1 ? "bonfie.place_screen.8" : "bonfie.place_screen.7", speakerName(entityId), "bonfie.place_screen.9", entityId);
      this.kind = kindx;
      this.parent = parentx;
   }
}
