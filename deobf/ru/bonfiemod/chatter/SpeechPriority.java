package ru.bonfiemod.chatter;

public enum SpeechPriority {
   AMBIENT,
   OBSERVE,
   WORK,
   REACTION,
   RESPONSE,
   URGENT;

   public boolean isUnsolicited() {
      return this.ordinal() < RESPONSE.ordinal();
   }

   public boolean isImmediate() {
      return !this.isUnsolicited();
   }
}
