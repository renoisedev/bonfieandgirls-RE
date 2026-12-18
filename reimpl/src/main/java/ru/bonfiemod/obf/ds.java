package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import ru.bonfiemod.client.render.RomanticPreviews;

class ds implements SimpleSynchronousResourceReloadListener {
   public class_2960 getFabricId() {
      return new class_2960("bonfie", "romantic_previews");
   }

   public void method_14491(class_3300 manager) {
      if (RenderSystem.isOnRenderThread()) {
         RomanticPreviews.clear();
      } else {
         RenderSystem.recordRenderCall(RomanticPreviews::clear);
      }
   }
}
