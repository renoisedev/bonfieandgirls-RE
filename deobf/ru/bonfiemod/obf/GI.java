package ru.bonfiemod.obf;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public final class GI {
   private GI() {
   }

   private static int run(class_2168 source, int scene) {
      class_3222 var2 = source.method_44023();
      if (var2 == null) {
         source.method_9213(class_2561.method_43470("only a player can watch a prelude"));
         return 0;
      } else {
         GirlEntity var3 = null;
         double var4 = 64.0;

         for (GirlEntity var7 : var2.method_37908().method_8390(GirlEntity.class, var2.method_5829().method_1014(8.0), g -> g.sceneGirlId() >= 0)) {
            double var8 = var7.method_5858(var2);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }

         if (var3 == null) {
            source.method_9213(class_2561.method_43470("no girl with hot scenes within 8 blocks"));
            return 0;
         } else if (GH.find(var3.sceneGirlId(), scene) == null) {
            source.method_9213(class_2561.method_43470(scene + ""));
            return 0;
         } else {
            boolean var10 = GK.offer(var3, var2, scene, true);
            if (!var10) {
               source.method_9213(class_2561.method_43470(var3.canBeginScene(scene) + ""));
               return 0;
            } else {
               source.method_9226(() -> class_2561.method_43470(scene + ""), false);
               return 1;
            }
         }
      }
   }

   public static void register() {
      CommandRegistrationCallback.EVENT
         .register(
            (CommandRegistrationCallback)(dispatcher, registry, environment) -> dispatcher.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("bonfie_prelude").requires(source -> source.method_9259(2)))
                  .then(
                     class_2170.method_9244("scene", IntegerArgumentType.integer(1, 3))
                        .executes(context -> run((class_2168)context.getSource(), IntegerArgumentType.getInteger(context, "scene")))
                  )
            )
         );
   }
}
