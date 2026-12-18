package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class wS extends class_1352 {
   private int forgeTimer;
   private static final String[] TIER_NAMES = new String[]{"bonfie.smith_tools_goal.1", "bonfie.smith_tools_goal.2", "bonfie.smith_tools_goal.3"};
   private static final class_1792[][] TIER_TOOLS = new class_1792[][]{
      {class_1802.field_8403, class_1802.field_8475, class_1802.field_8699, class_1802.field_8609, class_1802.field_8371},
      {class_1802.field_8335, class_1802.field_8825, class_1802.field_8322, class_1802.field_8303, class_1802.field_8845},
      {class_1802.field_8377, class_1802.field_8556, class_1802.field_8250, class_1802.field_8527, class_1802.field_8802}
   };
   private final GirlEntity bonfie;
   private int rescanCooldown;
   private static final int SEARCH_HEIGHT = 4;
   private boolean complained;
   private final Az stand = new Az();
   private int sessionTicks;
   private static final int[] TIER_WEIGHTS = new int[]{50, 18, 10};
   private static final int RESCAN_COOLDOWN = 100;
   private static final int ALL_SESSION_TICKS = 1200;
   private static final int APPROACH_TIMEOUT = 300;
   private static final String[] NOTHING_LINES = new String[]{"bonfie.smith_tools_goal.12", "bonfie.smith_tools_goal.13"};
   private static final String[] FORGE_LINES = new String[]{
      "bonfie.smith_tools_goal.4", "bonfie.smith_tools_goal.5", "bonfie.smith_tools_goal.6", "bonfie.smith_tools_goal.7", "bonfie.smith_tools_goal.8"
   };
   private static final int ALL_REST_COOLDOWN = 600;
   private class_2338 table;
   private static final int FORGE_INTERVAL = 600;
   private static final double REACH_SQ = 6.0;
   private static final int SEARCH_RADIUS = 16;
   private static final String[] DIAMOND_LINES = new String[]{"bonfie.smith_tools_goal.9", "bonfie.smith_tools_goal.10", "bonfie.smith_tools_goal.11"};
   private int approachTicks;

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.forgeTimer = 600;
      this.sessionTicks = 0;
   }

   public wS(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else {
         this.table = this.findTable();
         if (this.table == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
            if (!this.complained) {
               this.complained = true;
               this.bonfie.speakToOwner(NOTHING_LINES[this.bonfie.method_6051().method_43048(NOTHING_LINES.length)], 1200);
            }

            return false;
         } else {
            this.complained = false;
            return true;
         }
      }
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.table = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, this.isDoingEverything() ? 600 : 100);
   }

   public boolean method_6266() {
      return this.isActive() && this.table != null && this.isTable(this.table) ? !this.isDoingEverything() || this.sessionTicks <= 1200 : false;
   }

   private void forgeTool() {
      class_5819 var1 = this.bonfie.method_6051();
      int var2 = 0;

      for (int var6 : TIER_WEIGHTS) {
         var2 += var6;
      }

      int var11 = var1.method_43048(var2);
      int var12 = TIER_WEIGHTS.length - 1;

      for (int var13 = 0; var13 < TIER_WEIGHTS.length; var13++) {
         var11 -= TIER_WEIGHTS[var13];
         if (var11 < 0) {
            var12 = var13;
            break;
         }
      }

      An var14 = this.bonfie.getCareSettings();
      int var15 = var14.get(BonfieCareTask.SMITH, 10);
      if (var15 > 0 && var15 <= TIER_TOOLS.length) {
         var12 = var15 - 1;
      }

      class_1792[] var7 = TIER_TOOLS[var12];
      int var8 = var14.get(BonfieCareTask.SMITH, 11);
      class_1799 var9 = new class_1799(var8 > 0 && var8 <= var7.length ? var7[var8 - 1] : var7[var1.method_43048(var7.length)]);
      this.bonfie.addToInventoryOrDrop(var9);
      Ao.produced(this.bonfie, BonfieCareTask.SMITH, 1);
      this.bonfie.method_37908().method_8396(null, this.table, class_3417.field_14559, class_3419.field_15254, 0.7F, 1.2F);
      String[] var10 = var12 == TIER_TOOLS.length - 1 ? DIAMOND_LINES : FORGE_LINES;
      this.bonfie
         .speakToOwner(
            class_2561.method_43469(var10[var1.method_43048(var10.length)], new Object[]{var9.method_7964(), class_2561.method_43471(TIER_NAMES[var12])}), 200
         );
   }

   private class_2338 findTable() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.WORKSHOP, this.bonfie.method_24515());
      return xq.nearestBlock(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.WORKSHOP),
         xq.stationHeight(this.bonfie, RoomStatus.WORKSHOP),
         state -> state.method_27852(class_2246.field_16329)
      );
   }

   public void method_6268() {
      if (this.table != null) {
         this.sessionTicks++;
         this.bonfie.method_5988().method_20248(this.table.method_10263() + 0.5, this.table.method_10264() + 0.5, this.table.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.table.method_10263() + 0.5, this.table.method_10264() + 0.5, this.table.method_10260() + 0.5) > 6.0) {
            this.stand.idle(this.bonfie);
            if (++this.approachTicks > 300) {
               this.table = null;
            } else {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(this.table.method_10263() + 0.5, this.table.method_10264(), this.table.method_10260() + 0.5, 1.0);
               }
            }
         } else {
            this.approachTicks = 0;
            if (this.stand.arrive(this.bonfie, this.table)) {
               this.stand.work(this.bonfie, 2, class_1799.field_8037);
               if (--this.forgeTimer <= 0) {
                  this.forgeTimer = 600;
                  this.forgeTool();
               }
            }
         }
      }
   }

   private boolean isTable(class_2338 pos) {
      return this.bonfie.method_37908().method_8320(pos).method_27852(class_2246.field_16329);
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.SMITH)
         && Ao.allowed(this.bonfie, BonfieCareTask.SMITH);
   }

   private boolean isDoingEverything() {
      return this.bonfie.getCareTask() == BonfieCareTask.ALL;
   }
}
