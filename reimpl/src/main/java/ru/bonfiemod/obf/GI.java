package ru.bonfiemod.obf;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.class_1297;
import ru.bonfiemod.obf.GH;
import ru.bonfiemod.obf.GK;
import ru.bonfiemod.obf.GirlEntity;

public final class GI {
   GI() {
   }

   static int run(class_2168 class_21682, int n) {
        class_3222 class_32222 = class_21682.method_44023();
        if (class_32222 == null) {
            class_21682.method_9213((class_2561)class_2561.method_43470((String)"only a player can watch a prelude"));
            return 0;
        }
        GirlEntity girlEntity2 = null;
        double d = 64.0;
        for (GirlEntity girlEntity3 : class_32222.method_37908().method_8390(GirlEntity.class, class_32222.method_5829().method_1014(8.0), girlEntity -> girlEntity.sceneGirlId() >= 0)) {
            double d2 = girlEntity3.method_5858((class_1297)class_32222);
            if (!(d2 < d)) continue;
            d = d2;
            girlEntity2 = girlEntity3;
        }
        if (girlEntity2 == null) {
            class_21682.method_9213((class_2561)class_2561.method_43470((String)"no girl with hot scenes within 8 blocks"));
            return 0;
        }
        if (GH.find(girlEntity2.sceneGirlId(), n) == null) {
            class_21682.method_9213((class_2561)class_2561.method_43470((String)((Object)("no prelude for scene " + ((int)n)))));
            return 0;
        }
        boolean bl = GK.offer(girlEntity2, class_32222, n, true);
        if (!bl) {
            class_21682.method_9213((class_2561)class_2561.method_43470((String)((Object)("prelude refused: canBeginScene=" + ((boolean)girlEntity2.canBeginScene(n)) + " (locked scene, busy girl or no room to stand)"))));
            return 0;
        }
        class_21682.method_9226(() -> class_2561.method_43470((String)((Object)("prelude " + ((int)n) + " started"))), false);
        return 1;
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
