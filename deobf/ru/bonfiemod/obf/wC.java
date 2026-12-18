package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class wC extends class_1352 {
   private int nextAskTick;
   private static final int REPATH_INTERVAL = 10;
   private int pauseTicks;
   private Dp topic;
   private static final int APPROACH_TIMEOUT = 240;
   public static final String NODE_PREFIX = "question:";
   private static final double REACH_SQ = 3.0;
   private static final int PAUSE_TICKS = 20;
   private final GirlEntity bonfie;
   private static final int FIRST_GAP = 2400;
   private static final int MIN_GAP = 24000;
   private static final Map<UUID, Integer> PLAYER_NEXT = new HashMap<>();
   private static final double START_RANGE_SQ = 324.0;
   private int approachTicks;
   private static final int EXTRA_GAP = 24000;
   private static final int PLAYER_GAP = 12000;
   private int repathTimer;
   private boolean asked;

   public boolean method_6264() {
      if (this.bonfie.isPoweredOff()) {
         return false;
      } else if (this.bonfie.field_6012 >= this.nextAskTick && this.isCalm()) {
         class_1309 var1 = this.bonfie.method_35057();
         if (var1 == null) {
            return false;
         } else if (var1.method_37908() != this.bonfie.method_37908()) {
            return false;
         } else if (this.bonfie.method_5858(var1) > 324.0) {
            return false;
         } else if (var1 instanceof class_1657 var2 && !this.bonfie.mayDisturb(var2)) {
            return false;
         } else {
            if (var1.method_5682() != null) {
               Integer var3 = PLAYER_NEXT.get(var1.method_5667());
               if (var3 != null && var1.method_5682().method_3780() < var3) {
                  return false;
               }
            }

            this.topic = this.bonfie.getFacts().nextQuestion();
            return this.topic != null;
         }
      } else {
         return false;
      }
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.topic = null;
      this.nextAskTick = this.bonfie.field_6012 + 24000 + this.bonfie.method_6051().method_43048(24000);
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
      this.pauseTicks = 20;
      this.asked = false;
   }

   public boolean method_6266() {
      class_1309 var1 = this.bonfie.method_35057();
      return !this.bonfie.isPoweredOff()
         && !this.asked
         && this.topic != null
         && this.isCalm()
         && this.approachTicks < 240
         && var1 != null
         && var1.method_37908() == this.bonfie.method_37908()
         && !(var1 instanceof class_1657 var2 && !this.bonfie.mayDisturb(var2));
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
            && !this.bonfie.isStormScared()
            && !this.bonfie.isComplexAnimationPlaying()
            && !Bn.playing(this.bonfie)
            && !rV.playing(this.bonfie)
            && !rC.playing(this.bonfie);
   }

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_35057();
      if (var1 != null && this.topic != null) {
         if (var1 instanceof class_1657 var2 && !this.bonfie.mayDisturb(var2)) {
            this.asked = true;
         } else {
            this.approachTicks++;
            this.bonfie.method_5988().method_6226(var1, 30.0F, 30.0F);
            if (this.bonfie.method_5858(var1) > 3.0) {
               if (--this.repathTimer <= 0) {
                  this.repathTimer = 10;
                  this.bonfie.method_5942().method_6335(var1, 0.7);
               }
            } else {
               this.bonfie.method_5942().method_6340();
               if (this.pauseTicks == 20) {
                  this.bonfie.requestAction("think_pose");
               }

               if (--this.pauseTicks <= 0) {
                  this.asked = true;
                  if (var1 instanceof class_3222 var7) {
                     if (var7.method_5682() != null) {
                        PLAYER_NEXT.put(var7.method_5667(), var7.method_5682().method_3780() + 12000);
                     }

                     sc var3 = new sc();
                     var3.id = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","question:">(this.topic.getId());
                     var3.text = this.topic.questionKey(this.bonfie.girlAssetId());
                     ArrayList var4 = new ArrayList();

                     for (int var5 = 0; var5 < 3; var5++) {
                        sb var6 = new sb();
                        var6.label = this.topic.answerKey(var5);
                        var4.add(var6);
                     }

                     var3.options = var4;
                     this.bonfie.markMenuFocus(var7);
                     Ev.sendDialogueLine(var7, this.bonfie.method_5628(), var3);
                     this.bonfie.playTalkSound();
                  }
               }
            }
         }
      }
   }

   public wC(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
      this.nextAskTick = 2400;
   }
}
