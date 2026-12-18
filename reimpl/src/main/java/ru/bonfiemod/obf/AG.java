package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import net.minecraft.class_1308;
import net.minecraft.class_1937;
import net.minecraft.class_2382;
import net.minecraft.class_5321;
import ru.bonfiemod.obf.AD;
import ru.bonfiemod.obf.AF;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.tm;
import ru.bonfiemod.obf.xq;

public final class AG {
   static final int FREE_SLOTS_ENOUGH = 3;
   static final int SHIFT_TICKS = 6000;
   final GirlEntity girl;
   static final int CHECK_INTERVAL = 40;
   int shiftEndTick;
   AF where = AF.NONE;
   static final int LANDING_SEARCH = 6;

   public static String[] kinds() {
      return new String[]{"depart_mine", "depart_sawmill", "return_done", "return_far", "return_tired", "return_full"};
   }

   void say(String string) {
        Object object = this.girl.method_35057();
        if (!(object instanceof class_1657)) {
            return;
        }
        class_1657 class_16572 = (class_1657)object;
        object = ("bonfie.trip." + ((String)string) + "." + (ci.girlId(this.girl)) + ".");
        String[] stringArray = new String[]{(((String)object) + "1"), (((String)object) + "2"), (((String)object) + "3")};
        String callSite = ("trip/" + ((String)string));
        this.girl.sayTo(class_16572, co.pick(this.girl, (String)((Object)callSite), stringArray), SpeechPriority.RESPONSE, (String)((Object)callSite));
    }

   public void tick() {
      if (this.where != AF.NONE) {
         if (this.girl.field_6012 % 40 == 0) {
            if (this.girl.getMode() == BonfieMode.GATHER && !this.girl.hasRider()) {
               AD var1 = this.siteFor(this.where);
               if (var1 != null && var1.isInWorld(this.girl.method_37908().method_27983())) {
                  double var2 = Math.sqrt(var1.getPos().method_10262(this.girl.method_24515()));
                  if (var2 > var1.getRadius()) {
                     this.returnHome("return_far");
                  } else if (this.girl.field_6012 >= this.shiftEndTick) {
                     this.returnHome("return_tired");
                  } else if (this.freeSlots() < 3) {
                     this.returnHome("return_full");
                  }
               } else {
                  this.returnHome("return_done");
               }
            } else {
               this.where = AF.NONE;
            }
         }
      }
   }

   AD siteFor(AF target) {
      return switch (target) {
         case MINE -> this.girl.getMineSite();
         case SAWMILL -> this.girl.getSawmillSite();
         case NONE -> null;
      };
   }

   class_2350 randomHorizontal() {
      class_2350[] var1 = new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11034, class_2350.field_11039};
      return var1[this.girl.method_6051().method_43048(var1.length)];
   }

   public void returnHome(String reasonKey) {
      this.where = AF.NONE;
      this.girl.clearWorkState();
      this.girl.method_5942().method_6340();
      class_2338 var2 = this.girl.getHomePos().orElse(null);
      if (var2 != null && this.girl.isHomeInThisWorld()) {
         class_2338 var3 = this.safeSpotNear(var2);
         if (var3 != null) {
            this.girl.method_5808(var3.method_10263() + 0.5, var3.method_10264(), var3.method_10260() + 0.5, this.girl.method_36454(), 0.0F);
         }
      }

      this.girl.setMode(BonfieMode.CARETAKER);
      this.girl.setCareTask(BonfieCareTask.ALL);
      this.say(reasonKey);
   }

   public boolean isOnTrip() {
      return this.where != AF.NONE;
   }

   int freeSlots() {
      tm var1 = this.girl.getBonfieInventory();
      int var2 = 0;

      for (int var3 = 0; var3 < var1.method_5439(); var3++) {
         if (var1.method_5438(var3).method_7960()) {
            var2++;
         }
      }

      return var2;
   }

   class_2338 safeSpotNear(class_2338 center) {
      return xq.landingSpotNear(this.girl, center, 6);
   }

   public boolean canDepart(AF target) {
      AD var2 = this.siteFor(target);
      return var2 != null && var2.isReachableFrom(this.girl.method_24515(), this.girl.method_37908().method_27983());
   }

   public AF getWhere() {
      return this.where;
   }

   public boolean departTo(AF target) {
      AD var2 = this.siteFor(target);
      if (var2 != null && var2.isReachableFrom(this.girl.method_24515(), this.girl.method_37908().method_27983())) {
         class_2338 var3 = this.safeSpotNear(var2.getPos());
         if (var3 == null) {
            return false;
         } else {
            this.girl.method_5942().method_6340();
            this.girl.clearWorkState();
            this.girl.method_5808(var3.method_10263() + 0.5, var3.method_10264(), var3.method_10260() + 0.5, this.girl.method_36454(), 0.0F);
            this.where = target;
            this.shiftEndTick = this.girl.field_6012 + 6000;
            this.girl.setMode(BonfieMode.GATHER);
            if (target == AF.MINE) {
               this.girl.setGatherTask(BonfieGatherTask.MINE);
               this.girl.setMineTask(BonfieMineTask.TUNNEL);
               this.girl.designateTunnelQuietly(var2.getPos(), this.randomHorizontal());
            } else {
               this.girl.setGatherTask(BonfieGatherTask.CHOP);
            }

            this.say(target == AF.MINE ? "depart_mine" : "depart_sawmill");
            return true;
         }
      } else {
         return false;
      }
   }

   public AG(GirlEntity girl) {
      this.girl = girl;
   }
}
