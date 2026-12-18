package ru.bonfiemod.obf;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_11;
import net.minecraft.class_1352;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_3417;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class ww extends class_1352 {
   private static final double PICKUP_DISTANCE_SQ = 2.25;
   private double bestDistSq;
   private static final int APPROACH_TIMEOUT = 200;
   private final Map<Integer, Integer> ignored = new HashMap<>();
   private static final double SEARCH_RADIUS_GATHER = 12.0;
   private int startAge;
   private int cooldown;
   private final GirlEntity bonfie;
   private static final int IGNORE_TICKS = 1200;
   private static final double SEARCH_RADIUS_CARETAKER = 10.0;
   private class_1542 target;
   private int progressAge;
   private static final int STALL_TICKS = 30;
   private static final int COOLDOWN = 20;
   private int noPath;

   public boolean method_6266() {
      return this.isActive() && this.target != null && this.target.method_5805() && this.bonfie.field_6012 - this.startAge < 200;
   }

   public void method_6268() {
      if (this.target != null) {
         this.bonfie.method_5988().method_35111(this.target);
         double var1 = this.bonfie.method_5858(this.target);
         if (!(var1 > 2.25)) {
            class_1799 var4 = this.target.method_6983().method_7972();
            this.target.method_31472();
            this.bonfie.addToInventoryOrDrop(var4);
            this.bonfie.method_5783(class_3417.field_15197, 0.6F, 1.4F);
            this.bonfie.requestAction("pickup_item");
            this.target = null;
         } else {
            if (var1 < this.bestDistSq - 0.04) {
               this.bestDistSq = var1;
               this.progressAge = this.bonfie.field_6012;
            }

            if (this.bonfie.method_5942().method_6357()
               && !this.bonfie.method_5942().method_6335(this.target, 1.0)
               && this.bonfie.method_24828()
               && ++this.noPath > 3) {
               this.giveUp();
            } else {
               class_11 var3 = this.bonfie.method_5942().method_6345();
               if (this.bonfie.field_6012 - this.progressAge > 30 && this.bonfie.method_24828() && (var3 == null || !var3.method_21655())) {
                  this.giveUp();
               }
            }
         }
      }
   }

   private void giveUp() {
      if (this.target != null) {
         this.ignored.put(this.target.method_5628(), this.bonfie.field_6012 + 1200);
      }

      if (this.ignored.size() > 256) {
         this.ignored.values().removeIf(until -> until <= this.bonfie.field_6012);
      }

      this.target = null;
   }

   public void method_6270() {
      if (this.target != null && this.target.method_5805() && this.bonfie.field_6012 - this.startAge >= 200) {
         this.giveUp();
      }

      this.target = null;
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.cooldown = xq.cooldownUntil(this.bonfie, 20);
   }

   public ww(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         double var1 = this.bonfie.getMode() == BonfieMode.CARETAKER ? 10.0 : 12.0;
         class_238 var3 = this.bonfie.method_5829().method_1009(var1, 8.0, var1);
         if (!this.ignored.isEmpty()) {
            this.ignored.values().removeIf(until -> until <= this.bonfie.field_6012);
         }

         List var4 = this.bonfie
            .method_37908()
            .method_8390(
               class_1542.class,
               var3,
               e -> e.method_5805()
                  && !e.method_6977()
                  && !e.method_6983().method_7960()
                  && !this.ignored.containsKey(e.method_5628())
                  && this.fits(e.method_6983())
            );
         if (var4.isEmpty()) {
            return false;
         } else {
            this.target = var4.stream().min(Comparator.comparingDouble(this.bonfie::method_5858)).orElse(null);
            return this.target != null;
         }
      }
   }

   public void method_6269() {
      this.startAge = this.bonfie.field_6012;
      this.progressAge = this.bonfie.field_6012;
      this.bestDistSq = Double.MAX_VALUE;
      this.noPath = 0;
   }

   private boolean isActive() {
      if (this.bonfie.isLyingInBed() || this.bonfie.method_24345()) {
         return false;
      } else if (this.bonfie.method_5968() != null) {
         return false;
      } else if (this.bonfie.isLootPickup()) {
         return true;
      } else {
         BonfieMode var1 = this.bonfie.getMode();
         return var1 == BonfieMode.CARETAKER || var1 == BonfieMode.GATHER;
      }
   }

   private boolean fits(class_1799 stack) {
      tm var2 = this.bonfie.getBonfieInventory();

      for (int var3 = 0; var3 < var2.method_5439(); var3++) {
         class_1799 var4 = var2.method_5438(var3);
         if (var4.method_7960()) {
            return true;
         }

         if (class_1799.method_31577(var4, stack) && var4.method_7947() < Math.min(var2.method_5444(), var4.method_7914())) {
            return true;
         }
      }

      return false;
   }
}
