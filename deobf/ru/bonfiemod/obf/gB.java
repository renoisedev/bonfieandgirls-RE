package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public class gB extends iX {
   private final int count;
   private final class_437 parent;

   public gB(int entityId, class_437 parent, int count) {
      super("bonfie.ui.ai_fallback_title", speakerName(entityId), "bonfie.ui.ai_fallback_sub", entityId);
      this.parent = parentx;
      this.count = countx;
   }

   protected void method_25426() {
      this.beginPanel(4, 244);
      this.infoRow(class_2561.method_43469("bonfie.ui.ai_fallback_count", new Object[]{this.count, 4}), new class_1799(class_1802.field_23983));
      if (this.count < 4) {
         this.row(
            "bonfie.ui.ai_fallback_add",
            new class_1799(class_1802.field_27063),
            b -> this.field_22787.method_1507(new gN(this.entityId, this, (byte)5, "bonfie.ui.ai_fallback_add", "bonfie.ui.ai_fallback_hint", "", true))
         );
      } else {
         this.infoRow(class_2561.method_43471("bonfie.ui.ai_fallback_full"), new class_1799(class_1802.field_8077));
      }

      this.row("bonfie.ui.ai_fallback_clear", new class_1799(class_1802.field_8077), b -> gI.send(this.entityId, (byte)6, ""));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(this.parent));
   }
}
