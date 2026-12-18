package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1428;
import net.minecraft.class_1429;
import net.minecraft.class_1430;
import net.minecraft.class_1452;
import net.minecraft.class_1463;
import net.minecraft.class_1472;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.home.RoomStatus;

public class uH extends class_1352 {
   private static final int BETWEEN_PAIRS_TICKS = 60;
   private static final int APPROACH_TIMEOUT = 240;
   private static final double GATE_REACH_SQ = 9.0;
   private class_1429 second;
   private int sessionTicks;
   private class_2338 targetGate;
   private static final int GATE_SEARCH_RADIUS = 12;
   private final GirlEntity bonfie;
   private int cooldown;
   private static final int SEARCH_RADIUS = 24;
   private static final int ALL_REST_COOLDOWN = 600;
   private static final int ALL_SESSION_TICKS = 1200;
   private class_1429 first;
   private class_2338 openedGate;
   private int approachTicks;
   private static final int NOTHING_COOLDOWN = 900;
   private int pauseTicks;

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.first = null;
      this.second = null;
      this.targetGate = null;
      this.closeGateBehind(true);
      if (this.isDoingEverything()) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 600);
      }
   }

   private void findPair() {
      this.first = null;
      this.second = null;
      An var1 = this.bonfie.getCareSettings();
      class_2338 var2 = xq.searchCentre(this.bonfie, RoomStatus.FARM, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      class_238 var3 = new class_238(var2).method_1009(24.0, 8.0, 24.0);
      List var4 = this.bonfie
         .method_37908()
         .method_8390(
            class_1429.class,
            var3,
            e -> e.method_5805() && !e.method_6109() && e.method_5618() == 0 && !e.method_6479() && isFarmAnimal(e) && var1.animal().accepts(e.method_5864())
         );
      int var5 = var1.herd();

      for (class_1429 var7 : var4) {
         long var8 = var4.stream().filter(x -> x.getClass() == var7.getClass()).count();
         if (var8 < var5) {
            for (class_1429 var11 : var4) {
               if (var7 != var11 && var11.getClass() == var7.getClass() && !(var7.method_5858(var11) > 100.0)) {
                  this.first = var7;
                  this.second = var11;
                  return;
               }
            }
         }
      }
   }

   private class_2338 findClosedGateToward(class_2338 target) {
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2338 var5 = this.bonfie.method_24515();

      for (class_2338 var7 : class_2338.method_10097(var5.method_10069(-12, -4, -12), var5.method_10069(12, 4, 12))) {
         class_2680 var8 = this.bonfie.method_37908().method_8320(var7);
         if (var8.method_26204() instanceof class_2349 && !(Boolean)var8.method_11654(class_2349.field_11026)) {
            double var9 = var7.method_10262(target) + var7.method_10262(var5) * 0.25;
            if (var9 < var3) {
               var3 = var9;
               var2 = var7.method_10062();
            }
         }
      }

      return var2;
   }

   private boolean isActive() {
      return this.bonfie instanceof xY var1
         && var1.getVariant() == CompanionVariant.FRENNI
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.BREED)
         && Ao.allowed(this.bonfie, BonfieCareTask.BREED);
   }

   public boolean method_6266() {
      return !this.isActive() ? false : !this.isDoingEverything() || this.sessionTicks <= 1200;
   }

   public void method_6269() {
      this.sessionTicks = 0;
      this.pauseTicks = 0;
      this.approachTicks = 0;
      this.targetGate = null;
   }

   private void feedPair() {
      this.bonfie.method_5942().method_6340();
      this.bonfie.method_5988().method_35111(this.first);
      this.bonfie.requestAction("feed_pet");
      this.first.method_6476(600);
      this.second.method_6476(600);
      Ao.produced(this.bonfie, BonfieCareTask.BREED, 1);
      if (this.bonfie.method_37908() instanceof class_3218 var1) {
         var1.method_14199(EW.CONTACT_HEART, this.first.method_23317(), this.first.method_23323(0.8), this.first.method_23321(), 5, 0.3, 0.3, 0.3, 0.02);
      }

      this.bonfie.speakToOwner(class_2561.method_43469("bonfie.msg.bred_animal", new Object[]{this.first.method_5477()}), 800);
      this.first = null;
      this.second = null;
      this.approachTicks = 0;
      this.pauseTicks = 60;
   }

   private boolean isDoingEverything() {
      return this.bonfie.getCareTask() == BonfieCareTask.ALL;
   }

   private void closeGateBehind(boolean force) {
      if (this.openedGate != null) {
         if (force || !(this.openedGate.method_19770(this.bonfie.method_19538()) < 6.25)) {
            class_2680 var2 = this.bonfie.method_37908().method_8320(this.openedGate);
            if (var2.method_26204() instanceof class_2349 && (Boolean)var2.method_11654(class_2349.field_11026)) {
               this.bonfie.method_37908().method_8501(this.openedGate, (class_2680)var2.method_11657(class_2349.field_11026, false));
               this.bonfie.method_37908().method_8396(null, this.openedGate, class_3417.field_14861, class_3419.field_15245, 0.7F, 1.0F);
            }

            this.openedGate = null;
         }
      }
   }

   private void openGate(class_2338 p, class_2680 st) {
      this.bonfie.method_37908().method_8501(p, (class_2680)st.method_11657(class_2349.field_11026, true));
      this.bonfie.method_37908().method_8396(null, p, class_3417.field_14766, class_3419.field_15245, 0.7F, 1.0F);
      this.openedGate = p;
      this.bonfie.method_5942().method_6340();
   }

   private void walkToGate() {
      class_2680 var1 = this.bonfie.method_37908().method_8320(this.targetGate);
      if (!(var1.method_26204() instanceof class_2349)) {
         this.targetGate = null;
      } else if ((Boolean)var1.method_11654(class_2349.field_11026)) {
         this.targetGate = null;
      } else {
         this.bonfie
            .method_5988()
            .method_20248(this.targetGate.method_10263() + 0.5, this.targetGate.method_10264() + 0.5, this.targetGate.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.targetGate.method_10263() + 0.5, this.targetGate.method_10264() + 0.5, this.targetGate.method_10260() + 0.5) <= 9.0) {
            this.openGate(this.targetGate, var1);
            this.targetGate = null;
         } else if (++this.approachTicks > 240) {
            this.targetGate = null;
            this.first = null;
            this.second = null;
         } else {
            if (this.bonfie.method_5942().method_6357()
               && !this.bonfie
                  .method_5942()
                  .method_6337(this.targetGate.method_10263() + 0.5, this.targetGate.method_10264(), this.targetGate.method_10260() + 0.5, 0.85)) {
               this.targetGate = null;
               this.first = null;
               this.second = null;
            }
         }
      }
   }

   public uH(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public static boolean isFarmAnimal(class_1429 e) {
      return e instanceof class_1430 || e instanceof class_1472 || e instanceof class_1452 || e instanceof class_1428 || e instanceof class_1463;
   }

   public void method_6268() {
      this.sessionTicks++;
      this.closeGateBehind(false);
      if (this.pauseTicks > 0) {
         this.pauseTicks--;
      } else {
         if (this.first == null || this.second == null || !this.first.method_5805() || !this.second.method_5805()) {
            this.findPair();
            this.approachTicks = 0;
            if (this.first == null || this.second == null) {
               this.cooldown = xq.cooldownUntil(this.bonfie, 900);
               this.first = null;
               this.second = null;
               return;
            }
         }

         this.openGateNear(this.bonfie.method_24515());
         if (this.targetGate != null) {
            this.walkToGate();
         } else {
            double var1 = this.bonfie.method_5858(this.first);
            if (var1 > 6.0) {
               this.bonfie.method_5988().method_35111(this.first);
               if (++this.approachTicks > 240) {
                  this.first = null;
                  this.second = null;
               } else {
                  if (this.bonfie.method_5942().method_6357() && !this.bonfie.method_5942().method_6335(this.first, 0.85)) {
                     this.targetGate = this.findClosedGateToward(this.first.method_24515());
                     if (this.targetGate == null) {
                        this.first = null;
                        this.second = null;
                     }
                  }
               }
            } else {
               this.feedPair();
            }
         }
      }
   }

   private void openGateNear(class_2338 center) {
      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = 0; var4 <= 1; var4++) {
               class_2338 var5 = center.method_10069(var2, var4, var3);
               class_2680 var6 = this.bonfie.method_37908().method_8320(var5);
               if (var6.method_26204() instanceof class_2349 && !(Boolean)var6.method_11654(class_2349.field_11026)) {
                  this.openGate(var5, var6);
                  return;
               }
            }
         }
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         this.findPair();
         if (this.first != null && this.second != null) {
            return true;
         } else {
            this.cooldown = xq.cooldownUntil(this.bonfie, 900);
            return false;
         }
      }
   }
}
