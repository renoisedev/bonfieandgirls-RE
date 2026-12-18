package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieMode;

// $VF: synthetic class
class vt {
   static final int[] $SwitchMap$ru$bonfiemod$entity$BonfieMode;
   static final int[] $SwitchMap$ru$bonfiemod$entity$ai$FreeWill$Phase;
   static {
      $SwitchMap$ru$bonfiemod$entity$BonfieMode = new int[BonfieMode.values().length];
      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieMode[BonfieMode.GATHER.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieMode[BonfieMode.CARETAKER.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      $SwitchMap$ru$bonfiemod$entity$ai$FreeWill$Phase = new int[vu.values().length];

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$FreeWill$Phase[vu.READY.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$FreeWill$Phase[vu.BREAK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$FreeWill$Phase[vu.OFF.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
