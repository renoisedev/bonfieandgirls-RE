package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieFollowPolicy;

// $VF: synthetic class
class hL {
   static final int[] $SwitchMap$ru$bonfiemod$entity$BonfieFollowPolicy;
   static {
      $SwitchMap$ru$bonfiemod$entity$BonfieFollowPolicy = new int[BonfieFollowPolicy.values().length];
      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieFollowPolicy[BonfieFollowPolicy.PASSIVE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieFollowPolicy[BonfieFollowPolicy.HOSTILE_ONLY.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieFollowPolicy[BonfieFollowPolicy.ALL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
