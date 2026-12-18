package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class xd extends class_1352 {
   private static final class_1792[] STONE_BLOCKS = new class_1792[]{
      class_2246.field_10056.method_8389(),
      class_2246.field_10552.method_8389(),
      class_2246.field_10065.method_8389(),
      class_2246.field_10392.method_8389(),
      class_2246.field_10131.method_8389(),
      class_2246.field_10252.method_8389(),
      class_2246.field_10360.method_8389(),
      class_2246.field_10440.method_8389(),
      class_2246.field_10454.method_8389(),
      class_2246.field_10093.method_8389(),
      class_2246.field_10346.method_8389(),
      class_2246.field_10289.method_8389(),
      class_2246.field_10625.method_8389()
   };
   private static final int SEARCH_RADIUS = 14;
   private int cutTimer;
   private static final int APPROACH_TIMEOUT = 300;
   private static final int CUT_INTERVAL = 100;
   private final GirlEntity bonfie;
   private int rescanCooldown;
   private int batches;
   private final Az stand = new Az();
   private class_2338 stonecutter;
   private static final int RESCAN_COOLDOWN = 100;
   private static final String[] MASON_LINES = new String[]{
      "bonfie.stonecutter_mason_goal.1",
      "bonfie.stonecutter_mason_goal.2",
      "bonfie.stonecutter_mason_goal.3",
      "bonfie.stonecutter_mason_goal.4",
      "bonfie.stonecutter_mason_goal.5"
   };
   private static final int BATCH = 8;
   private static final double REACH_SQ = 9.0;
   private int approachTicks;
   private static final int SCAN_HEIGHT = 3;

   public static class_1792[] products() {
      return (class_1792[])STONE_BLOCKS.clone();
   }

   public boolean method_6264() {
      if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         this.stonecutter = this.findStonecutter();
         if (this.stonecutter == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.cutTimer = 100;
      this.batches = 0;
   }

   public xd(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      if (this.stonecutter != null) {
         this.approachTicks++;
         this.bonfie
            .method_5988()
            .method_20248(this.stonecutter.method_10263() + 0.5, this.stonecutter.method_10264() + 0.5, this.stonecutter.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.stonecutter.method_10263() + 0.5, this.stonecutter.method_10264() + 0.5, this.stonecutter.method_10260() + 0.5) > 9.0
            )
          {
            this.stand.idle(this.bonfie);
            if (this.bonfie.method_5942().method_6357()) {
               this.bonfie
                  .method_5942()
                  .method_6337(this.stonecutter.method_10263() + 0.5, this.stonecutter.method_10264(), this.stonecutter.method_10260() + 0.5, 0.9);
            }
         } else {
            this.approachTicks = 0;
            if (this.stand.arrive(this.bonfie, this.stonecutter)) {
               this.stand.work(this.bonfie, 4, class_1799.field_8037);
               if (--this.cutTimer <= 0) {
                  this.cutTimer = 100;
                  this.cutBatch();
               }
            }
         }
      }
   }

   public boolean method_6266() {
      return this.isActive()
         && this.stonecutter != null
         && this.approachTicks < 300
         && this.bonfie.method_37908().method_8320(this.stonecutter).method_27852(class_2246.field_16335);
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.stonecutter = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.MASON)
         && Ao.allowed(this.bonfie, BonfieCareTask.MASON);
   }

   private void cutBatch() {
      int var1 = this.bonfie.getCareSettings().product(BonfieCareTask.MASON);
      class_1792 var2 = var1 > 0 && var1 <= STONE_BLOCKS.length
         ? STONE_BLOCKS[var1 - 1]
         : STONE_BLOCKS[this.bonfie.method_6051().method_43048(STONE_BLOCKS.length)];
      this.bonfie.addToInventoryOrDrop(new class_1799(var2, 8));
      this.bonfie.method_37908().method_8396(null, this.stonecutter, class_3417.field_17710, class_3419.field_15245, 0.6F, 1.0F);
      this.batches++;
      Ao.produced(this.bonfie, BonfieCareTask.MASON, 8);
      if (this.batches % 3 == 1) {
         this.bonfie.speakToOwner(MASON_LINES[this.bonfie.method_6051().method_43048(MASON_LINES.length)], 500);
      }
   }

   private class_2338 findStonecutter() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.WORKSHOP, this.bonfie.method_24515());
      return xq.nearestBlock(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.WORKSHOP),
         xq.stationHeight(this.bonfie, RoomStatus.WORKSHOP),
         state -> state.method_27852(class_2246.field_16335)
      );
   }
}
