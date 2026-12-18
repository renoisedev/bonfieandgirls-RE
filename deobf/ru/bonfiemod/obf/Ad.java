package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1799;
import net.minecraft.class_2398;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.software.GirlSoftware;

public final class Ad {
   private final GirlEntity girl;
   private int ticksLeft;
   public static final int LINES_PER_REASON = 3;
   private GirlSoftware target = GirlSoftware.BASE;
   public static final int LENGTH = 124;
   private static final int REPORT_EVERY = 20;

   public boolean isRunning() {
      return this.ticksLeft > 0;
   }

   private void say(class_3222 player, String reason) {
      if (player != null) {
         if (!"done".equals(reason) || !zQ.onSoftwareInstalled(this.girl, player)) {
            String var3 = ci.girlId(this.girl);
            String[] var4 = new String[3];

            for (int var5 = 0; var5 < 3; var5++) {
               var4[var5] = reason + var3 + (var5 + 1);
            }

            String var6 = co.pick(this.girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","software/">(reason), var4);
            if (var6 != null) {
               this.girl.sayTo(player, var6, SpeechPriority.URGENT, "software");
            }
         }
      }
   }

   public static void consume(class_3222 player, class_1799 stack) {
      if (!player.method_7337()) {
         stack.method_7934(1);
      }
   }

   private void removeDrive() {
      this.girl.setSoftwareInstallPercent(-1);
   }

   public void writeNbt(class_2487 nbt) {
      if (this.isRunning()) {
         nbt.method_10569("BonfieSoftwareInstall", this.ticksLeft);
         nbt.method_10567("BonfieSoftwareTarget", (byte)this.target.version());
      }
   }

   public void tick() {
      if (this.isRunning()) {
         this.girl.method_5942().method_6340();
         this.girl.setSoftwareInstallPercent(this.percent());
         if (this.girl.method_37908() instanceof class_3218 var1 && this.ticksLeft % 10 == 0) {
            var1.method_14199(
               class_2398.field_29644, this.girl.method_23317(), this.girl.method_23323(0.95), this.girl.method_23321(), 2, 0.18, 0.12, 0.18, 0.01
            );
         }

         class_3222 var6 = this.girl.method_35057() instanceof class_3222 var7 ? var7 : null;
         if (var6 != null && this.ticksLeft % 20 == 0) {
            var6.method_7353(class_2561.method_43469("bonfie.software.progress", new Object[]{this.percent()}), true);
         }

         if (--this.ticksLeft <= 0) {
            GirlSoftware var8 = this.target;
            GirlSoftware var9 = this.girl.getSoftware();
            this.target = GirlSoftware.BASE;
            this.removeDrive();
            this.girl.installSoftware(var8);
            if (this.girl.method_37908() instanceof class_3218 var4) {
               var4.method_14199(
                  class_2398.field_11207, this.girl.method_23317(), this.girl.method_23323(0.9), this.girl.method_23321(), 18, 0.3, 0.5, 0.3, 0.02
               );
            }

            this.girl.triggerDynamicSmile();
            if (var6 != null) {
               var6.method_7353(
                  this.girl.hasEndlessCharge()
                     ? class_2561.method_43469(
                        "bonfie.software.done_report_endless",
                        new Object[]{
                           GirlSoftware.systemName(this.girl.method_5476(), var8),
                           Math.round((1.0F - var8.wearFactor()) * 100.0F),
                           var8.bonusHealth(),
                           Math.round((var8.workFactor() - 1.0F) * 100.0F)
                        }
                     )
                     : class_2561.method_43469(
                        "bonfie.software.done_report",
                        new Object[]{
                           GirlSoftware.systemName(this.girl.method_5476(), var8),
                           var8.batteryDays(),
                           Math.round((1.0F - var8.wearFactor()) * 100.0F),
                           var8.bonusHealth(),
                           Math.round((var8.workFactor() - 1.0F) * 100.0F)
                        }
                     ),
                  false
               );
               Ev.sendSoftwareUpdate(var6, this.girl, var9, var8);
            }

            if (var6 != null) {
               b.firmwareInstalled(var6, var8.version());
            }

            this.say(var6, "done");
         }
      }
   }

   public int percent() {
      return !this.isRunning() ? 100 : Math.max(0, Math.min(100, (124 - this.ticksLeft) * 100 / 124));
   }

   public void readNbt(class_2487 nbt) {
      this.ticksLeft = Math.max(0, nbt.method_10550("BonfieSoftwareInstall"));
      this.target = GirlSoftware.byVersion(nbt.method_10571("BonfieSoftwareTarget"));
      if (this.target == GirlSoftware.BASE) {
         this.ticksLeft = 0;
      }
   }

   public boolean begin(class_3222 player, GirlSoftware software) {
      if (this.isRunning()) {
         return false;
      } else if (software == null || software.version() <= this.girl.getSoftware().version()) {
         return false;
      } else if (this.girl.hasRider() || this.girl.method_6113() || this.girl.isLyingInBed()) {
         return false;
      } else if (this.girl.isActionPlaying()) {
         return false;
      } else {
         this.target = software;
         this.ticksLeft = 124;
         this.girl.method_5942().method_6340();
         this.girl.requestActionForced("software");
         this.girl.setSoftwareInstallPercent(0);
         this.girl.playTalkSound();
         cj.hold(player, 124);
         this.say(player, "start");
         return true;
      }
   }

   public Ad(GirlEntity girl) {
      this.girl = girlx;
   }

   public void cancel() {
      this.ticksLeft = 0;
      this.target = GirlSoftware.BASE;
      this.removeDrive();
   }
}
