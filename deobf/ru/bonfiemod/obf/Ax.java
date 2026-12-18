package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1738;
import net.minecraft.class_1747;
import net.minecraft.class_1755;
import net.minecraft.class_1766;
import net.minecraft.class_1769;
import net.minecraft.class_1770;
import net.minecraft.class_1786;
import net.minecraft.class_1787;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1811;
import net.minecraft.class_1812;
import net.minecraft.class_1819;
import net.minecraft.class_1820;
import net.minecraft.class_1829;
import net.minecraft.class_1835;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3489;
import net.minecraft.class_4059;
import net.minecraft.class_7923;
import net.minecraft.class_8162;

public enum Ax {
   COLORED("colored"),
   ORES("ores"),
   BOOKS("books"),
   EARTH("earth"),
   FARMING("farming"),
   PLANTS("plants"),
   COMBAT("combat"),
   INGOTS("ingots"),
   BUILDING("building"),
   FOOD("food"),
   REDSTONE("redstone"),
   WOOD("wood"),
   TOOLS("tools"),
   BREWING("brewing"),
   MISC("misc"),
   STONE("stone"),
   MOB_DROPS("mob_drops");
   private static final Set<class_1792> BREWING_ITEMS = Set.of(
      class_1802.field_8469,
      class_1802.field_8740,
      class_1802.field_8638,
      class_1802.field_8790,
      class_1802.field_8183,
      class_1802.field_8711,
      class_1802.field_8135,
      class_1802.field_8597,
      class_1802.field_8479,
      class_1802.field_8601
   );
   private static final Set<class_1792> FARMING_ITEMS = Set.of(
      class_1802.field_8861,
      class_1802.field_17531,
      class_1802.field_8116,
      class_1802.field_8324,
      class_1802.field_17528,
      class_1802.field_17518,
      class_1802.field_17519,
      class_1802.field_17522,
      class_1802.field_8648,
      class_1802.field_17520,
      class_1802.field_17530
   );
   private static final Set<class_1792> REDSTONE_ITEMS = Set.of(
      class_1802.field_8725,
      class_1802.field_8530,
      class_1802.field_8793,
      class_1802.field_8619,
      class_1802.field_8857,
      class_1802.field_8249,
      class_1802.field_8105,
      class_1802.field_8537,
      class_1802.field_8239,
      class_1802.field_8878,
      class_1802.field_8357,
      class_1802.field_8865,
      class_1802.field_8230,
      class_1802.field_22420,
      class_1802.field_8566,
      class_1802.field_8366,
      class_1802.field_8643,
      class_1802.field_8828,
      class_1802.field_21086,
      class_1802.field_8626,
      class_1802.field_28101,
      class_1802.field_43194,
      class_1802.field_27051,
      class_1802.field_8247
   );
   private final String id;
   private static final Set<class_1792> MOB_DROP_ITEMS = Set.of(
      class_1802.field_8276,
      class_1802.field_8606,
      class_1802.field_8054,
      class_1802.field_8745,
      class_1802.field_8153,
      class_1802.field_8634,
      class_1802.field_8777,
      class_1802.field_8894,
      class_1802.field_8070,
      class_1802.field_8614,
      class_1802.field_8794,
      class_1802.field_28410,
      class_1802.field_8245,
      class_1802.field_8073,
      class_1802.field_8815,
      class_1802.field_8864,
      class_1802.field_20414,
      class_1802.field_8161,
      class_1802.field_8662,
      class_1802.field_8434,
      class_1802.field_8803,
      class_1802.field_8242,
      class_1802.field_38746,
      class_1802.field_8137,
      class_1802.field_8613
   );
   private static final Set<class_1792> BOOK_ITEMS = Set.of(
      class_1802.field_8407,
      class_1802.field_8287,
      class_1802.field_8895,
      class_1802.field_8204,
      class_1802.field_8674,
      class_1802.field_8448,
      class_1802.field_8536,
      class_1802.field_16312,
      class_1802.field_8657,
      class_1802.field_40215
   );
   // $VF: synthetic field
   private static final Ax[] $VALUES = $values();
   private static final Ax[] PRIORITY = new Ax[]{
      ORES, INGOTS, REDSTONE, BREWING, COMBAT, TOOLS, FOOD, FARMING, PLANTS, Ax.MOB_DROPS, BOOKS, COLORED, WOOD, Ax.STONE, EARTH, BUILDING, MISC
   };

