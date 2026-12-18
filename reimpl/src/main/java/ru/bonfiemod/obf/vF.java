package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.minecraft.class_2338;
import net.minecraft.class_2338.class_2339;

public final class vF {
   int radius;
   boolean done;
   int dyFrom;
   Predicate<class_2338> test;
   int ring;
   class_2338 centre;
   int dyTo;
   class_2338 found;

   public boolean running() {
      return this.centre != null && !this.done;
   }

   public boolean finished() {
      return this.done;
   }

   public void start(class_2338 centre, int radius, int dyFrom, int dyTo, Predicate<class_2338> test) {
      this.centre = centre.method_10062();
      this.radius = radius;
      this.dyFrom = dyFrom;
      this.dyTo = dyTo;
      this.test = test;
      this.ring = 0;
      this.found = null;
      this.done = false;
   }

   public boolean step(int budget) {
      if (this.centre != null && !this.done) {
         class_2339 var2 = new class_2339();
         int var3 = 0;

         while (this.ring <= this.radius && var3 < budget) {
            int var4 = this.ring;
            class_2338 var5 = null;
            double var6 = Double.MAX_VALUE;

            for (int var8 = -var4; var8 <= var4; var8++) {
               for (int var9 = -var4; var9 <= var4; var9++) {
                  if (Math.max(Math.abs(var8), Math.abs(var9)) == var4) {
                     for (int var10 = this.dyFrom; var10 <= this.dyTo; var10++) {
                        var3++;
                        var2.method_10103(this.centre.method_10263() + var8, this.centre.method_10264() + var10, this.centre.method_10260() + var9);
                        if (this.test.test(var2)) {
                           double var11 = var2.method_10262(this.centre);
                           if (var11 < var6) {
                              var6 = var11;
                              var5 = var2.method_10062();
                           }
                        }
                     }
                  }
               }
            }

            this.ring++;
            if (var5 != null) {
               this.found = var5;
               this.done = true;
               return true;
            }
         }

         if (this.ring > this.radius) {
            this.done = true;
         }

         return this.done;
      } else {
         return this.done;
      }
   }

   public void reset() {
      this.centre = null;
      this.done = false;
      this.found = null;
   }

   public class_2338 result() {
      return this.found;
   }
}
