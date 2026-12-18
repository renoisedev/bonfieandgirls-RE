package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class wA extends class_1352 {
   private final GirlEntity girl;
   private static final String CLIP = "pose";
   private int until;

   public void method_6269() {
      this.girl.clearPoseRequest();
      this.until = this.girl.field_6012 + GirlEntity.lengthOf("pose");
      this.girl.method_5942().method_6340();
      this.girl.requestActionForced("pose");
   }

   public boolean method_6264() {
      return this.girl.wantsPose() && this.girl.canTakeFloorGesture();
   }

   public wA(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public void method_6270() {
      this.until = 0;
   }

   public boolean method_6266() {
      return this.girl.method_5805() && this.girl.field_6012 < this.until;
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6268() {
      this.girl.method_5942().method_6340();
   }
}
