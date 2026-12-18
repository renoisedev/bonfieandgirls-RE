package ru.bonfiemod.obf;

import net.minecraft.class_1657;
import net.minecraft.class_2561;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;

public final class vb {
   private static final int CHECK_INTERVAL = 600;

   private static va partOfDay(long timeOfDay) {
      if (timeOfDay < 3000L) {
         return va.MORNING;
      } else if (timeOfDay < 9000L) {
         return va.DAY;
      } else {
         return timeOfDay < 13000L ? va.EVENING : va.NIGHT;
      }
   }

   private static void startSlot(GirlEntity girl, An cfg, boolean restart) {
      if (restart) {
         cfg.advanceSlot(true);
      }

      int var3 = cfg.slotIndex();
      BonfieCareTask var4 = var3 < 0 ? null : cfg.slotTask(var3);
      if (var4 != null) {
         girl.setCareTask(var4);
         girl.clearWorkState();
         if (girl.method_35057() instanceof class_1657 var5) {
            girl.sayTo(
               var5,
               class_2561.method_43469("bonfie.routine.custom_next", new Object[]{var4.getDisplayName(), cfg.slotMinutes(var3)}),
               SpeechPriority.RESPONSE,
               "routine/part"
            );
         }
      }
   }

   private vb() {
   }

   public static void tick(GirlEntity girl) {
      if (girl.isOnDailyRoutine()) {
         if (!girl.getTrip().isOnTrip()) {
            if (!girl.getFreeWill().isBusyWithSelf()) {
               if (!girl.getNightSleep().isBusy()) {
                  if (girl.getMode() == BonfieMode.CARETAKER) {
                     An var1 = girl.getCareSettings();
                     if (var1.hasSchedule()) {
                        tickCustom(girl, var1);
                     } else if (girl.field_6012 % 600 == 0 && girl.field_6012 != 0) {
                        if (!girl.method_24345() && !girl.isLyingInBed() && !girl.hasRider() && !girl.isHeldStill() && girl.method_5968() == null) {
                           apply(girl, false);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void apply(GirlEntity girl, boolean force) {
      An var2 = girl.getCareSettings();
      if (!var2.hasSchedule()) {
         va var3 = partOfDay(girl.method_37908().method_8532() % 24000L);
         if (var3 == va.DAY && girl.method_6051().method_43048(2) == 0) {
            AF var4 = girl.method_6051().method_43056() ? AF.MINE : AF.SAWMILL;
            if (girl.getTrip().departTo(var4)) {
               return;
            }

            AF var5 = var4 == AF.MINE ? AF.SAWMILL : AF.MINE;
            if (girl.getTrip().departTo(var5)) {
               return;
            }
         }

         boolean var7 = girl.getCareTask() != var3.task;
         if (var7 || force) {
            girl.setCareTask(var3.task);
            if (girl.method_35057() instanceof class_1657 var8) {
               girl.sayTo(var8, var3.lineKey(ci.girlId(girl)), SpeechPriority.RESPONSE, "routine/part");
            }
         }
      } else {
         startSlot(girl, var2, force || var2.slotTask(Math.max(0, var2.slotIndex())) == null || var2.slotIndex() < 0);
      }
   }

   private static void tickCustom(GirlEntity girl, An cfg) {
      if (girl.field_6012 % 20 == 0) {
         BonfieCareTask var2 = cfg.slotIndex() < 0 ? null : cfg.slotTask(cfg.slotIndex());
         if (var2 == null) {
            startSlot(girl, cfg, true);
         } else if (!girl.method_24345() && !girl.isLyingInBed() && !girl.hasRider() && !girl.isHeldStill() && girl.method_5968() == null) {
            cfg.tickSlot(20);
            if (cfg.slotRemainingTicks() <= 0) {
               cfg.advanceSlot(false);
               startSlot(girl, cfg, false);
            } else if (girl.getCareTask() != var2) {
               girl.setCareTask(var2);
            }
         }
      }
   }

   public static String[] parts() {
      String[] var0 = new String[va.values().length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = va.values()[var1].id;
      }

      return var0;
   }
}
