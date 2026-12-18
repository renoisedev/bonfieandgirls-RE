package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public class uD extends class_1352 {
   private final GirlEntity bonfie;

   public boolean method_6266() {
      return this.bonfie.isLyingInBed();
   }

   public void method_6269() {
      this.bonfie.enforceLyingStillness();
   }

   public void method_6268() {
      this.bonfie.enforceLyingStillness();
   }

   public boolean method_6264() {
      return this.bonfie.isLyingInBed();
   }

   public uD(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407, class_4134.field_18408));
   }
}
