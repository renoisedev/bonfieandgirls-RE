package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class gX extends iX {
   private final gW[] modes;

   protected void method_25426() {
      this.beginPanel(this.modes.length + 1, 256);

      for (gW var4 : this.modes) {
         this.hintRow(var4.label(), var4.hint(), new class_1799(var4.icon()), button -> this.sendString(Ev.REQUEST_ACTION, var4.action()));
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), button -> this.method_25419());
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jH(this.entityId));
      }
   }

   public gX(int entityId, CompanionVariant variant) {
      super(
         variant == CompanionVariant.ARI ? "bonfie.ari.special.title" : "bonfie.siera.special.title",
         speakerName(entityId),
         variant == CompanionVariant.ARI ? "bonfie.ari.special.subtitle" : "bonfie.siera.special.subtitle",
         entityId
      );
      this.modes = uo.entries(variant.getId())
         .stream()
         .map(entry -> new gW(entry.action(), entry.titleKey(), entry.hintKey(), entry.icon()))
         .toArray(gW[]::new);
   }
}
