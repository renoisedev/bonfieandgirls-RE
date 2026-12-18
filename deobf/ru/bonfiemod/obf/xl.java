package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1352;
import net.minecraft.class_1429;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.scene.ContactGesture;

public class xl extends class_1352 {
   private int nextEventDelay;
   private int giftCooldown;
   private static final int APPROACH_TIMEOUT = 600;
   private xk event;
   private static final class_1799[] GIFT_POOL = new class_1799[]{
      new class_1799(class_1802.field_8477),
      new class_1799(class_1802.field_8687),
      new class_1799(class_1802.field_8620, 3),
      new class_1799(class_1802.field_8695, 2),
      new class_1799(class_1802.field_8634),
      new class_1799(class_1802.field_8529),
      new class_1799(class_1802.field_8176, 3),
      new class_1799(class_1802.field_8229, 2),
      new class_1799(class_1802.field_8107, 8),
      new class_1799(class_1802.field_8725, 5),
      new class_1799(class_1802.field_8810, 6),
      new class_1799(class_1802.field_8279, 2),
      new class_1799(class_1802.field_8600, 2),
      new class_1799(class_1802.field_8276),
      new class_1799(class_1802.field_8511),
      new class_1799(class_1802.field_8317),
      new class_1799(class_1802.field_8831),
      new class_1799(class_1802.field_8635),
      new class_1799(class_1802.field_8606),
      new class_1799(class_1802.field_8153),
      new class_1799(class_1802.field_8110)
   };
   private static final int EVENT_MAX_EXTRA = 1800;
   private static final int TALK_RANGE_MARGIN = 30;
   private static final String[] EXAMINE_LINES = new String[]{
      "bonfie.wander_events_goal.37", "bonfie.wander_events_goal.38", "bonfie.wander_events_goal.39", "bonfie.wander_events_goal.40"
   };
   private static final double TALK_REACH_SQ = 9.0;
   private int hugCooldown;
   private static final int HUG_CHANCE = 25;
   private class_1429 animalTarget;
   private static final int GIFT_COOLDOWN = 2400;
   private int eventTicks;
   private static final int TALK_COOLDOWN = 1200;
   private int talkCooldown;
   private static final String[] ANIMAL_LINES = new String[]{
      "bonfie.wander_events_goal.6",
      "bonfie.wander_events_goal.7",
      "bonfie.wander_events_goal.8",
      "bonfie.wander_events_goal.9",
      "bonfie.wander_events_goal.10"
   };
   private static final String[] TIDY_LINES = new String[]{
      "bonfie.wander_events_goal.33", "bonfie.wander_events_goal.34", "bonfie.wander_events_goal.35", "bonfie.wander_events_goal.36"
   };
   private static final int EVENT_MIN_GAP = 1200;
   private static final String[] DIAMOND_LINES = new String[]{
      "bonfie.wander_events_goal.16",
      "bonfie.wander_events_goal.17",
      "bonfie.wander_events_goal.18",
      "bonfie.wander_events_goal.19",
      "bonfie.wander_events_goal.20"
   };
   private static final double HUG_REACH = ContactGesture.HER_HUG.distance();
   private static final String[] STARGAZE_LINES = new String[]{
      "bonfie.wander_events_goal.25", "bonfie.wander_events_goal.26", "bonfie.wander_events_goal.27", "bonfie.wander_events_goal.28"
   };
   private static final String[] DAYDREAM_LINES = new String[]{
      "bonfie.wander_events_goal.11",
      "bonfie.wander_events_goal.12",
      "bonfie.wander_events_goal.13",
      "bonfie.wander_events_goal.14",
      "bonfie.wander_events_goal.15"
   };
   private static final String[] GIFT_LINES = new String[]{
      "bonfie.wander_events_goal.1", "bonfie.wander_events_goal.2", "bonfie.wander_events_goal.3", "bonfie.wander_events_goal.4", "bonfie.wander_events_goal.5"
   };
   private static final String[] STRETCH_LINES = new String[]{
      "bonfie.wander_events_goal.29", "bonfie.wander_events_goal.30", "bonfie.wander_events_goal.31", "bonfie.wander_events_goal.32"
   };
   private class_1657 talkTarget;
   private static final String[] TWIRL_LINES = new String[]{
      "bonfie.wander_events_goal.41", "bonfie.wander_events_goal.42", "bonfie.wander_events_goal.43", "bonfie.wander_events_goal.44"
   };
   private int approachTicks;
   private final GirlEntity bonfie;

