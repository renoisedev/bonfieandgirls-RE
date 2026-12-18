package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2272;
import net.minecraft.class_2338;
import net.minecraft.class_2354;
import net.minecraft.class_2389;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3830;
import net.minecraft.class_3922;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.home.RoomStatus;

public class vX extends class_1352 {
   private int snackCooldown;
   private int actionTimer;
   private int strollRepath;
   private int strollRoom;
   private int strollRoomTicks;
   private int dressCooldown;
   private static final int LEAN_MAX_TICKS = 200;
   private int bookshelfStudyTicks;
   private int berryApproachDeadline;
   private int cooldown;
   private int envObserveCooldown;
   private static final int STROLL_REPATH_INTERVAL = 20;
   private static final String[] FLOWER_LINES = new String[]{
      "bonfie.idle_wander_goal.20",
      "bonfie.idle_wander_goal.21",
      "bonfie.idle_wander_goal.22",
      "bonfie.idle_wander_goal.23",
      "bonfie.idle_wander_goal.24",
      "bonfie.idle_wander_goal.25",
      "bonfie.idle_wander_goal.26",
      "bonfie.idle_wander_goal.27"
   };
   private int cakeCooldown;
   private int flowerCooldown;
   private int leanCooldown;
   private class_2338 berryTarget;
   private int bookshelfCooldown;
   private class_2338 leanTargetBlock;
   private int thinkCooldown;
   private int berryCooldown;
   private static final String[] BERRY_LINES = new String[]{"bonfie.idle_wander_goal.7", "bonfie.idle_wander_goal.8", "bonfie.idle_wander_goal.9"};
   private int leanTicksLeft;
   private static final int STROLL_ARRIVE_TICKS = 400;
   private final GirlEntity bonfie;
   private int greetCooldown;
   private class_2338 bookshelfTarget;
   private int bookshelfDeadline;
   private int flowerDeadline;
   private boolean bookTiltLeft;
   private int leanApproachDeadline;
   private boolean heldPropActive;
   private static final String[] BOOK_LINES = new String[]{
      "bonfie.idle_wander_goal.10",
      "bonfie.idle_wander_goal.11",
      "bonfie.idle_wander_goal.12",
      "bonfie.idle_wander_goal.13",
      "bonfie.idle_wander_goal.14",
      "bonfie.idle_wander_goal.15",
      "bonfie.idle_wander_goal.16",
      "bonfie.idle_wander_goal.17",
      "bonfie.idle_wander_goal.18",
      "bonfie.idle_wander_goal.19"
   };
   private static final String[] EAT_LINES = new String[]{"bonfie.idle_wander_goal.4", "bonfie.idle_wander_goal.5", "bonfie.idle_wander_goal.6"};
   private int earTwitchCooldown;
   private class_2338 flowerTarget;
   private int flowerStudyTicks;
   private static final List<String> IDLE_ACTIONS = List.of(
      "look_around", "think_pose", "nod_smile", "head_tilt_left", "head_tilt_right", "stretch", "fix_hair", "examine_ground"
   );
   private static final int LEAN_MIN_TICKS = 80;
   private int bookTiltTimer;

