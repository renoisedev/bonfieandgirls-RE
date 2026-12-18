package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import ru.bonfiemod.chatter.SpeechPriority;
import net.minecraft.class_1297;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;

public final class ty {
   static final int CHARGE_INTERVAL = 120;
   static final int WARN_LEVEL = 15;
   boolean warned;
   public static final int CHARGE_MINUTES = 10;
   int drainTicks;
   int chargeTicks;
   public static final int ENDLESS_SHOWN = 101;
   public static final int MAX = 100;
   public static final int FORCED_CHARGE_TICKS = 12000;
   public static final int DAYS_WITHOUT_SLEEP = 3;
   final GirlEntity girl;
   static final double TALK_RANGE_SQ = 576.0;

   public ty(GirlEntity girl) {
      this.girl = girl;
   }

   public int batteryDays() {
      return this.girl.getSoftware().batteryDays() * this.girl.legendaryMultiplier();
   }

   public void writeNbt(class_2487 nbt) {
      nbt.method_10569("BonfieEnergyDrain", this.drainTicks);
      nbt.method_10556("BonfieEnergyWarned", this.warned);
   }

   public static String[] events() {
      return new String[]{"energy_low", "energy_out"};
   }

   public void addSkippedTicks(long ticks) {
      if (ticks > 0L && !this.girl.hasEndlessCharge()) {
         if (this.girl.method_6113()) {
            this.drainTicks = 0;
            if (this.girl.getEnergy() < 100) {
               long var7 = this.chargeTicks + ticks;
               int var8 = (int)(var7 / 120L);
               this.chargeTicks = (int)(var7 % 120L);
               if (var8 > 0) {
                  this.girl.setEnergy(Math.min(100, this.girl.getEnergy() + var8));
                  if (this.girl.getEnergy() >= 100) {
                     this.warned = false;
                  }
               }
            }
         } else {
            this.chargeTicks = 0;
            if (this.girl.isEnergyDrainFrozen()) {
               this.drainTicks = 0;
            } else {
               long var3 = this.drainTicks + ticks;
               int var5 = this.drainInterval();
               int var6 = (int)(var3 / var5);
               this.drainTicks = (int)(var3 % var5);
               if (var6 > 0 && this.girl.getEnergy() > 0) {
                  this.girl.setEnergy(Math.max(0, this.girl.getEnergy() - var6));
                  if (this.girl.getEnergy() <= 15 && !this.warned) {
                     this.warned = true;
                     this.say("energy_low", SpeechPriority.REACTION);
                  }
               }
            }
         }
      }
   }

   void charge() {
      this.drainTicks = 0;
      if (this.girl.getEnergy() < 100) {
         if (++this.chargeTicks >= 120) {
            this.chargeTicks = 0;
            this.girl.setEnergy(this.girl.getEnergy() + 1);
            if (this.girl.getEnergy() >= 100) {
               this.warned = false;
            }
         }
      }
   }

   void say(String string, SpeechPriority speechPriority) {
        class_1309 class_13092 = this.girl.method_35057();
        if (!(class_13092 instanceof class_1657)) {
            return;
        }
        class_1657 class_16572 = (class_1657)class_13092;
        if (class_13092.method_37908() != this.girl.method_37908()) {
            return;
        }
        if (this.girl.method_5858((class_1297)class_13092) > 576.0) {
            return;
        }
        String callSite = ("bonfie.energy." + ((String)string) + "." + (ci.girlId(this.girl)) + ".");
        String callSite2 = ("energy/" + ((String)string));
        String string2 = co.pick(this.girl, (String)((Object)callSite2), new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2")});
        this.girl.sayTo(class_16572, string2, speechPriority, (String)((Object)callSite2));
    }

   public void readNbt(class_2487 nbt) {
      this.drainTicks = nbt.method_10550("BonfieEnergyDrain");
      this.warned = nbt.method_10577("BonfieEnergyWarned");
      this.chargeTicks = 0;
   }

   public void announceShutdown() {
      this.say("energy_out", SpeechPriority.URGENT);
   }

   public void fullCharge() {
      this.girl.setEnergy(100);
      this.chargeTicks = 0;
      this.drainTicks = 0;
      this.warned = false;
   }

   void drain() {
      this.chargeTicks = 0;
      if (this.girl.isEnergyDrainFrozen()) {
         this.drainTicks = 0;
      } else if (++this.drainTicks >= this.drainInterval()) {
         this.drainTicks = 0;
         int var1 = this.girl.getEnergy();
         if (var1 > 0) {
            this.girl.setEnergy(var1 - 1);
            if (this.girl.getEnergy() <= 15 && !this.warned) {
               this.warned = true;
               this.say("energy_low", SpeechPriority.REACTION);
            }
         }
      }
   }

   public boolean isDrained() {
      return !this.girl.hasEndlessCharge() && this.girl.getEnergy() <= 0;
   }

   public void tick() {
      if (this.girl.hasEndlessCharge()) {
         this.drainTicks = 0;
         this.chargeTicks = 0;
         this.warned = false;
         if (this.girl.getEnergy() < 100) {
            this.girl.setEnergy(100);
         }
      } else if (this.girl.method_6113()) {
         this.charge();
      } else {
         this.drain();
      }
   }

   public static int ticksToFull(int level) {
      return Math.max(0, 100 - Math.max(0, level)) * 120;
   }

   int drainInterval() {
      return this.batteryDays() * 24000 / 100;
   }
}
