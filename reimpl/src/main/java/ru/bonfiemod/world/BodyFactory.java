package ru.bonfiemod.world;

import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1802;

public enum BodyFactory {
   IRON(
      "iron",
      class_1802.field_8620,
      List.of(cost(class_1802.field_8620, 256), cost(class_1802.field_27022, 128), cost(class_1802.field_8725, 64), cost(class_1802.field_8477, 16))
   ),
   GOLD(
      "gold",
      class_1802.field_8695,
      List.of(
         cost(class_1802.field_8695, 192),
         cost(class_1802.field_27022, 128),
         cost(class_1802.field_8793, 32),
         cost(class_1802.field_8477, 24),
         cost(class_1802.field_8894, 16)
      )
   ),
   DIAMOND(
      "diamond",
      class_1802.field_8477,
      List.of(
         cost(class_1802.field_8477, 128),
         cost(class_1802.field_8281, 96),
         cost(class_1802.field_27064, 48),
         cost(class_1802.field_8793, 32),
         cost(class_1802.field_22020, 4)
      )
   ),
   COAL(
      "coal",
      class_1802.field_8713,
      List.of(cost(class_1802.field_8797, 192), cost(class_1802.field_8620, 192), cost(class_1802.field_8135, 64), cost(class_1802.field_8477, 16))
   ),
   CRYPTO(
      "crypto",
      class_1802.field_8687,
      List.of(
         cost(class_1802.field_8687, 256),
         cost(class_1802.field_8494, 64),
         cost(class_1802.field_8793, 64),
         cost(class_1802.field_8477, 32),
         cost(class_1802.field_22020, 8)
      )
   );

   public static final int MAX_LEVEL = 12;
   public static final int COPIES = 2;
   public static final int STORAGE_CAPACITY = 4096;
   public static final double BASE_PER_HOUR = 32.0;
   public static final double PRODUCTIVITY_BOOST = 1.5;
   public static final double FAVORITE_GIFT_BOOST = 1.3;
   public static final long FAVORITE_GIFT_BOOST_MILLIS = 300000L;
   final String id;
   final class_1792 output;
   final List<BodyFactory.Cost> repairCosts;

   BodyFactory(String var3, class_1792 var4, List<BodyFactory.Cost> var5) {
      this.id = var3;
      this.output = var4;
      this.repairCosts = List.copyOf(var5);
   }

   public String id() {
      return this.id;
   }

   public String nameKey() {
      return switch (this) {
         case IRON -> "bonfie.body.factory.iron";
         case GOLD -> "bonfie.body.factory.gold";
         case DIAMOND -> "bonfie.body.factory.diamond";
         case COAL -> "bonfie.body.factory.coal";
         case CRYPTO -> "bonfie.body.factory.crypto";
      };
   }

   public class_1792 output() {
      return this.output;
   }

   public List<BodyFactory.Cost> repairCosts() {
      return this.repairCosts;
   }

   public static int speedPercent(int level) {
      return 100 + 15 * (clampLevel(level) - 1);
   }

   public static int efficiencyPercent(int level) {
      return 100 + 8 * (clampLevel(level) - 1);
   }

   public static double productionPerHour(int level) {
      return 32.0 * speedPercent(level) * efficiencyPercent(level) / 10000.0 * 1.15 * 1.5;
   }

   public List<BodyFactory.Cost> upgradeCosts(int nextLevel) {
      int var2 = Math.max(2, Math.min(12, nextLevel));

      return switch (this) {
         case IRON -> List.of(
            cost(class_1802.field_8773, var2 * 8),
            cost(class_1802.field_8793, var2 * 3),
            cost(class_1802.field_8477, var2 * 2),
            cost(class_1802.field_22021, Math.max(1, var2 - 5))
         );
         case GOLD -> List.of(
            cost(class_1802.field_8494, var2 * 6),
            cost(class_1802.field_8894, var2 * 5),
            cost(class_1802.field_8477, var2 * 2),
            cost(class_1802.field_22021, Math.max(1, var2 - 5))
         );
         case DIAMOND -> List.of(
            cost(class_1802.field_8477, var2 * 8),
            cost(class_1802.field_27064, var2 * 4),
            cost(class_1802.field_8281, var2 * 6),
            cost(class_1802.field_22020, Math.max(1, var2 - 6))
         );
         case COAL -> List.of(
            cost(class_1802.field_8797, var2 * 10),
            cost(class_1802.field_8135, var2 * 5),
            cost(class_1802.field_8773, var2 * 4),
            cost(class_1802.field_8477, var2 * 2)
         );
         case CRYPTO -> List.of(
            cost(class_1802.field_8733, var2 * 8),
            cost(class_1802.field_8793, var2 * 5),
            cost(class_1802.field_8494, var2 * 4),
            cost(class_1802.field_22020, Math.max(1, var2 - 5))
         );
      };
   }

   static BodyFactory.Cost cost(class_1792 item, int count) {
      return new BodyFactory.Cost(item, count);
   }

   static int clampLevel(int level) {
      return Math.max(1, Math.min(12, level));
   }

   public static class Cost {
      public final class_1792 item;
      public final int count;
      public class_1792 item() { return this.item; }
      public int count() { return this.count; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Cost)) return false; Cost o = (Cost) other; return java.util.Objects.equals(item, o.item) && count == o.count; }
      @Override public int hashCode() { return java.util.Objects.hash(item, count); }
      @Override public String toString() { return "Cost[" + "item=" + item + ", " + "count=" + count + "]"; }

      public Cost(class_1792 item, int count) {
         if (item != null && count > 0) {
            this.item = item;
            this.count = count;
         } else {
            throw new IllegalArgumentException("Неверная цена фермы");
         }
      }
   }
}
