package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_437;

public final class lQ extends iX {
   private final class_437 parent;

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   public lQ(int entityId, class_437 parent) {
      super("bonfie.romantic.title", speakerName(entityId), "bonfie.romantic.launch.subtitle", entityId);
      this.parent = parentx;
   }

   protected void method_25426() {
      this.beginPanel(3, 214);
      this.row("bonfie.romantic.launch.start", new class_1799(class_1802.field_17502), button -> {
         du.requestStart(this.entityId);
         if (this.field_22787 != null) {
            this.field_22787.method_1507(null);
         }
      });
      this.row("bonfie.romantic.launch.settings", new class_1799(class_1802.field_8857), button -> this.field_22787.method_1507(new lT(this.entityId, this)));
      this.row("bonfie.game.close", new class_1799(class_1802.field_8449), button -> this.method_25419());
   }
}
