package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2392;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3414;
import net.minecraft.class_3417;

public final class tH {
   private UUID player;
   private int lastEnd;
   private int chewUntil;
   public static final byte HELD_WINE_GLASS = 13;
   private int cooldownUntil;
   public static final byte HELD_SALMON = 11;
   private static final int COOLDOWN_TICKS = 600;
   private int lastMid;
   public static final byte HELD_PIZZA = 12;
   private int chewNext;
   private int start = -1;
   private tG active;
   public static final byte HELD_WINE_BOTTLE = 14;
   private int lookUntil;
   private int cue;
   private int testTurn;
   private final GirlEntity girl;
   public static final byte HELD_BERRIES = 10;

   private boolean isWine() {
      return this.active == tG.WINE_GLASS || this.active == tG.WINE_BOTTLE;
   }

   public void end() {
      if (this.active != null) {
         if (this.girl.getHeldVisual() == this.active.held) {
            this.girl.setHeldVisual((byte)0);
         }

         this.active = null;
         this.start = -1;
      }
   }

   void onAction(String anim) {
      tG var2 = tG.byAnim(anim);
      if (var2 != null) {
         if (this.start < 0) {
            this.begin(var2);
         }
      } else {
         this.end();
      }
   }

   public tG nextTestKind() {
      String var1 = this.girl.girlAssetId();
      ArrayList var2 = new ArrayList();

      for (tG var6 : tG.values()) {
         if (var6.girl.equals(var1)) {
            var2.add(var6);
         }
      }

      return var2.isEmpty() ? null : (tG)var2.get(this.testTurn++ % var2.size());
   }

   public boolean isPlaying() {
      return this.active != null;
   }

   private void throwStub() {
      if (this.active.thrown != null && this.girl.method_37908() instanceof class_3218 var1) {
         double var19 = Math.toRadians(this.girl.field_6283);
         double var4 = -Math.sin(var19);
         double var6 = Math.cos(var19);
         double var8 = -Math.cos(var19);
         double var10 = -Math.sin(var19);
         double var12 = this.girl.method_23317() + var8 * 0.78 + var4 * 0.5;
         double var14 = this.girl.method_23318() + 1.73;
         double var16 = this.girl.method_23321() + var10 * 0.78 + var6 * 0.5;
         class_1799 var18 = new class_1799(this.active.thrown);
         var1.method_14199(new class_2392(class_2398.field_11218, var18), var12, var14, var16, 0, var8 * 0.9 - var4 * 0.2, 0.35, var10 * 0.9 - var6 * 0.2, 0.25);
         var1.method_14199(new class_2392(class_2398.field_11218, var18), var12, var14, var16, 4, 0.05, 0.05, 0.05, 0.08);
         this.girl.method_5783(class_3417.field_15197, 0.35F, 0.6F);
      }
   }

   public String endLine(tG kind) {
      this.lastEnd = this.pick(kind.endLines, this.lastEnd);
      return kind.endLines[this.lastEnd];
   }

   private void fire(int kind, int arg, int t, class_1657 giver) {
      switch (kind) {
         case 0:
            this.girl.setHeldVisual(this.active.held);
            break;
         case 1:
            if (this.girl.getHeldVisual() == this.active.held) {
               this.girl.setHeldVisual((byte)0);
            }
            break;
         case 2:
            this.girl.method_5783(class_3417.field_18063, 0.6F, this.active == tG.SALMON ? 0.95F : 1.25F);
            break;
         case 3:
         case 18:
            this.bite(arg, t, kind == 18);
            break;
         case 4:
            this.throwStub();
            break;
         case 5:
            this.girl.triggerGiftWowFace(arg);
            break;
         case 6:
            this.girl.triggerBlushFace(arg);
            break;
         case 7:
            this.girl.triggerWarmBlushFace(arg);
            break;
         case 8:
            this.girl.triggerThoughtfulFace(arg);
            break;
         case 9:
            this.girl.triggerSurpriseFace(arg);
            break;
         case 10:
            this.girl.triggerPetFace(arg);
            break;
         case 11:
            this.girl.triggerFlirtFace(arg);
            break;
         case 12:
            this.girl.triggerWinkFace(arg);
            break;
         case 13:
            this.girl.triggerAngryFace(arg);
            break;
         case 14:
            if (giver != null && giver.method_5858(this.girl) < 576.0) {
               this.lastMid = this.pick(this.active.midLines, this.lastMid);
               this.girl.sayTo(giver, this.active.midLines[this.lastMid]);
            }
            break;
         case 15:
            if (giver != null && giver.method_5858(this.girl) < 576.0) {
               this.girl.method_5988().method_6226(giver, 30.0F, 30.0F);
               this.lastEnd = this.pick(this.active.endLines, this.lastEnd);
               this.girl.sayTo(giver, this.active.endLines[this.lastEnd]);
            }

            this.girl.spawnHeartParticles();
            break;
         case 16:
            this.lookUntil = t + arg;
            break;
         case 17:
            if (this.active == tG.SALMON) {
               this.girl.method_5783(class_3417.field_14563, 0.5F, 1.1F);
            } else if (this.isWine()) {
               this.girl.method_5783(class_3417.field_14583, 0.45F, 1.6F);
            } else {
               this.girl.method_5783(class_3417.field_15197, 0.4F, 1.2F);
            }
            break;
         case 19:
            this.girl.triggerKissFace(arg);
            break;
         case 20:
            this.girl.method_5783(class_3417.field_20613, 0.55F, 1.05F + this.girl.method_6051().method_43057() * 0.15F);
            this.girl.extendTalking(4);
            break;
         case 21:
            this.girl.method_5783(class_3417.field_15219, 0.8F, 1.7F);
            this.girl.method_5783(class_3417.field_14808, 0.4F, 1.8F);
            break;
         case 22:
            this.girl.method_5783(class_3417.field_26980, 0.7F, 1.4F);
            this.girl.method_5783(class_3417.field_14583, 0.45F, 1.7F);
            if (this.girl.method_37908() instanceof class_3218 var5) {
               double var16 = Math.toRadians(this.girl.field_6283);
               double var8 = -Math.sin(var16);
               double var10 = Math.cos(var16);
               double var12 = Math.cos(var16);
               double var14 = Math.sin(var16);
               var5.method_14199(
                  class_2398.field_23190,
                  this.girl.method_23317() + var12 * 0.45 + var8 * 0.45,
                  this.girl.method_23318() + 1.85,
                  this.girl.method_23321() + var14 * 0.45 + var10 * 0.45,
                  14,
                  0.08,
                  0.12,
                  0.08,
                  0.02
               );
            }
            break;
         case 23:
            this.girl.method_5783(class_3417.field_14826, 0.6F, 1.15F + this.girl.method_6051().method_43057() * 0.1F);
      }
   }

