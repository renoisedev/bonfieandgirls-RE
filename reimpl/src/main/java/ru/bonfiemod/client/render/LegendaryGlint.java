package ru.bonfiemod.client.render;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_5944;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4668.class_4683;
import net.minecraft.class_4668.class_5942;

public final class LegendaryGlint extends class_1921 {
   static class_5944 program;
   static final Map<class_2960, class_1921> LAYERS = new HashMap<>();

   LegendaryGlint() {
      super("bonfie_legendary_glint", class_290.field_1580, class_5596.field_27382, 256, false, false, () -> {}, () -> {});
   }

   public static void register() {
      CoreShaderRegistrationCallback.EVENT
         .register(
            (CoreShaderRegistrationCallback)context -> context.register(
               new class_2960("bonfie", "legendary_glint"), class_290.field_1580, shader -> program = shader
            )
         );
   }

   public static class_1921 layer(class_2960 skin) {
      return LAYERS.computeIfAbsent(
         skin,
         texture -> class_1921.method_24049(
            "bonfie_legendary_glint",
            class_290.field_1580,
            class_5596.field_27382,
            256,
            false,
            false,
            class_4688.method_23598()
               .method_34578(new class_5942(() -> program))
               .method_34577(new class_4683(texture, false, false))
               .method_23615(field_21366)
               .method_23604(field_21347)
               .method_23616(field_21350)
               .method_23603(field_21345)
               .method_23617(false)
         )
      );
   }
}
