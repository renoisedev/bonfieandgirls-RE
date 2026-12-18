package ru.bonfiemod.obf;

// $VF: synthetic class
class uJ {
   static final int[] $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step;
   static final int[] $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase;
   static {
      $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step = new int[vI.values().length];
      try {
         $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step[vI.ARRIVED.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step[vI.FAILED.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step[vI.MOVING.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase = new int[uK.values().length];

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase[uK.SEARCH.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase[uK.APPROACH.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase[uK.CHOP.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase[uK.FELL.ordinal()] = 4;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$ChopTreesGoal$Phase[uK.LEAVES.ordinal()] = 5;
      } catch (NoSuchFieldError var1) {
      }
   }
}
