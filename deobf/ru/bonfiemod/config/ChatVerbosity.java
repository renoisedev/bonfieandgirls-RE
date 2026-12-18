package ru.bonfiemod.config;

import net.minecraft.class_2561;

public enum ChatVerbosity {
   SILENT("bonfie.config.verbosity.silent", 1.0F, false),
   RARE("bonfie.config.verbosity.rare", 2.0F, true),
   NORMAL("bonfie.config.verbosity.normal", 1.0F, true),
   OFTEN("bonfie.config.verbosity.often", 0.6F, true),
   CHATTY("bonfie.config.verbosity.chatty", 0.35F, true);

   private final String nameKey;
   private final float gapFactor;
   private final boolean ambient;

   private ChatVerbosity(String var3, float var4, boolean var5) {
      this.nameKey = var3;
      this.gapFactor = var4;
      this.ambient = var5;
   }

   public String getNameKey() {
      return this.nameKey;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.nameKey);
   }

   public float getGapFactor() {
      return this.gapFactor;
   }

   public boolean allowsAmbient() {
      return this.ambient;
   }

   public ChatVerbosity next() {
      return values()[(this.ordinal() + 1) % values().length];
   }

   public static ChatVerbosity byIndex(int idx) {
      ChatVerbosity[] var1 = values();
      return idx >= 0 && idx < var1.length ? var1[idx] : NORMAL;
   }
}
