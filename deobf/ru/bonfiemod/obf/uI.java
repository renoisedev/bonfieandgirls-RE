package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_1847;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_2589;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class uI extends class_1352 {
   private static final int APPROACH_TIMEOUT = 400;
   private static final int SEARCH_RADIUS = 16;
   private int cooldown;
   private class_2338 standPos;
   private final Az stand = new Az();
   private static final int POTIONS_PER_BATCH = 3;
   private final AH voice = new AH("brew");
   private final GirlEntity bonfie;
   private int brewTicks;
   private static final int BREW_TICKS = 80;
   private int approachTicks;
   private boolean brewed;
   private static final int COOLDOWN = 800;
   private boolean batchRest;
   private static final class_1842[] GOOD_POTIONS = new class_1842[]{
      class_1847.field_8963,
      class_1847.field_8980,
      class_1847.field_8986,
      class_1847.field_9003,
      class_1847.field_9005,
      class_1847.field_8983,
      class_1847.field_8978,
      class_1847.field_8965,
      class_1847.field_8987,
      class_1847.field_8969,
      class_1847.field_8968,
      class_1847.field_8981,
      class_1847.field_8994,
      class_1847.field_9001
   };
   private static final double REACH_SQ = 6.0;
   private static final String[] START_LINES = new String[]{"bonfie.brew_potion_goal.1", "bonfie.brew_potion_goal.2", "bonfie.brew_potion_goal.3"};

   public void method_6268() {
      if (this.standPos != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_20248(this.standPos.method_10263() + 0.5, this.standPos.method_10264() + 0.5, this.standPos.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.standPos.method_10263() + 0.5, this.standPos.method_10264() + 0.5, this.standPos.method_10260() + 0.5) > 6.0) {
            this.stand.idle(this.bonfie);
            if (this.bonfie.method_5942().method_6357()) {
               this.bonfie.method_5942().method_6337(this.standPos.method_10263() + 0.5, this.standPos.method_10264(), this.standPos.method_10260() + 0.5, 0.9);
            }
         } else if (this.stand.arrive(this.bonfie, this.standPos)) {
            this.stand.work(this.bonfie, 1, class_1799.field_8037);
            if (this.bonfie.method_37908() instanceof class_3218 var1 && this.bonfie.field_6012 % 10 == 0) {
               var1.method_14199(
                  class_2398.field_11249,
                  this.standPos.method_10263() + 0.5,
                  this.standPos.method_10264() + 1.0,
                  this.standPos.method_10260() + 0.5,
                  2,
                  0.2,
                  0.2,
                  0.2,
                  0.01
               );
            }

            if (--this.brewTicks <= 0) {
               this.brewPotion();
               this.brewed = true;
               this.standPos = null;
            }
         }
      }
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.standPos = null;
      if (this.brewed) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 800);
         this.batchRest = true;
         this.voice.newPause();
      } else {
         this.cooldown = xq.cooldownUntil(this.bonfie, this.approachTicks >= 400 ? 200 : 40);
         this.batchRest = false;
      }

      this.brewed = false;
   }

   public boolean method_6264() {
      int var1 = xq.cooldownLeft(this.bonfie, this.cooldown);
      if (var1 > 0) {
         if (this.batchRest && this.isActive()) {
            this.voice.pause(this.bonfie, var1);
         }

         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         this.standPos = this.findStand();
         if (this.standPos == null) {
            this.batchRest = false;
            this.cooldown = xq.cooldownUntil(this.bonfie, 200);
            this.voice.missing(this.bonfie, xq.roomKeyFor(this.bonfie, RoomStatus.BREWERY));
            return false;
         } else {
            return true;
         }
      }
   }

   public uI(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private void brewPotion() {
      int var1 = this.bonfie.getCareSettings().product(BonfieCareTask.BREW);
      class_1842 var2 = var1 > 0 && var1 <= GOOD_POTIONS.length
         ? GOOD_POTIONS[var1 - 1]
         : GOOD_POTIONS[this.bonfie.method_6051().method_43048(GOOD_POTIONS.length)];
      class_1799 var3 = class_1844.method_8061(new class_1799(class_1802.field_8574), var2);
      class_2561 var4 = var3.method_7964();
      class_2589 var6 = this.bonfie.method_37908().method_8321(this.standPos) instanceof class_2589 var7 ? var7 : null;
      int var12 = 0;

      for (int var8 = 0; var8 < 3; var8++) {
         class_1799 var9 = class_1844.method_8061(new class_1799(class_1802.field_8574), var2);
         boolean var10 = false;
         if (var6 != null) {
            for (int var11 = 0; var11 < 3; var11++) {
               if (var6.method_5438(var11).method_7960()) {
                  var6.method_5447(var11, var9.method_7972());
                  var6.method_5431();
                  var10 = true;
                  var12++;
                  break;
               }
            }
         }

         if (!var10) {
            this.bonfie.addToInventoryOrDrop(var9.method_7972());
         }
      }

      this.bonfie.method_5783(class_3417.field_14978, 1.0F, 1.0F);
      Ao.produced(this.bonfie, BonfieCareTask.BREW, 3);
      this.bonfie.speakToOwner(class_2561.method_43469(var12 >= 3 ? "bonfie.msg.brewed_stand" : "bonfie.msg.brewed_kept", new Object[]{var4}), 600);
   }

   public boolean method_6266() {
      return this.isActive() && this.standPos != null && this.approachTicks < 400;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.brewTicks = xq.workTicks(this.bonfie, 80);
      this.bonfie.speakToOwner(START_LINES[this.bonfie.method_6051().method_43048(START_LINES.length)], 900);
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.BREW)
         && Ao.allowed(this.bonfie, BonfieCareTask.BREW);
   }

   private class_2338 findStand() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.BREWERY, this.bonfie.method_24515());
      return xq.nearestBlockEntity(
         this.bonfie.method_37908(),
         var1,
         this.bonfie.method_24515(),
         xq.stationReach(this.bonfie, RoomStatus.BREWERY),
         xq.stationHeight(this.bonfie, RoomStatus.BREWERY),
         be -> be instanceof class_2589
      );
   }

   public static class_1842[] potions() {
      return (class_1842[])GOOD_POTIONS.clone();
   }
}
