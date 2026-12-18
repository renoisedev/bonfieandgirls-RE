package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_1510;
import net.minecraft.class_1528;
import net.minecraft.class_1550;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieGatherTask;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.obf.EW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;

public final class tw {
   public static final int MAX = 100;
   public static final int SURFACE_REPAIR_MIN = 80;
   int malfunctionEffectTimer;
   final Set<UUID> countedBosses;
   static final int PLEA_TICKS = 600;
   public static final int INNER_WORLD_MAX = 30;
   boolean warned;
   static final int WARN_LEVEL = 30;
   final GirlEntity girl;
   int malfunctionTalkTimer;
   static final float WORK_PER_MINUTE = 0.06666667F;
   static final int NEGLECT_AFTER_DAYS = 20;
   static final double TALK_RANGE_SQ = 576.0;
   public static final int LOW_LEVEL = 30;
   static final float NEGLECT_CAP = 10.0F;
   long lastCareDay = Long.MIN_VALUE;
   static final float RAIN_PER_MINUTE = 0.15F;
   static final float LAVA_PER_SECOND = 0.25F;
   int pleaTimer;
   static final float BOSS_BATTLE = 4.0F;
   float pending;
   float neglectTaken;
   static final float WEAR_PER_DAMAGE_POINT = 0.15625F;
   static final int STEP = 20;
   static final float WATER_PER_SECOND = 0.05F;
   static final float NEGLECT_PER_DAY = 1.0F;

   void say(String event) {
      this.say(event, 2);
   }

   public void tick() {
      if (this.girl.field_6012 % 20 == 0) {
         if (this.girl.method_37908() instanceof class_3218 var1) {
            if (this.girl.isBeyondRepair()) {
               if (this.girl.getDurability() < 100) {
                  this.girl.setDurability(100);
               }

               this.pending = 0.0F;
            } else {
               if (var1.method_8419() && var1.method_8311(this.girl.method_24515())) {
                  this.add(0.0025000002F);
               }

               if (this.girl.method_5869()) {
                  this.add(0.05F);
               }

               if (this.girl.method_5771()) {
                  this.add(0.25F);
               }

               if (this.isWorking()) {
                  this.add(0.0011111111F);
               }

               this.tickNeglect(var1);
               this.flush();
               this.tickPlea();
               this.tickMalfunctions(var1);
            }
         }
      }
   }

   public boolean onBossTarget(class_1309 target) {
      if (!isBoss(target)) {
         return false;
      } else if (!this.countedBosses.add(target.method_5667())) {
         return false;
      } else {
         this.add(4.0F);
         this.flush();
         return true;
      }
   }

   public void onCare() {
      if (this.girl.method_37908() instanceof class_3218 var1) {
         this.lastCareDay = var1.method_8532() / 24000L;
      }

      this.neglectTaken = 0.0F;
   }

   public void onDamage(float amount) {
      if (!(amount <= 0.0F)) {
         this.add(amount * 0.15625F);
         this.flush();
      }
   }

   boolean isWorking() {
      return switch (this.girl.getMode()) {
         case GATHER -> this.girl.getGatherTask() != BonfieGatherTask.NONE;
         case CARETAKER -> this.girl.getCareTask() != BonfieCareTask.NONE;
         default -> false;
      };
   }

   void tickPlea() {
      if (!this.girl.isBrokenDown()) {
         this.pleaTimer = 0;
      } else if (this.pleaTimer > 0) {
         this.pleaTimer -= 20;
      } else {
         this.pleaTimer = 600;
         this.say("broken");
      }
   }

   void emitFault(class_3218 world, float severity) {
      double[][] var3 = new double[][]{
         {-0.24, 0.83, 0.02}, {0.24, 0.83, 0.02}, {-0.34, 0.6, 0.0}, {0.34, 0.6, 0.0}, {0.0, 0.55, -0.13}, {-0.13, 0.27, 0.03}, {0.13, 0.27, 0.03}
      };
      double[] var4 = var3[this.girl.method_6051().method_43048(var3.length)];
      double var5 = Math.toRadians(this.girl.method_36454());
      double var7 = Math.cos(var5);
      double var9 = -Math.sin(var5);
      double var11 = -Math.sin(var5);
      double var13 = -Math.cos(var5);
      double var15 = this.girl.method_23317() + var4[0] * var7 + var4[2] * var11;
      double var17 = this.girl.method_23318() + this.girl.method_17682() * var4[1];
      double var19 = this.girl.method_23321() + var4[0] * var9 + var4[2] * var13;
      int var21 = 3 + Math.round(severity * 5.0F);
      world.method_14199(EW.FAULT_SPARK, var15, var17, var19, var21, 0.08, 0.09, 0.08, 0.11 + severity * 0.07);
      world.method_43128(
         null, var15, var17, var19, Hn.FAULT_SPARK, this.girl.method_5634(), 0.22F + severity * 0.26F, 0.85F + this.girl.method_6051().method_43057() * 0.4F
      );
      if (this.girl.method_6051().method_43057() < 0.06F + severity * 0.36F) {
         world.method_14199(EW.ELECTRIC_SMOKE, var15, var17, var19, 2, 0.06, 0.06, 0.06, 0.012);
      }
   }

   public void writeNbt(class_2487 nbt) {
      nbt.method_10548("BonfieWearPending", this.pending);
      nbt.method_10544("BonfieCareDay", this.lastCareDay);
      nbt.method_10548("BonfieNeglectTaken", this.neglectTaken);
      nbt.method_10556("BonfieWearWarned", this.warned);
   }