   private Ax(String var3) {
      this.id = var3;
   }

   public static Ax byId(int id) {
      Ax[] var1 = values();
      return idx >= 0 && idx < var1.length ? var1[idx] : MISC;
   }

   private static class_2680 blockState(class_1792 item) {
      class_2248 var1 = class_2248.method_9503(item);
      return var1 == class_2246.field_10124 ? null : var1.method_9564();
   }

   public String key() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.sorter.cat.">(this.id);
   }

   private static String path(class_1792 item) {
      return class_7923.field_41178.method_10221(item).method_12832().toLowerCase(Locale.ROOT);
   }

   public class_1799 icon() {
      return new class_1799(switch (this) {
         case STONE -> class_1802.field_20391;
         case WOOD -> class_1802.field_8583;
         case EARTH -> class_1802.field_8831;
         case ORES -> class_1802.field_8599;
         case INGOTS -> class_1802.field_8620;
         case TOOLS -> class_1802.field_8403;
         case COMBAT -> class_1802.field_8371;
         case FOOD -> class_1802.field_8229;
         case FARMING -> class_1802.field_8861;
         case PLANTS -> class_1802.field_8880;
         case MOB_DROPS -> class_1802.field_8606;
         case BREWING -> class_1802.field_8740;
         case REDSTONE -> class_1802.field_8725;
         case COLORED -> class_1802.field_19058;
         case BOOKS -> class_1802.field_8529;
         case BUILDING -> class_1802.field_20390;
         case MISC -> class_1802.field_8106;
      });
   }

   public boolean matches(class_1799 stack) {
      return this != BUILDING && this != MISC ? this.test(stack) : primary(stack) == this;
   }

   public static Ax primary(class_1799 stack) {
      for (Ax var4 : PRIORITY) {
         if (var4 == BUILDING || var4 == MISC) {
            break;
         }

         if (var4.test(stack)) {
            return var4;
         }
      }

      return stack.method_7909() instanceof class_1747 ? BUILDING : MISC;
   }

   public long bit() {
      return 1L << this.ordinal();
   }

   private boolean test(class_1799 stack) {
      class_1792 var2 = stack.method_7909();
      String var3 = path(var2);
      class_2680 var4 = blockState(var2);

      return switch (this) {
         case STONE -> !var3.contains("redstone")
            && !var3.contains("glowstone")
            && var2 instanceof class_1747
            && (
               var4 != null && (var4.method_26164(class_3481.field_25806) || var4.method_26164(class_3481.field_25807))
                  || stack.method_31573(class_3489.field_15531)
                  || stack.method_31573(class_3489.field_23802)
                  || stack.method_31573(class_3489.field_25808)
                  || var3.contains("stone")
                  || var3.contains("deepslate")
                  || var3.contains("andesite")
                  || var3.contains("diorite")
                  || var3.contains("granite")
                  || var3.contains("tuff")
                  || var3.contains("calcite")
                  || var3.contains("basalt")
                  || var3.contains("cobble")
                  || var3.contains("brick")
                  || var3.contains("prismarine")
                  || var3.contains("purpur")
                  || var3.contains("quartz")
                  || var3.contains("obsidian")
                  || var3.contains("netherrack")
            );
         case WOOD -> stack.method_31573(class_3489.field_15539)
            || stack.method_31573(class_3489.field_15537)
            || stack.method_31573(class_3489.field_15534)
            || stack.method_31573(class_3489.field_15557)
            || stack.method_31573(class_3489.field_17620)
            || stack.method_31573(class_3489.field_15552)
            || stack.method_31573(class_3489.field_15550)
            || stack.method_31573(class_3489.field_40858)
            || stack.method_31573(class_3489.field_15533)
            || stack.method_31573(class_3489.field_40108)
            || stack.method_31573(class_3489.field_15536)
            || var2 == class_1802.field_8600
            || var3.endsWith("_log")
            || var3.endsWith("_planks")
            || var3.endsWith("_wood")
            || var3.startsWith("stripped_")
            || var3.endsWith("_stem")
            || var3.endsWith("_hyphae");
         case EARTH -> stack.method_31573(class_3489.field_36269)
            || stack.method_31573(class_3489.field_15532)
            || var3.contains("dirt")
            || var3.contains("gravel")
            || var3.equals("clay")
            || var3.equals("clay_ball")
            || var3.contains("mud")
            || var3.startsWith("soul_")
            || var3.equals("snow_block")
            || var3.equals("snowball")
            || var3.equals("ice")
            || var3.equals("packed_ice")
            || var3.equals("blue_ice")
            || var3.contains("sand") && !var3.contains("sandstone");
         case ORES -> var3.endsWith("_ore")
            || var3.startsWith("raw_")
            || var2 == class_1802.field_22019
            || var4 != null
               && (
                  var4.method_26164(class_3481.field_29193)
                     || var4.method_26164(class_3481.field_28988)
                     || var4.method_26164(class_3481.field_23062)
                     || var4.method_26164(class_3481.field_28989)
                     || var4.method_26164(class_3481.field_28990)
                     || var4.method_26164(class_3481.field_28991)
                     || var4.method_26164(class_3481.field_29195)
                     || var4.method_26164(class_3481.field_29194)
               );
         case INGOTS -> var3.endsWith("_ingot")
            || var3.endsWith("_nugget")
            || var3.endsWith("_gem")
            || stack.method_31573(class_3489.field_41891)
            || stack.method_31573(class_3489.field_17487)
            || var2 == class_1802.field_22021
            || var2 == class_1802.field_8477
            || var2 == class_1802.field_8687
            || var3.equals("iron_block")
            || var3.equals("gold_block")
            || var3.equals("diamond_block")
            || var3.equals("emerald_block")
            || var3.equals("copper_block")
            || var3.equals("netherite_block")
            || var3.equals("lapis_block")
            || var3.equals("coal_block")
            || var3.equals("amethyst_block");
         case TOOLS -> var2 instanceof class_1766
            || var2 instanceof class_1820
            || var2 instanceof class_1786
            || var2 instanceof class_1787
            || var2 instanceof class_1755
            || var2 instanceof class_8162
            || var2 == class_1802.field_8557
            || var2 == class_1802.field_8251
            || var2 == class_1802.field_38747
            || var2 == class_1802.field_27070
            || var2 == class_1802.field_8719
            || var2 == class_1802.field_8184
            || var2 == class_1802.field_23254;
         case COMBAT -> var2 instanceof class_1829
            || var2 instanceof class_1811
            || var2 instanceof class_1738
            || var2 instanceof class_1819
            || var2 instanceof class_1835
            || var2 instanceof class_1770
            || var2 instanceof class_4059
            || stack.method_31573(class_3489.field_18317);
         case FOOD -> var2.method_19264() != null;
         case FARMING -> FARMING_ITEMS.contains(var2) || var3.endsWith("_seeds");
         case PLANTS -> stack.method_31573(class_3489.field_15528)
            || stack.method_31573(class_3489.field_20344)
            || stack.method_31573(class_3489.field_15558)
            || var3.endsWith("_mushroom")
            || var3.endsWith("_fungus")
            || var3.endsWith("vine")
            || var3.endsWith("vines")
            || var3.contains("moss")
            || var3.equals("grass")
            || var3.endsWith("fern")
            || var3.contains("seagrass")
            || var3.equals("kelp")
            || var3.equals("lily_pad")
            || var3.equals("dead_bush")
            || var3.contains("azalea")
            || var3.endsWith("_roots")
            || var3.equals("hanging_roots")
            || var3.endsWith("_sapling");
         case MOB_DROPS -> MOB_DROP_ITEMS.contains(var2);
         case BREWING -> var2 instanceof class_1812 || BREWING_ITEMS.contains(var2);
         case REDSTONE -> REDSTONE_ITEMS.contains(var2)
            || var3.contains("redstone")
            || var3.contains("piston")
            || var3.endsWith("rail")
            || var3.contains("pressure_plate")
            || var3.endsWith("_button");
         case COLORED -> var2 instanceof class_1769
            || stack.method_31573(class_3489.field_15544)
            || stack.method_31573(class_3489.field_15542)
            || stack.method_31573(class_3489.field_36270)
            || stack.method_31573(class_3489.field_15556)
            || stack.method_31573(class_3489.field_16444)
            || stack.method_31573(class_3489.field_26989)
            || var3.contains("concrete")
            || var3.contains("stained_glass")
            || var3.endsWith("glazed_terracotta")
            || var3.endsWith("_shulker_box");
         case BOOKS -> stack.method_31573(class_3489.field_40109) || BOOK_ITEMS.contains(var2);
         case BUILDING, MISC -> false;
      };
   }
}
