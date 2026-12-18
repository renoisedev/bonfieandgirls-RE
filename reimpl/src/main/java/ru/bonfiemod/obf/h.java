package ru.bonfiemod.obf;

import ru.bonfiemod.ai.AiMusicCommand;

// $VF: synthetic class
class h {
   static final int[] $SwitchMap$ru$bonfiemod$ai$AiMusicCommand;
   static final int[] $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind;
   static {
      $SwitchMap$ru$bonfiemod$ai$AiMusicCommand = new int[AiMusicCommand.values().length];
      try {
         $SwitchMap$ru$bonfiemod$ai$AiMusicCommand[AiMusicCommand.NEXT.ordinal()] = 1;
      } catch (NoSuchFieldError var10) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiMusicCommand[AiMusicCommand.PREVIOUS.ordinal()] = 2;
      } catch (NoSuchFieldError var9) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiMusicCommand[AiMusicCommand.STOP.ordinal()] = 3;
      } catch (NoSuchFieldError var8) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiMusicCommand[AiMusicCommand.PLAY.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind = new int[R.values().length];

      try {
         $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind[R.TRIGGER_INTERACTION.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind[R.SET_TASK.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind[R.CHANGE_TASK_DIRECTION.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind[R.PLAY_GAME.ordinal()] = 4;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind[R.CONTROL_MUSIC.ordinal()] = 5;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiReply$AiAction$Kind[R.ATTACK_TARGET.ordinal()] = 6;
      } catch (NoSuchFieldError var1) {
      }
   }
}
