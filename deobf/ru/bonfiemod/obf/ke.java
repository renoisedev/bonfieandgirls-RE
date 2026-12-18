package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class ke extends iX {
   private static final Object[][] POWERS = uo.rows("tangle");

   public ke(int entityId) {
      super("bonfie.tangle.powers.title", speakerName(entityId), "bonfie.tangle.powers.sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(POWERS.length + 4, 252);

      for (Object[] var4 : POWERS) {
         String var5 = (String)var4[0];
         this.hintRow((String)var4[1], (String)var4[2], new class_1799((class_1792)var4[3]), b -> this.sendString(Ev.REQUEST_ACTION, var5));
      }

      this.hintRow("bonfie.tangle.powers.passive", "bonfie.tangle.powers.hint.passive", new class_1799(class_1802.field_8276), b -> {});
      this.hintRow("bonfie.tangle.powers.traits", "bonfie.tangle.powers.hint.traits", new class_1799(class_1802.field_8868), b -> {});
      this.hintRow("bonfie.tangle.powers.lookout", "bonfie.tangle.powers.hint.lookout", new class_1799(class_1802.field_8449), b -> {});
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
   }
}
