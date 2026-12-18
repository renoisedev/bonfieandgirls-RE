package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class hK extends iX {
   static final String[] GESTURES = new String[]{
      "common_cheek_squint",
      "common_squint_look",
      "common_eye_roll",
      "laugh",
      "cry",
      "wink",
      "blow_kiss",
      "air_kiss",
      "nod_smile",
      "think_pose",
      "head_tilt_left",
      "head_tilt_right",
      "shiver",
      "refuse"
   };
   public static final int HOLD_TICKS = 120;

   protected void method_25426() {
      this.beginPanel(3, 240);
      this.row("bonfie.emotion_test.faces", new class_1799(class_1802.field_8575), b -> this.field_22787.method_1507(new hJ(this.entityId)));
      this.row(
         "bonfie.emotion_test.gestures",
         new class_1799(class_1802.field_8694),
         b -> this.field_22787.method_1507(new gR(this.entityId, "bonfie.emotion_test.gestures", GESTURES, hK::new))
      );
      this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gT(this.entityId)));
   }

   public hK(int entityId) {
      super("bonfie.emotion_test.title", speakerName(entityId), "bonfie.emotion_test.hint", entityId);
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }
}
