package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1937;
import net.minecraft.class_2237;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2353;

public class wM extends class_1352 {
   private static final int REQUEST_R = 16;
   private static final int DONE_COOLDOWN = 4800;
   private class_2338 seat;
   private int approachTicks;
   private static final int CHANCE = 8;
   private static final double SNAP_SQ = 0.30250000000000005;
   private class_2350 facing;
   private static final int EMPTY_COOLDOWN = 600;
   private final boolean request;
   private int cooldown;
   private int repathTimer;
   private static final int REPATH_INTERVAL = 20;
   private static final int APPROACH_TIMEOUT = 400;
   private static final int SEARCH_R = 10;
   private final GirlEntity girl;
   private static final int SEARCH_DY = 3;

   private boolean isFree() {
      return this.girl.method_6181()
         && !this.girl.method_24345()
         && !this.girl.isLyingInBed()
         && !this.girl.isDancing()
         && this.girl.method_5968() == null
         && !this.girl.method_5765()
         && !this.girl.hasRider()
         && !this.girl.inContactSequence()
         && !this.girl.method_5799();
   }

   private boolean find(int radius) {
      class_1937 var2 = this.girl.method_37908();
      class_2338 var3 = this.girl.method_24515();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      class_2339 var6 = new class_2339();

      for (int var7 = -3; var7 <= 3; var7++) {
         for (int var8 = -radius; var8 <= radius; var8++) {
            for (int var9 = -radius; var9 <= radius; var9++) {
               var6.method_10103(var3.method_10263() + var8, var3.method_10264() - 1 + var7, var3.method_10260() + var9);
               if (isSeatBlock(var2, var6)) {
                  class_2338 var10 = var6.method_10084();
                  if (free(var2, var10) && free(var2, var10.method_10084()) && free(var2, var10.method_10086(2))) {
                     class_2350 var11 = this.edgeSide(var2, var10);
                     if (var11 != null) {
                        var4.add(var10);
                        var5.add(var11);
                     }
                  }
               }
            }
         }
      }

      if (var4.isEmpty()) {
         return false;
      } else {
         Integer[] var13 = new Integer[var4.size()];

         for (int var14 = 0; var14 < var13.length; var14++) {
            var13[var14] = var14;
         }

         Arrays.sort(var13, Comparator.comparingDouble(i -> ((class_2338)var4.get(i)).method_19770(this.girl.method_19538())));
         int var12 = this.request ? var13[0] : var13[this.girl.method_6051().method_43048(Math.min(3, var13.length))];
         this.seat = (class_2338)var4.get(var12);
         this.facing = (class_2350)var5.get(var12);
         return true;
      }
   }

   private static boolean free(class_1937 world, class_2338 pos) {
      return world.method_8320(pos).method_26220(world, pos).method_1110() && world.method_8316(pos).method_15769();
   }

   private class_2350 edgeSide(class_1937 world, class_2338 s) {
      class_2350 var3 = null;
      int var4 = 0;

      for (class_2350 var6 : class_2353.field_11062) {
         class_2338 var7 = s.method_10093(var6);
         if (free(world, var7) && free(world, var7.method_10074())) {
            if (this.girl.method_6051().method_43048(++var4) == 0) {
               var3 = var6;
            }
         }
      }

      return var3;
   }

   public void method_6268() {
      if (this.seat != null) {
         this.approachTicks++;
         double var1 = this.seat.method_10263() + 0.5;
         double var3 = this.seat.method_10264();
         double var5 = this.seat.method_10260() + 0.5;
         double var7 = this.girl.method_23317() - var1;
         double var9 = this.girl.method_23321() - var5;
         boolean var11 = this.girl.method_23318() >= var3 - 0.05 && this.girl.method_23318() <= var3 + 0.6 && this.girl.method_24828();
         if (var7 * var7 + var9 * var9 <= 0.30250000000000005 && var11) {
            this.sitDown(var1, var3, var5);
         } else {
            this.girl.method_5988().method_20248(var1, var3 + 0.5, var5);
            if (--this.repathTimer <= 0) {
               this.repathTimer = 20;
               this.girl.method_5942().method_6337(var1, var3, var5, 1.0);
            }
         }
      }
   }

   private void sitDown(double sx, double sy, double sz) {
      this.girl.method_5942().method_6340();
      this.girl.method_5808(sx, sy, sz, this.facing.method_10144(), 0.0F);
      this.girl.method_5636(this.facing.method_10144());
      this.girl.method_5847(this.facing.method_10144());
      this.girl.method_18800(0.0, 0.0, 0.0);
      if (this.request) {
         this.girl.clearSitOnBlockRequest();
         this.girl.method_24346(true);
         this.girl.method_6179(true);
      } else {
         this.girl.startTempSit(20 * (30 + this.girl.method_6051().method_43048(46)));
      }

      this.seat = null;
   }

   private static boolean isSeatBlock(class_1937 world, class_2338 pos) {
      class_2680 var2 = world.method_8320(pos);
      return !var2.method_26215() && !(var2.method_26204() instanceof class_2237) ? var2.method_26216(world, pos) && var2.method_26234(world, pos) : false;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
   }

   public wM(GirlEntity girl, boolean request) {
      this.girl = girlx;
      this.request = requestx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public boolean method_6266() {
      if (this.seat == null || this.approachTicks >= 400) {
         return false;
      } else {
         return this.request ? this.girl.hasSitOnBlockRequest() && this.isFree() : this.isFree() && this.girl.isWanderLife();
      }
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      if (this.request && this.girl.hasSitOnBlockRequest()) {
         this.girl.clearSitOnBlockRequest();
         this.girl.speakToOwner(class_2561.method_43471("bonfie.sit_block.failed"), 0);
      }

      this.seat = null;
      this.cooldown = 4800;
   }

   public boolean method_6264() {
      if (this.request) {
         if (!this.girl.hasSitOnBlockRequest()) {
            return false;
         } else if (!this.isFree()) {
            return false;
         } else if (!this.find(16)) {
            this.girl.clearSitOnBlockRequest();
            this.girl.speakToOwner(class_2561.method_43471("bonfie.sit_block.none"), 0);
            return false;
         } else {
            return true;
         }
      } else if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (this.isFree() && this.girl.isWanderLife() && this.girl.method_35057() != null) {
         if (this.girl.method_6051().method_43048(8) != 0) {
            this.cooldown = 600;
            return false;
         } else if (!this.find(10)) {
            this.cooldown = 600;
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
