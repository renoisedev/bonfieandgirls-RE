package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class uQ extends class_1352 {
   private final GirlEntity girl;

   public boolean method_6266() {
      return this.girl.isComplexAnimationPlaying();
   }

   public uQ(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public void method_6268() {
      this.girl.method_5942().method_6340();
      this.girl.enforceComplexAnimationStillness();
      this.girl.method_18800(0.0, this.girl.method_18798().field_1351, 0.0);
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6269() {
      this.girl.method_5942().method_6340();
      this.girl.enforceComplexAnimationStillness();
   }

   public boolean method_6264() {
      return this.girl.isComplexAnimationPlaying();
   }
}
