package ru.bonfiemod.obf;

import ru.bonfiemod.entity.BonfieDigTask;

// $VF: synthetic class
class ve {
   static final int[] $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step;
   static final int[] $SwitchMap$ru$bonfiemod$entity$BonfieDigTask;
   static {
      $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step = new int[vI.values().length];
      try {
         $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step[vI.ARRIVED.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step[vI.FAILED.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$ai$GatherWork$Step[vI.MOVING.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      $SwitchMap$ru$bonfiemod$entity$BonfieDigTask = new int[BonfieDigTask.values().length];

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieDigTask[BonfieDigTask.SAND.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieDigTask[BonfieDigTask.GRAVEL.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieDigTask[BonfieDigTask.DIRT.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$entity$BonfieDigTask[BonfieDigTask.NONE.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
