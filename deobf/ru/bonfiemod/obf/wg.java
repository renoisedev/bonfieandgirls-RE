package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.mood.MoodReason;

public class wg extends class_1352 {
   private static final double ARRIVED_SQ = 9.0;
   private static final int EXTRA_GAP = 36000;
   private static final int TOUR_LIMIT = 3600;
   private int tourTicks;
   private static final int PATIENCE_TICKS = 600;
   private static final double LEASH = 12.0;
   private wf stage;
   private static final int REPATH_INTERVAL = 10;
   private class_2338 target;
   private int nextTourTick;
   private static final int MIN_GAP = 36000;
   private int repathTimer;
   private Dk episode;
   private int waitingTicks;
   private final GirlEntity bonfie;
   private static final double CALL_SQ = 4.0;
   private static final double MAX_DISTANCE = 160.0;

   private void say(class_1657 player, String kind, SpeechPriority priority) {
      String var4 = kind + ci.girlId(this.bonfie);
      String[] var5 = new String[]{
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var4),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var4),
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","3">(var4)
      };
      String var6 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","tour/">(kind);
      String var7 = co.pick(this.bonfie, var6, var5);
      this.bonfie.sayTo(player, var7, priority, var6);
   }

   public static String[] kinds() {
      return new String[]{"invite", "arrived", "give_up"};
   }

   public boolean method_6264() {
      if (this.bonfie.field_6012 >= this.nextTourTick && this.isCalm()) {
         class_1309 var1 = this.bonfie.method_35057();
         if (var1 == null || this.bonfie.method_5858(var1) > 576.0) {
            return false;
         } else if (this.bonfie.hasMarker()) {
            return false;
         } else {
            this.episode = this.pickWalkableEpisode();
            return this.episode != null;
         }
      } else {
         return false;
      }
   }

   private void arrive(class_1309 owner) {
      this.stage = wf.TELL;
      this.bonfie.method_5942().method_6340();
      this.bonfie.clearMarker();
      this.bonfie.method_5988().method_6226(owner, 30.0F, 30.0F);
      this.bonfie.requestAction("look_around");
      if (owner instanceof class_1657 var2) {
         this.say(var2, "arrived", SpeechPriority.RESPONSE);
         ci.tellScene(this.bonfie, var2, this.episode, true, "memory/tour");
      }

      Ed.onStoryInteraction(this.bonfie, 3.0F, 8.0F);
      this.bonfie.setMoodReason(MoodReason.TOGETHER);
   }

   public wg(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
      this.nextTourTick = 36000;
   }

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_35057();
      if (var1 != null && this.target != null && this.stage != null) {
         this.tourTicks++;
         switch (this.stage) {
            case CALL:
               this.tickCall(var1);
               break;
            case LEAD:
               this.tickLead(var1);
            case TELL:
         }
      }
   }

   private void tickLead(class_1309 owner) {
      double var2 = this.bonfie.method_5649(this.target.method_10263() + 0.5, this.target.method_10264() + 0.5, this.target.method_10260() + 0.5);
      if (var2 <= 9.0) {
         this.arrive(owner);
      } else if (this.bonfie.method_5858(owner) > 144.0) {
         this.waitingTicks++;
         this.bonfie.method_5942().method_6340();
         this.bonfie.method_5988().method_6226(owner, 30.0F, 30.0F);
      } else {
         this.waitingTicks = 0;
         if (--this.repathTimer <= 0) {
            this.repathTimer = 10;
            this.bonfie.method_5942().method_6337(this.target.method_10263() + 0.5, this.target.method_10264(), this.target.method_10260() + 0.5, 0.75);
         }
      }
   }

   private boolean isCalm() {
      BonfieMode var1 = this.bonfie.getMode();
      return var1 != BonfieMode.FOLLOW && var1 != BonfieMode.REST && var1 != BonfieMode.WANDER
         ? false
         : this.bonfie.method_5968() == null
            && !this.bonfie.hasRider()
            && !this.bonfie.isHeldStill()
            && !this.bonfie.method_24345()
            && !this.bonfie.isLyingInBed()
            && !this.bonfie.isStormScared();
   }

   public boolean method_6266() {
      return this.stage != null
         && this.episode != null
         && this.isCalm()
         && this.tourTicks < 3600
         && this.waitingTicks < 600
         && this.bonfie.method_35057() != null;
   }

   public void method_6269() {
      this.stage = wf.CALL;
      this.target = this.episode.pos();
      this.tourTicks = 0;
      this.waitingTicks = 0;
      this.repathTimer = 0;
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.bonfie.clearMarker();
      if (this.stage != wf.TELL && this.bonfie.method_35057() instanceof class_1657 var1 && this.episode != null && this.waitingTicks >= 600) {
         this.say(var1, "give_up", SpeechPriority.AMBIENT);
      }

      this.stage = null;
      this.episode = null;
      this.target = null;
      this.nextTourTick = this.bonfie.field_6012 + 36000 + this.bonfie.method_6051().method_43048(36000);
   }

   private Dk pickWalkableEpisode() {
      String var1 = this.bonfie.method_37908().method_27983().method_29177().toString();
      Dk var2 = null;

      for (Dk var4 : this.bonfie.getMemory().all()) {
         if (var4.dimension().equals(var1) && this.bonfie.getMemory().daysSince(var4) >= 1L) {
            double var5 = Math.sqrt(var4.pos().method_10262(this.bonfie.method_24515()));
            if (!(var5 < 12.0) && !(var5 > 160.0) && (var2 == null || var4.kind().getWeight() > var2.kind().getWeight())) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   private void tickCall(class_1309 owner) {
      this.bonfie.method_5988().method_6226(owner, 30.0F, 30.0F);
      if (this.bonfie.method_5858(owner) > 4.0) {
         if (--this.repathTimer <= 0) {
            this.repathTimer = 10;
            this.bonfie.method_5942().method_6335(owner, 0.7);
         }
      } else {
         this.bonfie.method_5942().method_6340();
         if (owner instanceof class_1657 var2) {
            this.say(var2, "invite", SpeechPriority.RESPONSE);
            this.bonfie.requestAction("wave");
            this.bonfie.playTalkSound();
         }

         this.bonfie.setBlockMarker(this.target);
         this.stage = wf.LEAD;
         this.repathTimer = 0;
      }
   }
}
