package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import ru.bonfiemod.chatter.SpeechPriority;

final class cn {
   final String tag;
   final boolean forceVoice;
   final GirlEntity girl;
   final long expiresAt;
   final SpeechPriority priority;
   final class_2561 text;

   cn(GirlEntity girl, class_2561 text, SpeechPriority priority, String tag, long expiresAt, boolean forceVoice) {
      this.girl = girl;
      this.text = text;
      this.priority = priority;
      this.tag = tag;
      this.expiresAt = expiresAt;
      this.forceVoice = forceVoice;
   }
}
