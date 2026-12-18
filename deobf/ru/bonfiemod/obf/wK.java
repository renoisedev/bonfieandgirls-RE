package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1313;
import net.minecraft.class_1352;
import net.minecraft.class_1472;
import net.minecraft.class_1767;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2392;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_7923;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public class wK extends class_1352 {
   private static final int NONE_COOLDOWN = 600;
   private float sheepYaw;
   private static final int FALLBACK_BEAT = 12;
   private static final int SETTLE_TICKS = 20;
   private int snips;
   private static final double NEAR = 2.2;
   private int cooldown;
   private static final int AFTER_SHEAR_COOLDOWN = 20;
   private static final double SEARCH_RADIUS = 60.0;
   private static final String[] SHEAR_LINES = new String[]{"bonfie.shear_sheep_goal.1", "bonfie.shear_sheep_goal.2", "bonfie.shear_sheep_goal.3"};
   private final GirlEntity bonfie;
   private int approachTicks;
   private int settleTicks;
   private boolean holding;
   private final vx anim = new vx();
   private static final int SCAN_COOLDOWN = 40;
   private static final int APPROACH_TIMEOUT = 400;
   private class_1472 target;

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.SHEAR;
   }

   private static class_1792 woolOf(class_1767 color) {
      return (class_1792)class_7923.field_41178
         .method_10223(new class_2960(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wool">(color.method_7792())));
   }

   private void shear() {
      if (!this.target.method_6629() && !this.target.method_6109()) {
         int var1 = 1 + this.bonfie.method_6051().method_43048(3);
         this.bonfie.addToInventoryOrDrop(new class_1799(woolOf(this.target.method_6633()), var1));
         this.target.method_6635(true);
         this.target.method_5783(class_3417.field_14975, 1.0F, 1.0F);
         if (this.bonfie.method_37908() instanceof class_3218 var2) {
            var2.method_14199(EW.CONTACT_HEART, this.target.method_23317(), this.target.method_23323(0.7), this.target.method_23321(), 4, 0.3, 0.3, 0.3, 0.0);
         }

         this.bonfie.speakToOwner(SHEAR_LINES[this.bonfie.method_6051().method_43048(SHEAR_LINES.length)], 400);
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         this.target = this.findSheep();
         if (this.target == null) {
            this.cooldown = xq.cooldownUntil(this.bonfie, 600);
            return false;
         } else {
            this.approachTicks = 0;
            this.settleTicks = 0;
            this.snips = 0;
            this.holding = false;
            return true;
         }
      }
   }

   private boolean settle() {
      if (this.settleTicks >= 20) {
         return true;
      } else {
         double var1 = this.horizontalDistance();
         double var3 = var1 - 0.921875;
         if (Math.abs(var3) < 0.06) {
            this.settleTicks = 20;
            return true;
         } else {
            this.settleTicks++;
            double var5 = this.target.method_23317() - this.bonfie.method_23317();
            double var7 = this.target.method_23321() - this.bonfie.method_23321();
            double var9 = class_3532.method_15350(var3, -0.08, 0.08);
            double var11 = this.bonfie.method_23317() + var5 / var1 * var9;
            double var13 = this.bonfie.method_23321() + var7 / var1 * var9;
            class_2338 var15 = class_2338.method_49637(var11, this.bonfie.method_23318() - 0.2, var13);
            if (this.bonfie.method_37908().method_8320(var15).method_26220(this.bonfie.method_37908(), var15).method_1110()) {
               this.settleTicks = 20;
               return true;
            } else {
               class_243 var16 = this.bonfie.method_19538();
               this.bonfie.method_5784(class_1313.field_6308, new class_243(var5 / var1 * var9, 0.0, var7 / var1 * var9));
               if (this.bonfie.method_19538().method_1025(var16) < 1.0E-6) {
                  this.settleTicks = 20;
               }

               return this.settleTicks >= 20;
            }
         }
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.target != null && this.target.method_5805() && !this.target.method_6629() && this.approachTicks < 400;
   }

   private class_1472 findSheep() {
      class_238 var1 = this.bonfie.method_5829().method_1009(60.0, 16.0, 60.0);
      List var2 = this.bonfie.method_37908().method_8390(class_1472.class, var1, s -> s.method_5805() && !s.method_6109() && !s.method_6629());
      return var2.stream().min(Comparator.comparingDouble(this.bonfie::method_5858)).orElse(null);
   }

   public void method_6268() {
      if (this.target != null) {
         this.bonfie.method_5988().method_20248(this.target.method_23317(), this.target.method_23323(0.6), this.target.method_23321());
         this.approachTicks++;
         if (!this.holding) {
            this.anim.carry(this.bonfie, 7);
            if (this.horizontalDistance() > 2.2) {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6335(this.target, 1.0);
               }

               return;
            }

            this.bonfie.method_5942().method_6340();
            this.holding = true;
            float var1 = yawTo(this.bonfie.method_19538(), this.target.method_19538());
            float var2 = var1 + 90.0F;
            float var3 = var1 - 90.0F;
            this.sheepYaw = Math.abs(class_3532.method_15393(var2 - this.target.method_36454()))
                  <= Math.abs(class_3532.method_15393(var3 - this.target.method_36454()))
               ? var2
               : var3;
         }

         this.holdSheep();
         this.bonfie.method_5942().method_6340();
         if (this.faceSheep() && this.settle()) {
            this.anim.play(this.bonfie, 7);
            if (this.anim.beat(this.bonfie, 12)) {
               this.snips++;
               this.target.method_5783(class_3417.field_14975, 0.45F, 1.3F + this.bonfie.method_6051().method_43057() * 0.2F);
               if (this.bonfie.method_37908() instanceof class_3218 var4) {
                  var4.method_14199(
                     new class_2392(class_2398.field_11218, new class_1799(woolOf(this.target.method_6633()))),
                     this.target.method_23317(),
                     this.target.method_23323(0.6),
                     this.target.method_23321(),
                     3,
                     0.25,
                     0.15,
                     0.25,
                     0.02
                  );
               }

               if (this.snips >= this.anim.beatsPerLoop(this.bonfie, 12)) {
                  this.shear();
                  this.anim.stop(this.bonfie);
                  this.target = null;
                  this.cooldown = xq.cooldownUntil(this.bonfie, 20);
               }
            }
         } else {
            this.anim.pause(this.bonfie);
         }
      }
   }

   public void method_6270() {
      this.anim.stop(this.bonfie);
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.target = null;
      if (xq.cooldownLeft(this.bonfie, this.cooldown) < 40) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 40);
      }
   }

   private static float yawTo(class_243 from, class_243 to) {
      return (float)(class_3532.method_15349(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352) * (180.0 / Math.PI)) - 90.0F;
   }

   private double horizontalDistance() {
      double var1 = this.target.method_23317() - this.bonfie.method_23317();
      double var3 = this.target.method_23321() - this.bonfie.method_23321();
      return Math.max(1.0E-4, Math.sqrt(var1 * var1 + var3 * var3));
   }

   public boolean method_38846() {
      return true;
   }

   public wK(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private void holdSheep() {
      this.target.method_5942().method_6340();
      this.target.method_18800(0.0, this.target.method_18798().field_1351, 0.0);
      float var1 = class_3532.method_15388(this.target.method_36454(), this.sheepYaw, 10.0F);
      this.target.method_36456(var1);
      this.target.method_5636(var1);
      this.target.method_5847(var1);
   }

   private boolean faceSheep() {
      float var1 = yawTo(this.bonfie.method_19538(), this.target.method_19538());
      float var2 = class_3532.method_15388(this.bonfie.method_43078(), var1, 12.0F);
      this.bonfie.method_36456(var2);
      this.bonfie.method_5636(var2);
      this.bonfie.method_5847(var2);
      this.bonfie.requestSmoothTurnYaw(var1, 8.0F, 3);
      return Math.abs(class_3532.method_15393(var2 - var1)) < 14.0F;
   }
}
