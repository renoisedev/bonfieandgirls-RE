package ru.bonfiemod.obf;

import java.util.Objects;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.BonfieWanderRange;
import ru.bonfiemod.entity.software.GirlSoftware;
import ru.bonfiemod.home.HomeFocus;
import ru.bonfiemod.relationship.RelationshipStage;

public final class dd {
   private static HomeFocus homeFocus = HomeFocus.ALL;
   private static BonfieFollowPolicy policy = BonfieFollowPolicy.HOSTILE_ONLY;
   private static boolean homeConfigured;
   private static boolean musicOn;
   private static boolean silent;
   private static BonfieGatherTask gatherTask = BonfieGatherTask.NONE;
   private static BonfieMode mode = BonfieMode.FOLLOW;
   private static int radiusIdx;
   private static RelationshipStage stage = RelationshipStage.STRANGER;
   private static int entityId = -1;
   private static float affection;
   private static float maxHp;
   private static float hp;
   private static boolean frozen;
   private static int mechanicsTried;
   private static boolean chargeSet;
   private static int memoryEvents;
   private static int memoryKinds;
   private static boolean sitting;
   private static boolean invulnerable;
   private static float mood;
   private static int rowSignature;
   private static boolean silk;
   private static boolean drainFrozen;
   private static GirlSoftware software = GirlSoftware.BASE;
   private static BonfieWanderRange wanderRange = BonfieWanderRange.NEAR;
   private static boolean chat;
   private static BonfieCareTask careTask = BonfieCareTask.NONE;

   public static boolean rowsChanged(int extra) {
      int var1 = Objects.hash(
         entityId,
         mode,
         policy,
         sitting,
         gatherTask,
         careTask,
         wanderRange,
         invulnerable,
         silent,
         frozen,
         radiusIdx,
         chat,
         silk,
         chargeSet,
         musicOn,
         homeConfigured,
         homeFocus,
         software,
         stage,
         drainFrozen,
         extra
      );
      if (var1 == rowSignature) {
         return false;
      } else {
         rowSignature = var1;
         return true;
      }
   }

   public static RelationshipStage getStage() {
      return stage;
   }

   public static boolean isInvulnerable() {
      return invulnerable;
   }

   public static boolean isSitting() {
      return sitting;
   }

   public static boolean isHomeConfigured() {
      return homeConfigured;
   }

   public static BonfieWanderRange getWanderRange() {
      return wanderRange;
   }

   public static boolean isFrozen() {
      return frozen;
   }

   public static boolean isDrainFrozen() {
      return drainFrozen;
   }

   private dd() {
   }

   public static HomeFocus getHomeFocus() {
      return homeFocus;
   }

   public static void setDrainFrozen(boolean value) {
      drainFrozen = value;
   }

   public static boolean isSilent() {
      return silent;
   }

   public static float getAffection() {
      return affection;
   }

   public static int getMechanicsTried() {
      return mechanicsTried;
   }

   public static int getRadiusIdx() {
      return radiusIdx;
   }

   public static BonfieMode getMode() {
      return mode;
   }

   public static float getMaxHp() {
      return maxHp;
   }

   public static float getHp() {
      return hp;
   }

   public static BonfieGatherTask getGatherTask() {
      return gatherTask;
   }

   public static BonfieFollowPolicy getPolicy() {
      return policy;
   }

   public static void accept(
      int id,
      float newHp,
      float newMaxHp,
      float newMood,
      float newAffection,
      BonfieMode newMode,
      BonfieFollowPolicy newPolicy,
      boolean newSitting,
      BonfieGatherTask newGather,
      BonfieCareTask newCare,
      BonfieWanderRange newRange,
      boolean newInvulnerable,
      boolean newSilent,
      boolean newFrozen,
      int newRadiusIdx,
      boolean newChat,
      boolean newSilk,
      boolean newChargeSet,
      boolean newMusicOn,
      boolean newHomeConfigured,
      HomeFocus newHomeFocus,
      GirlSoftware newSoftware,
      RelationshipStage newStage,
      int newMemoryEvents,
      int newMemoryKinds,
      int newMechanicsTried
   ) {
      entityId = id;
      hp = newHp;
      maxHp = newMaxHp;
      mood = newMood;
      affection = newAffection;
      mode = newMode;
      policy = newPolicy;
      sitting = newSitting;
      gatherTask = newGather;
      careTask = newCare;
      wanderRange = newRange;
      invulnerable = newInvulnerable;
      silent = newSilent;
      frozen = newFrozen;
      radiusIdx = newRadiusIdx;
      chat = newChat;
      silk = newSilk;
      chargeSet = newChargeSet;
      musicOn = newMusicOn;
      homeConfigured = newHomeConfigured;
      homeFocus = newHomeFocus;
      software = newSoftware;
      stage = newStage;
      memoryEvents = newMemoryEvents;
      memoryKinds = newMemoryKinds;
      mechanicsTried = newMechanicsTried;
   }

   public static BonfieCareTask getCareTask() {
      return careTask;
   }

   public static boolean isChargeSet() {
      return chargeSet;
   }

   public static boolean isMusicOn() {
      return musicOn;
   }

   public static boolean isSilk() {
      return silk;
   }

   public static GirlSoftware getSoftware() {
      return software;
   }

   public static float getMood() {
      return mood;
   }

   public static int getMemoryKinds() {
      return memoryKinds;
   }

   public static boolean isChat() {
      return chat;
   }

   public static int getMemoryEvents() {
      return memoryEvents;
   }
}