   private boolean strollToRoom() {
      BI var1 = BL.forOwner(this.bonfie);
      if (var1 != null && !var1.rooms().isEmpty()) {
         this.strollRoom = 0;
         int var2 = this.bonfie.getWanderRadius();
         ArrayList var3 = new ArrayList();

         for (BM var5 : var1.rooms()) {
            if (var5.status() != RoomStatus.UNSET && var5.center().method_19771(this.bonfie.method_24515(), var2) && !var5.contains(this.bonfie.method_24515())
               )
             {
               var3.add(var5);
            }
         }

         if (var3.isEmpty()) {
            return false;
         } else {
            BM var7 = (BM)var3.get(this.bonfie.method_6051().method_43048(var3.size()));
            class_2338 var8 = var7.center();
            class_2338 var6 = xq.landingSpotNear(this.bonfie, var8, 3);
            if (var6 == null) {
               return false;
            } else if (!this.bonfie.method_5942().method_6337(var6.method_10263() + 0.5, var6.method_10264(), var6.method_10260() + 0.5, 0.45)) {
               return false;
            } else {
               this.strollRoom = var7.id();
               this.strollRoomTicks = 400;
               this.strollRepath = 20;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public boolean method_6266() {
      return this.isIdleAllowed();
   }

   private boolean isIdleAllowed() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_6172()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && !this.bonfie.isComplexAnimationPlaying()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }

   public boolean method_6264() {
      return this.isIdleAllowed();
   }

   private String pickIdleAction() {
      return this.bonfie.isBaseBonfie() && this.bonfie.method_6051().method_43048(IDLE_ACTIONS.size() + 1) == 0 && this.bonfie.bunnyPawsReady()
         ? "bunny_paws"
         : IDLE_ACTIONS.get(this.bonfie.method_6051().method_43048(IDLE_ACTIONS.size()));
   }

   public void method_6268() {
      if (this.greetCooldown > 0) {
         this.greetCooldown--;
      }

      if (this.thinkCooldown > 0) {
         this.thinkCooldown--;
      }

      if (this.leanCooldown > 0) {
         this.leanCooldown--;
      }

      if (this.earTwitchCooldown > 0) {
         this.earTwitchCooldown--;
      }

      if (this.envObserveCooldown > 0) {
         this.envObserveCooldown--;
      }

      if (this.cakeCooldown > 0) {
         this.cakeCooldown--;
      }

      if (this.snackCooldown > 0) {
         this.snackCooldown--;
      }

      if (this.berryCooldown > 0) {
         this.berryCooldown--;
      }

      if (this.bookshelfCooldown > 0) {
         this.bookshelfCooldown--;
      }

      if (this.flowerCooldown > 0) {
         this.flowerCooldown--;
      }

      if (this.dressCooldown > 0) {
         this.dressCooldown--;
      }

      if (!this.tickRoomVoice()) {
         if (this.bookshelfTarget != null) {
            this.tickBookshelf();
         } else if (this.flowerTarget != null) {
            this.tickFlower();
         } else if (this.leanTicksLeft > 0) {
            this.leanTicksLeft--;
            this.bonfie.method_5942().method_6340();
            if (this.leanTicksLeft <= 0) {
               this.bonfie.stopLeaning();
            }
         } else {
            if (this.earTwitchCooldown <= 0 && this.bonfie.method_6051().method_43048(300) == 0) {
               int var1 = this.bonfie.method_6051().method_43048(10);
               String var2 = var1 < 4 ? "ear_twitch_right" : (var1 < 8 ? "ear_twitch_left" : "ear_twitch_both");
               this.bonfie.requestAction(var2);
               this.earTwitchCooldown = 400 + this.bonfie.method_6051().method_43048(400);
            }

            List var13 = this.bonfie.method_37908().method_8390(class_1657.class, this.bonfie.method_5829().method_1014(6.0), p -> !p.method_7325());
            if (!var13.isEmpty()) {
               this.bonfie.method_5988().method_35111((class_1297)var13.get(0));
               if (this.thinkCooldown <= 0 && this.actionTimer <= 0 && this.bonfie.method_6051().method_43048(4) == 0) {
                  this.bonfie.requestAction("think_pose");
                  this.thinkCooldown = 600;
                  this.actionTimer = 60;
                  return;
               }

               if (this.greetCooldown <= 0 && this.actionTimer <= 0) {
                  for (class_1657 var19 : var13) {
                     this.bonfie.noteLongAbsenceReunion(var19);
                  }

                  if (this.bonfie.isBaseBonfie() && this.bonfie.method_6051().method_43048(4) == 0) {
                     this.bonfie.turnToFace((class_1297)var13.get(0));
                     this.bonfie.requestJoinGreeting();
                  } else {
                     String[] var17 = new String[]{"wave", "wink", "blow_kiss", "air_kiss"};
                     this.bonfie.requestAction(var17[this.bonfie.method_6051().method_43048(var17.length)]);
                  }

                  this.greetCooldown = 300;
                  return;
               }
            }

            if (this.actionTimer > 0) {
               if (--this.actionTimer == 0 && this.heldPropActive) {
                  this.bonfie.setHeldVisual((byte)0);
                  this.heldPropActive = false;
               }
            } else if (this.cooldown > 0) {
               this.cooldown--;
            } else if (this.cakeCooldown <= 0 && this.tryEatCakeOnTable()) {
               this.cakeCooldown = 4800;
            } else if (this.envObserveCooldown <= 0 && this.tryWarmHandsNearFire()) {
               this.envObserveCooldown = 3600;
            } else if (this.envObserveCooldown <= 0 && this.tryStargaze()) {
               this.envObserveCooldown = 6000;
            } else if (this.berryTarget != null) {
               if (--this.berryApproachDeadline <= 0) {
                  this.berryTarget = null;
                  this.berryCooldown = 400;
               } else if (this.tickBerryApproach()) {
                  this.berryTarget = null;
                  this.berryCooldown = 1200 + this.bonfie.method_6051().method_43048(1200);
               }
            } else if (this.berryCooldown > 0 || !this.tryStartBerries()) {
               if (this.bookshelfCooldown > 0 || !this.tryStartBookshelf()) {
                  if (this.flowerCooldown > 0 || !this.tryStartFlower()) {
                     if (this.dressCooldown <= 0 && this.bonfie.method_6051().method_43048(4) == 0) {
                        this.bonfie.requestAction("fix_dress");
                        this.actionTimer = 52;
                        this.dressCooldown = 2400 + this.bonfie.method_6051().method_43048(2400);
                     } else if (this.snackCooldown <= 0 && this.bonfie.method_6051().method_43048(3) == 0 && this.trySnack()) {
                        this.snackCooldown = 1200 + this.bonfie.method_6051().method_43048(1200);
                     } else {
                        if (this.leanTargetBlock != null) {
                           if (--this.leanApproachDeadline > 0) {
                              if (this.tryFinishLeanApproach()) {
                                 this.leanCooldown = 2400;
                                 this.leanTargetBlock = null;
                                 return;
                              }

                              return;
                           }

                           this.leanTargetBlock = null;
                        }

                        if (this.leanCooldown > 0 || this.bonfie.method_6051().method_43048(2) != 0 || !this.tryStartLean()) {
                           if (this.bonfie.method_5942().method_6357()) {
                              if (this.bonfie.method_6051().method_43056()) {
                                 String var15 = this.bonfie.method_6051().method_43056() ? this.bonfie.playIdleGesture() : null;
                                 String var18 = var15 != null ? var15 : this.pickIdleAction();
                                 if (var18 != null) {
                                    if (var15 == null) {
                                       this.bonfie.requestAction(var18);
                                    }

                                    this.actionTimer = Math.max(60, GirlEntity.lengthOf(var18));
                                 }
                              } else if (this.bonfie.method_6051().method_43048(3) == 0 && this.strollToRoom()) {
                                 this.cooldown = 140 + this.bonfie.method_6051().method_43048(200);
                              } else {
                                 class_2338 var14 = this.bonfie.getHomePos().orElse(this.bonfie.method_24515());
                                 int var3 = this.bonfie.getWanderRadius();
                                 int[] var4 = new int[]{4, 10, 30};
                                 int var5 = Math.min(var4[this.bonfie.method_6051().method_43048(var4.length)], var3);
                                 double var6 = this.bonfie.method_6051().method_43058() * Math.PI * 2.0;
                                 int var8 = this.bonfie.method_24515().method_10263() + (int)Math.round(Math.cos(var6) * var5);
                                 int var9 = this.bonfie.method_24515().method_10260() + (int)Math.round(Math.sin(var6) * var5);
                                 int var10 = class_3532.method_15340(var8 - var14.method_10263(), -var3, var3);
                                 int var11 = class_3532.method_15340(var9 - var14.method_10260(), -var3, var3);
                                 class_243 var12 = class_243.method_24955(var14.method_10069(var10, 0, var11));
                                 this.bonfie.method_5942().method_6337(var12.field_1352, var12.field_1351, var12.field_1350, 0.45);
                              }

                              this.cooldown = 140 + this.bonfie.method_6051().method_43048(200);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void finishFlower() {
      this.flowerTarget = null;
      this.flowerCooldown = 2400 + this.bonfie.method_6051().method_43048(2400);
   }

   private boolean tryEatCakeOnTable() {
      class_2338 var1 = this.bonfie.method_24515();

      for (class_2338 var3 : class_2338.method_10097(var1.method_10069(-6, -2, -6), var1.method_10069(6, 2, 6))) {
         class_2680 var4 = this.bonfie.method_37908().method_8320(var3);
         if (var4.method_26204() instanceof class_2272) {
            class_2338 var5 = var3.method_10074();
            class_2680 var6 = this.bonfie.method_37908().method_8320(var5);
            boolean var7 = var6.method_26164(class_3481.field_15469)
               || var6.method_26164(class_3481.field_16584)
               || var6.method_26164(class_3481.field_15504)
               || var6.method_26204() == class_2246.field_10161;
            if (var7) {
               class_2338 var8 = var3.method_10062();
               double var9 = this.bonfie.method_24515().method_10262(var8);
               if (var9 > 2.5) {
                  this.bonfie.method_5942().method_6337(var8.method_10263() + 0.5, var8.method_10264(), var8.method_10260() + 0.5, 0.7);
                  this.actionTimer = 30;
                  return true;
               }

               this.bonfie.method_5988().method_20248(var8.method_10263() + 0.5, var8.method_10264() + 0.5, var8.method_10260() + 0.5);
               this.bonfie.requestAction("eat_cake");
               if (this.bonfie.method_37908() instanceof class_3218 var11) {
                  int var13 = (Integer)var4.method_11654(class_2272.field_10739);
                  if (var13 < 6) {
                     var11.method_8501(var8, (class_2680)var4.method_11657(class_2272.field_10739, var13 + 1));
                  } else {
                     var11.method_22352(var8, false);
                  }
               }

               this.actionTimer = 72;
               return true;
            }
         }
      }

      return false;
   }

   private boolean tryStartBerries() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-8, -3, -8), var1.method_10069(8, 3, 8))) {
         if (this.isRipeBush(var6)) {
            double var7 = var1.method_10262(var6);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      if (var2 == null) {
         this.berryCooldown = 300;
         return false;
      } else {
         this.berryTarget = var2;
         this.berryApproachDeadline = 300;
         return this.tickBerryApproach();
      }
   }

   private boolean tryStargaze() {
      long var1 = this.bonfie.method_37908().method_8532() % 24000L;
      boolean var3 = var1 > 13000L && var1 < 23000L;
      if (!var3) {
         return false;
      } else if (!this.bonfie.method_37908().method_8311(this.bonfie.method_24515())) {
         return false;
      } else if (this.bonfie.method_6051().method_43048(3) != 0) {
         return false;
      } else {
         this.bonfie.method_5942().method_6340();
         this.bonfie.method_5988().method_20248(this.bonfie.method_23317(), this.bonfie.method_23318() + 30.0, this.bonfie.method_23321());
         this.bonfie.requestAction("stargaze");
         this.actionTimer = 90;
         return true;
      }
   }

   private boolean tryStartLean() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-4, 0, -4), var1.method_10069(4, 1, 4))) {
         class_2680 var7 = this.bonfie.method_37908().method_8320(var6);
         class_2248 var8 = var7.method_26204();
         boolean var9 = var7.method_26234(this.bonfie.method_37908(), var6)
            || var8 instanceof class_2354
            || var8 instanceof class_2389
            || var8 == class_2246.field_10576;
         if (var9) {
            double var10 = var1.method_10262(var6);
            if (var10 < var3) {
               var3 = var10;
               var2 = var6.method_10062();
            }
         }
      }

      if (var2 == null) {
         return false;
      } else {
         this.leanTargetBlock = var2;
         this.leanApproachDeadline = 200;
         return this.tryFinishLeanApproach();
      }
   }

   public void method_6269() {
      this.cooldown = 60;
      this.leanTicksLeft = 0;
   }

   private boolean tryStartBookshelf() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-8, -3, -8), var1.method_10069(8, 3, 8))) {
         if (this.isBookshelf(var6)) {
            double var7 = var1.method_10262(var6);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      if (var2 == null) {
         this.bookshelfCooldown = 400;
         return false;
      } else {
         this.bookshelfTarget = var2;
         this.bookshelfDeadline = 300;
         this.bookshelfStudyTicks = 0;
         return true;
      }
   }

   public void method_6270() {
      if (this.leanTicksLeft > 0) {
         this.bonfie.stopLeaning();
         this.leanTicksLeft = 0;
      }

      if (this.heldPropActive) {
         this.bonfie.setHeldVisual((byte)0);
         this.heldPropActive = false;
      }

      this.berryTarget = null;
      this.bookshelfTarget = null;
      this.flowerTarget = null;
   }

   private void tickBookshelf() {
      if (!this.isBookshelf(this.bookshelfTarget)) {
         this.finishBookshelf();
      } else {
         this.bonfie
            .method_5988()
            .method_20248(this.bookshelfTarget.method_10263() + 0.5, this.bookshelfTarget.method_10264() + 0.5, this.bookshelfTarget.method_10260() + 0.5);
         if (this.bookshelfStudyTicks <= 0) {
            if (--this.bookshelfDeadline <= 0) {
               this.finishBookshelf();
            } else if (this.bonfie.method_24515().method_10262(this.bookshelfTarget) > 4.0) {
               if (this.bonfie.method_5942().method_6357()) {
                  class_2338 var1 = this.findStandSpot(this.bookshelfTarget);
                  if (var1 == null) {
                     this.finishBookshelf();
                     return;
                  }

                  this.bonfie.method_5942().method_6337(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, 0.7);
               }
            } else {
               this.bonfie.method_5942().method_6340();
               this.bookshelfStudyTicks = 20 * (8 + this.bonfie.method_6051().method_43048(7));
               this.bookTiltTimer = 0;
               this.bonfie.speakAmbient("idle/book", BOOK_LINES, 600);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            if (--this.bookTiltTimer <= 0) {
               this.bonfie.requestAction(this.bookTiltLeft ? "head_tilt_left" : "head_tilt_right");
               this.bookTiltLeft = !this.bookTiltLeft;
               this.bookTiltTimer = 40 + this.bonfie.method_6051().method_43048(40);
            }

            if (--this.bookshelfStudyTicks <= 0) {
               this.finishBookshelf();
            }
         }
      }
   }

   private boolean isBookshelf(class_2338 pos) {
      class_2248 var2 = this.bonfie.method_37908().method_8320(pos).method_26204();
      return var2 == class_2246.field_10504 || var2 == class_2246.field_40276;
   }

   private void finishBookshelf() {
      this.bookshelfTarget = null;
      this.bookshelfCooldown = 2400 + this.bonfie.method_6051().method_43048(2400);
   }

   private boolean tryWarmHandsNearFire() {
      class_2338 var1 = this.bonfie.method_24515();

      for (class_2338 var3 : class_2338.method_10097(var1.method_10069(-5, -2, -5), var1.method_10069(5, 2, 5))) {
         class_2680 var4 = this.bonfie.method_37908().method_8320(var3);
         class_2248 var5 = var4.method_26204();
         boolean var6 = var5 instanceof class_3922 && (Boolean)var4.method_11654(class_3922.field_17352);
         if (var6) {
            class_2338 var7 = var3.method_10062();
            double var8 = this.bonfie.method_24515().method_10262(var7);
            if (var8 > 4.0) {
               this.bonfie.method_5942().method_6337(var7.method_10263() + 0.5, var7.method_10264(), var7.method_10260() + 0.5, 0.7);
               this.actionTimer = 30;
               return true;
            }

            this.bonfie.method_5942().method_6340();
            this.bonfie.method_5988().method_20248(var7.method_10263() + 0.5, var7.method_10264() + 0.5, var7.method_10260() + 0.5);
            this.bonfie.requestAction("warm_hands");
            this.actionTimer = 80;
            return true;
         }
      }

      return false;
   }

   private class_2338 findStandSpot(class_2338 target) {
      return xq.standingSpotNear(this.bonfie, target);
   }

   private boolean tickBerryApproach() {
      if (!this.isRipeBush(this.berryTarget)) {
         return true;
      } else {
         double var1 = this.bonfie.method_24515().method_10262(this.berryTarget);
         if (var1 > 2.5) {
            if (this.bonfie.method_5942().method_6357()) {
               class_2338 var7 = this.findStandSpot(this.berryTarget);
               if (var7 == null) {
                  return true;
               }

               this.bonfie.method_5942().method_6337(var7.method_10263() + 0.5, var7.method_10264(), var7.method_10260() + 0.5, 0.7);
            }

            this.bonfie
               .method_5988()
               .method_20248(this.berryTarget.method_10263() + 0.5, this.berryTarget.method_10264() + 0.5, this.berryTarget.method_10260() + 0.5);
            return false;
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie
               .method_5988()
               .method_20248(this.berryTarget.method_10263() + 0.5, this.berryTarget.method_10264() + 0.5, this.berryTarget.method_10260() + 0.5);
            this.bonfie.requestAction("examine_ground");
            if (this.bonfie.method_37908() instanceof class_3218 var3) {
               class_2680 var8 = var3.method_8320(this.berryTarget);
               int var5 = (Integer)var8.method_11654(class_3830.field_17000);
               int var6 = var5 >= 3 ? 2 + this.bonfie.method_6051().method_43048(2) : 1 + this.bonfie.method_6051().method_43048(2);
               this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_16998, var6));
               var3.method_8501(this.berryTarget, (class_2680)var8.method_11657(class_3830.field_17000, 1));
            }

            this.bonfie.speakAmbient("idle/berry", BERRY_LINES, 900);
            this.actionTimer = 60;
            return true;
         }
      }
   }

   private void tickFlower() {
      if (!this.isFlower(this.flowerTarget)) {
         this.finishFlower();
      } else {
         this.bonfie
            .method_5988()
            .method_20248(this.flowerTarget.method_10263() + 0.5, this.flowerTarget.method_10264() + 0.5, this.flowerTarget.method_10260() + 0.5);
         if (this.flowerStudyTicks <= 0) {
            if (--this.flowerDeadline <= 0) {
               this.finishFlower();
            } else if (this.bonfie.method_24515().method_10262(this.flowerTarget) > 2.5) {
               if (this.bonfie.method_5942().method_6357()) {
                  class_2338 var1 = this.findStandSpot(this.flowerTarget);
                  if (var1 == null) {
                     this.finishFlower();
                     return;
                  }

                  this.bonfie.method_5942().method_6337(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, 0.7);
               }
            } else {
               this.bonfie.method_5942().method_6340();
               if (this.bonfie.method_6051().method_43056()) {
                  this.bonfie.requestAction("smell_flower");
                  this.flowerStudyTicks = 68;
               } else {
                  this.bonfie.requestAction(this.bonfie.method_6051().method_43056() ? "head_tilt_left" : "head_tilt_right");
                  this.flowerStudyTicks = 80;
               }

               this.bonfie.triggerFlirtFace(50);
               this.bonfie.speakAmbient("idle/flower", FLOWER_LINES, 600);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            if (--this.flowerStudyTicks <= 0) {
               this.finishFlower();
            }
         }
      }
   }

   private boolean tryStartFlower() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-8, -3, -8), var1.method_10069(8, 3, 8))) {
         if (this.isFlower(var6)) {
            double var7 = var1.method_10262(var6);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      if (var2 == null) {
         this.flowerCooldown = 400;
         return false;
      } else {
         this.flowerTarget = var2;
         this.flowerDeadline = 300;
         this.flowerStudyTicks = 0;
         return true;
      }
   }

   private boolean isRipeBush(class_2338 pos) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(pos);
      return var2.method_26204() instanceof class_3830 && (Integer)var2.method_11654(class_3830.field_17000) >= 2;
   }

   private boolean isFlower(class_2338 pos) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(pos);
      return var2.method_26164(class_3481.field_15480) || var2.method_26164(class_3481.field_20338);
   }

