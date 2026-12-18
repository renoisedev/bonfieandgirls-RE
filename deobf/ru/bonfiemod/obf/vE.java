package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3532;

public final class vE {
   private int blows;
   private final vG settle;
   private class_2338 pos;
   private int need;
   private final vH standOff = new vH();

   public boolean tick(GirlEntity girl, vx anim, class_1799 tool, int fallbackBeat) {
      if (this.pos == null) {
         return false;
      } else {
         class_2680 var5 = girl.method_37908().method_8320(this.pos);
         if (var5.method_26215()) {
            this.crack(girl, -1);
            return true;
         } else {
            boolean var6 = this.settle.tick(girl);
            if (anim.finishing(girl)) {
               return false;
            } else if (!vJ.face(girl, this.pos, vJ.faceTolerance(anim))) {
               anim.pause(girl);
               return false;
            } else {
               int var7 = vx.kindFor(tool, this.pos.method_10264(), class_3532.method_15357(girl.method_23318()));
               if (!this.standOff.tick(girl, this.pos, var7, anim.isPlaying())) {
                  anim.pause(girl);
                  return false;
               } else if (!anim.isPlaying() && !var6) {
                  return false;
               } else {
                  anim.play(girl, var7);
                  if (!anim.beat(girl, fallbackBeat)) {
                     return false;
                  } else {
                     this.blows++;
                     if (girl.method_37908() instanceof class_3218 var8) {
                        var8.method_8396(
                           null, this.pos, var5.method_26231().method_10596(), class_3419.field_15245, 0.8F, 0.75F + girl.method_6051().method_43057() * 0.2F
                        );
                        var8.method_14199(
                           new class_2388(class_2398.field_11217, var5),
                           this.pos.method_10263() + 0.5,
                           this.pos.method_10264() + 0.5,
                           this.pos.method_10260() + 0.5,
                           6,
                           0.25,
                           0.25,
                           0.25,
                           0.05
                        );
                     }

                     if (this.blows < this.need) {
                        this.crack(girl, Math.min(9, this.blows * 10 / this.need));
                        return false;
                     } else {
                        this.crack(girl, -1);
                        xq.breakIntoInventory(girl, this.pos, tool);
                        anim.followThrough(girl, fallbackBeat);
                        return true;
                     }
                  }
               }
            }
         }
      }
   }

   private void crack(GirlEntity girl, int stage) {
      if (this.pos != null && girl.method_37908() instanceof class_3218 var3) {
         var3.method_8517(girl.method_5628(), this.pos, stage);
      }
   }

   public void begin(GirlEntity girl, class_2338 pos) {
      this.pos = posx.method_10062();
      this.blows = 0;
      this.standOff.reset();
      class_2680 var3 = girl.method_37908().method_8320(posx);
      this.need = Math.max(1, Math.round(vJ.breakTicks(girl, var3, posx) / 10.0F));
   }

   public vE() {
      this.settle = new vG();
   }

   public void cancel(GirlEntity girl) {
      if (this.pos != null) {
         this.crack(girl, -1);
      }

      this.pos = null;
   }

   public class_2338 pos() {
      return this.pos;
   }
}
