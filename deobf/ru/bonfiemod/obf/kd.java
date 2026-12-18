package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class kd extends iX {
   protected void method_25426() {
      this.beginPanel(6, 224);
      this.row("bonfie.menu_screen.3", new class_1799(class_1802.field_8674), b -> this.field_22787.method_1507(new hA(this.entityId)));
      this.row("bonfie.menu_screen.4", new class_1799(class_1802.field_8463), b -> this.field_22787.method_1507(new hZ(this.entityId)));
      this.row("bonfie.game.title", new class_1799(class_1802.field_8407), b -> this.field_22787.method_1507(new iu(this.entityId)));
      this.row("bonfie.ui.tab_music", new class_1799(class_1802.field_8565), b -> this.field_22787.method_1507(new iB(this.entityId)));
      this.row("bonfie.birthday.profile.open", new class_1799(class_1802.field_8448), b -> this.sendEmpty(Ev.REQUEST_BIRTHDAY_PROFILE));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
   }

   public kd(int entityId) {
      super("bonfie.ui.tab_talk", speakerName(entityId), "bonfie.ui.tab_talk_sub", entityId);
   }
}
