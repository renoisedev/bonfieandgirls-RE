package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class vy extends class_1352 {
   private int pickTimer;
   private int lineIndex;
   private static final double REACH_SQ = 20.25;
   private static final int SEARCH_RADIUS = 12;
   private static final int FIRST_PICK_DELAY = 20;
   private int rescanCooldown;
   private static final int REACH_UP = 5;
   private int approachTicks;
   private static final int MEMORY_SIZE = 3;
   private static final int APPROACH_TIMEOUT = 240;
   private static final int PICKS_PER_LEAF = 3;
   private static final int RESUME_COOLDOWN = 60;
   private static final String[] LINES = new String[]{
      "bonfie.gather_apples_goal.1", "bonfie.gather_apples_goal.2", "bonfie.gather_apples_goal.3", "bonfie.gather_apples_goal.4", "bonfie.gather_apples_goal.5"
   };
   private final Deque<class_2338> recent = new ArrayDeque<>();
   private int picksOnLeaf;
   private static final int PICK_INTERVAL = 100;
   private static final int RESCAN_COOLDOWN = 300;
   private class_2338 leaf;
   private final GirlEntity bonfie;

   private void remember(class_2338 pos) {
      this.recent.addLast(pos.method_10062());

      while (this.recent.size() > 3) {
         this.recent.removeFirst();
      }
   }

   private boolean isOakLeaves(class_2338 pos) {
      return this.bonfie.method_37908().method_8320(pos).method_27852(class_2246.field_10503);
   }

   private void pickApples() {
      int var1 = 1 + this.bonfie.method_6051().method_43048(3);
      this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8279, var1));
      if (this.bonfie.method_37908() instanceof class_3218 var2) {
         var2.method_14199(
            EW.CONTACT_HEART, this.leaf.method_10263() + 0.5, this.leaf.method_10264() + 0.5, this.leaf.method_10260() + 0.5, 5, 0.3, 0.3, 0.3, 0.01
         );
         var2.method_8396(null, this.leaf, class_3417.field_17617, class_3419.field_15245, 0.6F, 1.1F);
      }

      this.bonfie.speakToOwner(LINES[this.lineIndex++ % LINES.length], 500);
      if (++this.picksOnLeaf >= 3) {
         this.remember(this.leaf);
         this.picksOnLeaf = 0;
         this.leaf = this.findLeaf();
         if (this.leaf != null) {
            this.approachTicks = 0;
            this.bonfie.clearWorkState();
         }
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else {
         this.leaf = this.findLeaf();
         if (this.leaf == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 300);
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6268() {
      if (this.leaf != null) {
         double var1 = this.leaf.method_10263() + 0.5;
         double var3 = this.leaf.method_10264() + 0.5;
         double var5 = this.leaf.method_10260() + 0.5;
         this.bonfie.method_5988().method_20248(var1, var3, var5);
         if (this.bonfie.method_5649(var1, var3, var5) > 20.25) {
            this.bonfie.clearWorkState();
            if (++this.approachTicks > 240) {
               this.leaf = null;
            } else {
               if (this.bonfie.method_5942().method_6357() && !this.bonfie.method_5942().method_6337(var1, this.groundYUnder(this.leaf), var5, 0.85)) {
                  this.remember(this.leaf);
                  this.leaf = null;
               }
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie.setWorkAnim((byte)9);
            if (--this.pickTimer <= 0) {
               this.pickTimer = 100;
               this.pickApples();
            }
         }
      }
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.leaf = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, 60);
   }

   private boolean isActive() {
      return this.bonfie instanceof xY var1
         && var1.getVariant() == CompanionVariant.CHIKU
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.APPLES;
   }

   public vy(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private class_2338 findLeaf() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-12, -2, -12), var1.method_10069(12, 5, 12))) {
         if (this.isOakLeaves(var6) && !this.recent.contains(var6)) {
            double var7 = var6.method_19770(this.bonfie.method_19538());
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      return var2;
   }

   public boolean method_6266() {
      return this.isActive() && this.leaf != null && this.isOakLeaves(this.leaf);
   }

   public void method_6269() {
      this.picksOnLeaf = 0;
      this.approachTicks = 0;
      this.pickTimer = 20;
   }

   private double groundYUnder(class_2338 pos) {
      class_2338 var2 = pos;

      for (int var3 = 0; var3 < 7 && var2.method_10264() > this.bonfie.method_37908().method_31607(); var3++) {
         class_2338 var4 = var2.method_10074();
         if (!this.bonfie.method_37908().method_8320(var4).method_26215() && !this.isOakLeaves(var4)) {
            return var2.method_10264();
         }

         var2 = var4;
      }

      return this.bonfie.method_23318();
   }
}
