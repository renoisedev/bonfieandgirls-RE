package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents.Load;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2498;
import net.minecraft.class_2960;
import net.minecraft.class_3619;
import net.minecraft.class_3620;
import net.minecraft.class_7923;

public final class HS {
   public static final class_2248 GEYSER = (class_2248)class_2378.method_10230(
      class_7923.field_41175,
      new class_2960("bonfie", "virtual_geyser"),
      new IE(
         FabricBlockSettings.create()
            .mapColor(class_3620.field_15979)
            .strength(2.5F, 6.0F)
            .requiresTool()
            .sounds(class_2498.field_27203)
            .dropsNothing()
            .luminance(state -> state.method_11654(IE.PHASE) > 0 ? 6 : 2)
      )
   );
   public static final class_2248 TERMINAL = (class_2248)class_2378.method_10230(
      class_7923.field_41175,
      new class_2960("bonfie", "virtual_terminal"),
      new IH(
         FabricBlockSettings.create()
            .mapColor(class_3620.field_16023)
            .strength(-1.0F, 3600000.0F)
            .luminance(state -> 7)
            .sounds(class_2498.field_11544)
            .dropsNothing()
            .nonOpaque()
            .pistonBehavior(class_3619.field_15972)
      )
   );
   public static final class_2248 PORTAL = (class_2248)class_2378.method_10230(
      class_7923.field_41175,
      new class_2960("bonfie", "virtual_portal"),
      new IG(
         FabricBlockSettings.create()
            .mapColor(class_3620.field_16030)
            .noCollision()
            .strength(-1.0F, 3600000.0F)
            .luminance(state -> 11)
            .sounds(class_2498.field_27197)
            .dropsNothing()
            .nonOpaque()
            .pistonBehavior(class_3619.field_15972)
      )
   );

   private HS() {
   }

   public static void init() {
      class_2378.method_10230(class_7923.field_41157, new class_2960("bonfie", "virtual"), Ju.CODEC);
      ServerWorldEvents.LOAD.register((Load)(server, world) -> {
         if (world.method_27983() == class_1937.field_25179) {
            Ir.get(server);
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         IB.reset();
         Ix.reset();
      });
      HZ.register();
      HV.register();
      Ii.register();
      If.register();
      Ih.register();
      HR.register();
      HW.register();
      KI.register();
      Kj.register();
      Ku.register();
      ID.register();
      It.register();
      HQ.register();
      Im.register();
      Iu.register();
   }
}
