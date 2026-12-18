package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.Locale;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3414;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public abstract class xc extends class_1352 {
   private static final int NO_STATION_COOLDOWN = 300;
   private int cooldown;
   private static final int SESSION_ITEMS = 3;
   private final Az stand = new Az();
   private int noPath;
   private int madeThisSession;
   private static final int APPROACH_TIMEOUT = 400;
   private static final double REACH_SQ = 6.0;
   private class_2338 stationPos;
   private int craftTicks;
   protected final GirlEntity bonfie;
   private int approachTicks;
   private static final int SEARCH_RADIUS = 24;
   private final BonfieCareTask task;
   private static final int SESSION_REST = 160;
   private final int craftTicksBase;
   private final AH voice;

   protected abstract class_3414 workSound();

   public boolean method_6266() {
      return this.isActive() && this.stationPos != null && this.approachTicks < 400
         ? this.bonfie.getCareTask() != BonfieCareTask.ALL || this.madeThisSession < 3
         : false;
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.stationPos = null;
      if (this.madeThisSession >= 3) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 160);
         this.voice.newPause();
      } else if (this.approachTicks >= 400) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 300);
      }
   }

   protected abstract boolean isStation(class_2248 var1);

   protected void produce(class_1799 stack, class_2561 line) {
      Ao.produced(this.bonfie, this.task, stack.method_7947());
      this.bonfie.addToInventoryOrDrop(stack);
      if (this.bonfie.method_37908() instanceof class_3218 var3 && this.stationPos != null) {
         var3.method_14199(
            EW.CONTACT_HEART,
            this.stationPos.method_10263() + 0.5,
            this.stationPos.method_10264() + 1.0,
            this.stationPos.method_10260() + 0.5,
            4,
            0.2,
            0.2,
            0.2,
            0.02
         );
      }

      this.bonfie.speakToOwner(line, 600);
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else {
         int var1 = xq.cooldownLeft(this.bonfie, this.cooldown);
         if (var1 > 0) {
            this.voice.pause(this.bonfie, var1);
            return false;
         } else {
            this.stationPos = this.findStation();
            if (this.stationPos == null) {
               this.cooldown = xq.cooldownUntil(this.bonfie, 300);
               this.voice.missing(this.bonfie, xq.roomKeyFor(this.bonfie, RoomStatus.WORKSHOP));
               return false;
            } else {
               return true;
            }
         }
      }
   }

   private boolean isActive() {
      return this.allowedFor(this.bonfie)
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(this.task)
         && Ao.allowed(this.bonfie, this.task);
   }

   protected abstract int stationKind();

   protected void produce(class_1799 stack, String lineKey) {
      this.produce(stack, class_2561.method_43471(lineKey));
   }

   protected xc(GirlEntity bonfie, BonfieCareTask task, int craftTicksBase) {
      this.bonfie = bonfiex;
      this.task = taskx;
      this.voice = new AH(taskx.name().toLowerCase(Locale.ROOT));
      this.craftTicksBase = craftTicksBasex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.noPath = 0;
      this.stand.reset();
      this.craftTicks = this.craftTicksBase;
      this.madeThisSession = 0;
   }

   protected abstract void craftOne();

   public void method_6268() {
      if (this.stationPos != null) {
         if (!this.isStation(this.bonfie.method_37908().method_8320(this.stationPos).method_26204())) {
            this.stationPos = null;
         } else {
            double var1 = this.bonfie
               .method_5649(this.stationPos.method_10263() + 0.5, this.stationPos.method_10264() + 0.5, this.stationPos.method_10260() + 0.5);
            if (var1 > 6.0) {
               this.stand.idle(this.bonfie);
               if (++this.approachTicks > 400) {
                  this.stationPos = null;
               } else {
                  if (this.bonfie.method_5942().method_6357()) {
                     class_2338 var6 = xq.standingSpotNear(this.bonfie, this.stationPos);
                     class_2338 var7 = var6 != null ? var6 : this.stationPos;
                     if (!this.bonfie.method_5942().method_6337(var7.method_10263() + 0.5, var7.method_10264(), var7.method_10260() + 0.5, 0.8)
                        && this.bonfie.method_24828()
                        && ++this.noPath > 3) {
                        this.approachTicks = 400;
                        this.stationPos = null;
                     }
                  }
               }
            } else {
               this.approachTicks = 0;
               this.bonfie
                  .method_5988()
                  .method_20248(this.stationPos.method_10263() + 0.5, this.stationPos.method_10264() + 0.5, this.stationPos.method_10260() + 0.5);
               if (this.stand.arrive(this.bonfie, this.stationPos)) {
                  int var3 = this.stationKind();
                  this.stand.work(this.bonfie, var3, class_1799.field_8037);
                  if (Az.hasBeats(var3) ? this.stand.beat(this.bonfie, var3) : this.bonfie.field_6012 % 25 == 0) {
                     this.bonfie.method_5783(this.workSound(), 0.6F, 1.0F);
                     if (this.bonfie.method_37908() instanceof class_3218 var4) {
                        var4.method_14199(
                           class_2398.field_11205,
                           this.stationPos.method_10263() + 0.5,
                           this.stationPos.method_10264() + 1.1,
                           this.stationPos.method_10260() + 0.5,
                           2,
                           0.2,
                           0.1,
                           0.2,
                           0.05
                        );
                     }
                  }

                  if (--this.craftTicks <= 0) {
                     this.craftTicks = this.craftTicksBase;
                     this.madeThisSession++;
                     this.craftOne();
                  }
               }
            }
         }
      }
   }

   private class_2338 findStation() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.WORKSHOP, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      return xq.nearestBlock(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.WORKSHOP),
         xq.stationHeight(this.bonfie, RoomStatus.WORKSHOP),
         state -> this.isStation(state.method_26204())
      );
   }

   protected abstract boolean allowedFor(GirlEntity var1);
}
