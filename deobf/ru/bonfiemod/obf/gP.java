package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class gP extends iX {
   private final String girl;

   protected void method_25426() {
      if (this.girl == null) {
         this.beginPanel(zt.GIRLS.length + 1, 240);

         for (String var9 : zt.GIRLS) {
            this.row(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(var9),
               new class_1799(class_1802.field_8694),
               b -> this.field_22787.method_1507(new gP(this.entityId, var9))
            );
         }

         this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gT(this.entityId)));
      } else {
         String[] var1 = zt.actsOf(this.girl);
         this.beginPanel(var1.length + 1, 240);

         for (String var5 : var1) {
            this.row(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.sister_face.act.">(var5),
               new class_1799(class_1802.field_8537),
               b -> this.sendString(Ev.TEST_ANIM, this.girl + var5)
            );
         }

         this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gP(this.entityId)));
      }
   }

   private gP(int entityId, String girl) {
      super(
         "bonfie.anim_test_sister_face.title",
         girlx == null ? speakerName(entityId) : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(girlx),
         "bonfie.anim_test_sister_face.sub",
         entityId
      );
      this.girl = girlx;
   }

   public gP(int entityId) {
      this(entityId, null);
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }
}
