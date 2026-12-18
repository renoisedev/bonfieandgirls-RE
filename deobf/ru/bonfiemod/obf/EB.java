package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_243;
import net.minecraft.class_1352.class_4134;

public final class EB extends class_1352 {
   private int deadline;
   private static final int MAX_TICKS = 600;
   private final GirlEntity girl;
   private static final int EXTRA_TICKS = 60;
   private static final int TICKS_PER_BLOCK = 11;

   public boolean method_6264() {
      return this.girl.isReturningFromNovel() && this.girl.getNovelReturnTarget() != null;
   }

   public EB(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public void method_6268() {
      class_243 var1 = this.girl.getNovelReturnTarget();
      if (var1 != null) {
         double var2 = var1.field_1352 - this.girl.method_23317();
         double var4 = var1.field_1350 - this.girl.method_23321();
         if (var2 * var2 + var4 * var4 <= 0.48999999999999994) {
            this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
            this.girl.faceYawToward(this.girl.getNovelReturnYaw(), 8.0F);
            if (!this.girl.isSmoothTurnAligned(this.girl.getNovelReturnYaw(), 6.0F)) {
               this.deadline = Math.max(this.deadline, this.girl.field_6012 + 40);
            } else {
               this.girl.finishNovelReturn();
            }
         } else {
            if (this.girl.method_5942().method_6357() || this.girl.field_6012 % 10 == 0) {
               this.girl.method_5942().method_6337(var1.field_1352, var1.field_1351, var1.field_1350, 0.85);
            }
         }
      }
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6269() {
      class_243 var1 = this.girl.getNovelReturnTarget();
      double var2 = var1 == null ? 0.0 : Math.sqrt(var1.method_1025(this.girl.method_19538()));
      this.deadline = this.girl.field_6012 + Math.min(600, (int)(var2 * 11.0) + 60);
   }

   public boolean method_6266() {
      return this.method_6264() && this.girl.field_6012 < this.deadline;
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.girl.finishNovelReturn();
   }
}
