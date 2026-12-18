package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.face.FaceEmotion;

final class hJ extends iX {
   protected void method_25426() {
      FaceEmotion[] var1 = FaceEmotion.values();
      this.beginPanel(var1.length, 220);

      for (FaceEmotion var5 : var1) {
         if (var5 != FaceEmotion.BLUSH) {
            this.row(
               fp.emotionLabel(var5.name()),
               new class_1799(class_1802.field_8575),
               b -> this.sendString(Ev.TEST_ANIM, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","emotion:">(var5.name()))
            );
         }
      }

      this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new hK(this.entityId)));
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }

   hJ(int entityId) {
      super("bonfie.emotion_test.faces", speakerName(entityId), "bonfie.emotion_test.faces_hint", entityId);
   }
}
