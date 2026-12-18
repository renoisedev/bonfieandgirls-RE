package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3922;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.mood.MoodReason;

public class wG extends class_1352 {
   private static final int REPATH_INTERVAL = 10;
   private static final double URGE_RANGE_SQ = 256.0;
   private int campfireTicks;
   private int nextIdea = -1;
   private static final int IDEA_EXTRA = 3600;
   private int accompanyUntil;
   private class_2338 campfire;
   private static final int CAMPFIRE_TIMEOUT = 300;
   private wF act;
   private static final double ACCOMPANY_LOST_SQ = 784.0;
   private static final int ACCOMPANY_MIN = 2400;
   private static final int CAMPFIRE_SEARCH_R = 10;
   private static final int SIT_TICKS = 240;
   private static final int FLOWER_COOLDOWN = 18000;
   private static final int URGE_EXTRA = 6000;
   private static final int ACCOMPANY_EXTRA = 800;
   private static final class_1792[] FLOWERS = new class_1792[]{
      class_1802.field_8880,
      class_1802.field_8491,
      class_1802.field_17513,
      class_1802.field_17512,
      class_1802.field_17501,
      class_1802.field_17499,
      class_1802.field_17500,
      class_1802.field_17514
   };
   private int repathTimer;
   private final GirlEntity bonfie;
   private int nextUrge = -1;
   private static final int IDEA_MIN = 4800;
   private int nextFlower = -1;
   private static final int URGE_MIN = 4800;
   private static final double IDEA_RANGE_SQ = 144.0;
   private static final double CAMPFIRE_REACH_SQ = 4.0;
   private static final double ACCOMPANY_NEAR_SQ = 9.0;

   public boolean method_6264() {
      if (this.bonfie.getMode() != BonfieMode.REST) {
         this.nextIdea = -1;
         this.nextUrge = -1;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         if (this.nextIdea < 0) {
            this.nextIdea = this.bonfie.field_6012 + 4800 + this.bonfie.method_6051().method_43048(3600);
         }

         if (this.nextUrge < 0) {
            this.nextUrge = this.bonfie.field_6012 + 4800 + this.bonfie.method_6051().method_43048(6000);
         }

         class_1309 var1 = this.bonfie.method_35057();
         if (this.bonfie.field_6012 >= this.nextUrge && var1 instanceof class_1657 && this.bonfie.method_5858(var1) < 256.0) {
            this.act = wF.ACCOMPANY;
            return true;
         } else if (this.bonfie.field_6012 >= this.nextIdea) {
            this.act = wF.IDEA;
            return true;
         } else {
            return false;
         }
      }
   }

   public void method_6268() {
      if (this.act == wF.CAMPFIRE) {
         this.tickCampfire();
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         if (var1 != null && this.act == wF.ACCOMPANY) {
            this.bonfie.method_5988().method_6226(var1, 30.0F, 30.0F);
            double var2 = this.bonfie.method_5858(var1);
            if (var2 > 784.0) {
               this.accompanyUntil = this.bonfie.field_6012;
            } else if (var2 > 9.0) {
               if (--this.repathTimer <= 0) {
                  this.repathTimer = 10;
                  this.bonfie.method_5942().method_6335(var1, 0.6);
               }
            } else {
               this.bonfie.method_5942().method_6340();
            }
         }
      }
   }

   private boolean isActive() {
      if (this.bonfie.hasRider() || this.bonfie.isHeldStill() || this.bonfie.isLyingInBed()) {
         return false;
      } else if (this.bonfie.method_5968() != null) {
         return false;
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         return var1 != null && var1.method_5805();
      }
   }

   public boolean method_6266() {
      if (!this.isActive() || this.bonfie.getMode() != BonfieMode.REST) {
         return false;
      } else if (this.act == wF.ACCOMPANY) {
         return this.bonfie.field_6012 < this.accompanyUntil && this.bonfie.method_35057() != null;
      } else {
         return this.act != wF.CAMPFIRE ? false : this.campfire != null && this.campfireTicks < 300 && this.isLitCampfire(this.campfire);
      }
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      if (this.act == wF.ACCOMPANY) {
         this.nextUrge = this.bonfie.field_6012 + 4800 + this.bonfie.method_6051().method_43048(6000);
         if (this.bonfie.getMode() == BonfieMode.REST && this.bonfie.method_5968() == null && this.bonfie.method_35057() instanceof class_1657 var1) {
            boolean var3 = this.bonfie.method_5858(var1) > 784.0;
            this.say(var1, var3 ? "follow_lost" : "follow_end");
         }
      }

      this.act = null;
      this.campfire = null;
   }

