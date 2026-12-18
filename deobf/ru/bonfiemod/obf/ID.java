package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.class_1747;
import net.minecraft.class_1767;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2482;
import net.minecraft.class_2510;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4970.class_2251;

public final class ID {
   public static final List<IC> ALL = new ArrayList<>();

   private static class_2248 block(String name, class_2248 block) {
      class_2960 var2 = new class_2960("bonfie", name);
      class_2378.method_10230(class_7923.field_41175, var2, block);
      class_2378.method_10230(class_7923.field_41178, var2, new class_1747(block, new class_1793()));
      return block;
   }

   private ID() {
   }

   public static class_2248 wool(class_1767 color) {
      return color == class_1767.field_7952
         ? class_2246.field_10446
         : (class_2248)class_7923.field_41175
            .method_10223(
               new class_2960("minecraft", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wool">(color.method_7792()))
            );
   }

   static void register() {
      if (ALL.isEmpty()) {
         for (class_1767 var3 : class_1767.values()) {
            class_2248 var4 = (class_2248)class_7923.field_41175
               .method_10223(
                  new class_2960("minecraft", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wool">(var3.method_7792()))
               );
            class_2248 var5 = block(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wool_slab">(var3.method_7792()),
               new class_2482(class_2251.method_9630(var4))
            );
            class_2248 var6 = block(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_wool_stairs">(var3.method_7792()),
               new class_2510(var4.method_9564(), class_2251.method_9630(var4))
            );
            FlammableBlockRegistry.getDefaultInstance().add(var5, 30, 60);
            FlammableBlockRegistry.getDefaultInstance().add(var6, 30, 60);
            ALL.add(new IC(var3, var5, var6));
         }
      }
   }

   public static IC of(class_1767 color) {
      return ALL.get(color.ordinal());
   }
}
