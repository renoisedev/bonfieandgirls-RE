package ru.bonfiemod.client.render;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_5944;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4668.class_4683;
import net.minecraft.class_4668.class_5942;

public final class EyeSurface extends class_1921 {
   static class_5944 program;
   static final Map<class_2960, class_1921> LAYERS = new HashMap<>();

   EyeSurface() {
      super("bonfie_eye_surface", class_290.field_1580, class_5596.field_27382, 256, false, false, () -> {}, () -> {});
   }

   public static void register() {
      CoreShaderRegistrationCallback.EVENT
         .register(
            (CoreShaderRegistrationCallback)context -> context.register(
               new class_2960("bonfie", "eye_surface"), class_290.field_1580, shader -> program = shader
            )
         );
   }

   public static int light(int light, float strength) {
      return light & 16711935 | Math.round(class_3532.method_15363(strength / 2.0F, 0.0F, 1.0F) * 127.0F) << 8;
   }

   public static class_1921 layer(class_2960 texture) {
      return LAYERS.computeIfAbsent(
         texture,
         skin -> class_1921.method_24049(
            "bonfie_eye_surface",
            class_290.field_1580,
            class_5596.field_27382,
            256,
            false,
            false,
            class_4688.method_23598()
               .method_34578(new class_5942(() -> program))
               .method_34577(new class_4683(skin, false, false))
               .method_23615(field_21364)
               .method_23603(field_21345)
               .method_23608(field_21383)
               .method_23611(field_21385)
               .method_23617(true)
         )
      );
   }
}
