package ru.bonfiemod.obf;

import java.util.Map;

public class bT {
   public final long day;
   public final Map<String, Integer> discounts;
   public long day() { return this.day; }
   public Map<String, Integer> discounts() { return this.discounts; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof bT)) return false; bT o = (bT) other; return day == o.day && java.util.Objects.equals(discounts, o.discounts); }
   @Override public int hashCode() { return java.util.Objects.hash(day, discounts); }
   @Override public String toString() { return "bT[" + "day=" + day + ", " + "discounts=" + discounts + "]"; }

   public int price(bR offer) {
      return bU.discountedPrice(offer.price(), this.discount(offer.id()));
   }

   public bT(long day, Map<String, Integer> discounts) {
      discounts = Map.copyOf(discounts);
      this.day = day;
      this.discounts = discounts;
   }

   public int discount(String id) {
      return this.discounts.getOrDefault(id, 0);
   }
}
