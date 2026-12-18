package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_4184;
import net.minecraft.class_638;

public final class EN {
   public static void init() {
      for (EP var1 : EO.WATERS) {
         FluidRenderHandlerRegistry.INSTANCE
            .register(
               var1.still,
               var1.flowing,
               new SimpleFluidRenderHandler(
                  EO.id(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","block/","_still">(var1.name)),
                  EO.id(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","block/","_flow">(var1.name))
               )
            );
         BlockRenderLayerMap.INSTANCE.putFluids(class_1921.method_23583(), new class_3611[]{var1.still, var1.flowing});
      }

      FluidRenderHandlerRegistry.INSTANCE
         .register(EM.STILL, EM.FLOWING, new SimpleFluidRenderHandler(EO.id("block/mud_bath_still"), EO.id("block/mud_bath_flow")));
      BlockRenderLayerMap.INSTANCE.putFluids(class_1921.method_23583(), new class_3611[]{EM.STILL, EM.FLOWING});
      oc.register();
      nU.register();
   }

   private EN() {
   }

   public static boolean submergedInMud(class_4184 camera) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (var1 == null) {
         return false;
      } else {
         class_2338 var2 = class_2338.method_49638(camera.method_19326());
         class_3610 var3 = var1.method_8316(var2);
         return EM.isMud(var3.method_15772()) && camera.method_19326().field_1351 < var2.method_10264() + var3.method_15763(var1, var2);
      }
   }

   public static EP submergedFamily(class_4184 camera) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (var1 == null) {
         return null;
      } else {
         class_2338 var2 = class_2338.method_49638(camera.method_19326());
         class_3610 var3 = var1.method_8316(var2);
         return camera.method_19326().field_1351 < var2.method_10264() + var3.method_15763(var1, var2) ? EV.family(var3.method_15772()) : null;
      }
   }

   public static int underwaterColor(EP family) {
      if (!family.name.equals("rainbow_water")) {
         return family.waterColor;
      } else {
         class_638 var1 = class_310.method_1551().field_1687;
         float var2 = var1 == null ? 0.0F : ((float)(var1.method_8510() % 480L) + class_310.method_1551().method_1488()) / 480.0F;
         return class_3532.method_15369(var2, 0.35F, 0.78F);
      }
   }
}
