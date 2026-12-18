package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2487;
import net.minecraft.class_2499;

public final class Go {
   public static final int SKY_END = 400;
   public static final int RETURN_END = 440;
   public static final int TO_PLAYER_END = 280;
   public static final int TITLE_AT = 372;
   public static final int ORBIT_END = 220;
   public static final int ROCKET_AT = 330;
   public static final int PAN_END = 120;
   public static final int PLAYER_HOLD_END = 320;
   public static final int LIFT_END = 350;
   public static final int LENGTH = 450;

   private Go() {
   }

   public static class_1799 girlRocket(GirlEntity girl) {
      int var1 = Lu.indexForPath(girl.girlAssetId());
      class_2487 var2 = new class_2487();
      var2.method_10539("Colors", new int[]{Lu.accent(var1), Lu.rgb(var1)});
      var2.method_10539("FadeColors", new int[]{16777215});
      var2.method_10567("Type", (byte)2);
      var2.method_10556("Flicker", true);
      var2.method_10556("Trail", true);
      class_2499 var3 = new class_2499();
      var3.add(var2);
      class_2487 var4 = new class_2487();
      var4.method_10566("Explosions", var3);
      var4.method_10567("Flight", (byte)2);
      class_1799 var5 = new class_1799(class_1802.field_8639);
      var5.method_7948().method_10566("Fireworks", var4);
      return var5;
   }
}
