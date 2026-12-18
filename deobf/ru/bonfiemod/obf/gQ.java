package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class gQ extends iX {
   private static String[] prefixed(String prefix, String[] names) {
      String[] var2 = new String[names.length];

      for (int var3 = 0; var3 < names.length; var3++) {
         var2[var3] = prefix + names[var3];
      }

      return var2;
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }

   protected void method_25426() {
      this.beginPanel(4, 240);
      this.row(
         "bonfie.anim_test_tangle.gestures",
         new class_1799(class_1802.field_8694),
         b -> this.field_22787.method_1507(new gR(this.entityId, "entity.bonfie.tangle", tA.personal("tangle"), gQ::new))
      );
      this.row(
         "bonfie.anim_test_tangle.arm",
         new class_1799(class_1802.field_8276),
         b -> this.field_22787.method_1507(new gR(this.entityId, "bonfie.anim_test_tangle.arm", prefixed("arm_", zI.ARM), gQ::new))
      );
      this.row(
         "bonfie.anim_test_tangle.doll",
         new class_1799(class_1802.field_19050),
         b -> this.field_22787.method_1507(new gR(this.entityId, "bonfie.anim_test_tangle.doll", prefixed("doll_", zI.DOLL), gQ::new))
      );
      this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gO(this.entityId, "")));
   }

   public gQ(int entityId) {
      super("bonfie.anim_test_tangle.title", "entity.bonfie.tangle", "bonfie.anim_test_tangle.hint", entityId);
   }
}
