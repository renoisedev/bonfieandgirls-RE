package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieMode;

// $VF: synthetic class
class wo {
   static final int[] $SwitchMap$ru$bonfiemod$entity$ai$NightSleep$Phase;
   static final int[] $SwitchMap$ru$bonfiemod$entity$BonfieMode;
   static {
      $SwitchMap$ru$bonfiemod$entity$BonfieMode = new int[BonfieMode.values().length];
      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieMode[BonfieMode.GATHER.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieMode[BonfieMode.CARETAKER.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieMode[BonfieMode.WANDER.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieMode[BonfieMode.REST.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      $SwitchMap$ru$bonfiemod$entity$ai$NightSleep$Phase = new int[wp.values().length];

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$NightSleep$Phase[wp.AWAKE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$NightSleep$Phase[wp.GOING_HOME.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$NightSleep$Phase[wp.ASLEEP.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
