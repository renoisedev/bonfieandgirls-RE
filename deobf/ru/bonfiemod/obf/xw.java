package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3414;
import net.minecraft.class_5819;
import ru.bonfiemod.chatter.SpeechPriority;

public final class xw {
   public static final float STORM_LINE = 0.1F;
   public static final int STORM_TICKS = 200;
   public static final float PULSE_LINE = 0.5F;
   private final Set<UUID> struck;
   public static final int PULSE_TICKS = 20;
   private double pulseRadius;
   public static final double BOLT_RANGE = 24.0;
   private static final double RING_ABOVE = 4.0;
   public static final double BOLT_VISUAL_LENGTH = 3.5;
   private static final double RING_BELOW = 1.0;
   private int stormTicks;
   private int pulseTicks;
   public static final float PULSE_DAMAGE = 50.0F;
   public static final double STORM_RADIUS = 15.0;
   private boolean boltArmed;
   public static final float BOLT_DAMAGE = 80.0F;
   private static final double STORM_SENSE = 15.0;
   private boolean initialized;
   private final GirlEntity girl;
   public static final float BOLT_LINE = 0.35F;
   private boolean pulseArmed = true;
   private boolean stormArmed;
   public static final double PULSE_RADIUS = 20.0;
   public static final float STORM_DAMAGE = 30.0F;
   private static final double PULSE_SENSE = 16.0;
   public static final int BOLT_VISUAL_TICKS = 12;
   private static final int ZAP_INTERVAL = 20;

   private void say(xv kind) {
      this.girl
         .speakToOwner(
            class_2561.method_43471(lineKey(this.girl, kind)),
            0,
            SpeechPriority.URGENT,
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","electric-">(kind.name())
         );
   }