   private void openSpontaneousDialogue() {
      if (!this.bonfie.isPoweredOff()) {
         if (this.talkTarget instanceof class_3222 var1) {
            sc var3 = rZ.getRandomStartNode("spontaneous");
            if (var3 != null) {
               this.bonfie.requestAction("wave");
               this.bonfie.markMenuFocus(var1);
               Ev.sendDialogueLine(var1, this.bonfie.method_5628(), var3);
               this.talkCooldown = 1200;
            }
         }
      }
   }

   private boolean isActive() {
      return !this.bonfie.isChoreBusy()
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && !this.bonfie.isComplexAnimationPlaying()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }

   public boolean method_6264() {
      if (this.bonfie.isPoweredOff()) {
         return false;
      } else {
         if (this.talkCooldown > 0) {
            this.talkCooldown--;
         }

         if (this.giftCooldown > 0) {
            this.giftCooldown--;
         }

         if (this.hugCooldown > 0) {
            this.hugCooldown--;
         }

         if (this.bonfie instanceof xY) {
            return this.canStartCompanionHug();
         } else if (!this.isActive()) {
            return false;
         } else if (--this.nextEventDelay > 0) {
            return false;
         } else {
            this.event = this.pickEvent();
            return this.event != null;
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.bonfie.method_5942().method_6340();
      switch (this.event) {
         case REST:
            int var5 = 20 * (10 + this.bonfie.method_6051().method_43048(12));
            this.eventTicks = var5;
            this.bonfie.startTempSit(var5);
            this.bonfie.speakToOwner("bonfie.wander_events_goal.45", 1200, SpeechPriority.AMBIENT);
            break;
         case FLOWER:
            this.eventTicks = 160;
            this.bonfie.setHeldVisual((byte)4);
            this.bonfie.setWorkAnim((byte)4);
            this.bonfie.speakToOwner("bonfie.wander_events_goal.46", 1200, SpeechPriority.AMBIENT);
            break;
         case BED:
            int var1 = 20 * (25 + this.bonfie.method_6051().method_43048(35));
            this.eventTicks = var1;
            boolean var2 = this.bonfie.method_37908() instanceof class_3218 var3 && Hh.lieDownAlone(var3, this.bonfie, 12);
            if (!var2) {
               this.event = null;
               this.eventTicks = 0;
            } else {
               this.bonfie.startTempLie(var1);
               this.bonfie.speakToOwner("bonfie.wander_events_goal.47", 1200, SpeechPriority.AMBIENT);
            }
            break;
         case TALK:
         case GIFT_PLAYER:
         case HUG:
            this.eventTicks = 600;
            this.talkTarget = this.findOwnerNearby();
            if (this.talkTarget == null) {
               this.event = null;
               this.eventTicks = 0;
            }
            break;
         case DIAMOND:
            this.eventTicks = 160;
            this.bonfie.setHeldVisual((byte)7);
            this.bonfie.setWorkAnim((byte)4);
            this.bonfie.triggerFlirtFace(60);
            this.bonfie.speakAmbient("wander/diamond", DIAMOND_LINES, 1200);
            break;
         case GREET_ANIMAL:
            this.animalTarget = this.findNearbyAnimal();
            if (this.animalTarget == null) {
               this.event = null;
               this.eventTicks = 0;
            } else {
               this.eventTicks = 80;
               this.bonfie.method_5988().method_35111(this.animalTarget);
               switch (this.bonfie.method_6051().method_43048(4)) {
                  case 0:
                     this.bonfie.requestAction("wink");
                     this.bonfie.triggerFlirtFace(50);
                     break;
                  case 1:
                     this.bonfie.requestAction("nod_smile");
                     break;
                  case 2:
                     this.bonfie.requestAction("look_around");
                     this.bonfie.triggerGiftWowFace(50);
                     break;
                  default:
                     this.bonfie.requestAction("wave");
               }

               this.bonfie.speakAmbient("wander/animal", ANIMAL_LINES, 1200);
            }
            break;
         case DAYDREAM:
            this.eventTicks = 100;
            this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() + 8.0, this.bonfie.method_23321());
            this.bonfie.requestAction("think_pose");
            this.bonfie.speakAmbient("wander/daydream", DAYDREAM_LINES, 1200);
            break;
         case STARGAZE:
            this.eventTicks = 140;
            this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() + 12.0, this.bonfie.method_23321());
            this.bonfie.requestAction("stargaze");
            this.bonfie.triggerGiftWowFace(80);
            this.bonfie.speakAmbient("wander/stargaze", STARGAZE_LINES, 1200);
            break;
         case STRETCH:
            this.eventTicks = 80;
            this.bonfie.requestAction("stretch");
            this.bonfie.speakAmbient("wander/stretch", STRETCH_LINES, 1200);
            break;
         case TIDY:
            this.eventTicks = 80;
            this.bonfie.requestAction("fix_hair");
            this.bonfie.triggerBlushFace(60);
            this.bonfie.speakAmbient("wander/tidy", TIDY_LINES, 1200);
            break;
         case EXAMINE:
            this.eventTicks = 100;
            this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() - 1.0, this.bonfie.method_23321());
            this.bonfie.requestAction("examine_ground");
            this.bonfie.speakAmbient("wander/examine", EXAMINE_LINES, 1200);
            break;
         case TWIRL:
            this.eventTicks = 100;
            this.bonfie.requestAction("bonfie_twirl");
            this.bonfie.triggerFlirtFace(70);
            this.bonfie.speakAmbient("wander/twirl", TWIRL_LINES, 1200);
      }

