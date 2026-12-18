package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1428;
import net.minecraft.class_1429;
import net.minecraft.class_1430;
import net.minecraft.class_1472;
import net.minecraft.class_3218;
import net.minecraft.class_1352.class_4134;

public class vm extends class_1352 {
   static final int REPATH_INTERVAL = 10;
   static final double FEED_DISTANCE_SQ = 4.0;
   int repathTimer;
   static final double SEARCH_RADIUS = 12.0;
   static final int APPROACH_TIMEOUT = 300;
   static final int FEED_COOLDOWN = 800;
   final GirlEntity bonfie;
   class_1429 target;
   int approachTicks;
   static final String[] FEED_LINES = new String[]{
      "bonfie.feed_wild_animals_goal.1",
      "bonfie.feed_wild_animals_goal.2",
      "bonfie.feed_wild_animals_goal.3",
      "bonfie.feed_wild_animals_goal.4",
      "bonfie.feed_wild_animals_goal.5"
   };
   int cooldown;
   static final double LOSE_DISTANCE_SQ = 400.0;

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isModeAllowed()) {
         return false;
      } else {
         List<net.minecraft.class_1429> var1 = this.bonfie
            .method_37908()
            .method_8390(class_1429.class, this.bonfie.method_5829().method_1014(12.0), e -> e.method_5805() && isFeedable(e));
         if (var1.isEmpty()) {
            return false;
         } else {
            this.target = (class_1429)var1.get(this.bonfie.method_6051().method_43048(var1.size()));
            return true;
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
   }

   public boolean method_6266() {
      return this.target != null
         && this.target.method_5805()
         && this.approachTicks < 300
         && this.bonfie.method_5858(this.target) < 400.0
         && this.isModeAllowed();
   }

   public void method_6270() {
      this.target = null;
      this.bonfie.method_5942().method_6340();
   }

   static boolean isFeedable(class_1429 a) {
      return a instanceof class_1428 || a instanceof class_1472 || a instanceof class_1430;
   }

   boolean isModeAllowed() {
      if (this.bonfie.isLyingInBed() || this.bonfie.method_24345() || this.bonfie.isDancing()) {
         return false;
      } else {
         return this.bonfie.method_5968() != null ? false : this.bonfie.isWanderLife();
      }
   }

   public vm(GirlEntity bonfie) {
      this.bonfie = bonfie;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   void feed() {
      this.bonfie.method_5942().method_6340();
      this.bonfie.requestAction("feed_pet");
      if (this.target.method_6032() < this.target.method_6063()) {
         this.target.method_6025(2.0F);
      }

      if (this.bonfie.method_37908() instanceof class_3218 var1) {
         var1.method_14199(EW.CONTACT_HEART, this.target.method_23317(), this.target.method_23323(0.8), this.target.method_23321(), 4, 0.25, 0.25, 0.25, 0.02);
      }

      this.bonfie.speakToOwner(FEED_LINES[this.bonfie.method_6051().method_43048(FEED_LINES.length)], 800);
   }

   public void method_6268() {
      if (this.target != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_35111(this.target);
         if (this.bonfie.method_5858(this.target) > 4.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6335(this.target, 0.9);
            }
         } else {
            this.feed();
            this.cooldown = 800;
            this.target = null;
         }
      }
   }
}
