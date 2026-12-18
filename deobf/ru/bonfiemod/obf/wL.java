package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_3532;
import net.minecraft.class_1352.class_4134;

public class wL extends class_1352 {
   private static final double CLOSE_SQ = 16.0;
   private static final double OWNER_SQ = 256.0;
   private final GirlEntity girl;
   private static final float GOOD_MOOD = 45.0F;
   private int timer;

   public void method_6269() {
      this.timer = 30 + this.girl.method_6051().method_43048(40);
   }

   public wL(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.noneOf(class_4134.class));
   }

   public void method_6268() {
      if (--this.timer <= 0) {
         this.timer = 60 + this.girl.method_6051().method_43048(110);
         class_1309 var1 = this.girl.method_35057();
         boolean var2 = var1 != null && var1.method_37908() == this.girl.method_37908() && this.girl.method_5858(var1) < 256.0;
         boolean var3 = this.girl.getMood() >= 45.0F;
         int var4 = this.girl.method_6051().method_43048(100);
         if (var4 < 40) {
            this.girl.setGazePoint(this.pointAhead(0.0F, 12 + this.girl.method_6051().method_43048(9), 2 + this.girl.method_6051().method_43048(6)));
            if (var3 && this.girl.method_6051().method_43048(3) == 0) {
               this.girl.triggerDynamicSmile();
            }
         } else if (var4 < 60) {
            float var5 = (this.girl.method_6051().method_43056() ? 1 : -1) * (45.0F + this.girl.method_6051().method_43048(35));
            this.girl.setGazePoint(this.pointAhead(var5, 6 + this.girl.method_6051().method_43048(6), this.girl.method_6051().method_43048(3)));
         } else if (var4 < 72) {
            this.girl.setGazePoint(this.pointAhead(0.0F, 3, -2));
            this.girl.triggerThoughtfulFace(70 + this.girl.method_6051().method_43048(50));
         } else if (var2) {
            this.girl.setGazeEntity(var1);
            if (this.girl.method_5858(var1) < 16.0 && this.girl.method_6051().method_43048(3) == 0) {
               this.girl.triggerShyBlush();
            } else if (var3 && this.girl.method_6051().method_43048(2) == 0) {
               this.girl.triggerDynamicSmile();
            }

            this.timer = 50 + this.girl.method_6051().method_43048(70);
         } else {
            this.girl.clearGaze();
         }
      }
   }

   public void method_6270() {
      this.girl.clearGaze();
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public boolean method_6264() {
      return this.girl.method_6172()
         && !this.girl.isLyingInBed()
         && !this.girl.inContactSequence()
         && !this.girl.hasRider()
         && !this.girl.method_6113()
         && !this.girl.isStormScared()
         && !tP.active(this.girl);
   }

   private class_2338 pointAhead(float sideDeg, int dist, int dy) {
      float var4 = (this.girl.field_6283 + sideDeg) * (float) (Math.PI / 180.0);
      double var5 = this.girl.method_23317() - class_3532.method_15374(var4) * dist;
      double var7 = this.girl.method_23321() + class_3532.method_15362(var4) * dist;
      return class_2338.method_49637(var5, this.girl.method_23320() + dy, var7);
   }
}
