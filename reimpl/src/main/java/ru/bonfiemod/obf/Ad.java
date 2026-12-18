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
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.b;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.cj;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.zQ;

public final class Ad {
   final GirlEntity girl;
   int ticksLeft;
   public static final int LINES_PER_REASON = 3;
   GirlSoftware target = GirlSoftware.BASE;
   public static final int LENGTH = 124;
   static final int REPORT_EVERY = 20;

   public boolean isRunning() {
      return this.ticksLeft > 0;
   }

   void say(class_3222 class_32222, String string) {
        if (class_32222 == null) {
            return;
        }
        if ("done".equals(string) && zQ.onSoftwareInstalled(this.girl, class_32222)) {
            return;
        }
        String string2 = ci.girlId(this.girl);
        String[] stringArray = new String[3];
        for (int i = 0; i < 3; ++i) {
            stringArray[i] = ("bonfie.software." + ((String)string) + "." + (string2) + "." + (i + 1));
        }
        String string3 = co.pick(this.girl, (String)((Object)("software/" + ((String)string))), stringArray);
        if (string3 != null) {
            this.girl.sayTo((class_1657)class_32222, string3, SpeechPriority.URGENT, "software");
        }
    }

   public static void consume(class_3222 player, class_1799 stack) {
      if (!player.method_7337()) {
         stack.method_7934(1);
      }
   }

   void removeDrive() {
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
      this.girl = girl;
   }

   public void cancel() {
      this.ticksLeft = 0;
      this.target = GirlSoftware.BASE;
      this.removeDrive();
   }
}
