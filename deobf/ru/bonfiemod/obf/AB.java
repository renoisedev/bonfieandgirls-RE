package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;

public final class AB {
   private AA purpose = AA.ROOM;
   public static final double ARRIVE_DIST_SQ = 9.0;
   private int ticksLeft;
   private class_2561 label = class_2561.method_43473();
   public static final int TIMEOUT_TICKS = 800;
   private class_2338 target;

   public class_2338 target() {
      return this.target;
   }

   public boolean isActive() {
      return this.target != null && this.ticksLeft > 0;
   }

   public AA purpose() {
      return this.purpose;
   }

   public boolean tickDown() {
      return !this.isActive() ? false : --this.ticksLeft > 0;
   }

   public void readNbt(class_2487 nbt) {
      int[] var2 = nbt.method_10561("BonfieOrderPos");
      if (var2.length < 3) {
         this.clear();
      } else {
         this.target = new class_2338(var2[0], var2[1], var2[2]);
         byte var3 = nbt.method_10571("BonfieOrderPurpose");
         this.purpose = var3 >= 0 && var3 < AA.values().length ? AA.values()[var3] : AA.ROOM;
         this.ticksLeft = Math.max(0, nbt.method_10550("BonfieOrderTicks"));
         this.label = class_2561.method_43473();
      }
   }

   public void writeNbt(class_2487 nbt) {
      if (this.isActive()) {
         nbt.method_10539("BonfieOrderPos", new int[]{this.target.method_10263(), this.target.method_10264(), this.target.method_10260()});
         nbt.method_10567("BonfieOrderPurpose", (byte)this.purpose.ordinal());
         nbt.method_10569("BonfieOrderTicks", this.ticksLeft);
      }
   }

   public void clear() {
      this.target = null;
      this.ticksLeft = 0;
      this.label = class_2561.method_43473();
   }

   public class_2561 label() {
      return this.label;
   }

   public void give(class_2338 where, AA why, class_2561 what) {
      this.target = where == null ? null : where.method_10062();
      this.purpose = why == null ? AA.ROOM : why;
      this.label = (class_2561)(what == null ? class_2561.method_43473() : what);
      this.ticksLeft = where == null ? 0 : 800;
   }
}
