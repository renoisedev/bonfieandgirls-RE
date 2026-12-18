package ru.bonfiemod.obf;

import net.minecraft.class_1657;
import net.minecraft.class_1738;
import net.minecraft.class_1740;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1831;
import net.minecraft.class_1834;
import net.minecraft.class_2398;
import net.minecraft.class_2487;
import net.minecraft.class_3218;

public final class xO {
   private float value;
   private static final float DAILY_SHINY = 18.0F;
   private float careToday;
   private static final float DAILY_CARE = 4.0F;
   private int bestTier = 1;
   private static final long DAY = 24000L;
   private long day = -1L;
   private static final float MAX = 100.0F;
   public static final int TIERS = 5;
   private static final float PER_TIER = 20.0F;
   private float shinyToday;
   private static final float CARE_STEP = 0.6F;

   static float shine(class_1799 stack) {
      class_1792 var1 = stack.method_7909();
      if (var1 == class_1802.field_22020) {
         return 8.0F;
      } else if (var1 == class_1802.field_8603) {
         return 20.0F;
      } else if (var1 == class_1802.field_8733) {
         return 12.0F;
      } else if (var1 == class_1802.field_8494) {
         return 9.0F;
      } else if (var1 == class_1802.field_8477) {
         return 6.0F;
      } else if (var1 == class_1802.field_8687) {
         return 4.0F;
      } else if (var1 == class_1802.field_8367) {
         return 15.0F;
      } else if (var1 == class_1802.field_8463) {
         return 4.0F;
      } else if (var1 == class_1802.field_8695 || var1 == class_1802.field_33402) {
         return 2.5F;
      } else if (var1 == class_1802.field_8862 || var1 == class_1802.field_8678) {
         return 3.0F;
      } else if (var1 == class_1802.field_8397) {
         return 0.4F;
      } else if (var1 == class_1802.field_8071) {
         return 1.0F;
      } else if (var1 instanceof class_1831 var3) {
         return material(var3.method_8022() == class_1834.field_22033, var3.method_8022() == class_1834.field_8930, var3.method_8022() == class_1834.field_8929);
      } else {
         return var1 instanceof class_1738 var2
            ? material(var2.method_7686() == class_1740.field_21977, var2.method_7686() == class_1740.field_7889, var2.method_7686() == class_1740.field_7895)
            : 0.0F;
      }
   }

   static boolean offered(class_1657 player, class_1799 stack) {
      return shine(stack) > 0.0F && (!stack.method_7963() || player.method_5715());
   }

   private void roll(xY girl) {
      long var2 = girl.method_37908().method_8532() / 24000L;
      if (var2 != this.day) {
         this.day = var2;
         this.shinyToday = 0.0F;
         this.careToday = 0.0F;
      }
   }

   public float progress() {
      if (this.bestTier >= 5) {
         return 1.0F;
      } else {
         float var1 = (this.bestTier - 1) * 20.0F;
         return Math.max(0.0F, Math.min(1.0F, (this.value - var1) / 20.0F));
      }
   }

   public void write(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      var2.method_10548("Value", this.value);
      var2.method_10569("Best", this.bestTier);
      var2.method_10544("Day", this.day);
      var2.method_10548("Shiny", this.shinyToday);
      var2.method_10548("Care", this.careToday);
      nbt.method_10566("CelestiaFavor", var2);
   }

   private boolean add(xY girl, class_1657 player, float gain) {
      this.value = Math.min(100.0F, this.value + gain);
      int var4 = Math.min(5, 1 + (int)(this.value / 20.0F));
      if (var4 <= this.bestTier) {
         return false;
      } else {
         this.bestTier = var4;
         if (player != null) {
            girl.sayTo(player, xQ.favorUp(this.bestTier));
            girl.triggerWarmBlushFace(80);
            if (girl.method_37908() instanceof class_3218 var5) {
               var5.method_14199(class_2398.field_23190, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 40, 0.4, 0.8, 0.4, 0.05);
            }
         }

         return true;
      }
   }

   public float value() {
      return this.value;
   }

   public int tier() {
      return this.bestTier;
   }

   static String pick(xY girl, String[] pool) {
      return pool[girl.method_6051().method_43048(pool.length)];
   }

   boolean onGift(xY girl, class_1657 player, class_1799 stack) {
      float var4 = shine(stack);
      if (var4 <= 0.0F) {
         return false;
      } else {
         this.roll(girl);
         float var5 = Math.max(0.0F, 18.0F - this.shinyToday);
         float var6 = Math.min(var4, var5) + Math.max(0.0F, var4 - var5) * 0.15F;
         this.shinyToday += var4;
         return this.add(girl, player, var6);
      }
   }

   public void read(class_2487 nbt) {
      if (nbt.method_10545("CelestiaFavor")) {
         class_2487 var2 = nbt.method_10562("CelestiaFavor");
         this.value = Math.max(0.0F, Math.min(100.0F, var2.method_10583("Value")));
         this.bestTier = Math.max(1, Math.min(5, var2.method_10550("Best")));
         this.day = var2.method_10537("Day");
         this.shinyToday = var2.method_10583("Shiny");
         this.careToday = var2.method_10583("Care");
      }
   }

   boolean onCare(xY girl, class_1657 player) {
      this.roll(girl);
      if (this.careToday >= 4.0F) {
         return false;
      } else {
         this.careToday += 0.6F;
         return this.add(girl, player, 0.6F);
      }
   }

   private static float material(boolean netherite, boolean diamond, boolean gold) {
      return netherite ? 9.0F : (diamond ? 5.0F : (gold ? 2.5F : 0.0F));
   }
}
