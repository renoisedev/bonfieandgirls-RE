package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Locale;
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
import software.bernie.geckolib.cache.object.GeoBone;

public final class qj extends class_1921 {
   static final Map<class_2960, class_1921> LAYERS = new HashMap<>();
   static class_5944 program;
   static boolean registered;

   qj() {
      super("bonfie_title_eye", class_290.field_1580, class_5596.field_27382, 256, false, false, () -> {}, () -> {});
   }

   static boolean isReady() {
      return program != null;
   }

   static int mode(GeoBone bone) {
      for (GeoBone var1 = bone; var1 != null; var1 = var1.getParent()) {
         String var2 = var1.getName().toLowerCase(Locale.ROOT);
         if (!var2.contains("brow")
            && !var2.contains("lid")
            && !var2.contains("veki")
            && !var2.contains("patch")
            && (var2.contains("pupil") || var2.contains("eye") || var2.contains("lens"))) {
            return 254;
         }
      }

      return !bone.getName().equals("Head") && !bone.getName().equals("poppi_head_white") ? 255 : 253;
   }

   public static void registerShaders() {
      if (!registered) {
         registered = true;
         CoreShaderRegistrationCallback.EVENT
            .register(
               (CoreShaderRegistrationCallback)context -> context.register(
                  new class_2960("bonfie", "title_eye"), class_290.field_1580, shader -> program = shader
               )
            );
      }
   }

   static float alpha(GeoBone bone) {
      return mode(bone) / 255.0F;
   }

   static class_1921 layer(class_2960 texture) {
      return LAYERS.computeIfAbsent(
         texture,
         skin -> class_1921.method_24049(
            "bonfie_title_eye",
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
