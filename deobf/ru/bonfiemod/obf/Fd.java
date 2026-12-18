package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_1352.class_4134;

public final class Fd extends class_1352 {
   private static final double SPEED = 0.7;
   private final GirlEntity girl;
   private boolean asked;
   private int repath;

   public Fd(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public boolean method_6264() {
      return Fb.active(this.girl);
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }

   public void method_6268() {
      class_1657 var1 = this.girl.method_37908().method_8469(this.girl.getPattyPlayer()) instanceof class_1657 var2 ? var2 : null;
      if (var1 != null) {
         if (Fb.phase(this.girl) != 1) {
            this.girl.method_5942().method_6340();
            this.girl.method_5988().method_6230(var1.method_23317(), var1.method_23320(), var1.method_23321(), 20.0F, 40.0F);
         } else {
            class_243 var5 = this.girl.getPattyAnchor();
            double var6 = Math.hypot(this.girl.method_23317() - var5.field_1352, this.girl.method_23321() - var5.field_1350);
            if (!(var6 < 1.2) && (!(var6 < 4.0) || !this.asked || !this.girl.method_5942().method_6357())) {
               if (--this.repath <= 0) {
                  this.repath = 10;
                  this.asked = true;
                  this.girl.method_5942().method_6337(var5.field_1352, var5.field_1351, var5.field_1350, 0.7);
               }
            } else {
               this.girl.method_5942().method_6340();
               this.girl.method_5962().method_6239(var5.field_1352, var5.field_1351, var5.field_1350, 0.45);
            }

            this.girl.method_5988().method_6226(var1, 30.0F, 30.0F);
         }
      }
   }

   public void method_6269() {
      this.repath = 0;
      this.asked = false;
   }
}
