package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1772;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1889;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_1887.class_1888;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class wZ extends class_1352 {
   private static final int PLAIN_BOOK_CHANCE = 4;
   private static final int PULL_INTERVAL = 600;
   private static final String[] NOTHING_LINES = new String[]{"bonfie.sort_books_goal.14", "bonfie.sort_books_goal.15"};
   private static final int SEARCH_HEIGHT = 4;
   private boolean complained;
   private static final String[] FIND_LINES = new String[]{
      "bonfie.sort_books_goal.6", "bonfie.sort_books_goal.7", "bonfie.sort_books_goal.8", "bonfie.sort_books_goal.9", "bonfie.sort_books_goal.10"
   };
   private static final int SEARCH_RADIUS = 16;
   private int sessionTicks;
   private class_2338 shelf;
   private int pullTimer;
   private static final int ALL_REST_COOLDOWN = 600;
   private final GirlEntity bonfie;
   private static final double REACH_SQ = 6.0;
   private final Az stand = new Az();
   private static final int RESCAN_COOLDOWN = 100;
   private static final String[] PLAIN_LINES = new String[]{
      "bonfie.sort_books_goal.1", "bonfie.sort_books_goal.2", "bonfie.sort_books_goal.3", "bonfie.sort_books_goal.4", "bonfie.sort_books_goal.5"
   };
   private int rescanCooldown;
   private static final int ALL_SESSION_TICKS = 1200;
   private static final String[] RARE_LINES = new String[]{"bonfie.sort_books_goal.11", "bonfie.sort_books_goal.12", "bonfie.sort_books_goal.13"};
   private int approachTicks;
   private static final int APPROACH_TIMEOUT = 300;

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else {
         this.shelf = this.findShelf();
         if (this.shelf == null) {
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
      this.shelf = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, this.isDoingEverything() ? 600 : 100);
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.pullTimer = xq.workTicks(this.bonfie, 600);
      this.sessionTicks = 0;
   }

   private class_1889 rollEnchantment(class_5819 random) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      for (class_1887 var5 : class_7923.field_41176) {
         var2.add(var5);
         var3 += var5.method_8186().method_8197();
      }

      if (var2.isEmpty()) {
         return null;
      } else {
         int var8 = random.method_43048(var3);
         class_1887 var9 = (class_1887)var2.get(var2.size() - 1);

         for (class_1887 var7 : var2) {
            var8 -= var7.method_8186().method_8197();
            if (var8 < 0) {
               var9 = var7;
               break;
            }
         }

         int var10 = 1;

         while (var10 < var9.method_8183() && random.method_43048(3) == 0) {
            var10++;
         }

         return new class_1889(var9, var10);
      }
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.BOOKS)
         && Ao.allowed(this.bonfie, BonfieCareTask.BOOKS);
   }

   public void method_6268() {
      if (this.shelf != null) {
         this.sessionTicks++;
         this.bonfie.method_5988().method_20248(this.shelf.method_10263() + 0.5, this.shelf.method_10264() + 0.5, this.shelf.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.shelf.method_10263() + 0.5, this.shelf.method_10264() + 0.5, this.shelf.method_10260() + 0.5) > 6.0) {
            this.stand.idle(this.bonfie);
            if (++this.approachTicks > 300) {
               this.shelf = null;
            } else {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(this.shelf.method_10263() + 0.5, this.shelf.method_10264(), this.shelf.method_10260() + 0.5, 1.0);
               }
            }
         } else {
            this.approachTicks = 0;
            if (this.stand.arrive(this.bonfie, this.shelf)) {
               this.stand.work(this.bonfie, 6, class_1799.field_8037);
               if (--this.pullTimer <= 0) {
                  this.pullTimer = xq.workTicks(this.bonfie, 600);
                  this.pullBook();
               }
            }
         }
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.shelf != null && this.isShelf(this.shelf) ? !this.isDoingEverything() || this.sessionTicks <= 1200 : false;
   }

   private boolean isDoingEverything() {
      return this.bonfie.getCareTask() == BonfieCareTask.ALL;
   }

   private void pullBook() {
      class_5819 var1 = this.bonfie.method_6051();
      this.bonfie.method_37908().method_8396(null, this.shelf, class_3417.field_17481, class_3419.field_15254, 0.9F, 1.0F);
      Ao.produced(this.bonfie, BonfieCareTask.BOOKS, 1);
      boolean var2 = this.bonfie.getCareSettings().flag(BonfieCareTask.BOOKS, 14);
      if (var2 && var1.method_43048(4) == 0) {
         this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8529));
         this.bonfie.speakToOwner(PLAIN_LINES[var1.method_43048(PLAIN_LINES.length)], 200);
      } else {
         class_1889 var3 = this.rollEnchantment(var1);
         if (var3 == null) {
            this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8529));
         } else {
            this.bonfie.addToInventoryOrDrop(class_1772.method_7808(var3));
            class_2561 var4 = var3.field_9093.method_8179(var3.field_9094);
            boolean var5 = var3.field_9093.method_8186() == class_1888.field_9091 || var3.field_9093.method_8193();
            String[] var6 = var5 ? RARE_LINES : FIND_LINES;
            this.bonfie.speakToOwner(class_2561.method_43469(var6[var1.method_43048(var6.length)], new Object[]{var4}), 200);
         }
      }
   }

   private class_2338 findShelf() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.LIBRARY, this.bonfie.method_24515());
      return xq.nearestBlock(
         this.bonfie.method_37908(),
         var1,
         xq.stationReach(this.bonfie, RoomStatus.LIBRARY),
         xq.stationHeight(this.bonfie, RoomStatus.LIBRARY),
         state -> state.method_27852(class_2246.field_10504) || state.method_27852(class_2246.field_40276)
      );
   }

   private boolean isShelf(class_2338 pos) {
      class_2248 var2 = this.bonfie.method_37908().method_8320(pos).method_26204();
      return var2 == class_2246.field_10504 || var2 == class_2246.field_40276;
   }

   public wZ(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
