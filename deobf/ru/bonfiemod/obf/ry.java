package ru.bonfiemod.obf;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public final class ry {
   private ry() {
   }

   public static void register() {
      CommandRegistrationCallback.EVENT
         .register(
            (CommandRegistrationCallback)(dispatcher, registry, environment) -> dispatcher.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("bonfie_concert").requires(source -> source.method_9259(2)))
                  .executes(context -> run((class_2168)context.getSource()))
            )
         );
   }

   private static int run(class_2168 source) {
      class_3222 var1 = source.method_44023();
      if (var1 == null) {
         source.method_9213(class_2561.method_43470("only a player can watch a concert"));
         return 0;
      } else {
         GirlEntity var2 = null;
         double var3 = 900.0;

         for (GirlEntity var6 : var1.method_37908()
            .method_8390(GirlEntity.class, var1.method_5829().method_1014(30.0), g -> g.method_6171(var1) && rC.role(g) >= 0)) {
            double var7 = var6.method_5858(var1);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6;
            }
         }

         if (var2 == null) {
            source.method_9213(class_2561.method_43470("none of the four (owned) within 30 blocks"));
            return 0;
         } else {
            rC.start(var1, var2);
            boolean var9 = rC.busy(var1);
            source.method_9226(() -> class_2561.method_43470(var9 ? "concert started" : "concert refused (see her line in chat)"), false);
            return var9 ? 1 : 0;
         }
      }
   }
}
