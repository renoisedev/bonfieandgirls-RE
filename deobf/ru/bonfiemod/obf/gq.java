package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class gq extends iX {
   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   public gq(int entityId) {
      super("bonfie.actions.title", speakerName(entityId), "bonfie.hand_hold.hint", entityId);
   }

   @Override
   protected int trackedSignature() {
      GirlEntity var1 = this.girl();
      return var1 == null ? -1 : (var1.getHandHolderId() + 1) * 2 + (var1.isBellyLying() ? 1 : 0);
   }

   protected void method_25426() {
      GirlEntity var1 = this.girl();
      boolean var2 = Gn.available(var1, Ge.FEET);
      boolean var3 = Gn.available(var1, Ge.SIDE_KISS);
      this.beginPanel(6 + (var2 ? 1 : 0) + (var3 ? 1 : 0), 224);
      if (var2) {
         this.row("bonfie.authored_rest.start.feet", new class_1799(class_1802.field_19044), b -> {
            this.sendByte(Gn.START, Ge.FEET.code);
            this.method_25419();
         });
      }

      if (var3) {
         this.row("bonfie.authored_rest.start.side_kiss", new class_1799(class_1802.field_17502), b -> {
            this.sendByte(Gn.START, Ge.SIDE_KISS.code);
            this.method_25419();
         });
      }

      boolean var4 = var1 != null && var1.getHandHolderId() >= 0;
      this.row(var4 ? "bonfie.hand_hold.release" : "bonfie.hand_hold.walk", new class_1799(class_1802.field_8719), b -> {
         this.sendEmpty(Ev.TOGGLE_HAND_HOLD);
         if (!var4) {
            this.method_25419();
         }
      });
      this.row("bonfie.request.lap_rest", new class_1799(class_1802.field_19044), b -> {
         this.sendEmpty(Ev.START_LAP_REST);
         this.method_25419();
      });
      this.row("bonfie.request.sit_together", new class_1799(class_1802.field_19050), b -> this.field_22787.method_1507(new jz(this.entityId)));
      this.row("bonfie.request.thighs", new class_1799(class_1802.field_8417), b -> this.field_22787.method_1507(new ki(this.entityId)));
      boolean var5 = var1 != null && var1.isBellyLying();
      this.row(
         var5 ? "bonfie.request.belly_rise" : "bonfie.request.lie_belly",
         new class_1799(class_1802.field_8789),
         b -> this.sendString(Ev.REQUEST_ACTION, "lie_belly")
      );
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ih(this.entityId)));
   }
}
