package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;

public final class uM extends class_1352 {
   private int repath;
   private final xY girl;

   public uM(xY girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405));
   }

   public void method_6269() {
      this.repath = 0;
      this.girl.method_5942().method_6340();
   }

   public void method_6268() {
      class_2338 var1 = xU.hideRunSpot(this.girl);
      if (var1 == null) {
         this.girl.method_5942().method_6340();
      } else if (--this.repath <= 0) {
         this.repath = 10;
         if (this.girl.method_5649(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5) > 1.5 && this.girl.method_5942().method_6357()) {
            this.girl.method_5942().method_6337(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, 1.2);
         }
      }
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public boolean method_6264() {
      return xU.holdsMovement(this.girl);
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }
}
