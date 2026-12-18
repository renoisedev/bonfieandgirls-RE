package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public final class vv {
   private static final int REST_SPAN = 4800;
   private static final int WORK_BEFORE_BREAK = 3600;
   private final GirlEntity girl;
   private static final int REFUSE_SAD = 45;
   private static final int REFUSE_COOLDOWN = 1200;
   private static final int SHIFT_SPAN = 12000;
   private BonfieGatherTask savedGather;
   private BonfieMode savedMode;
   private static final double TALK_RANGE_SQ = 576.0;
   private static final int BREAK_SPAN = 1500;
   private int phaseTicks;
   private static final int REFUSE_OFF_DUTY = 80;
   private int shiftLimit;
   private static final int REFUSE_BASE = 20;
   private static final int WALK_HOME_LIMIT = 64;
   private boolean enabled;
   private boolean walkingHome;
   private vu phase = vu.READY;
   private static final int REST_MIN = 4800;
   private int refuseCooldown;
   private static final int STEP = 20;
   private BonfieCareTask savedCare;
   private static final int BREAK_MIN = 900;
   private static final int SHIFT_MIN = 12000;
   private static final int BREAK_CHANCE = 420;
   private int workTicks;

   public void stopWalkingHome() {
      this.walkingHome = false;
   }

   public boolean isWalkingHome() {
      return this.walkingHome;
   }

   void say(String event, SpeechPriority priority) {
      class_1309 var3 = this.girl.method_35057();
      if (var3 instanceof class_1657 var4) {
         if (var3.method_37908() == this.girl.method_37908()) {
            if (!(this.girl.method_5858(var3) > 576.0)) {
               String var5 = event + ci.girlId(this.girl);
               String var6 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","freewill/">(event);
               String var7 = co.pick(
                  this.girl,
                  var6,
                  new String[]{
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","1">(var5),
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","2">(var5)
                  }
               );
               this.girl.sayTo(var4, var7, priority, var6);
            }
         }
      }
   }

   public vu getPhase() {
      return this.phase;
   }

   public void readNbt(class_2487 nbt) {
      this.enabled = nbt.method_10577("BonfieFreeWill");
      vu[] var2 = vu.values();
      this.phase = var2[Math.floorMod(nbt.method_10571("BonfieFwPhase"), var2.length)];
      this.workTicks = nbt.method_10550("BonfieFwWork");
      this.shiftLimit = nbt.method_10550("BonfieFwLimit");
      this.phaseTicks = nbt.method_10550("BonfieFwLeft");
      this.savedMode = BonfieMode.byId(nbt.method_10571("BonfieFwMode"));
      this.savedGather = BonfieGatherTask.byId(nbt.method_10571("BonfieFwGather"));
      this.savedCare = BonfieCareTask.byId(nbt.method_10571("BonfieFwCare"));
      this.walkingHome = false;
      this.refuseCooldown = 0;
   }

   public void writeNbt(class_2487 nbt) {
      nbt.method_10556("BonfieFreeWill", this.enabled);
      nbt.method_10567("BonfieFwPhase", (byte)this.phase.ordinal());
      nbt.method_10569("BonfieFwWork", this.workTicks);
      nbt.method_10569("BonfieFwLimit", this.shiftLimit);
      nbt.method_10569("BonfieFwLeft", this.phaseTicks);
      nbt.method_10567("BonfieFwMode", (byte)this.savedMode.getId());
      nbt.method_10567("BonfieFwGather", (byte)this.savedGather.getId());
      nbt.method_10567("BonfieFwCare", (byte)this.savedCare.getId());
   }

   private void beginBreak() {
      this.saveCurrent();
      this.phase = vu.BREAK;
      this.phaseTicks = 900 + this.girl.method_6051().method_43048(1500);
      this.girl.setMode(BonfieMode.WANDER);
      this.girl.requestAction("look_around");
      this.say("distract", SpeechPriority.REACTION);
   }

   private void endOffDuty() {
      this.walkingHome = false;
      this.beginShift();
      this.say("rested", SpeechPriority.REACTION);
      if (this.girl.isAutonomous()) {
         uz.decideAndAnnounce(this.girl);
      } else {
         this.restoreSaved();
      }
   }

   private void restoreSaved() {
      this.girl.setMode(this.savedMode);
      this.girl.setGatherTask(this.savedGather);
      this.girl.setCareTask(this.savedCare);
   }

   private void endShift() {
      this.saveCurrent();
      this.phase = vu.OFF;
      this.phaseTicks = 4800 + this.girl.method_6051().method_43048(4800);
      this.workTicks = 0;
      boolean var1 = this.homeIsNear() && this.girl.method_6051().method_43048(3) != 0;
      this.walkingHome = var1;
      this.girl.setMode(var1 ? BonfieMode.REST : BonfieMode.WANDER);
      this.girl.requestAction("stretch");
      this.say(var1 ? "tired_home" : "tired_walk", SpeechPriority.REACTION);
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public vv(GirlEntity girl) {
      this.savedMode = BonfieMode.WANDER;
      this.savedGather = BonfieGatherTask.NONE;
      this.savedCare = BonfieCareTask.NONE;
      this.girl = girlx;
   }

   public boolean isBusyWithSelf() {
      return this.enabled && this.phase != vu.READY;
   }

   private void saveCurrent() {
      this.savedMode = this.girl.getMode();
      this.savedGather = this.girl.getGatherTask();
      this.savedCare = this.girl.getCareTask();
   }

   private boolean isWorkingNow() {
      return switch (this.girl.getMode()) {
         case GATHER -> this.girl.getGatherTask() != BonfieGatherTask.NONE;
         case CARETAKER -> this.girl.getCareTask() != BonfieCareTask.NONE;
         default -> false;
      };
   }

   public static String[] events() {
      return new String[]{"distract", "back", "tired_home", "tired_walk", "rested", "refuse", "refuse_tired", "furniture", "potted", "flowerbed"};
   }

   private boolean homeIsNear() {
      if (!this.girl.isHomeInThisWorld()) {
         return false;
      } else {
         class_2338 var1 = this.girl.getHomePos().orElse(null);
         return var1 != null && var1.method_19771(this.girl.method_24515(), 64.0);
      }
   }

   private void tickWorking() {
      if (this.isWorkingNow()) {
         if (this.shiftLimit <= 0) {
            this.rollShiftLimit();
         }

         this.workTicks += 20;
         if (this.workTicks >= this.shiftLimit) {
            this.endShift();
         } else if (this.workTicks >= 3600) {
            if (this.girl.method_6051().method_43048(420) == 0) {
               this.beginBreak();
            }
         }
      }
   }

   public void beginShift() {
      this.phase = vu.READY;
      this.phaseTicks = 0;
      this.walkingHome = false;
      this.workTicks = 0;
      this.rollShiftLimit();
   }

   private void endBreak() {
      this.restoreSaved();
      this.phase = vu.READY;
      this.say("back", SpeechPriority.REACTION);
      this.girl.requestAction("nod_smile");
   }

   private void rollShiftLimit() {
      int var1 = 12000 + this.girl.method_6051().method_43048(12000);
      float var2 = this.girl.getMood() / 100.0F;
      this.shiftLimit = Math.max(1200, (int)(var1 * (0.6F + var2 * 0.6F)));
   }

   public boolean refusesOrder() {
      if (!this.enabled) {
         return false;
      } else if (this.refuseCooldown > 0) {
         return false;
      } else if (this.girl.getTrip().isOnTrip()) {
         return false;
      } else {
         int var1 = this.phase == vu.OFF ? 80 : (Ed.isSad(this.girl) ? 45 : 20);
         var1 -= (int)(this.girl.getAffection() * 0.15F);
         if (this.girl.method_6051().method_43048(100) >= Math.max(0, var1)) {
            return false;
         } else {
            this.refuseCooldown = 1200;
            this.girl.requestAction("refuse");
            if (this.phase != vu.OFF) {
               this.girl.triggerEyeRollFace(40);
            }

            this.say(this.phase == vu.OFF ? "refuse_tired" : "refuse", SpeechPriority.RESPONSE);
            return true;
         }
      }
   }

   public void setEnabled(boolean value) {
      if (this.enabled != value) {
         this.enabled = value;
         if (value) {
            this.beginShift();
         } else {
            if (this.phase == vu.BREAK || this.phase == vu.OFF) {
               this.restoreSaved();
            }

            this.phase = vu.READY;
            this.phaseTicks = 0;
            this.walkingHome = false;
            this.refuseCooldown = 0;
         }
      }
   }

   public void tick() {
      if (this.enabled) {
         if (this.refuseCooldown > 0) {
            this.refuseCooldown--;
         }

         if (this.girl.field_6012 % 20 == 0) {
            if (!this.girl.getTrip().isOnTrip()) {
               if (!this.girl.getNightSleep().isBusy()) {
                  if (this.phase != vu.READY && this.phaseTicks > 0) {
                     this.phaseTicks -= 20;
                  }

                  if (!this.girl.method_24345()
                     && !this.girl.isLyingInBed()
                     && !this.girl.hasRider()
                     && !this.girl.isHeldStill()
                     && this.girl.method_5968() == null) {
                     switch (this.phase) {
                        case READY:
                           this.tickWorking();
                           break;
                        case BREAK:
                           if (this.phaseTicks <= 0) {
                              this.endBreak();
                           }
                           break;
                        case OFF:
                           if (this.phaseTicks <= 0) {
                              this.endOffDuty();
                           }
                     }
                  }
               }
            }
         }
      }
   }
}
