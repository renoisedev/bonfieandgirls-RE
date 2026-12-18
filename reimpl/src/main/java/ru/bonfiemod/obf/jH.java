package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class jH extends iX {
   protected void method_25426() {
      boolean var1 = this.isBonfie() || companionVariant(this.entityId) == CompanionVariant.ROXY;
      CompanionVariant var2 = companionVariant(this.entityId);
      boolean var3 = var2 == CompanionVariant.ARI || var2 == CompanionVariant.SIERA;
      boolean var4 = this.isBonfie() || var2 == CompanionVariant.FRENNI || var2 == CompanionVariant.CHIKU || var2 == CompanionVariant.FEXA;
      this.beginPanel(3 + (var1 ? 1 : 0) + (var4 ? 1 : 0) + (var3 ? 1 : 0), 224);
      if (var3) {
         this.row(
            var2 == CompanionVariant.ARI ? "bonfie.ari.special.tab" : "bonfie.siera.special.tab",
            new class_1799(var2 == CompanionVariant.ARI ? class_1802.field_16315 : class_1802.field_8255),
            button -> this.field_22787.method_1507(new gX(this.entityId, var2))
         );
      }

      if (var4) {
         this.hintRow("bonfie.special.concert", "bonfie.special.concert.desc", new class_1799(class_1802.field_27063), b -> this.sendEmpty(Ev.CONCERT_START));
      }

      if (var1) {
         this.row(class_2561.method_43471("bonfie.guitar.tab"), new class_1799(class_1802.field_8565), b -> this.field_22787.method_1507(new hX(this.entityId)));
      }

      this.row(class_2561.method_43471("bonfie.ddr.tab"), new class_1799(class_1802.field_8643), b -> this.field_22787.method_1507(new hx(this.entityId)));
      this.row("bonfie.novel.tab", new class_1799(class_1802.field_8674), b -> this.field_22787.method_1507(new jG(this.entityId)));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jI(this.entityId));
      }
   }

   public jH(int entityId) {
      super("bonfie.special_modes.title", speakerName(entityId), "bonfie.special_modes.subtitle", entityId);
   }
}
