package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.scene.ContactGesture;

public final class aI {
   private static final Map<UUID, ap> FINALE_FACTS = new HashMap<>();
   private static final Map<UUID, aG> MORNING_BY_OWNER = new HashMap<>();
   public static final byte STAGE_EVENING = 4;
   private static final Map<UUID, aF> EVENING_BY_OWNER = new HashMap<>();
   private static final Set<UUID> MORNING_HUGS = new HashSet<>();
   public static final byte STAGE_APPROACH = 0;
   public static final byte STAGE_DIALOGUE = 1;
   private static final List<aH> SHOTS = new ArrayList<>();
   public static final String CONTACT_ACTION = "birthday_morning";
   private static final long APPROACH_TIMEOUT = 6000L;
   private static final int FINALE_SHOTS = 5;
   private static final int FINALE_SHOT_GAP = 3;
   public static final byte STAGE_RESULT = 2;
   public static final int FINALE_CHOICE = 9;
   private static final int FINALE_SHOT_TICK = 300;
   private static final int CONTACT_HOLD_TICKS = 36000;
   public static final String PLAYER_CONTACT_ACTION = "birthday_player_morning";
   public static final byte STAGE_CLOSED = 3;

   public static void onFinaleHugStarted(GirlEntity girl, class_3222 owner) {
      ap var2 = FINALE_FACTS.remove(owner.method_5667());
      if (var2 != null) {
         SHOTS.add(new aH(girl, 300));
         if (var2.celebrationSucceeded()) {
            Ev.sendBirthdayFinale(owner, girl, true);
         }
      }
   }

   public static boolean completeApproach(GirlEntity girl, class_3222 owner) {
      aG var2 = MORNING_BY_OWNER.get(owner.method_5667());
      if (var2 == null || var2.girl() != girl || var2.ready() || girl.isPoweredOff()) {
         return false;
      } else if (girl.method_5805() && girl.method_37908() == owner.method_37908()) {
         MORNING_BY_OWNER.put(owner.method_5667(), var2.markReady());
         girl.beginContactGesture(owner, var2.playerBirthday() ? "birthday_player_morning" : "birthday_morning", 36000, null, -1);
         girl.requestActionForced("wave");
         girl.triggerDynamicSmile();
         girl.triggerBlushFace(120);
         aD var3 = aM.get(owner.method_5682()).getPlayer(owner.method_5667());
         Ev.sendBirthdayScene(owner, girl, (byte)1, var3, !girl.getMemory().isEmpty(), (byte)-1, var2.girlAgeMonths(), var2.playerBirthday());
         return true;
      } else {
         endMorning(owner, var2, false, (byte)-1);
         return true;
      }
   }

   private static void endMorningOffline(aM state, aG session) {
      MORNING_BY_OWNER.remove(session.ownerId());
      if (!session.playerBirthday()) {
         aJ var2 = state.findGirl(session.ownerId(), session.girlId());
         if (var2 != null && var2.getActiveDay() == session.worldDay()) {
            state.finishGirlMorning(session.ownerId(), session.girlId(), session.worldDay(), session.girl().method_37908().method_8532() / 1000L);
         }
      }

      if (!session.girl().method_31481()) {
         session.girl().clearContactSequence();
      }
   }

   public static void announcePlayerBirthday(class_3222 player) {
      GirlEntity var1 = nearestGirl(player);
      if (var1 == null || !startPlayerMorning(player, var1)) {
         player.method_7353(class_2561.method_43471("bonfie.birthday.player.notice"), false);
      }
   }

   public static boolean finishNow(class_3222 owner, GirlEntity girl) {
      aM var2 = aM.get(owner.method_5682());
      if (!var2.forceEvening(owner.method_5667(), girl.girlAssetId())) {
         return false;
      } else {
         aJ var3 = var2.findGirl(owner.method_5667(), girl.girlAssetId());
         if (var3 == null) {
            return false;
         } else {
            resolveEvening(girl, owner, var3);
            return true;
         }
      }
   }

