package ru.bonfiemod.obf;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2196;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;

public final class BG {
   private static class_3222 player(class_2168 source) {
      return source.method_9228() instanceof class_3222 var1 ? var1 : null;
   }

   private static int go(class_2168 source, String spoken) {
      class_3222 var2 = player(source);
      if (var2 == null) {
         return 0;
      } else {
         GirlEntity var3 = nearestOwn(var2);
         if (var3 == null) {
            source.method_9226(() -> class_2561.method_43471("bonfie.home.debug.no_girl"), false);
            return 0;
         } else {
            BI var4 = BL.get(var2.method_5682()).layoutOf(var2);
            BM var5 = var4.findRoom(spoken, var3.method_24515());
            if (var5 == null) {
               source.method_9226(() -> class_2561.method_43471("bonfie.order.no_room"), false);
               return 0;
            } else {
               boolean var6 = var3.orderToRoom(var5);
               source.method_9226(() -> class_2561.method_43469(var6 ? "bonfie.order.going" : "bonfie.order.too_far", new Object[]{var5.label()}), true);
               return var6 ? 1 : 0;
            }
         }
      }
   }

   private static void push(class_3222 player) {
      GirlEntity var1 = nearestOwn(player);
      if (var1 != null) {
         Ev.sendHomeLayout(player, var1.method_5628(), BL.get(player.method_5682()).layoutOf(player));
      }
   }

   private static GirlEntity nearestOwn(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         GirlEntity var9 = null;
         double var3 = Double.MAX_VALUE;

         for (GirlEntity var6 : var1.method_8390(GirlEntity.class, player.method_5829().method_1014(64.0), g -> g.method_5805() && g.method_6171(player))) {
            double var7 = var6.method_5858(player);
            if (var7 < var3) {
               var3 = var7;
               var9 = var6;
            }
         }

         return var9;
      } else {
         return null;
      }
   }

   private static int rooms(class_2168 source) {
      class_3222 var1 = player(source);
      if (var1 == null) {
         return 0;
      } else {
         BI var2 = BL.get(source.method_9211()).layoutOf(var1);
         if (!var2.isSet()) {
            source.method_9226(() -> class_2561.method_43471("bonfie.home.debug.none"), false);
            return 0;
         } else {
            source.method_9226(() -> class_2561.method_43469("bonfie.home.debug.head", new Object[]{var2.rooms().size(), var2.floors().size()}), false);
            if (!var2.scanSummary().isEmpty()) {
               source.method_9226(() -> class_2561.method_43470(var2.scanSummary()), false);
            }

            for (BM var4 : var2.rooms()) {
               source.method_9226(
                  () -> class_2561.method_43469(
                     "bonfie.home.debug.room",
                     new Object[]{
                        var4.id(),
                        var4.label(),
                        var4.status().displayName(),
                        var4.floor(),
                        var4.center().method_10263(),
                        var4.center().method_10264(),
                        var4.center().method_10260(),
                        var4.area()
                     }
                  ),
                  false
               );
            }

            return var2.rooms().size();
         }
      }
   }

   private static int scan(class_2168 source) {
      class_3222 var1 = player(source);
      if (var1 == null) {
         return 0;
      } else {
         GirlEntity var2 = nearestOwn(var1);
         if (var2 == null) {
            source.method_9226(() -> class_2561.method_43471("bonfie.home.debug.no_girl"), false);
            return 0;
         } else {
            BF.confirmSelection(var1, var2, var1.method_6047());
            return 1;
         }
      }
   }

   private BG() {
   }

   private static int clear(class_2168 source) {
      class_3222 var1 = player(source);
      if (var1 == null) {
         return 0;
      } else {
         BF.reset(var1);
         source.method_9226(() -> class_2561.method_43471("bonfie.home.debug.cleared"), true);
         push(var1);
         return 1;
      }
   }

   private static int auto(class_2168 source) {
      class_3222 var1 = player(source);
      if (var1 == null) {
         return 0;
      } else {
         int var2 = BF.autoAssign(var1);
         source.method_9226(() -> class_2561.method_43469("bonfie.home.debug.auto", new Object[]{var2}), true);
         push(var1);
         return var2;
      }
   }

   public static void register() {
      CommandRegistrationCallback.EVENT
         .register(
            (CommandRegistrationCallback)(dispatcher, registry, environment) -> dispatcher.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("bonfie_home").requires(source -> source.method_9259(2)))
                  .then(
                     ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("debug")
                                    .then(class_2170.method_9247("scan").executes(context -> scan((class_2168)context.getSource()))))
                                 .then(class_2170.method_9247("rooms").executes(context -> rooms((class_2168)context.getSource()))))
                              .then(class_2170.method_9247("clear").executes(context -> clear((class_2168)context.getSource()))))
                           .then(class_2170.method_9247("auto").executes(context -> auto((class_2168)context.getSource()))))
                        .then(
                           class_2170.method_9247("go")
                              .then(
                                 class_2170.method_9244("room", class_2196.method_9340())
                                    .executes(context -> go((class_2168)context.getSource(), class_2196.method_9339(context, "room").getString()))
                              )
                        )
                  )
            )
         );
   }
}
