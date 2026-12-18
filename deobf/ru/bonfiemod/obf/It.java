package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1747;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2482;
import net.minecraft.class_2510;
import net.minecraft.class_2544;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4970.class_2251;

public final class It {
   public static final List<Is> ALL = new ArrayList<>();
   public static final String[] IDS = new String[]{"rose_stone", "amber_stone", "moon_stone", "malachite", "frost_stone", "dusk_stone"};

   private It() {
   }

   static void register() {
      if (ALL.isEmpty()) {
         for (String var3 : IDS) {
            int var4 = var3.equals("moon_stone") ? 4 : 0;
            class_2251 var5 = class_2251.method_9630(class_2246.field_10115).method_9631(s -> var4);
            class_2251 var6 = class_2251.method_9630(class_2246.field_10056).method_9631(s -> var4);
            ArrayList var7 = new ArrayList();
            class_2248 var8 = family(var7, var3, var3, var5);
            class_2248 var9 = family(
               var7,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","polished_">(var3),
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","polished_">(var3),
               var5
            );
            class_2248 var10 = family(
               var7,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_bricks">(var3),
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_brick">(var3),
               var6
            );
            ALL.add(new Is(var3, var8, var9, var10, List.copyOf(var7)));
         }
      }
   }

   private static class_2248 block(String name, class_2248 block) {
      class_2960 var2 = new class_2960("bonfie", name);
      class_2378.method_10230(class_7923.field_41175, var2, block);
      class_2378.method_10230(class_7923.field_41178, var2, new class_1747(block, new class_1793()));
      return block;
   }

   public static class_2248 byGeneratorIndex(int index) {
      int var1 = index - 6;
      return var1 >= 0 && var1 < ALL.size() ? ALL.get(var1).base() : null;
   }

   private static class_2248 family(List<class_2248> into, String name, String shape, class_2251 settings) {
      class_2248 var4 = block(name, new class_2248(settings));
      into.add(var4);
      into.add(
         block(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_stairs">(shape),
            new class_2510(var4.method_9564(), class_2251.method_9630(var4))
         )
      );
      into.add(
         block(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_slab">(shape), new class_2482(class_2251.method_9630(var4))
         )
      );
      into.add(
         block(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wall">(shape),
            new class_2544(class_2251.method_9630(var4).method_51369())
         )
      );
      return var4;
   }

   public static boolean isBase(class_2680 state) {
      for (Is var2 : ALL) {
         if (state.method_27852(var2.base())) {
            return true;
         }
      }

      return false;
   }
}
