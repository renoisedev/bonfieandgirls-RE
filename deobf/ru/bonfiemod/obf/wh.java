package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1352.class_4134;

public class wh extends class_1352 {
   private final GirlEntity bonfie;

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6269() {
      this.bonfie.method_5942().method_6340();
   }

   public void method_6268() {
      this.bonfie.method_5942().method_6340();
      if (!this.bonfie.isDirectTouched()) {
         class_1657 var1 = this.bonfie.getMenuFocusPlayer();
         if (var1 != null) {
            this.bonfie.method_5988().method_6230(var1.method_23317(), var1.method_23320(), var1.method_23321(), 30.0F, 30.0F);
         }
      }
   }

   public wh(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public boolean method_6264() {
      return this.bonfie.isMenuFocused() && this.bonfie.getMenuFocusPlayer() != null;
   }

   public boolean method_38846() {
      return true;
   }
}
