package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;

public class xi extends class_1352 {
   private final GirlEntity girl;
   private int repathTimer;
   private static final int REPATH_INTERVAL = 20;

   private void arrive(AB order) {
      AA var2 = order.purpose();
      class_2561 var3 = order.label();
      this.girl.method_5942().method_6340();
      order.clear();
      if (var2 == AA.CHARGE) {
         int var6 = ty.ticksToFull(this.girl.getEnergy());
         if (!this.girl.getNightSleep().canBeginOrderedCharge(var6)) {
            this.girl.speakToOwner(class_2561.method_43471("bonfie.order.charge_failed"), 0);
         } else {
            this.girl
               .speakToOwner(
                  class_2561.method_43469("bonfie.order.charging", new Object[]{Math.max(1, var6 / 1200)}), 0, SpeechPriority.RESPONSE, "charge/start"
               );
            this.girl.getNightSleep().beginOrderedCharge(var6);
         }
      } else {
         this.girl.speakToOwner(class_2561.method_43469("bonfie.order.arrived", new Object[]{var3}), 0);
         if (this.girl.method_35057() instanceof class_3222 var4) {
            b.homeWalked(var4);
         }
      }
   }

   public boolean method_6266() {
      return this.available();
   }

   private boolean available() {
      AB var1 = this.girl.walkOrder();
      return var1.isActive()
         && this.girl.method_5968() == null
         && !this.girl.isHeldStill()
         && !this.girl.method_6113()
         && !this.girl.isLyingInBed()
         && !this.girl.method_6172()
         && !this.girl.hasRider()
         && !this.girl.isActionPlaying();
   }

   public boolean method_6264() {
      return this.available();
   }

   public void method_6269() {
      this.repathTimer = 0;
   }

   public xi(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }

   public void method_6268() {
      AB var1 = this.girl.walkOrder();
      class_2338 var2 = var1.target();
      if (var2 != null) {
         this.girl.method_5988().method_20248(var2.method_10263() + 0.5, var2.method_10264() + 1.0, var2.method_10260() + 0.5);
         if (this.girl.method_5649(var2.method_10263() + 0.5, var2.method_10264() + 0.5, var2.method_10260() + 0.5) <= 9.0) {
            this.arrive(var1);
         } else if (!var1.tickDown()) {
            this.girl.method_5942().method_6340();
            this.girl.speakToOwner(class_2561.method_43469("bonfie.order.failed", new Object[]{var1.label()}), 0);
            var1.clear();
         } else {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 20;
               this.girl.method_5942().method_6337(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5, 0.9);
            }
         }
      }
   }
}
