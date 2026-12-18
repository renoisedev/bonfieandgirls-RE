package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.BeforeRender;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2561;
import net.minecraft.class_339;
import net.minecraft.class_490;
import net.minecraft.class_7919;
import ru.bonfiemod.client.mixin.HandledScreenAccessor;

public final class cr {
   private static final int SIZE = 18;
   private static final int GAP = 3;

   private static void place(class_490 screen, class_339 button) {
      HandledScreenAccessor var2 = (HandledScreenAccessor)screen;
      button.method_46421(var2.bonfie$getX() + var2.bonfie$getBackgroundWidth() + 3);
      button.method_46419(var2.bonfie$getY() + 4);
   }

   private cr() {
   }

   private static class_339 build() {
      cq var0 = new cq(class_2561.method_43471("bonfie.accessories.title"), b -> ClientPlayNetworking.send(Ev.OPEN_ACCESSORIES, PacketByteBufs.create()));
      var0.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.accessories.tooltip")));
      return var0;
   }

   public static void init() {
      ScreenEvents.AFTER_INIT.register((AfterInit)(client, screen, width, height) -> {
         if (screen instanceof class_490 var4) {
            class_339 var5 = build();
            place(var4, var5);
            Screens.getButtons(screen).add(var5);
            ScreenEvents.beforeRender(screen).register((BeforeRender)(rendered, context, mouseX, mouseY, delta) -> place(var4, var5));
         }
      });
   }
}
