package ru.bonfiemod.voice;

import net.minecraft.class_2561;

public enum VoiceAudience {
   GIRLS("girls"),
   PLAYERS("players"),
   EVERYONE("everyone");

   private final String id;

   private VoiceAudience(String var3) {
      this.id = var3;
   }

   public String getId() {
      return this.id;
   }

   public String getNameKey() {
      return "bonfie.voice.audience." + this.id;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.getNameKey());
   }

   public boolean girlsHear() {
      return this != PLAYERS;
   }

   public boolean playersHear() {
      return this != GIRLS;
   }

   public VoiceAudience next() {
      VoiceAudience[] var1 = values();
      return var1[(this.ordinal() + 1) % var1.length];
   }

   public static VoiceAudience byId(String raw) {
      if (raw != null) {
         for (VoiceAudience var4 : values()) {
            if (var4.id.equalsIgnoreCase(raw.trim())) {
               return var4;
            }
         }
      }

      return GIRLS;
   }

   public static VoiceAudience byIndex(int index) {
      VoiceAudience[] var1 = values();
      return index >= 0 && index < var1.length ? var1[index] : GIRLS;
   }
}
