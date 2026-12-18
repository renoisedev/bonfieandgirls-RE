package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class iC extends iX {
   private static final Object[][] BLESSINGS = uo.rows("nile");

   protected void method_25426() {
      this.beginPanel(BLESSINGS.length + 1, 248);

      for (Object[] var4 : BLESSINGS) {
         String var5 = (String)var4[0];
         this.hintRow((String)var4[1], (String)var4[2], new class_1799((class_1792)var4[3]), b -> this.sendString(Ev.REQUEST_ACTION, var5));
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
   }

   public iC(int entityId) {
      super("bonfie.nile.blessing.title", speakerName(entityId), "bonfie.nile.blessing.sub", entityId);
   }
}
