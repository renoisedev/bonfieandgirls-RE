package ru.bonfiemod.obf;

import net.minecraft.class_2487;
import net.minecraft.class_2540;

public final class Ik {
   private final int[] values = new int[Ib.values().length];
   private int cycleMask = Iz.allMask();

   public static Ik fromNbt(class_2487 nbt) {
      Ik var1 = new Ik();

      for (Ib var5 : Ib.values()) {
         if (nbt.method_10545(var5.id)) {
            var1.set(var5, nbt.method_10550(var5.id));
         }
      }

      if (nbt.method_10545("cycle_mask")) {
         int var6 = nbt.method_10550("cycle_mask") & Iz.allMask();
         if (var6 != 0) {
            var1.cycleMask = var6;
         }
      }

      return var1;
   }

   public Ik() {
      for (Ib var4 : Ib.values()) {
         this.values[var4.ordinal()] = var4.fallback;
      }
   }

   public void copyFrom(Ik other) {
      System.arraycopy(other.values, 0, this.values, 0, this.values.length);
      this.cycleMask = other.cycleMask;
   }

   public void write(class_2540 buf) {
      buf.method_10804(this.values.length);

      for (int var5 : this.values) {
         buf.method_10804(var5);
      }

      buf.method_10804(this.cycleMask);
   }

   public int cycleMinutes() {
      return switch (this.get(Ib.CYCLE_MINUTES)) {
         case 0 -> 5;
         default -> 10;
         case 2 -> 20;
         case 3 -> 40;
      };
   }

   public int cycleMask() {
      return this.cycleMask;
   }

   public class_2487 writeNbt() {
      class_2487 var1 = new class_2487();

      for (Ib var5 : Ib.values()) {
         var1.method_10569(var5.id, this.get(var5));
      }

      var1.method_10569("cycle_mask", this.cycleMask);
      return var1;
   }

   public boolean toggleCycle(Iz weather) {
      int var2 = this.cycleMask ^ 1 << weather.ordinal();
      if ((var2 & Iz.allMask()) == 0) {
         return false;
      } else {
         this.cycleMask = var2 & Iz.allMask();
         return true;
      }
   }

   public double mobScale() {
      return switch (this.get(Ib.MOB_COUNT)) {
         case 0 -> 0.4;
         default -> 1.0;
         case 2 -> 1.8;
         case 3 -> 2.6;
      };
   }

   public boolean winter() {
      return this.get(Ib.SEASON) == 1;
   }

   public boolean inCycle(Iz weather) {
      return (this.cycleMask & 1 << weather.ordinal()) != 0;
   }

   public boolean cycling() {
      return this.get(Ib.WEATHER_MODE) == 1;
   }

   public Iz fixedWeather() {
      return Iz.byIndex(this.get(Ib.WEATHER));
   }

   public boolean on(Ib option) {
      return this.values[option.ordinal()] != 0;
   }

   public static Ik read(class_2540 buf) {
      Ik var1 = new Ik();
      int var2 = buf.method_10816();

      for (int var3 = 0; var3 < var2; var3++) {
         int var4 = buf.method_10816();
         Ib var5 = Ib.byIndex(var3);
         if (var5 != null) {
            var1.set(var5, var4);
         }
      }

      int var6 = buf.method_10816() & Iz.allMask();
      if (var6 != 0) {
         var1.cycleMask = var6;
      }

      return var1;
   }

   public boolean set(Ib option, int value) {
      if (option == null) {
         return false;
      } else {
         int var3 = Math.floorMod(value, option.choices);
         if (this.values[option.ordinal()] == var3) {
            return false;
         } else {
            this.values[option.ordinal()] = var3;
            return true;
         }
      }
   }

   public int get(Ib option) {
      return this.values[option.ordinal()];
   }
}
