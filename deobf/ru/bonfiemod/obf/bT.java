package ru.bonfiemod.obf;

import java.util.Map;

public record bT(long day, Map<String, Integer> discounts) {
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
