package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2190;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2484.class_2485;
import net.minecraft.class_2484.class_2486;

public class xf extends class_1352 {
   private int approachTicks;
   private static final int SCAN_RADIUS = 7;
   private static final int RESCAN_COOLDOWN = 100;
   private static final int DONE_COOLDOWN = 900;
   private static final double REACH_SQ = 6.0;
   private static final int SCAN_HEIGHT = 3;
   private int rescanCooldown;
   private class_2338 trophy;
   private final GirlEntity bonfie;
   private static final int APPROACH_TIMEOUT = 300;

   public boolean method_6266() {
      return this.isActive()
         && this.trophy != null
         && this.approachTicks < 300
         && this.bonfie.method_37908().method_8320(this.trophy).method_26204() instanceof class_2190;
   }

   public boolean method_6264() {
      if (this.rescanCooldown > 0) {
         this.rescanCooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         this.trophy = this.findTrophy();
         if (this.trophy == null) {
            this.rescanCooldown = 100;
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6268() {
      if (this.trophy != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_20248(this.trophy.method_10263() + 0.5, this.trophy.method_10264() + 0.5, this.trophy.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.trophy.method_10263() + 0.5, this.trophy.method_10264() + 0.5, this.trophy.method_10260() + 0.5) > 6.0) {
            if (this.bonfie.method_5942().method_6357()) {
               this.bonfie.method_5942().method_6337(this.trophy.method_10263() + 0.5, this.trophy.method_10264(), this.trophy.method_10260() + 0.5, 0.9);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.comment();
            this.bonfie.getAttentionMemory().note(uv.token("trophy", this.trophy));
            this.trophy = null;
            this.rescanCooldown = 900;
         }
      }
   }

   private class_2338 findTrophy() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();

      for (int var6 = -7; var6 <= 7; var6++) {
         for (int var7 = -7; var7 <= 7; var7++) {
            for (int var8 = -3; var8 <= 3; var8++) {
               var5.method_10103(var1.method_10263() + var6, var1.method_10264() + var8, var1.method_10260() + var7);
               if (this.bonfie.method_37908().method_8320(var5).method_26204() instanceof class_2190) {
                  class_2338 var9 = var5.method_10062();
                  if (this.bonfie.getAttentionMemory().isFresh(uv.token("trophy", var9))) {
                     double var10 = var1.method_10262(var9);
                     if (var10 < var3) {
                        var3 = var10;
                        var2 = var9;
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   public xf(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6269() {
      this.approachTicks = 0;
   }

   private void comment() {
      class_2680 var1 = this.bonfie.method_37908().method_8320(this.trophy);
      class_2485 var2 = null;
      if (var1.method_26204() instanceof class_2190 var3) {
         var2 = var3.method_9327();
      }

      String var5;
      if (var2 == class_2486.field_11511) {
         var5 = "bonfie.trophy_comment_goal.1";
         this.bonfie.requestAction("think_pose");
         this.bonfie.triggerGiftWowFace(80);
      } else if (var2 == class_2486.field_11513) {
         var5 = "bonfie.trophy_comment_goal.2";
         this.bonfie.requestAction("look_around");
      } else if (var2 == class_2486.field_11507) {
         var5 = "bonfie.trophy_comment_goal.3";
         this.bonfie.requestAction("head_tilt_right");
      } else if (var2 == class_2486.field_11512) {
         var5 = "bonfie.trophy_comment_goal.4";
         this.bonfie.requestAction("head_tilt_left");
      } else if (var2 == class_2486.field_11508) {
         var5 = "bonfie.trophy_comment_goal.5";
         this.bonfie.requestAction("look_around");
      } else if (var2 == class_2486.field_41313) {
         var5 = "bonfie.trophy_comment_goal.6";
         this.bonfie.requestAction("nod_smile");
      } else if (var2 == class_2486.field_11510) {
         var5 = "bonfie.trophy_comment_goal.7";
         this.bonfie.requestAction("head_tilt_right");
      } else {
         var5 = "bonfie.trophy_comment_goal.8";
         this.bonfie.requestAction("nod_smile");
      }

      this.bonfie.speakToOwner(var5, 600);
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.trophy = null;
      this.rescanCooldown = 100;
   }
}
