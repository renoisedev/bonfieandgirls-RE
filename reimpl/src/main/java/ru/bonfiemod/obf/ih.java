package ru.bonfiemod.obf;

import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public class ih extends iX {
   protected void method_25426() {
      boolean var1 = SceneRequestScreen.hasScenes(this.field_22787, this.entityId);
      this.beginPanel(var1 ? 6 : 5, 214);
      this.row(
         class_2561.method_43471("bonfie.romantic.entry").method_27692(class_124.field_1061),
         class_1799.field_8037,
         b -> this.field_22787.method_1507(new lQ(this.entityId, this))
      );
      this.row("bonfie.menu_screen.5", new class_1799(class_1802.field_8880), b -> this.field_22787.method_1507(new iZ(this.entityId)));
      this.row("bonfie.interaction.requests", new class_1799(class_1802.field_42716), b -> this.field_22787.method_1507(new jo(this.entityId)));
      if (var1) {
         this.row("bonfie.hot_scenes.title", new class_1799(class_1802.field_8417), b -> this.field_22787.method_1507(new SceneRequestScreen(this.entityId)));
      }

      this.row("bonfie.actions.title", new class_1799(class_1802.field_8719), b -> this.field_22787.method_1507(new gq(this.entityId)));
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
   }

   public ih(int entityId) {
      super("bonfie.interaction.title", speakerName(entityId), "bonfie.interaction.sub", entityId);
   }
}
