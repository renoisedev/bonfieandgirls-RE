package ru.bonfiemod.obf;

import ru.bonfiemod.config.ChatVerbosity;

public final class cH {
   private static boolean freeWill;
   private static boolean deepTalk;
   private static boolean voiceReply;
   private static boolean autonomous;
   private static boolean dailyRoutine;
   private static int autonomousEntityId = -1;
   private static long spendMicros;
   private static ChatVerbosity chatVerbosity = ChatVerbosity.NORMAL;
   private static byte aiState = 0;
   private static boolean spendIncomplete;
   private static long spendTokens;
   private static boolean girlPointOfView;

   public static long getSpendTokens() {
      return spendTokens;
   }

   public static void setAiState(byte value) {
      aiState = value;
   }

   public static ChatVerbosity getChatVerbosity() {
      return chatVerbosity;
   }

   public static void setGirlPointOfView(boolean value) {
      girlPointOfView = value;
   }

   public static boolean aiWorks() {
      return aiState == 2 || aiState == 3;
   }

   public static boolean isOnDailyRoutine(int entityId) {
      return autonomousEntityId == entityId && dailyRoutine;
   }

   public static void setSpend(long micros, long tokens, boolean incomplete) {
      spendMicros = micros;
      spendTokens = tokens;
      spendIncomplete = incomplete;
   }

   public static boolean isSpendIncomplete() {
      return spendIncomplete;
   }

   private cH() {
   }

   public static boolean hasFreeWill(int entityId) {
      return autonomousEntityId == entityId && freeWill;
   }

   public static boolean isVoiceReply() {
      return voiceReply;
   }

   public static void setChatVerbosity(ChatVerbosity value) {
      chatVerbosity = value == null ? ChatVerbosity.NORMAL : value;
   }

   public static byte getAiState() {
      return aiState;
   }

   public static boolean isAutonomous(int entityId) {
      return autonomousEntityId == entityId && autonomous;
   }

   public static void setFreeWill(boolean value) {
      freeWill = value;
   }

   public static void setDailyRoutine(boolean value) {
      dailyRoutine = value;
   }

   public static void setAutonomous(int entityId, boolean value) {
      autonomousEntityId = entityId;
      autonomous = value;
   }

   public static void setDeepTalk(boolean value) {
      deepTalk = value;
   }

   public static boolean isGirlPointOfView() {
      return girlPointOfView;
   }

   public static boolean isDeepTalk() {
      return deepTalk;
   }

   public static void setVoiceReply(boolean value) {
      voiceReply = value;
   }

   public static double getSpendDollars() {
      return spendMicros < 0L ? -1.0 : spendMicros / 1000000.0;
   }
}
