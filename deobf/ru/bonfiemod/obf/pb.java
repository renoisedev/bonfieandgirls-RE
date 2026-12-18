package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_3414;
import net.minecraft.class_3419;

public class pb extends class_1101 {
   private final class_1297 girl;
   private static final float BASE_VOLUME = 1.0F;

   private static float volumeNow() {
      return 1.0F * (cI.getGirlMusicVolume() / 100.0F);
   }

   public pb(class_1297 girl, class_3414 sound) {
      super(sound, class_3419.field_15247, class_1113.method_43221());
      this.girl = girlx;
      this.field_5446 = false;
      this.field_5451 = 0;
      this.field_5439 = girlx.method_23317();
      this.field_5450 = girlx.method_23318();
      this.field_5449 = girlx.method_23321();
      this.field_5442 = volumeNow();
   }

   public void method_16896() {
      if (this.girl.method_31481()) {
         this.method_24876();
      } else {
         this.field_5439 = this.girl.method_23317();
         this.field_5450 = this.girl.method_23318();
         this.field_5449 = this.girl.method_23321();
         this.field_5442 = volumeNow();
      }
   }
}
