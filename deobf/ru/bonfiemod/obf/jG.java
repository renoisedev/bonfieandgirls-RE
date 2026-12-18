package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

final class jG extends iX {
   jG(int entityId) {
      super("bonfie.novel.tab", speakerName(entityId), "bonfie.special_games.game_sub", entityId);
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jH(this.entityId));
      }
   }

   protected void method_25426() {
      this.beginPanel(3, 224);
      this.row("bonfie.novel.start", new class_1799(class_1802.field_8674), b -> this.sendEmpty(Ev.START_NOVEL));
      this.row("bonfie.novel.settings", new class_1799(class_1802.field_8619), b -> this.field_22787.method_1507(new iQ(this.entityId)));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jH(this.entityId)));
   }
}