   private boolean isLitCampfire(class_2338 pos) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(pos);
      return var2.method_26204() instanceof class_3922 && (Boolean)var2.method_11654(class_3922.field_17352);
   }

   public void method_6269() {
      this.repathTimer = 0;
      this.campfireTicks = 0;
      this.campfire = null;
      class_1309 var1 = this.bonfie.method_35057();
      if (this.act == wF.ACCOMPANY) {
         this.accompanyUntil = this.bonfie.field_6012 + 2400 + this.bonfie.method_6051().method_43048(800);
         if (var1 instanceof class_1657 var2) {
            this.say(var2, "follow_start");
         }
      } else {
         this.nextIdea = this.bonfie.field_6012 + 4800 + this.bonfie.method_6051().method_43048(3600);
         if (var1 != null) {
            this.haveAnIdea(var1);
         }
      }
   }

   public wG(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private class_2338 findCampfire() {
      class_2338 var1 = this.bonfie.method_24515();

      for (class_2338 var3 : class_2338.method_10097(var1.method_10069(-10, -3, -10), var1.method_10069(10, 3, 10))) {
         if (this.isLitCampfire(var3)) {
            return var3.method_10062();
         }
      }

      return null;
   }

   private void haveAnIdea(class_1309 owner) {
      boolean var2 = !(owner instanceof class_1657) || this.bonfie.method_5858(owner) > 144.0;
      boolean var3 = this.bonfie.method_37908().method_8532() % 24000L > 13000L;
      boolean var4 = this.bonfie.method_37908().method_8311(this.bonfie.method_24515());
      if (!var2) {
         class_1657 var5 = (class_1657)owner;
         if (this.bonfie.method_37908().method_8419() && !var4 && this.bonfie.method_6051().method_43048(2) == 0) {
            this.bonfie.requestAction("look_around");
            this.say(var5, "rain");
         } else if (var3 && var4 && this.bonfie.method_6051().method_43048(2) == 0) {
            this.bonfie.requestAction("stargaze");
            this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() + 12.0, this.bonfie.method_23321());
            this.say(var5, "stars");
         } else {
            if (this.bonfie.method_6051().method_43048(4) == 0) {
               class_2338 var6 = this.findCampfire();
               if (var6 != null) {
                  this.campfire = var6;
                  this.act = wF.CAMPFIRE;
                  return;
               }
            }

            if (this.nextFlower < 0) {
               this.nextFlower = this.bonfie.field_6012 + 18000;
            }

            if (this.bonfie.field_6012 >= this.nextFlower && this.bonfie.method_6051().method_43048(3) == 0) {
               this.nextFlower = this.bonfie.field_6012 + 18000;
               this.giveFlower(var5);
            } else {
               String var7 = this.bonfie.getFacts().recall();
               if (var7 != null && this.bonfie.method_6051().method_43048(3) == 0) {
                  this.bonfie.sayTo(var5, var7, SpeechPriority.AMBIENT, "facts/recall");
               } else if (this.bonfie.method_6051().method_43048(3) != 0 || !ci.hasAnything(this.bonfie) || !ci.tryRecallAny(this.bonfie, var5)) {
                  switch (this.bonfie.method_6051().method_43048(var3 ? 4 : 3)) {
                     case 0:
                        this.bonfie.startTempSit(240);
                        this.say(var5, "sit");
                        break;
                     case 1:
                        this.bonfie.requestAction("hug");
                        this.bonfie.triggerBlushFace(80);
                        this.say(var5, "hug");
                        Ed.onPositiveInteraction(this.bonfie, 2.5F);
                        this.bonfie.setMoodReason(MoodReason.TOGETHER);
                        break;
                     case 2:
                     default:
                        this.bonfie.requestAction("think_pose");
                        this.say(var5, "ask");
                        break;
                     case 3:
                        this.bonfie.requestAction("stretch");
                        this.bonfie.startTempSit(480);
                        this.say(var5, "doze");
                  }
               }
            }
         }
      } else {
         if (var3 && var4) {
            this.bonfie.requestAction("stargaze");
            this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() + 12.0, this.bonfie.method_23321());
         } else if (this.bonfie.method_6051().method_43048(2) == 0) {
            this.bonfie.startTempSit(240);
         } else {
            this.bonfie.requestAction("look_around");
         }
      }
   }

   private void say(class_1657 player, String kind) {
      String var3 = kind + ci.girlId(this.bonfie);
      String[] var4 = new String[]{
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var3),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var3),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var3)
      };
      String var5 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","rest/">(kind);
      SpeechPriority var6 = kind.startsWith("follow_") ? SpeechPriority.REACTION : SpeechPriority.AMBIENT;
      this.bonfie.sayTo(player, co.pick(this.bonfie, var5, var4), var6, var5);
   }

   private void giveFlower(class_1657 player) {
      class_1799 var2 = new class_1799(FLOWERS[this.bonfie.method_6051().method_43048(FLOWERS.length)]);
      this.bonfie.requestAction("gift_soft");
      this.bonfie.triggerBlushFace(80);
      player.method_31548().method_7398(var2);
      this.say(player, "flower");
      Ed.onPositiveInteraction(this.bonfie, 2.5F);
      this.bonfie.setMoodReason(MoodReason.TOGETHER);
   }

   private void tickCampfire() {
      if (this.campfire != null) {
         this.campfireTicks++;
         double var1 = this.campfire.method_10263() + 0.5;
         double var3 = this.campfire.method_10264() + 0.5;
         double var5 = this.campfire.method_10260() + 0.5;
         this.bonfie.method_5988().method_20248(var1, var3, var5);
         if (this.bonfie.method_5649(var1, var3, var5) > 4.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6337(var1, this.campfire.method_10264(), var5, 0.6);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie.requestAction("warm_hands");
            this.bonfie.triggerWarmBlushFace(60);
            if (this.bonfie.method_35057() instanceof class_1657 var7 && this.bonfie.method_5858(var7) < 144.0) {
               this.say(var7, "campfire");
            }

            Ed.onPositiveInteraction(this.bonfie, 2.0F);
            this.campfire = null;
         }
      }
   }
}
