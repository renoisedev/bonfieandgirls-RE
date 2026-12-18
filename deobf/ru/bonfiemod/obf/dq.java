package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

final class dq extends class_1101 {
   private final int track = cI.getRomanticMusicTrack();

   void finish() {
      this.method_24876();
   }

   public void method_16896() {
      if (dr.musicWanted() && this.track == cI.getRomanticMusicTrack()) {
         this.field_5442 = cI.getRomanticMusicVolume() / 100.0F;
      } else {
         this.method_24876();
      }
   }

   dq() {
      super(cI.musicTrackSound(cI.getRomanticMusicTrack()), class_3419.field_15247, class_1113.method_43221());
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_18936 = true;
      this.field_5440 = class_1114.field_5478;
      this.field_5442 = cI.getRomanticMusicVolume() / 100.0F;
   }
}
