package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_5819;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class wI extends class_1352 {
   private class_2338 target;
   private static final int NOTHING_COOLDOWN = 600;
   private static final int SEARCH_RADIUS = 20;
   private int cooldown;
   private final GirlEntity bonfie;

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         this.target = this.findGrass();
         if (this.target == null) {
            this.bonfie.speakToOwner("bonfie.seeds_gather_goal.1", 1800);
            this.cooldown = xq.cooldownUntil(this.bonfie, 600);
            return false;
         } else {
            return true;
         }
      }
   }

   public wI(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6266() {
      return this.isActive() && this.target != null;
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.target = null;
   }

   private class_2338 findGrass() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-20, -3, -20), var1.method_10069(20, 3, 20))) {
         if (this.isGrass(var6)) {
            double var7 = var1.method_10262(var6);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      return var2;
   }

   private boolean isGrass(class_2338 p) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(p);
      return var2.method_27852(class_2246.field_10479) || var2.method_27852(class_2246.field_10214) || var2.method_27852(class_2246.field_10112);
   }

   private boolean isActive() {
      return this.bonfie instanceof xY var1
         && var1.getVariant() == CompanionVariant.CHIKU
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.SEEDS;
   }

   public void method_6268() {
      if (this.target != null) {
         if (!this.isGrass(this.target)) {
            this.target = null;
         } else {
            double var1 = this.bonfie.method_5649(this.target.method_10263() + 0.5, this.target.method_10264() + 0.5, this.target.method_10260() + 0.5);
            if (var1 > 4.0) {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(this.target.method_10263() + 0.5, this.target.method_10264(), this.target.method_10260() + 0.5, 0.85);
               }
            } else {
               this.bonfie.method_5942().method_6340();
               this.bonfie.requestAction("harvest");
               if (this.bonfie.method_37908() instanceof class_3218 var3) {
                  var3.method_8651(this.target, false, this.bonfie);
                  class_5819 var6 = this.bonfie.method_6051();
                  if (var6.method_43057() < 0.65F) {
                     this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8317, 1 + var6.method_43048(2)));
                  }

                  float var5 = var6.method_43057();
                  if (var5 < 0.1F) {
                     this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8179));
                  } else if (var5 < 0.2F) {
                     this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8567));
                  } else if (var5 < 0.28F) {
                     this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8309));
                  }
               }

               this.target = null;
               this.cooldown = xq.cooldownUntil(this.bonfie, 12);
            }
         }
      }
   }
}
