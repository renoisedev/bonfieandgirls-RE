package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public enum tG {
   PIZZA(
      "chiku",
      "pizza_snack",
      (byte)12,
      306,
      ua.PIZZA_CUES,
      null,
      "bonfie.snack.pizza.wait",
      new String[]{"bonfie.snack.pizza.mid.0", "bonfie.snack.pizza.mid.1", "bonfie.snack.pizza.mid.2"},
      new String[]{"bonfie.snack.pizza.end.0", "bonfie.snack.pizza.end.1", "bonfie.snack.pizza.end.2", "bonfie.snack.pizza.end.3", "bonfie.snack.pizza.end.4"}
   ),
   WINE_BOTTLE(
      "celestia",
      "wine_bottle_drink",
      (byte)14,
      438,
      ua.WINE_BOTTLE_CUES,
      null,
      "bonfie.snack.celestia_wine_bottle.wait",
      new String[]{"bonfie.snack.celestia_wine_bottle.mid.0", "bonfie.snack.celestia_wine_bottle.mid.1", "bonfie.snack.celestia_wine_bottle.mid.2"},
      new String[]{
         "bonfie.snack.celestia_wine_bottle.end.0",
         "bonfie.snack.celestia_wine_bottle.end.1",
         "bonfie.snack.celestia_wine_bottle.end.2",
         "bonfie.snack.celestia_wine_bottle.end.3",
         "bonfie.snack.celestia_wine_bottle.end.4"
      }
   ),
   SALMON(
      "fexa",
      "salmon_snack",
      (byte)11,
      308,
      ua.SALMON_CUES,
      class_1802.field_8209,
      "bonfie.snack.salmon.wait",
      new String[]{"bonfie.snack.salmon.mid.0", "bonfie.snack.salmon.mid.1", "bonfie.snack.salmon.mid.2"},
      new String[]{
         "bonfie.snack.salmon.end.0", "bonfie.snack.salmon.end.1", "bonfie.snack.salmon.end.2", "bonfie.snack.salmon.end.3", "bonfie.snack.salmon.end.4"
      }
   ),
   WINE_GLASS(
      "celestia",
      "wine_glass_drink",
      (byte)13,
      324,
      ua.WINE_GLASS_CUES,
      null,
      "bonfie.snack.celestia_wine_glass.wait",
      new String[]{"bonfie.snack.celestia_wine_glass.mid.0", "bonfie.snack.celestia_wine_glass.mid.1", "bonfie.snack.celestia_wine_glass.mid.2"},
      new String[]{
         "bonfie.snack.celestia_wine_glass.end.0",
         "bonfie.snack.celestia_wine_glass.end.1",
         "bonfie.snack.celestia_wine_glass.end.2",
         "bonfie.snack.celestia_wine_glass.end.3",
         "bonfie.snack.celestia_wine_glass.end.4"
      }
   ),
   BERRY(
      "frenni",
      "berry_snack",
      (byte)10,
      312,
      ua.BERRY_CUES,
      class_1802.field_8600,
      "bonfie.snack.berry.wait",
      new String[]{"bonfie.snack.berry.mid.0", "bonfie.snack.berry.mid.1", "bonfie.snack.berry.mid.2"},
      new String[]{"bonfie.snack.berry.end.0", "bonfie.snack.berry.end.1", "bonfie.snack.berry.end.2", "bonfie.snack.berry.end.3", "bonfie.snack.berry.end.4"}
   );

   public final byte held;
   final int[] cues;
   // $VF: synthetic field
   private static final tG[] $VALUES = $values();
   public final String girl;
   final String[] midLines;
   public final String waitLine;
   public final String anim;
   public final int length;
   final String[] endLines;
   final class_1792 thrown;

   static tG byAnim(String anim) {
      for (tG var4 : values()) {
         if (var4.anim.equals(animx)) {
            return var4;
         }
      }

      return null;
   }

   public static tG of(GirlEntity girl) {
      String var1 = girlx.girlAssetId();

      for (tG var5 : values()) {
         if (var5.girl.equals(var1)) {
            return var5;
         }
      }

      return null;
   }

   private tG(String var3, String var4, byte var5, int var6, int[] var7, class_1792 var8, String var9, String[] var10, String[] var11) {
      this.girl = var3;
      this.anim = var4;
      this.held = var5;
      this.length = var6;
      this.cues = var7;
      this.thrown = var8;
      this.waitLine = var9;
      this.midLines = var10;
      this.endLines = var11;
   }

   public static tG forGift(GirlEntity girl, class_1799 stack) {
      String var2 = girlx.girlAssetId();

      for (tG var6 : values()) {
         if (var6.girl.equals(var2) && var6.accepts(stack)) {
            return var6;
         }
      }

      return null;
   }

   public boolean accepts(class_1799 stack) {
      return switch (this) {
         case BERRY -> stack.method_31574(class_1802.field_16998);
         case SALMON -> stack.method_31574(class_1802.field_8209) || stack.method_31574(class_1802.field_8509);
         case PIZZA -> stack.method_31574(CF.PIZZA_SLICE);
         case WINE_GLASS -> stack.method_31574(CH.CELESTIA_WINE_GLASS);
         case WINE_BOTTLE -> stack.method_31574(CH.CELESTIA_WINE_BOTTLE);
      };
   }

   public boolean belongsTo(GirlEntity girl) {
      return this.girl.equals(girlx.girlAssetId());
   }
}