   public static void finishMorningFor(aM state, GirlEntity girl, UUID ownerId) {
      aG var3 = MORNING_BY_OWNER.get(ownerId);
      if (var3 != null && !var3.playerBirthday() && var3.girl() == girl) {
         class_3222 var5 = girl.method_5682() == null ? null : girl.method_5682().method_3760().method_14602(ownerId);
         if (var5 != null) {
            endMorning(var5, var3, true, (byte)-1);
         } else {
            endMorningOffline(state, var3);
         }
      } else {
         aJ var4 = state.findGirl(ownerId, girl.girlAssetId());
         if (var4 != null && var4.getPhase() == aK.MORNING_SCENE) {
            state.finishGirlMorning(ownerId, girl.girlAssetId(), var4.getActiveDay(), girl.method_37908().method_8532() / 1000L);
         }
      }
   }

   private static void give(class_3222 owner, class_1799 stack) {
      if (!owner.method_31548().method_7394(stack)) {
         owner.method_7328(stack, false);
      }
   }

   private aI() {
   }

   public static void tick(MinecraftServer server, aM state, long worldDay, long timeOfDay) {
      for (aG var7 : List.copyOf(MORNING_BY_OWNER.values())) {
         class_3222 var8 = server.method_3760().method_14602(var7.ownerId());
         if (!var7.girl().isPoweredOff() || var7.worldDay() != worldDay) {
            boolean var9 = var7.worldDay() != worldDay
               || timeOfDay >= 18000L
               || var7.girl().method_31481()
               || !var7.ready() && var7.girl().method_37908().method_8510() - var7.startedAt() > 6000L;
            if (var9) {
               if (var8 != null) {
                  endMorning(var8, var7, true, (byte)-1);
               } else {
                  endMorningOffline(state, var7);
               }
            }
         }
      }
   }

   public static void announcePlayerBirthday(class_3222 player, GirlEntity girl) {
      if (girl == null || !girl.method_5805() || !girl.method_6171(player) || !startPlayerMorning(player, girl)) {
         announcePlayerBirthday(player);
      }
   }

   private static boolean startPlayerMorning(class_3222 owner, GirlEntity girl) {
      if (!girl.isPoweredOff() && !MORNING_BY_OWNER.containsKey(owner.method_5667()) && girl.method_37908() == owner.method_37908()) {
         long var2 = girl.method_37908().method_8532() / 24000L;
         MORNING_BY_OWNER.put(
            owner.method_5667(), new aG(owner.method_5667(), girl, girl.girlAssetId(), var2, girl.method_37908().method_8510(), 0, true, false)
         );
         aD var4 = aM.get(owner.method_5682()).getPlayer(owner.method_5667());
         Ev.sendBirthdayScene(owner, girl, (byte)0, var4, !girl.getMemory().isEmpty(), (byte)-1, 0, true);
         girl.startContactApproach(owner, "birthday_player_morning", 2.0);
         return true;
      } else {
         return false;
      }
   }

   private static void beginFinale(class_3222 owner, int entityId) {
      aF var2 = EVENING_BY_OWNER.remove(owner.method_5667());
      if (var2 != null) {
         GirlEntity var3 = var2.girl();
         if (var3 != null && var3.method_5805() && !var3.isPoweredOff() && var3.method_5628() == entityId && var3.method_37908() == owner.method_37908()) {
            FINALE_FACTS.put(owner.method_5667(), var2.facts());
            Ev.runPhysicalContact(var3, owner, ContactGesture.BIRTHDAY_HUG.id());
         }
      }
   }

   private static GirlEntity nearestGirl(class_3222 player) {
      GirlEntity var1 = null;
      double var2 = 225.0;

      for (GirlEntity var5 : player.method_37908()
         .method_18023(
            class_5575.method_31795(GirlEntity.class),
            player.method_5829().method_1014(15.0),
            candidate -> candidate.method_5805() && !candidate.isPoweredOff() && candidate.method_6181() && candidate.method_6171(player)
         )) {
         double var6 = var5.method_5858(player);
         if (var6 <= var2) {
            var2 = var6;
            var1 = var5;
         }
      }

      return var1;
   }

