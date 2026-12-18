package ru.bonfiemod.obf;

import ru.bonfiemod.chatter.SpeechPriority;

// $VF: synthetic class
class cl {
   static final int[] $SwitchMap$ru$bonfiemod$chatter$SpeechPriority;
   static {
      $SwitchMap$ru$bonfiemod$chatter$SpeechPriority = new int[SpeechPriority.values().length];
      try {
         $SwitchMap$ru$bonfiemod$chatter$SpeechPriority[SpeechPriority.WORK.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$chatter$SpeechPriority[SpeechPriority.OBSERVE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
