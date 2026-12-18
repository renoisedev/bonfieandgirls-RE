package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2338;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class gp extends class_437 {
   private int left;
   private int top;
   private final boolean up;
   private final class_2338 source;
   private int panelHeight;
   private final int current;

   private static class_2561 floorName(int floor) {
      return floor == 5
         ? class_2561.method_43471("bonfie.body.teleporter.rest")
         : class_2561.method_43469("bonfie.body.teleporter.floor", new Object[]{floor + 1});
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 - this.left;
      context.method_25296(this.left, this.top, var5, this.top + this.panelHeight, -233168854, -234221544);
      context.method_25294(this.left, this.top, var5, this.top + 1, -10298881);
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, this.top + 13, -1377281);
      context.method_27534(
         this.field_22793,
         class_2561.method_43469("bonfie.body.teleporter.current", new Object[]{floorName(this.current)}),
         this.field_22789 / 2,
         this.top + 27,
         -7947833
      );
      super.method_25394(context, mouseX, mouseY, delta);
   }

   public gp(class_2338 source, int current, boolean up) {
      super(class_2561.method_43471(upx ? "bonfie.body.teleporter.title_up" : "bonfie.body.teleporter.title_down"));
      this.source = sourcex;
      this.current = currentx;
      this.up = upx;
   }

   protected void method_25426() {
      int var1 = this.up ? Lj.FLOOR_LEVELS.length - this.current - 1 : this.current;
      int var2 = Math.min(260, this.field_22789 - 24);
      this.panelHeight = 54 + var1 * 25 + 30;
      this.left = (this.field_22789 - var2) / 2;
      this.top = (this.field_22790 - this.panelHeight) / 2;
      int var3 = 0;

      for (int var4 = 0; var4 < Lj.FLOOR_LEVELS.length; var4++) {
         if ((!this.up || var4 > this.current) && (this.up || var4 < this.current)) {
            int var5 = var4;
            this.method_37063(lC.of(floorName(var4), button -> this.choose(var5)).dimensions(this.left + 14, this.top + 39 + var3 * 25, var2 - 28, 20).build());
            var3++;
         }
      }

      this.method_37063(
         lC.of(class_2561.method_43471("gui.cancel"), button -> this.method_25419())
            .dimensions(this.left + 14, this.top + this.panelHeight - 25, var2 - 28, 20)
            .build()
      );
   }

   private void choose(int floor) {
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10807(this.source);
      var2.writeByte(floor);
      ClientPlayNetworking.send(Ep.TELEPORT_ACTION, var2);
      this.method_25419();
   }
}
