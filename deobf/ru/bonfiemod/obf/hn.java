package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;

public final class hn extends iX {
   private tG snackKind() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2 ? tG.of(var2) : null;
   }

   private static class_1799 snackIcon(tG kind) {
      return switch (kind) {
         case BERRY -> new class_1799(class_1802.field_16998);
         case SALMON -> new class_1799(class_1802.field_8209);
         case PIZZA -> new class_1799(CF.PIZZA_SLICE);
         case WINE_GLASS, WINE_BOTTLE -> new class_1799(CH.CELESTIA_WINE_GLASS);
      };
   }

   public hn(int entityId) {
      super("bonfie.complex_anim_test.1", speakerName(entityId), "bonfie.complex_anim_test.2", entityId);
   }

   protected void method_25426() {
      tG var1 = this.snackKind();
      this.beginPanel(this.isBonfie() ? 8 : (var1 != null ? 6 : 5), 250);
      this.row("bonfie.complex_anim_test.3", new class_1799(class_1802.field_8530), button -> gy.send(this.entityId, (byte)21, (byte)0));
      this.row("bonfie.complex_anim_test.7", new class_1799(class_1802.field_19050), button -> gy.send(this.entityId, (byte)21, (byte)1));
      this.row("bonfie.complex_anim_test.4", new class_1799(class_1802.field_8077), button -> gy.send(this.entityId, (byte)22, (byte)0));
      this.row("bonfie.complex_anim_test.6", new class_1799(class_1802.field_17511), button -> this.sendString(Ev.TEST_ANIM, "join_greeting"));
      if (this.isBonfie()) {
         this.row("bonfie.complex_anim_test.8", new class_1799(class_1802.field_8073), button -> this.sendString(Ev.TEST_ANIM, "bunny_paws"));
         this.row("bonfie.complex_anim_test.9", new class_1799(class_1802.field_8179), button -> this.sendString(Ev.TEST_ANIM, "carrot_snack"));
         this.row("bonfie.complex_anim_test.10", new class_1799(class_1802.field_8071), button -> this.sendString(Ev.TEST_ANIM, "carrot_snack_gold"));
      }

      if (var1 != null) {
         this.row("bonfie.complex_anim_test.11", snackIcon(var1), button -> this.sendString(Ev.TEST_ANIM, "girl_snack"));
      }

      this.row("bonfie.complex_anim_test.5", new class_1799(class_1802.field_8449), button -> this.field_22787.method_1507(new gu(this.entityId)));
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }
}
