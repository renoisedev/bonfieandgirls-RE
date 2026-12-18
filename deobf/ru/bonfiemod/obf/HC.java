package ru.bonfiemod.obf;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2186;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public final class HC {
   public static void register() {
      CommandRegistrationCallback.EVENT
         .register(
            (CommandRegistrationCallback)(dispatcher, registry, environment) -> dispatcher.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("bonfie_fame").requires(source -> source.method_9259(2)))
                  .then(
                     class_2170.method_9244("target", class_2186.method_9305())
                        .then(class_2170.method_9244("value", BoolArgumentType.bool()).executes(context -> {
                           class_3222 var1 = class_2186.method_9315(context, "target");
                           boolean var2 = BoolArgumentType.getBool(context, "value");
                           return apply((class_2168)context.getSource(), var1, var2);
                        }))
                  )
            )
         );
   }

   private static int apply(class_2168 source, class_3222 target, boolean value) {
      HN.get(source.method_9211()).setWorldFame(target.method_5667(), value);
      if (!value) {
         target.method_6016(sS.WORLD_FAME);
      }

      String var3 = value ? "bonfie.survival.fame.on" : "bonfie.survival.fame.off";
      source.method_9226(() -> class_2561.method_43469(var3, new Object[]{target.method_5476()}), true);
      return 1;
   }

   private HC() {
   }
}
