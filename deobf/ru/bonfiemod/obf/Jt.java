package ru.bonfiemod.obf;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;

public enum Jt {
   EMERALD(class_2246.field_10013, class_2246.field_29220, -20, 200, 9, 4),
   COPPER(class_2246.field_27120, class_2246.field_29221, -10, 96, 7, 10),
   GOLD(class_2246.field_10571, class_2246.field_29026, -60, 40, 4, 7),
   DIAMOND(class_2246.field_10442, class_2246.field_29029, -60, 24, 7, 7),
   REDSTONE(class_2246.field_10080, class_2246.field_29030, -60, 12, 5, 7),
   IRON(class_2246.field_10212, class_2246.field_29027, -48, 110, 10, 8),
   COAL(class_2246.field_10418, class_2246.field_29219, 0, 150, 14, 12),
   LAPIS(class_2246.field_10090, class_2246.field_29028, -56, 40, 3, 6),
   PRISMATITE(Jo.PRISMATITE_ORE, Jo.DEEPSLATE_PRISMATITE_ORE, -52, 12, 1, 3);
   final int tries;
   public final class_2248 deep;
   final int maxY;
   final int minY;
   final int size;
   public final class_2248 stone;
   // $VF: synthetic field
   private static final Jt[] $VALUES = $values();

   private Jt(class_2248 var3, class_2248 var4, int var5, int var6, int var7, int var8) {
      this.stone = var3;
      this.deep = var4;
      this.minY = var5;
      this.maxY = var6;
      this.tries = var7;
      this.size = var8;
   }

   public static Jt of(class_2680 state) {
      for (Jt var4 : values()) {
         if (state.method_27852(var4.stone) || state.method_27852(var4.deep)) {
            return var4;
         }
      }

      return null;
   }

   public class_2680 in(class_2680 host) {
      return (!host.method_27852(class_2246.field_28888) && !host.method_27852(class_2246.field_27165) ? this.stone : this.deep).method_9564();
   }

   public static Jt byName(String name) {
      for (Jt var4 : values()) {
         if (var4.name().equalsIgnoreCase(name)) {
            return var4;
         }
      }

      return null;
   }
}