   private static String lineKey(GirlEntity girl, xv kind) {
      if (girlx instanceof xY var2) {
         return switch (var2.getVariant()) {
            case CHIKU -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.chiku.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.chiku.1";
                  case STORM:
                     yield "bonfie.electric.storm.chiku.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case FEXA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.fexa.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.fexa.1";
                  case STORM:
                     yield "bonfie.electric.storm.fexa.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case FRENNI -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.frenni.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.frenni.1";
                  case STORM:
                     yield "bonfie.electric.storm.frenni.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case MARIE -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.marie.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.marie.1";
                  case STORM:
                     yield "bonfie.electric.storm.marie.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case ELORA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.elora.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.elora.1";
                  case STORM:
                     yield "bonfie.electric.storm.elora.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case LUCIA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.lucia.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.lucia.1";
                  case STORM:
                     yield "bonfie.electric.storm.lucia.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case RUBIE -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.rubie.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.rubie.1";
                  case STORM:
                     yield "bonfie.electric.storm.rubie.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case GOLDIE -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.goldie.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.goldie.1";
                  case STORM:
                     yield "bonfie.electric.storm.goldie.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case MALO -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.malo.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.malo.1";
                  case STORM:
                     yield "bonfie.electric.storm.malo.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case RENAMON -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.renamon.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.renamon.1";
                  case STORM:
                     yield "bonfie.electric.storm.renamon.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case ROXY -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.roxy.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.roxy.1";
                  case STORM:
                     yield "bonfie.electric.storm.roxy.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case MIKO -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.miko.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.miko.1";
                  case STORM:
                     yield "bonfie.electric.storm.miko.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case NILE -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.nile.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.nile.1";
                  case STORM:
                     yield "bonfie.electric.storm.nile.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case SAMMY -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.sammy.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.sammy.1";
                  case STORM:
                     yield "bonfie.electric.storm.sammy.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case POPPI -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.poppi.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.poppi.1";
                  case STORM:
                     yield "bonfie.electric.storm.poppi.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case CELESTIA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.celestia.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.celestia.1";
                  case STORM:
                     yield "bonfie.electric.storm.celestia.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case BALLORA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.ballora.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.ballora.1";
                  case STORM:
                     yield "bonfie.electric.storm.ballora.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case FFREDDY -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.ffreddy.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.ffreddy.1";
                  case STORM:
                     yield "bonfie.electric.storm.ffreddy.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case FFOXY -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.ffoxy.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.ffoxy.1";
                  case STORM:
                     yield "bonfie.electric.storm.ffoxy.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case LOLBIT -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.lolbit.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.lolbit.1";
                  case STORM:
                     yield "bonfie.electric.storm.lolbit.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case ANKHA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.ankha.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.ankha.1";
                  case STORM:
                     yield "bonfie.electric.storm.ankha.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case VILMA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.vilma.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.vilma.1";
                  case STORM:
                     yield "bonfie.electric.storm.vilma.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case ELIZA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.eliza.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.eliza.1";
                  case STORM:
                     yield "bonfie.electric.storm.eliza.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case ENNI -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.enni.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.enni.1";
                  case STORM:
                     yield "bonfie.electric.storm.enni.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case FLUTTERSHY -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.fluttershy.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.fluttershy.1";
                  case STORM:
                     yield "bonfie.electric.storm.fluttershy.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case RORRE -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.rorre.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.rorre.1";
                  case STORM:
                     yield "bonfie.electric.storm.rorre.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case TSIRA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.tsira.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.tsira.1";
                  case STORM:
                     yield "bonfie.electric.storm.tsira.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case ARI -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.ari.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.ari.1";
                  case STORM:
                     yield "bonfie.electric.storm.ari.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case SIERA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.siera.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.siera.1";
                  case STORM:
                     yield "bonfie.electric.storm.siera.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case FEMMI -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.femmi.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.femmi.1";
                  case STORM:
                     yield "bonfie.electric.storm.femmi.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case MAKIMA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.makima.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.makima.1";
                  case STORM:
                     yield "bonfie.electric.storm.makima.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case TANGLE -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.tangle.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.tangle.1";
                  case STORM:
                     yield "bonfie.electric.storm.tangle.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case NYX -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.nyx.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.nyx.1";
                  case STORM:
                     yield "bonfie.electric.storm.nyx.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case SKELLIGA -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.skelliga.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.skelliga.1";
                  case STORM:
                     yield "bonfie.electric.storm.skelliga.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
            case KABOOM -> {
               switch (kind) {
                  case PULSE:
                     yield "bonfie.electric.pulse.kaboom.1";
                  case BOLT:
                     yield "bonfie.electric.bolt.kaboom.1";
                  case STORM:
                     yield "bonfie.electric.storm.kaboom.1";
                  default:
                     throw new IncompatibleClassChangeError();
               }
            }
         };
      } else {
         return switch (kind) {
            case PULSE -> "bonfie.electric.pulse.bonfie.1";
            case BOLT -> "bonfie.electric.bolt.bonfie.1";
            case STORM -> "bonfie.electric.storm.bonfie.1";
         };
      }
   }

   private long worldTime() {
      return this.girl.method_37908() == null ? 0L : this.girl.method_37908().method_8510();
   }

   private void startStorm() {
      this.stormArmed = false;
      this.pulseArmed = false;
      this.boltArmed = false;
      this.stormTicks = 200;
      this.girl.setElectricAegisEnd(this.worldTime() + 200L);
      this.say(xv.STORM);
      this.zap();
   }

   private class_3218 server() {
      return this.girl.method_37908() instanceof class_3218 var1 ? var1 : null;
   }

   private void sparkShell() {
      class_5819 var1 = this.girl.method_6051();
      double var2 = this.girl.method_23323(0.55);

      for (int var4 = 0; var4 < 10; var4++) {
         double var5 = var1.method_43058() * Math.PI * 2.0;
         double var7 = 0.7 + var1.method_43058() * 0.55;
         this.spark(
            this.girl.method_23317() + Math.cos(var5) * var7, var2 + (var1.method_43058() - 0.3) * 1.4, this.girl.method_23321() + Math.sin(var5) * var7, 1
         );
      }

      this.smoke();
   }

