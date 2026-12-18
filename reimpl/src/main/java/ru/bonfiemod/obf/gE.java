package ru.bonfiemod.obf;

import ru.bonfiemod.ai.AiProvider;

// $VF: synthetic class
class gE {
   static final int[] $SwitchMap$ru$bonfiemod$ai$AiProvider;
   static {
      $SwitchMap$ru$bonfiemod$ai$AiProvider = new int[AiProvider.values().length];
      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.OPENROUTER.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.GEMINI.ordinal()] = 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.GROQ.ordinal()] = 3;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.NVIDIA.ordinal()] = 4;
      } catch (NoSuchFieldError var6) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.HUGGINGFACE.ordinal()] = 5;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.AION.ordinal()] = 6;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.DEEPSEEK.ordinal()] = 7;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.OLLAMA.ordinal()] = 8;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$ru$bonfiemod$ai$AiProvider[AiProvider.CUSTOM_ENDPOINT.ordinal()] = 9;
      } catch (NoSuchFieldError var1) {
      }
   }
}
