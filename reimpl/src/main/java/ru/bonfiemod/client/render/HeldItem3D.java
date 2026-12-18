package ru.bonfiemod.client.render;

import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;

import java.util.Map;
import net.minecraft.class_1087;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_811;
import ru.bonfiemod.obf.CF;
import ru.bonfiemod.obf.CH;

public final class HeldItem3D {
   static Map<class_1792, class_2960> models;

   HeldItem3D() {
   }

   public static class_2960[] modelIds() {
      return new class_2960[]{id("pizza_slice"), id("celestia_wine_glass"), id("celestia_wine_bottle")};
   }

   static class_2960 id(String item) {
      return new class_2960("bonfie", "item/" + item + "_in_hand");
   }

   static Map<class_1792, class_2960> table() {
      if (models == null) {
         models = Map.of(
            CF.PIZZA_SLICE, id("pizza_slice"), CH.CELESTIA_WINE_GLASS, id("celestia_wine_glass"), CH.CELESTIA_WINE_BOTTLE, id("celestia_wine_bottle")
         );
      }

      return models;
   }

   public static class_1087 swap(class_1799 stack, class_811 mode, class_1087 model) {
      if (mode != class_811.field_4317 && !stack.method_7960()) {
         class_2960 var3 = table().get(stack.method_7909());
         if (var3 == null) {
            return model;
         } else {
            class_310 var4 = class_310.method_1551();
            class_1087 var5 = ((FabricBakedModelManager)var4.method_1554()).getModel(var3);
            return var5 != null && var5 != var4.method_1554().method_4744() ? var5 : model;
         }
      } else {
         return model;
      }
   }
}
