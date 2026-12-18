package ru.bonfiemod.minigame;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public enum StakeItem {
   DIAMOND("diamond", class_1802.field_8477),
   EMERALD("emerald", class_1802.field_8687),
   GOLD("gold", class_1802.field_8695),
   NETHERITE("netherite", class_1802.field_22020),
   TOTEM("totem", class_1802.field_8288),
   GOLDEN_CARROT("golden_carrot", class_1802.field_8071),
   ENCHANTED_APPLE("enchanted_apple", class_1802.field_8367),
   GOLDEN_APPLE("golden_apple", class_1802.field_8463);

   private final String id;
   private final class_1792 item;

   private StakeItem(String var3, class_1792 var4) {
      this.id = var3;
      this.item = var4;
   }

   public String getId() {
      return this.id;
   }

   public class_1792 getItem() {
      return this.item;
   }

   public class_2561 displayName() {
      return new class_1799(this.item).method_7964();
   }

   public class_1799 icon() {
      return new class_1799(this.item);
   }

   public static StakeItem byId(String raw) {
      if (raw != null && !raw.isEmpty()) {
         for (StakeItem var4 : values()) {
            if (var4.id.equals(raw)) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }
}