   private boolean tryFinishLeanApproach() {
      if (this.leanTargetBlock == null) {
         return false;
      } else {
         class_2338 var1 = this.bonfie.method_24515();
         int var2 = var1.method_10263() - this.leanTargetBlock.method_10263();
         int var3 = var1.method_10260() - this.leanTargetBlock.method_10260();
         int var4 = Math.abs(var2);
         int var5 = Math.abs(var3);
         boolean var6 = var4 == 1 && var3 == 0 || var5 == 1 && var2 == 0;
         if (!var6) {
            class_2338 var16 = xq.standingSpotNear(this.bonfie, this.leanTargetBlock);
            if (var16 != null) {
               this.bonfie.method_5942().method_6337(var16.method_10263() + 0.5, var16.method_10264(), var16.method_10260() + 0.5, 0.8);
            }

            return false;
         } else {
            double var7 = -var2;
            double var9 = -var3;
            double var13 = -var7;
            float var15 = (float)Math.toDegrees(Math.atan2(-var9, var13));
            this.bonfie.method_5942().method_6340();
            this.bonfie.faceYawToward(var15, 8.0F);
            if (!this.bonfie.isSmoothTurnAligned(var15, 7.0F)) {
               return false;
            } else {
               this.leanTicksLeft = 80 + this.bonfie.method_6051().method_43048(120);
               this.bonfie.startLeaning(this.leanTicksLeft);
               return true;
            }
         }
      }
   }