   public static void tickShots() {
      if (!SHOTS.isEmpty()) {
         Iterator var0 = SHOTS.iterator();

         while (var0.hasNext()) {
            aH var1 = (aH)var0.next();
            if (!(var1.girl.method_5805() && !var1.girl.isPoweredOff() && var1.girl.method_37908() instanceof class_3218 var2)) {
               var0.remove();
            } else if (--var1.delay <= 0) {
               var1.delay = 3;
               var2.method_8649(
                  new class_1671(
                     var2, var1.girl.method_23317(), var1.girl.method_23323(1.1), var1.girl.method_23321(), as.festiveRocket(var1.girl.method_6051())
                  )
               );
               if (--var1.left <= 0) {
                  var0.remove();
               }
            }
         }
      }
   }

   public static void reply(class_3222 owner, int entityId, int choice) {
      if (choice == 9) {
         beginFinale(owner, entityId);
      } else {
         aG var3 = MORNING_BY_OWNER.get(owner.method_5667());
         if (var3 != null && var3.ready() && !var3.girl().isPoweredOff() && var3.girl().method_5628() == entityId && choice >= 0 && choice <= 2) {
            GirlEntity var4 = var3.girl();
            switch (choice) {
               case 0:
                  var4.triggerBlushFace(160);
                  MORNING_HUGS.add(owner.method_5667());
                  break;
               case 1:
                  var4.requestActionForced("laugh");
                  var4.triggerGiftWowFace(140);
                  break;
               default:
                  var4.requestActionForced("wave");
                  var4.triggerDynamicSmile();
            }

            endMorning(owner, var3, true, (byte)choice);
            if (var3.playerBirthday()) {
               e.grant(owner, e.BIRTHDAY_HERO);
               giveBirthdayGifts(owner, var4);
            }

            if (choice == 0) {
               Ev.runPhysicalContact(var4, owner, ContactGesture.HUG.id());
            }
         }
      }
   }

   private static boolean startMorning(GirlEntity girl, class_3222 owner, aJ birthday) {
      if (!girl.isPoweredOff() && !MORNING_BY_OWNER.containsKey(owner.method_5667())) {
         long var3 = girl.method_37908().method_8532() / 24000L;
         MORNING_BY_OWNER.put(
            owner.method_5667(),
            new aG(owner.method_5667(), girl, girl.girlAssetId(), var3, girl.method_37908().method_8510(), birthday.ageInMonths(var3), false, false)
         );
         aD var5 = aM.get(owner.method_5682()).getPlayer(owner.method_5667());
         Ev.sendBirthdayScene(owner, girl, (byte)0, var5, !girl.getMemory().isEmpty(), (byte)-1, birthday.ageInMonths(var3), false);
         girl.startContactApproach(owner, "birthday_morning", 2.0);
         return true;
      } else {
         return false;
      }
   }

   private static void resolveEvening(GirlEntity girl, class_3222 owner, aJ birthday) {
      aM var3 = girl.method_5682() == null ? null : aM.get(girl.method_5682());
      if (var3 != null) {
         var3.applyGirlIdlePenalty(girl.method_6139(), girl.girlAssetId(), birthday.getActiveDay());
      }

      int var4 = birthday.getFestivity();
      byte var5;
      if (var4 >= 90) {
         girl.setMood(Math.min(100.0F, girl.getMood() + 15.0F));
         girl.getRelationship().addStory(8.0F);
         girl.getRelationship().getNovel().addLove(8.0F, girl.getAffection());
         girl.triggerGiftWowFace(200);
         girl.requestAction("laugh");
         var5 = 0;
      } else if (var4 >= 70) {
         girl.setMood(Math.min(100.0F, girl.getMood() + 10.0F));
         girl.getRelationship().addStory(5.0F);
         girl.getRelationship().getNovel().addLove(5.0F, girl.getAffection());
         girl.triggerGiftWowFace(180);
         girl.requestAction("gift_wow");
         var5 = 1;
      } else if (var4 >= 40) {
         girl.setMood(Math.min(100.0F, girl.getMood() + 3.0F));
         girl.triggerDynamicSmile();
         girl.requestAction("nod_smile");
         var5 = 2;
      } else {
         Ed.decayMood(girl, 10.0F);
         Ed.decayAffection(girl, 5.0F);
         girl.triggerThoughtfulFace(160);
         var5 = 3;
      }

      if (owner != null) {
         ap var6 = ap.of(birthday, var5);
         EVENING_BY_OWNER.put(owner.method_5667(), new aF(girl, var6));
         Ev.sendBirthdayScene(
            owner,
            girl,
            (byte)4,
            aM.get(owner.method_5682()).getPlayer(owner.method_5667()),
            !girl.getMemory().isEmpty(),
            var5,
            birthday.ageInMonths(girl.method_37908().method_8532() / 24000L),
            false,
            var6.packed()
         );
      }

      birthday.finishEvening();
      girl.remember(MemoryKind.BIRTHDAY);
      if (owner != null) {
         e.grant(owner, e.FIRST_CELEBRATION);
         if (birthday.getCelebrations() >= 10) {
            e.grant(owner, e.GOLDEN_JUBILEE);
         }

         if (aM.get(owner.method_5682()).celebratedGirlCount(owner.method_5667()) >= 4) {
            e.grant(owner, e.TRUE_FRIEND);
         }
      }

      if (var3 != null) {
         var3.method_80();
      }
   }

