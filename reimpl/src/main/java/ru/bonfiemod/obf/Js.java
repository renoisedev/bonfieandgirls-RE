package ru.bonfiemod.obf;

import java.util.EnumMap;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_5607;
import net.minecraft.class_572;

public final class Js {
   static final class_2960 LAYER_1 = new class_2960("bonfie", "textures/models/armor/virtual_armor_1.png");
   static final class_2960 LAYER_2 = new class_2960("bonfie", "textures/models/armor/virtual_armor_2.png");

   Js() {
   }

   public static void init() {
      EnumMap<net.minecraft.class_1304, net.minecraft.class_572<net.minecraft.class_1309>> var0 = new EnumMap(class_1304.class);
      var0.put(class_1304.field_6169, model(Jq.helmet()));
      var0.put(class_1304.field_6174, model(Jq.chest()));
      var0.put(class_1304.field_6172, model(Jq.legs()));
      var0.put(class_1304.field_6166, model(Jq.boots()));
      ArmorRenderer.register((matrices, consumers, stack, entity, slot, light, context) -> {
         class_572 var8 = (class_572)var0.get(slot);
         if (var8 != null) {
            context.method_2818(var8);
            var8.method_2805(false);
            switch (slot) {
               case field_6169:
                  var8.field_3398.field_3665 = true;
                  break;
               case field_6174:
                  var8.field_3391.field_3665 = true;
                  var8.field_27433.field_3665 = true;
                  var8.field_3401.field_3665 = true;
                  break;
               case field_6172:
                  var8.field_3391.field_3665 = true;
                  var8.field_3397.field_3665 = true;
                  var8.field_3392.field_3665 = true;
                  break;
               case field_6166:
                  var8.field_3397.field_3665 = true;
                  var8.field_3392.field_3665 = true;
            }

            ArmorRenderer.renderPart(matrices, consumers, light, stack, var8, slot == class_1304.field_6172 ? LAYER_2 : LAYER_1);
         }
      }, new class_1935[]{Jo.VIRTUAL_HELMET, Jo.VIRTUAL_CHESTPLATE, Jo.VIRTUAL_LEGGINGS, Jo.VIRTUAL_BOOTS});
   }

   static class_572<class_1309> model(class_5607 data) {
      return new class_572(data.method_32109());
   }
}
