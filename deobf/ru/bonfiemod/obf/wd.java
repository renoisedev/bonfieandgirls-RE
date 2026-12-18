package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class wd extends class_1352 {
   private int approachTicks;
   private final GirlEntity bonfie;
   private static final int EXTRA_GAP = 12000;
   private static final double START_RANGE_SQ = 576.0;
   private Dk episode;
   private static final int APPROACH_TIMEOUT = 240;
   private static final double REACH_SQ = 3.0;
   private int pauseTicks;
   private static final int REPATH_INTERVAL = 10;
   private static final int PAUSE_TICKS = 25;
   private static final int MIN_GAP = 18000;
   private int repathTimer;
   private boolean told;
   private int nextSceneTick;

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_35057();
      if (var1 != null && this.episode != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_6226(var1, 30.0F, 30.0F);
         if (this.bonfie.method_5858(var1) > 3.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6335(var1, 0.7);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            if (this.pauseTicks == 25) {
               this.bonfie.requestAction("think_pose");
            }

            if (--this.pauseTicks <= 0) {
               if (var1 instanceof class_1657 var2) {
                  ci.tellScene(this.bonfie, var2, this.episode, false, "memory/scene");
                  this.bonfie.playTalkSound();
               }

               this.told = true;
            }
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

   public wd(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
      this.nextSceneTick = 18000;
   }

   public boolean method_6266() {
      return !this.told && this.episode != null && this.isCalm() && this.approachTicks < 240 && this.bonfie.method_35057() != null;
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.episode = null;
      this.nextSceneTick = this.bonfie.field_6012 + 18000 + this.bonfie.method_6051().method_43048(12000);
   }

   public boolean method_6264() {
      if (this.bonfie.field_6012 < this.nextSceneTick) {
         return false;
      } else if (!this.isCalm()) {
         return false;
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         if (var1 != null && !(this.bonfie.method_5858(var1) > 576.0)) {
            if (var1 instanceof class_1657 var2 && ci.ready(this.bonfie, var2)) {
               this.episode = this.bonfie.getMemory().recall();
               return this.episode != null;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
      this.pauseTicks = 25;
      this.told = false;
   }
}
