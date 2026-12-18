package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.scene.ContactGesture;

public class uR extends class_1352 {
   private final GirlEntity bonfie;
   private static final double SLOW_SPEED = 0.6;

   public boolean method_38846() {
      return true;
   }

   public boolean method_6264() {
      return this.bonfie.inContactSequence() && this.bonfie.getContactPlayer() != null;
   }

   public void method_6268() {
      class_3222 var1 = this.bonfie.getContactPlayer();
      if (var1 != null) {
         double var2 = ownTurn(this.bonfie);
         if (!this.bonfie.isContactApproaching() && !Double.isNaN(var2)) {
            double var4 = var1.method_23317() - this.bonfie.method_23317();
            double var6 = var1.method_23321() - this.bonfie.method_23321();
            double var8 = Math.hypot(var4, var6);
            if (var8 > 1.0E-4) {
               var4 /= var8;
               var6 /= var8;
               double var10 = Math.toRadians(var2);
               double var12 = Math.cos(var10) * var4 - Math.sin(var10) * var6;
               double var14 = Math.cos(var10) * var6 + Math.sin(var10) * var4;
               double var16 = this.bonfie.method_23317() + var12 * 2.0;
               double var18 = this.bonfie.method_23321() + var14 * 2.0;
               this.bonfie.method_5988().method_6230(var16, this.bonfie.method_23320(), var18, 12.0F, 12.0F);
               this.faceBodyToward(var16, var18);
            }
         } else if (!this.bonfie.isContactApproaching() && turnsAway(this.bonfie.getContactAction())) {
            this.bonfie
               .method_5988()
               .method_6230(
                  2.0 * this.bonfie.method_23317() - var1.method_23317(),
                  this.bonfie.method_23320(),
                  2.0 * this.bonfie.method_23321() - var1.method_23321(),
                  10.0F,
                  10.0F
               );
         } else {
            this.bonfie.method_5988().method_6230(var1.method_23317(), var1.method_23320(), var1.method_23321(), 30.0F, 30.0F);
            if (!this.bonfie.isContactApproaching()) {
               this.faceBodyToward(var1.method_23317(), var1.method_23321());
            }
         }

         if (this.bonfie.isContactApproaching()) {
            double var21 = this.bonfie.isContactSlowApproach() ? 0.6 : 1.0;
            double var23 = var1.method_23317() - this.bonfie.method_23317();
            double var24 = var1.method_23321() - this.bonfie.method_23321();
            if (var23 * var23 + var24 * var24 < 4.0) {
               this.bonfie.method_5942().method_6340();
               this.bonfie.method_5962().method_6239(var1.method_23317(), var1.method_23318(), var1.method_23321(), var21);
            } else if (this.bonfie.method_5942().method_6357() || this.bonfie.field_6012 % 10 == 0) {
               this.bonfie.method_5942().method_6335(var1, var21 * 1.05);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie.method_5962().method_6239(this.bonfie.method_23317(), this.bonfie.method_23318(), this.bonfie.method_23321(), 0.0);
         }
      }
   }

   private void faceBodyToward(double tx, double tz) {
      this.bonfie.faceBodyToward(tx, tz, 12.0F);
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   private static double ownTurn(GirlEntity bonfie) {
      ContactGesture var1 = ContactGesture.byId(bonfiex.getContactAction());
      return var1 == null ? Double.NaN : var1.facingTurnFor(bonfiex);
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public uR(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   private static boolean turnsAway(String action) {
      return "spank".equals(action) || "scratch_tail".equals(action);
   }
}