   private boolean tickRoomVoice() {
      if (this.strollRoom == 0) {
         return false;
      } else if (--this.strollRoomTicks <= 0) {
         this.strollRoom = 0;
         return false;
      } else {
         BI var1 = BL.forOwner(this.bonfie);
         if (var1 == null) {
            this.strollRoom = 0;
            return false;
         } else {
            BM var2 = var1.room(this.strollRoom);
            if (var2 == null) {
               this.strollRoom = 0;
               return false;
            } else if (!var2.contains(this.bonfie.method_24515())) {
               if (--this.strollRepath <= 0) {
                  this.strollRepath = 20;
                  class_2338 var4 = var2.center();
                  this.bonfie.method_5942().method_6337(var4.method_10263() + 0.5, var4.method_10264(), var4.method_10260() + 0.5, 0.45);
               }

               this.bonfie
                  .method_5988()
                  .method_20248(var2.center().method_10263() + 0.5, var2.center().method_10264() + 1.0, var2.center().method_10260() + 0.5);
               return true;
            } else {
               this.strollRoom = 0;
               RoomStatus var3 = var1.effectiveStatus(var2);
               if (var3 == RoomStatus.UNSET) {
                  return false;
               } else {
                  this.bonfie.speakRoomLine(var3);
                  return false;
               }
            }
         }
      }
   }

   public vX(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private boolean trySnack() {
      this.bonfie.requestAction("eat");
      this.bonfie.speakAmbient("idle/eat", EAT_LINES, 1200);
      this.actionTimer = 50;
      return true;
   }
}