   public boolean allowsSurfaceRepair() {
      return this.girl.getDurability() >= 80;
   }

   void flush() {
      if (!(this.pending < 1.0F)) {
         int var1 = (int)this.pending;
         this.pending -= var1;
         int var2 = this.girl.getDurability();
         this.girl.setDurability(var2 - var1);
         if (this.girl.getDurability() <= 30 && var2 > 30 && !this.warned) {
            this.warned = true;
            this.say("worn");
         }
      }
   }

   void say(String string, int n) {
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
        String callSite = ("bonfie.durability." + ((String)string) + "." + (ci.girlId(this.girl)) + ".");
        String callSite2 = ("durability/" + ((String)string));
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            stringArray[i] = (String)((Object)callSite) + (i + 1);
        }
        String string2 = co.pick(this.girl, (String)((Object)callSite2), stringArray);
        this.girl.sayTo(class_16572, string2, SpeechPriority.REACTION, (String)((Object)callSite2));
    }

   public static String[] events() {
      return new String[]{"worn", "enter", "broken", "pain"};
   }

   public int repair(int percent) {
      if (this.girl.isBeyondRepair()) {
         return 0;
      } else {
         int var2 = this.girl.getDurability();
         this.girl.setDurability(var2 + percent);
         int var3 = this.girl.getDurability() - var2;
         if (var3 > 0) {
            this.pending = 0.0F;
            this.warned = false;
         }

         return var3;
      }
   }

   void tickNeglect(class_3218 world) {
      long var2 = world.method_8532() / 24000L;
      if (this.lastCareDay == Long.MIN_VALUE) {
         this.lastCareDay = var2;
      } else {
         long var4 = var2 - this.lastCareDay - 20L;
         if (var4 > 0L) {
            float var6 = Math.min(10.0F, (float)var4 * 1.0F);
            if (var6 > this.neglectTaken) {
               this.add(var6 - this.neglectTaken);
               this.neglectTaken = var6;
            }
         }
      }
   }

   void add(float percent) {
      if (!(percent <= 0.0F)) {
         if (this.girl.getDurability() > 0) {
            if (!this.girl.isBeyondRepair()) {
               this.pending = this.pending + percent * this.girl.getSoftware().wearFactor() / this.girl.legendaryMultiplier();
            }
         }
      }
   }

   static boolean isBoss(class_1309 target) {
      return target instanceof class_1510 || target instanceof class_1528 || target instanceof class_1550;
   }

   void tickMalfunctions(class_3218 world) {
      int var2 = this.girl.getDurability();
      float var3 = this.girl.method_6032() / Math.max(1.0F, this.girl.method_6063());
      float var4 = var2 <= 30 ? (30 - var2 + 1.0F) / 30.0F : 0.0F;
      float var5 = var3 < 0.35F ? (0.35F - var3) / 0.35F : 0.0F;
      float var6 = Math.min(1.0F, Math.max(var4, var5));
      if (!(var6 <= 0.0F) && !this.girl.isAwakening() && !this.girl.isAwaitingBoot()) {
         this.malfunctionEffectTimer -= 20;
         if (this.malfunctionEffectTimer <= 0) {
            this.emitFault(world, var6);
            if (var2 > 0 && this.girl.method_6051().method_43057() < 0.28F + var6 * 0.42F) {
               this.girl.requestAction("shiver");
            }

            if (this.girl.method_6051().method_43057() < 0.45F) {
               world.method_43128(
                  null,
                  this.girl.method_23317(),
                  this.girl.method_23318(),
                  this.girl.method_23321(),
                  Hn.FAULT_GLITCH,
                  this.girl.method_5634(),
                  0.16F + var6 * 0.23F,
                  0.9F + this.girl.method_6051().method_43057() * 0.3F
               );
            }

            int var7 = Math.max(20, Math.round(62.0F - var6 * 37.0F));
            this.malfunctionEffectTimer = var7 + this.girl.method_6051().method_43048(25);
         }

         if (var2 > 0) {
            this.malfunctionTalkTimer -= 20;
            if (this.malfunctionTalkTimer <= 0) {
               this.say("pain", 10);
               int var8 = Math.max(28, Math.round(78.0F - var6 * 34.0F));
               this.malfunctionTalkTimer = 20 * (var8 + this.girl.method_6051().method_43048(22));
            }
         }
      } else {
         this.malfunctionEffectTimer = 0;
         this.malfunctionTalkTimer = 0;
      }
   }

   public tw(GirlEntity girl) {
      this.countedBosses = new HashSet<>();
      this.girl = girl;
   }

   public String surfaceRefusalKey() {
      return this.allowsInnerWorld() ? "bonfie.durability.needs_inside" : "bonfie.durability.needs_menu";
   }

   public boolean allowsInnerWorld() {
      return this.girl.isBeyondRepair() ? false : this.girl.getDurability() < 30;
   }

   public void readNbt(class_2487 nbt) {
      this.pending = nbt.method_10583("BonfieWearPending");
      this.lastCareDay = nbt.method_10545("BonfieCareDay") ? nbt.method_10537("BonfieCareDay") : Long.MIN_VALUE;
      this.neglectTaken = nbt.method_10583("BonfieNeglectTaken");
      this.warned = nbt.method_10577("BonfieWearWarned");
      this.countedBosses.clear();
   }
}
