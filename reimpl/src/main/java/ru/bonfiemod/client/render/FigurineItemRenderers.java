package ru.bonfiemod.client.render;

import com.google.common.base.Suppliers;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.minecraft.class_1792;
import net.minecraft.class_756;
import net.minecraft.class_7923;
import ru.bonfiemod.obf.Cv;
import ru.bonfiemod.obf.Cx;

public final class FigurineItemRenderers {
   FigurineItemRenderers() {
   }

   public static void register() {
      for (class_1792 var1 : class_7923.field_41178) {
         if (var1 instanceof Cx) {
            register(var1, GirlFigurineRenderer::new);
         } else if (var1 instanceof Cv) {
            register(var1, GirlPlushRenderer::new);
         }
      }
   }

   static void register(class_1792 item, Supplier<class_756> factory) {
      com.google.common.base.Supplier<net.minecraft.class_756> var2 = Suppliers.memoize(factory::get);
      BuiltinItemRendererRegistry.INSTANCE
         .register(
            item, (stack, mode, matrices, consumers, light, overlay) -> ((class_756)var2.get()).method_3166(stack, mode, matrices, consumers, light, overlay)
         );
   }
}