   public void markCooldown() {
      this.cooldownUntil = this.girl.field_6012 + 600;
   }

   private void bite(int chew, int t, boolean crunch) {
      class_3414 var4 = switch (this.active) {
         case BERRY -> class_3417.field_17617;
         case SALMON -> class_3417.field_18060;
         case PIZZA -> class_3417.field_20614;
         case WINE_GLASS, WINE_BOTTLE -> class_3417.field_20613;
      };
      this.girl.method_5783(class_3417.field_20614, 0.8F, 1.1F + this.girl.method_6051().method_43057() * 0.2F);
      this.girl.method_5783(var4, 0.7F, (crunch ? 0.9F : 1.25F) + this.girl.method_6051().method_43057() * 0.2F);
      if (crunch) {
         this.girl.method_5783(class_3417.field_18060, 0.6F, 0.8F);
      }

      this.chewUntil = t + chew;
      this.chewNext = t + 6;
      this.girl.extendTalking(Math.max(4, chew - 4));
   }

   void tick() {
      if (this.active != null) {
         int var1 = this.girl.field_6012 - this.start;
         class_1657 var2 = this.player == null ? null : this.girl.method_37908().method_18470(this.player);

         for (int[] var3 = this.active.cues; this.cue * 3 < var3.length && var3[this.cue * 3] <= var1; this.cue++) {
            this.fire(var3[this.cue * 3 + 1], var3[this.cue * 3 + 2], var1, var2);
         }

         if (var1 < this.lookUntil && var2 != null) {
            this.girl.method_5988().method_6226(var2, 30.0F, 30.0F);
         }

         if (var1 < this.chewUntil && var1 >= this.chewNext) {
            float var4 = Math.max(0.35F, (this.chewUntil - var1) / 30.0F);
            this.girl.method_5783(class_3417.field_20614, 0.3F * Math.min(1.0F, var4), 1.3F + this.girl.method_6051().method_43057() * 0.3F);
            this.chewNext = var1 + 5 + this.girl.method_6051().method_43048(3);
         }

         if (var1 >= this.active.length) {
            this.end();
         }
      }
   }

   private void begin(tG kind) {
      this.active = kind;
      this.start = this.girl.field_6012;
      this.cue = 0;
      this.lookUntil = 0;
      this.chewUntil = 0;
   }

   tH(GirlEntity girl) {
      this.lastEnd = -1;
      this.lastMid = -1;
      this.girl = girlx;
   }

   public static boolean isHeld(byte held) {
      return held == 10 || held == 11 || held == 12 || held == 13 || held == 14;
   }

   public boolean start(class_1657 giver, tG kind) {
      if (kind != null && kind.belongsTo(this.girl)) {
         this.girl.requestActionForced(kind.anim);
         if (this.active == kind && this.start == this.girl.field_6012) {
            this.player = giver.method_5667();
            this.girl.method_5988().method_6226(giver, 30.0F, 30.0F);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean onCooldown() {
      return this.girl.field_6012 < this.cooldownUntil;
   }

   private int pick(String[] lines, int last) {
      if (lines.length <= 1) {
         return 0;
      } else {
         int var3;
         do {
            var3 = this.girl.method_6051().method_43048(lines.length);
         } while (var3 == last);

         return var3;
      }
   }
}