   private class_1309 nearestFoe(double range) {
      class_3218 var3 = this.server();
      if (var3 == null) {
         return null;
      } else {
         class_238 var4 = this.girl.method_5829().method_1009(range, 8.0, range);
         class_1309 var5 = null;
         double var6 = range * range;

         for (class_1309 var9 : var3.method_8390(class_1309.class, var4, this::isFoe)) {
            double var10 = this.girl.method_5858(var9);
            if (var10 < var6) {
               var6 = var10;
               var5 = var9;
            }
         }

         return var5;
      }
   }

   private void shock(class_1309 victim, float amount) {
      victim.field_6008 = 0;
      victim.method_5643(this.girl.method_48923().method_48812(this.girl), amount * this.girl.legendaryMultiplier());
   }

   public void readNbt(class_2487 nbt) {
      if (nbt.method_10545("BonfieElectricInit")) {
         this.initialized = nbt.method_10577("BonfieElectricInit");
         this.pulseArmed = nbt.method_10577("BonfieElectricPulseArmed");
         this.boltArmed = nbt.method_10577("BonfieElectricBoltArmed");
         this.stormArmed = nbt.method_10577("BonfieElectricStormArmed");
         this.pulseTicks = Math.max(0, nbt.method_10550("BonfieElectricPulseTicks"));
         this.pulseRadius = Math.max(0.0, nbt.method_10574("BonfieElectricPulseRadius"));
         this.stormTicks = Math.max(0, nbt.method_10550("BonfieElectricStormTicks"));
         this.struck.clear();
         class_2499 var2 = nbt.method_10554("BonfieElectricHits", 10);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            this.struck.add(var2.method_10602(var3).method_25926("Id"));
         }
      }
   }

   private void startPulse() {
      this.pulseArmed = false;
      this.pulseTicks = 20;
      this.pulseRadius = 0.0;
      this.struck.clear();
      this.girl.requestActionForced("fexa_stomp");
      this.say(xv.PULSE);
      this.play(Hn.ELECTRIC_PULSE, 1.15F);
      this.showPulse();
   }

   private void showPulse() {
      long var1 = this.worldTime();
      int var3 = Math.max(0, 20 - this.pulseTicks);
      this.girl.setElectricPulseWindow(var1 - var3, var1 - var3 + 20L);
   }

   private class_1309 aim() {
      class_1309 var1 = this.girl.method_5968();
      return var1 != null && this.isFoe(var1) && this.girl.method_5739(var1) <= 24.0 ? var1 : this.nearestFoe(24.0);
   }

   private void shutdown() {
      this.girl.setElectricAegisEnd(this.worldTime());
      this.girl.setEnergy(0);
      if (this.girl.getNightSleep().canBeginForcedCharge()) {
         this.girl.getEnergyComponent().announceShutdown();
         this.girl.getNightSleep().beginForcedCharge(12000);
      }
   }

   private double horizontal(class_1309 living) {
      double var2 = living.method_23317() - this.girl.method_23317();
      double var4 = living.method_23321() - this.girl.method_23321();
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   private void rearm() {
      float var1 = this.ratio();
      if (var1 >= 0.5F) {
         this.pulseArmed = true;
      }

      if (var1 >= 0.35F) {
         this.boltArmed = true;
      }

      if (var1 >= 0.1F) {
         this.stormArmed = true;
      }
   }

   private boolean isFoe(class_1309 living) {
      if (living == this.girl || !living.method_5805()) {
         return false;
      } else if (!(living instanceof class_1657) && !(living instanceof GirlEntity)) {
         if (living instanceof class_1321 var2 && var2.method_6181()) {
            return false;
         } else if (living instanceof class_1308 var4) {
            if (var4 instanceof class_1569) {
               return true;
            } else {
               class_1309 var3 = var4.method_5968();
               return var3 instanceof class_1657 || var3 instanceof GirlEntity;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void zap() {
      class_3218 var1 = this.server();
      if (var1 != null) {
         this.play(Hn.ELECTRIC_STORM, 0.9F);
         this.sparkShell();
         class_238 var2 = this.girl.method_5829().method_1009(15.0, 6.0, 15.0);

         for (class_1309 var4 : var1.method_8390(class_1309.class, var2, this::isFoe)) {
            if (!(this.girl.method_5739(var4) > 15.0)) {
               this.shock(var4, 30.0F);
               this.sparkBolt(var4);
            }
         }
      }
   }

   private void tryStart() {
      float var1 = this.ratio();
      if (var1 < 0.1F && this.stormArmed && this.nearestFoe(15.0) != null) {
         this.pulseArmed = false;
         this.boltArmed = false;
         this.startStorm();
      } else if (var1 < 0.35F && this.boltArmed && this.aim() != null) {
         this.pulseArmed = false;
         this.startBolt();
      } else if (var1 < 0.5F && this.pulseArmed && this.nearestFoe(16.0) != null) {
         this.startPulse();
      }
   }

   private void sparkBolt(class_1309 target) {
      class_3218 var2 = this.server();
      if (var2 != null) {
         class_243 var3 = new class_243(this.girl.method_23317(), this.girl.method_23323(0.72), this.girl.method_23321());
         class_243 var4 = new class_243(target.method_23317(), target.method_23323(0.55), target.method_23321());
         double var5 = var3.method_1022(var4);
         int var7 = Math.max(4, (int)(var5 * 2.0));
         class_5819 var8 = this.girl.method_6051();

         for (int var9 = 0; var9 <= var7; var9++) {
            class_243 var10 = var3.method_35590(var4, (double)var9 / var7);
            double var11 = (1.0 - Math.abs((double)var9 / var7 - 0.5) * 2.0) * 0.55;
            this.spark(
               var10.field_1352 + (var8.method_43058() - 0.5) * var11,
               var10.field_1351 + (var8.method_43058() - 0.5) * var11,
               var10.field_1350 + (var8.method_43058() - 0.5) * var11,
               2
            );
         }

         this.spark(var4.field_1352, var4.field_1351, var4.field_1350, 16);
      }
   }

   private void advancePulse() {
      if (this.girl.getElectricPulseEnd() <= 0L) {
         this.showPulse();
      }

      double var1 = 20.0 * (20 - this.pulseTicks + 1) / 20.0;
      this.strikeBand(this.pulseRadius, var1);
      this.sparkRing(var1);
      this.pulseRadius = var1;
      if (--this.pulseTicks <= 0) {
         this.pulseTicks = 0;
         this.pulseRadius = 0.0;
         this.struck.clear();
      }
   }

   public xw(GirlEntity girl) {
      this.boltArmed = true;
      this.stormArmed = true;
      this.struck = new HashSet<>();
      this.girl = girlx;
   }

   public void writeNbt(class_2487 nbt) {
      if (this.initialized || this.pulseTicks > 0 || this.stormTicks > 0) {
         nbt.method_10556("BonfieElectricInit", this.initialized);
         nbt.method_10556("BonfieElectricPulseArmed", this.pulseArmed);
         nbt.method_10556("BonfieElectricBoltArmed", this.boltArmed);
         nbt.method_10556("BonfieElectricStormArmed", this.stormArmed);
         nbt.method_10569("BonfieElectricPulseTicks", this.pulseTicks);
         nbt.method_10549("BonfieElectricPulseRadius", this.pulseRadius);
         nbt.method_10569("BonfieElectricStormTicks", this.stormTicks);
         class_2499 var2 = new class_2499();

         for (UUID var4 : this.struck) {
            class_2487 var5 = new class_2487();
            var5.method_25927("Id", var4);
            var2.add(var5);
         }

         nbt.method_10566("BonfieElectricHits", var2);
      }
   }

   private boolean inBand(class_1309 living, double inner, double outer) {
      double var6 = this.horizontal(living);
      if (!(var6 < inner - 0.05) && !(var6 > outer + 0.05)) {
         class_238 var8 = living.method_5829();
         double var9 = this.girl.method_23318();
         return var8.field_1325 >= var9 - 1.0 && var8.field_1322 <= var9 + 4.0;
      } else {
         return false;
      }
   }

   private void advanceStorm() {
      if (--this.stormTicks <= 0) {
         this.stormTicks = 0;
         this.shutdown();
      } else {
         if ((200 - this.stormTicks) % 20 == 0) {
            this.zap();
         } else if (this.stormTicks % 5 == 0) {
            this.sparkShell();
         }
      }
   }

   private void startBolt() {
      this.boltArmed = false;
      class_1309 var1 = this.aim();
      if (var1 != null) {
         this.shock(var1, 80.0F);
         this.sparkBolt(var1);
         this.girl.showElectricBolt(var1.method_5628(), this.worldTime() + 12L);
         this.say(xv.BOLT);
         this.play(Hn.ELECTRIC_BOLT, 1.0F);
      }
   }

   public boolean isAegisActive() {
      return this.stormTicks > 0;
   }

   public boolean isPulseRunning() {
      return this.pulseTicks > 0;
   }

   private void strikeBand(double inner, double outer) {
      class_3218 var5 = this.server();
      if (var5 != null) {
         class_238 var6 = this.girl.method_5829().method_1009(20.0, 4.0, 20.0);

         for (class_1309 var8 : var5.method_8390(class_1309.class, var6, this::isFoe)) {
            if (!this.struck.contains(var8.method_5667()) && this.inBand(var8, inner, outer)) {
               this.struck.add(var8.method_5667());
               this.shock(var8, 50.0F);
               this.spark(var8.method_23317(), var8.method_23323(0.6), var8.method_23321(), 8);
            }
         }
      }
   }

   private float ratio() {
      float var1 = this.girl.method_6063();
      return var1 <= 0.0F ? 1.0F : this.girl.method_6032() / var1;
   }

   private boolean mayFight() {
      return !this.girl.method_6113()
         && !this.girl.isAwaitingBoot()
         && !this.girl.inContactSequence()
         && !this.girl.isInNovelScene()
         && this.girl.method_6032() > 0.0F;
   }

   private void smoke() {
      class_3218 var1 = this.server();
      if (var1 != null) {
         var1.method_14199(EW.ELECTRIC_SMOKE, this.girl.method_23317(), this.girl.method_23323(0.62), this.girl.method_23321(), 5, 0.22, 0.28, 0.22, 0.01);
      }
   }

   private void spark(double x, double y, double z, int count) {
      class_3218 var8 = this.server();
      if (var8 != null) {
         var8.method_14199(EW.ELECTRIC_SPARK, x, y, z, count, 0.08, 0.12, 0.08, 0.02);
      }
   }

   private void keepAegisVisible() {
      long var1 = this.worldTime();
      if (this.girl.getElectricAegisEnd() <= var1) {
         this.girl.setElectricAegisEnd(var1 + this.stormTicks);
      }
   }

   private void play(class_3414 sound, float volume) {
      float var3 = 0.94F + this.girl.method_6051().method_43057() * 0.1F;
      this.girl.method_5783(sound, volume, var3);
   }

   private void sparkRing(double radius) {
      class_3218 var3 = this.server();
      if (var3 != null && !(radius <= 0.0)) {
         int var4 = Math.max(12, (int)(radius * 2.2));
         double var5 = this.girl.method_23318() + 0.2;

         for (int var7 = 0; var7 < var4; var7++) {
            double var8 = (Math.PI * 2) * var7 / var4;
            this.spark(this.girl.method_23317() + Math.cos(var8) * radius, var5, this.girl.method_23321() + Math.sin(var8) * radius, 1);
         }
      }
   }

   public void tick() {
      if (this.girl.method_37908() instanceof class_3218 && this.girl.method_5805()) {
         if (this.pulseTicks > 0) {
            this.advancePulse();
         }

         if (this.stormTicks > 0) {
            this.keepAegisVisible();
            this.advanceStorm();
         } else if (!this.initialized) {
            this.rearm();
            this.initialized = true;
         } else {
            this.rearm();
            if (this.mayFight()) {
               this.tryStart();
            }
         }
      }
   }
}
