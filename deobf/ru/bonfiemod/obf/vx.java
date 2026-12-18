package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class vx {
   public static final int DIG = 3;
   private int lastBeatTick;
   private int loopStart;
   public static final int DIG_HIGH = 12;
   public static final int SHEAR = 7;
   public static final int TREASURE = 10;
   public static final int FISH = 4;
   public static final int FISH_CAST = 5;
   public static final int MINE = 1;
   private int kind = -1;
   public static final int FISH_HOOK = 8;
   private static final int FOLLOW_LEAD = 6;
   public static final int DIG_WALL = 11;
   public static final int START_LAG = GirlEntity.movementBlendTicks(false) + 2;
   public static final int CHOP = 0;
   private int holdUntil;
   public static final int FISH_REEL = 9;
   public static final int MINE_LOW = 2;
   public static final int PICK = 6;

   public void pause(GirlEntity girl) {
      if (!this.finishing(girl)) {
         this.loopStart = -1;
         byte var2 = girl.getWorkAnim();
         if (var2 != 0 && var2 < 24 || vz.isGatherCode(var2)) {
            girl.setWorkAnim((byte)0);
         }
      }
   }

   public int beatsPerLoop(GirlEntity girl, int fallbackEvery) {
      return vz.beatsPerLoop(girl, this.kind, fallbackEvery);
   }

   public vx() {
      this.loopStart = -1;
      this.lastBeatTick = Integer.MIN_VALUE;
      this.holdUntil = Integer.MIN_VALUE;
   }

   public boolean finishing(GirlEntity girl) {
      return this.loopStart >= 0 && girl.field_6012 < this.holdUntil;
   }

   public void play(GirlEntity girl, int kind) {
      if (this.kind != kindx || this.loopStart < 0) {
         this.kind = kindx;
         this.loopStart = girl.field_6012 + START_LAG;
         this.lastBeatTick = Integer.MIN_VALUE;
      }

      girl.setWorkAnim(workCode(girl, kindx));
      girl.setCookHeld(toolOf(kindx));
   }

   public void followThrough(GirlEntity girl, int fallbackEvery) {
      if (this.loopStart >= 0) {
         int var3 = girl.field_6012 - this.loopStart;
         int var4 = vz.ticksToNextBeat(girl, this.kind, var3, fallbackEvery);
         this.holdUntil = girl.field_6012 + Math.max(0, var4 - 6);
      }
   }

   public static int kindFor(class_1799 tool, int blockY, int feetY) {
      if (tool.method_31574(class_1802.field_8556)) {
         return 0;
      } else if (tool.method_31574(class_1802.field_8250)) {
         return blockY < feetY ? 3 : (blockY == feetY ? 11 : 12);
      } else if (tool.method_31574(class_1802.field_8527)) {
         return 3;
      } else if (tool.method_31574(class_1802.field_8868)) {
         return 7;
      } else {
         return blockY < feetY + 1 ? 2 : 1;
      }
   }

   public void carry(GirlEntity girl, int kind) {
      class_1799 var3 = toolOf(kindx);
      girl.setCookHeld(var3);
   }

   public void stop(GirlEntity girl) {
      this.kind = -1;
      this.loopStart = -1;
      this.holdUntil = Integer.MIN_VALUE;
      byte var2 = girl.getWorkAnim();
      if (var2 != 0 && var2 < 24 || vz.isGatherCode(var2)) {
         girl.setWorkAnim((byte)0);
      }

      girl.setCookHeld(class_1799.field_8037);
   }

   public static class_1799 toolOf(int kind) {
      return switch (kindx) {
         case 0 -> new class_1799(class_1802.field_8475);
         case 1, 2 -> new class_1799(class_1802.field_8403);
         case 3, 11, 12 -> new class_1799(class_1802.field_8699);
         case 4, 5, 8, 9 -> new class_1799(class_1802.field_8378);
         default -> class_1799.field_8037;
         case 7 -> new class_1799(class_1802.field_8868);
      };
   }

   public int loopTicks(GirlEntity girl) {
      return this.loopStart < 0 ? -1 : girl.field_6012 - this.loopStart;
   }

   public boolean isPlaying() {
      return this.loopStart >= 0;
   }

   public boolean beat(GirlEntity girl, int fallbackEvery) {
      if (this.loopStart < 0) {
         return false;
      } else {
         int var3 = girl.field_6012 - this.loopStart;
         int var4 = this.lastBeatTick != Integer.MIN_VALUE && this.lastBeatTick < var3 ? this.lastBeatTick + 1 : var3;
         if (var3 - var4 > 4) {
            var4 = var3 - 4;
         }

         this.lastBeatTick = var3;

         for (int var5 = var4; var5 <= var3; var5++) {
            if (vz.isBeat(girl, this.kind, var5, fallbackEvery)) {
               return true;
            }
         }

         return false;
      }
   }

   private static byte workCode(GirlEntity girl, int kind) {
      byte var2 = vz.code(girl, kindx);
      if (var2 != 0) {
         return var2;
      } else {
         return switch (kindx) {
            case 0 -> 1;
            default -> 2;
            case 3, 11, 12 -> 8;
            case 4, 5, 8, 9 -> 3;
            case 6 -> 4;
            case 7 -> 6;
            case 10 -> 8;
         };
      }
   }
}