   private static void endMorning(class_3222 owner, aG session, boolean moveToDay, byte choice) {
      MORNING_BY_OWNER.remove(owner.method_5667());
      aM var4 = aM.get(owner.method_5682());
      if (!session.playerBirthday()) {
         aJ var5 = var4.findGirl(owner.method_5667(), session.girlId());
         if (var5 != null && var5.getActiveDay() == session.worldDay()) {
            if (moveToDay) {
               var4.finishGirlMorning(owner.method_5667(), session.girlId(), session.worldDay(), session.girl().method_37908().method_8532() / 1000L);
            } else {
               var4.method_80();
            }
         }
      }

      if (!session.girl().method_31481()) {
         session.girl().clearContactSequence();
      }

      aD var6 = var4.getPlayer(owner.method_5667());
      Ev.sendBirthdayScene(
         owner,
         session.girl(),
         (byte)(choice >= 0 ? 2 : 3),
         var6,
         !session.girl().getMemory().isEmpty(),
         choice,
         session.girlAgeMonths(),
         session.playerBirthday()
      );
   }

   public static void register() {
      as.setEvents(new aE());
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         MORNING_BY_OWNER.clear();
         EVENING_BY_OWNER.clear();
         FINALE_FACTS.clear();
         MORNING_HUGS.clear();
         SHOTS.clear();
      });
   }

   public static boolean consumeMorningHug(class_3222 owner) {
      return MORNING_HUGS.remove(owner.method_5667());
   }

   private static void giveBirthdayGifts(class_3222 owner, GirlEntity girl) {
      aM var2 = aM.get(owner.method_5682());
      long var3 = owner.method_37908().method_8532() / 24000L;
      if (var2.getPlayer(owner.method_5667()).claimBirthdayGifts(var3)) {
         var2.method_80();
         class_5819 var5 = girl.method_6051();
         give(owner, new class_1799(class_1802.field_8477, 2 + var5.method_43048(3)));
         give(owner, new class_1799(class_1802.field_8695, 3 + var5.method_43048(5)));
         give(owner, new class_1799(class_1802.field_8687, 1 + var5.method_43048(3)));
         give(owner, new class_1799(CH.BIRTHDAY_CANDY, 2 + var5.method_43048(3)));
         give(owner, new class_1799(CH.FESTIVE_CHOCOLATE));
         give(owner, new class_1799(CH.FESTIVE_CAKE));
         Ce var6 = CH.birthdayHatFor(1 + var5.method_43048(5));
         if (var6 != null) {
            give(owner, new class_1799(var6));
         }

         give(owner, new class_1799(CH.BIRTHDAY_GEM));
         girl.sayTo(owner, "bonfie.birthday.player.gifts");
         girl.triggerGiftWowFace(160);
         girl.requestAction("gift_wow");
      }
   }
}
