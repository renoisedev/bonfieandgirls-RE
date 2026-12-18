package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class wc extends class_1352 {
   private int waitTicks;
   private final GirlEntity bonfie;
   private static final double PLAYER_NEAR_SQ = 36.0;
   private static final int WAIT_LIMIT = 3600;
   private int stuckTicks;
   private boolean arrived;
   private static final double ARRIVE_DIST_SQ = 6.25;
   private static final int STUCK_LIMIT = 240;

   public boolean method_6264() {
      return this.isActive();
   }

   public void method_6268() {
      class_2338 var1 = this.bonfie.getMarkerPos().orElse(null);
      if (var1 != null) {
         double var2 = var1.method_10263() + 0.5;
         double var4 = var1.method_10260() + 0.5;
         class_1309 var6 = this.bonfie.method_35057();
         if (!this.arrived) {
            this.bonfie.method_5988().method_20248(var2, var1.method_10264() + 0.5, var4);
            double var7 = this.bonfie.method_5649(var2, var1.method_10264() + 1, var4);
            if (var7 <= 6.25) {
               this.arrived = true;
               this.bonfie.method_5942().method_6340();
               this.bonfie.speakToOwner(this.bonfie.markerArrivedLine(), 0);
            } else {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(var2, var1.method_10264() + 1, var4, 1.1);
               }

               if (this.bonfie.method_5942().method_6357()) {
                  this.stuckTicks++;
               } else {
                  this.stuckTicks = 0;
               }

               if (this.stuckTicks > 240) {
                  this.bonfie.method_5942().method_6340();
                  this.bonfie.method_5808(var2, var1.method_10264() + 1, var4, this.bonfie.method_36454(), 0.0F);
                  this.arrived = true;
                  this.bonfie.speakToOwner("bonfie.marker_goal.1", 0);
               }
            }
         } else {
            this.bonfie.method_5942().method_6340();
            if (var6 != null) {
               this.bonfie.method_5988().method_6226(var6, 30.0F, 30.0F);
            }

            if (var6 != null && var6.method_37908() == this.bonfie.method_37908() && this.bonfie.method_5858(var6) <= 36.0) {
               this.bonfie.speakToOwner(this.bonfie.markerReunionLine(), 0);
               this.bonfie.requestAction("nod_smile");
               this.bonfie.clearMarker();
            } else {
               if (++this.waitTicks > 3600) {
                  this.bonfie.speakToOwner(this.bonfie.markerTiredLine(), 0);
                  if (var6 != null) {
                     this.bonfie.method_20620(var6.method_23317(), var6.method_23318(), var6.method_23321());
                  }

                  this.bonfie.clearMarker();
               }
            }
         }
      }
   }

   public wc(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6266() {
      return this.isActive();
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   private boolean isActive() {
      return this.bonfie.hasMarker()
         && !this.bonfie.isMarkerHostile()
         && this.bonfie.getMode() == BonfieMode.FOLLOW
         && this.bonfie.method_5968() == null
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isHeldStill();
   }

   public void method_6269() {
      this.stuckTicks = 0;
      this.waitTicks = 0;
      this.arrived = false;
   }
}
