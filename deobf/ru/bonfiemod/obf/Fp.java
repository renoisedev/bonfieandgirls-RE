package ru.bonfiemod.obf;

import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.profile.PlayerAction;
import ru.bonfiemod.profile.Preferences;

public final class Fp {
   private Fm prediction;
   private static final double ADVENTURE_DISTANCE = 300.0;
   private final GirlEntity girl;
   private static final String TAG = "BonfieProfile";
   private static final int IGNORE_TICKS = 24000;
   private static final int ADVENTURE_TICKS = 6000;
   private final Fs personality;
   private final Preferences preferences;
   private static final int TICK_INTERVAL = 200;
   private int lastAdventureAt;
   private final Fl log = new Fl();
   private int lastIgnoreAt;

   private static void append(StringBuilder sb, String part) {
      if (part != null && !part.isBlank()) {
         if (sb.length() > 0) {
            sb.append("\n\n");
         }

         sb.append(part);
      }
   }

   public String asPromptBlock() {
      StringBuilder var1 = new StringBuilder();
      append(var1, this.preferences.asPromptBlock());
      append(var1, this.personality.asPromptBlock());
      append(var1, Fn.promptLine(this.prediction));
      return var1.toString().trim();
   }

   public void readNbt(class_2487 nbt) {
      if (nbt.method_10545("BonfieProfile")) {
         class_2487 var2 = nbt.method_10562("BonfieProfile");
         this.log.readNbt(var2);
         this.preferences.readNbt(var2);
         this.personality.readNbt(var2);
         this.prediction = Fn.predict(this.log);
      }
   }

   private long currentDay() {
      return this.girl.method_37908().method_8532() / 24000L;
   }

   public void record(PlayerAction action) {
      if (action != null) {
         long var2 = this.currentDay();
         this.log.add(action, this.contextNow(), var2);
         this.preferences.onAction(action, this.log);
         this.personality.onAction();
         this.prediction = Fn.predict(this.log);
         if (this.personality.due(var2)) {
            this.evolve(var2);
         }
      }
   }

   public void writeNbt(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      this.log.writeNbt(var2);
      this.preferences.writeNbt(var2);
      this.personality.writeNbt(var2);
      nbt.method_10566("BonfieProfile", var2);
   }

   public void tick() {
      if (this.girl.field_6012 % 200 == 0 && this.girl.field_6012 != 0) {
         if (this.girl.ticksSinceInteraction() >= 24000 && this.girl.field_6012 - this.lastIgnoreAt >= 24000) {
            this.lastIgnoreAt = this.girl.field_6012;
            this.record(PlayerAction.IGNORE);
         } else {
            if (this.girl.field_6012 - this.lastAdventureAt >= 6000
               && this.girl.getHomePos().isPresent()
               && this.girl.method_35057() instanceof class_1657 var1
               && this.girl.method_5858(var1) <= 576.0
               && !this.girl.getHomePos().get().method_19771(this.girl.method_24515(), 300.0)) {
               this.lastAdventureAt = this.girl.field_6012;
               this.record(PlayerAction.ADVENTURE);
            }
         }
      }
   }

   public Fs getPersonality() {
      return this.personality;
   }

   public Fp(GirlEntity girl) {
      this.preferences = new Preferences();
      this.personality = new Fs();
      this.lastIgnoreAt = Integer.MIN_VALUE;
      this.lastAdventureAt = Integer.MIN_VALUE;
      this.girl = girlx;
   }

   public Fl getLog() {
      return this.log;
   }

   private void evolve(long day) {
      this.preferences.recalculate(this.log);
      Fq var3 = this.personality.recalculate(this.log, day);
      if (var3 != null) {
         if (this.girl.method_35057() instanceof class_1657 var4) {
            this.girl.sayTo(var4, var3.trait().changeKey(var3.up()), SpeechPriority.REACTION, "personality");
         }
      }
   }

   private PlayerAction.Context contextNow() {
      if (this.girl.method_5968() != null) {
         return PlayerAction.Context.AFTER_FIGHT;
      } else if (this.girl.method_6032() < this.girl.method_6063() * 0.4F) {
         return PlayerAction.Context.HURT;
      } else if (this.girl.method_35057() instanceof class_1657 var1 && var1.method_6032() < var1.method_6063() * 0.4F) {
         return PlayerAction.Context.HURT;
      } else {
         if (this.girl.method_37908() instanceof class_3218 var4) {
            if (var4.method_8419() && var4.method_8311(this.girl.method_24515())) {
               return PlayerAction.Context.RAIN;
            }

            if (!var4.method_8311(this.girl.method_24515()) && this.girl.method_24515().method_10264() < 50) {
               return PlayerAction.Context.UNDERGROUND;
            }

            long var6 = Math.floorMod(var4.method_8532(), 24000L);
            if (var6 >= 13000L && var6 < 23000L) {
               return PlayerAction.Context.NIGHT;
            }
         }

         return this.girl.getHomePos().isPresent() && this.girl.getHomePos().get().method_19771(this.girl.method_24515(), 24.0)
            ? PlayerAction.Context.AT_HOME
            : PlayerAction.Context.NONE;
      }
   }

   public Fm getPrediction() {
      return this.prediction;
   }

   public Preferences getPreferences() {
      return this.preferences;
   }
}
