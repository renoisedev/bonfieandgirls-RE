package ru.bonfiemod.obf;

import dev.kosmx.playerAnim.api.TransformType;

// $VF: synthetic class
class fF {
   static final int[] $SwitchMap$dev$kosmx$playerAnim$api$TransformType;
   static {
      $SwitchMap$dev$kosmx$playerAnim$api$TransformType = new int[TransformType.values().length];
      try {
         $SwitchMap$dev$kosmx$playerAnim$api$TransformType[TransformType.ROTATION.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$dev$kosmx$playerAnim$api$TransformType[TransformType.POSITION.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$dev$kosmx$playerAnim$api$TransformType[TransformType.BEND.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
