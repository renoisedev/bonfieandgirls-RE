package ru.bonfiemod.obf;

import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5819;

public class bM extends class_2586 {
   private static final int ROCKETS = 20;
   private int fuse = -1;
   private int gap;
   private static final int FUSE_TICKS = 100;
   private static final int GAP_TICKS = 7;
   private int left;
   private static final int HAPPINESS_TICKS = 2400;

   protected void method_11007(class_2487 nbt) {
      super.method_11007(nbt);
      nbt.method_10569("Fuse", this.fuse);
      nbt.method_10569("Left", this.left);
      nbt.method_10569("Gap", this.gap);
   }

   public bM(class_2338 pos, class_2680 state) {
      super(bP.FIREWORK_BUNDLE, pos, state);
   }

   public static void tick(class_1937 world, class_2338 pos, class_2680 state, bM self) {
      if (world instanceof class_3218 var4) {
         if (self.fuse > 0) {
            self.fuse--;
            if (self.fuse % 10 == 0) {
               var4.method_14199(class_2398.field_11251, pos.method_10263() + 0.5, pos.method_10264() + 0.7, pos.method_10260() + 0.5, 3, 0.1, 0.05, 0.1, 0.01);
            }
         } else {
            if (self.fuse == 0) {
               self.fuse = -1;
            }

            if (self.left > 0) {
               if (--self.gap <= 0) {
                  self.gap = 7;
                  self.left--;
                  var4.method_8649(
                     new class_1671(var4, pos.method_10263() + 0.5, pos.method_10264() + 1.6, pos.method_10260() + 0.5, rocket(var4.method_8409()))
                  );
                  if (self.left == 0) {
                     world.method_8501(pos, class_2246.field_10124.method_9564());
                  } else {
                     self.method_5431();
                  }
               }
            }
         }
      }
   }

   private static class_1799 rocket(class_5819 random) {
      int[] var1 = new int[]{16731498, 16765286, 7064439, 5084927, 13073919, 16777215, 16748465};
      class_2487 var2 = new class_2487();
      int[] var3 = new int[1 + random.method_43048(3)];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = var1[random.method_43048(var1.length)];
      }

      var2.method_10539("Colors", var3);
      var2.method_10539("FadeColors", new int[]{var1[random.method_43048(var1.length)]});
      var2.method_10567("Type", (byte)random.method_43048(5));
      var2.method_10556("Flicker", random.method_43056());
      var2.method_10556("Trail", random.method_43056());
      class_2499 var7 = new class_2499();
      var7.add(var2);
      class_2487 var5 = new class_2487();
      var5.method_10566("Explosions", var7);
      var5.method_10567("Flight", (byte)(1 + random.method_43048(3)));
      class_1799 var6 = new class_1799(class_1802.field_8639);
      var6.method_7948().method_10566("Fireworks", var5);
      return var6;
   }

   public boolean light(class_3222 player) {
      if (this.fuse < 0 && this.left <= 0) {
         this.fuse = 100;
         this.left = 20;
         this.gap = 1;
         if (player != null) {
            sL.give(player, 2400);
            if (this.field_11863 instanceof class_3218 var2) {
               bv.fireworksLit(var2, this.field_11867, player);
            }
         }

         this.method_5431();
         return true;
      } else {
         return false;
      }
   }

   public void method_11014(class_2487 nbt) {
      super.method_11014(nbt);
      this.fuse = nbt.method_10545("Fuse") ? nbt.method_10550("Fuse") : -1;
      this.left = nbt.method_10550("Left");
      this.gap = nbt.method_10550("Gap");
   }
}