      this.scheduleNext();
   }

   private static boolean isBusyInContainer(class_1657 owner) {
      return owner.field_7512 != null && owner.field_7512 != owner.field_7498;
   }

   private class_1429 findNearbyAnimal() {
      class_238 var1 = this.bonfie.method_5829().method_1009(8.0, 3.0, 8.0);
      List var2 = this.bonfie.method_37908().method_8390(class_1429.class, var1, e -> e.method_5805() && !(e instanceof GirlEntity));
      class_1429 var3 = null;
      double var4 = Double.MAX_VALUE;

      for (class_1429 var7 : var2) {
         double var8 = this.bonfie.method_5858(var7);
         if (var8 < var4) {
            var4 = var8;
            var3 = var7;
         }
      }

      return var3;
   }

   public boolean method_6266() {
      return !this.bonfie.isPoweredOff()
         && this.event != null
         && this.eventTicks > 0
         && this.bonfie.method_5968() == null
         && !this.bonfie.isComplexAnimationPlaying()
         && this.bonfie.isWanderLife();
   }

   private boolean canStartCompanionHug() {
      if (!this.isActive()) {
         return false;
      } else if (--this.nextEventDelay > 0) {
         return false;
      } else {
         this.scheduleNext();
         if (this.hugCooldown <= 0 && this.findOwnerNearby() != null) {
            if (this.bonfie.method_6051().method_43048(100) >= 25) {
               return false;
            } else {
               this.event = xk.HUG;
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public xl(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
      this.nextEventDelay = 1200;
   }

   private boolean isNight() {
      long var1 = this.bonfie.method_37908().method_8532() % 24000L;
      return var1 > 13000L && var1 < 23000L && this.bonfie.method_37908().method_8311(this.bonfie.method_24515());
   }

   private void hugPlayer() {
      if (this.talkTarget instanceof class_3222 var1) {
         if (!tM.sceneBusy(this.bonfie, var1)) {
            Ev.runPhysicalContact(this.bonfie, var1, ContactGesture.HER_HUG.id());
            this.hugCooldown = 2400;
         }
      }
   }

   private void givePlayerGift() {
      if (this.talkTarget instanceof class_3222 var1) {
         class_1799 var3 = GIFT_POOL[this.bonfie.method_6051().method_43048(GIFT_POOL.length)].method_7972();
         this.bonfie.requestAction("wave");
         this.bonfie.playGiggleSound();
         var1.method_31548().method_7398(var3);
         this.bonfie
            .sayTo(
               var1,
               class_2561.method_43471(GIFT_LINES[this.bonfie.method_6051().method_43048(GIFT_LINES.length)])
                  .method_10852(
                     class_2561.method_43469("bonfie.ui.gift_suffix", new Object[]{var3.method_7947(), var3.method_7964()}).method_27692(class_124.field_1080)
                  )
            );
         this.giftCooldown = 2400;
      }
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.talkTarget = null;
      this.animalTarget = null;
      this.event = null;
   }

   private class_1657 findOwnerNearby() {
      if (this.bonfie.method_35057() instanceof class_1657 var1) {
         if (!var1.method_5805() || var1.method_7325()) {
            return null;
         } else if (!this.bonfie.mayDisturb(var1)) {
            return null;
         } else if (isBusyInContainer(var1)) {
            return null;
         } else {
            double var4 = this.bonfie.getWanderRadius() + 30;
            return this.bonfie.method_5858(var1) <= var4 * var4 ? var1 : null;
         }
      } else {
         return null;
      }
   }

   private void scheduleNext() {
      this.nextEventDelay = 1200 + this.bonfie.method_6051().method_43048(1800);
   }

   public void method_6268() {
      if (this.event != null) {
         this.eventTicks--;
         if (this.event != xk.TALK && this.event != xk.GIFT_PLAYER && this.event != xk.HUG) {
            if (this.event == xk.FLOWER || this.event == xk.DIAMOND) {
               this.bonfie.method_5942().method_6340();
            } else if (this.event == xk.GREET_ANIMAL) {
               this.bonfie.method_5942().method_6340();
               if (this.animalTarget != null && this.animalTarget.method_5805()) {
                  this.bonfie.method_5988().method_35111(this.animalTarget);
               }
            } else {
               if (this.event == xk.DAYDREAM) {
                  this.bonfie.method_5942().method_6340();
                  this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() + 8.0, this.bonfie.method_23321());
               }
            }
         } else if (this.talkTarget != null && this.talkTarget.method_5805()) {
            this.bonfie.method_5988().method_35111(this.talkTarget);
            double var1 = this.event == xk.HUG ? HUG_REACH * HUG_REACH : 9.0;
            if (!(this.bonfie.method_5858(this.talkTarget) > var1)) {
               this.bonfie.method_5942().method_6340();
               if (this.event == xk.HUG) {
                  this.bonfie.method_5962().method_6239(this.bonfie.method_23317(), this.bonfie.method_23318(), this.bonfie.method_23321(), 0.0);
                  this.bonfie.faceBodyToward(this.talkTarget.method_23317(), this.talkTarget.method_23321(), 12.0F);
               }

               if (this.event == xk.GIFT_PLAYER) {
                  this.givePlayerGift();
                  this.eventTicks = 0;
               } else if (this.event == xk.HUG) {
                  this.hugPlayer();
                  this.eventTicks = 0;
               } else {
                  this.openSpontaneousDialogue();
                  this.eventTicks = 0;
               }
            } else {
               double var3 = this.talkTarget.method_23317() - this.bonfie.method_23317();
               double var5 = this.talkTarget.method_23321() - this.bonfie.method_23321();
               if (this.event == xk.HUG && var3 * var3 + var5 * var5 < 4.0) {
                  this.bonfie.method_5942().method_6340();
                  this.bonfie.method_5962().method_6239(this.talkTarget.method_23317(), this.talkTarget.method_23318(), this.talkTarget.method_23321(), 0.8);
               } else if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6335(this.talkTarget, 1.1);
               }
            }
         } else {
            this.eventTicks = 0;
         }
      }
   }

   private xk pickEvent() {
      int var1 = this.bonfie.method_6051().method_43048(100);
      boolean var2 = this.findOwnerNearby() != null;
      boolean var3 = this.talkCooldown <= 0 && var2;
      boolean var4 = this.giftCooldown <= 0 && var2;
      boolean var5 = this.hugCooldown <= 0 && var2;
      boolean var6 = this.findNearbyAnimal() != null;
      if (var5 && var1 < 25) {
         return xk.HUG;
      } else if (var3 && var1 < 45) {
         return xk.TALK;
      } else if (var4 && var1 < 60) {
         return xk.GIFT_PLAYER;
      } else if (var6 && var1 < 68) {
         return xk.GREET_ANIMAL;
      } else if (var1 < 71) {
         return xk.DAYDREAM;
      } else if (var1 < 74) {
         return xk.DIAMOND;
      } else if (var1 < 77) {
         return xk.FLOWER;
      } else if (var1 < 80) {
         return xk.REST;
      } else if (var1 < 83) {
         return this.isNight() ? xk.STARGAZE : xk.STRETCH;
      } else if (var1 < 86) {
         return xk.STRETCH;
      } else if (var1 < 89) {
         return xk.TIDY;
      } else if (var1 < 92) {
         return xk.EXAMINE;
      } else if (var1 < 96) {
         return this.bonfie.getMood() >= 60.0F ? xk.TWIRL : xk.DAYDREAM;
      } else {
         return xk.BED;
      }
   }
}
