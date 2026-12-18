package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2591;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class bP {
   public static final class_2591<bM> FIREWORK_BUNDLE = (class_2591<bM>)class_2378.method_10230(
      class_7923.field_41181,
      new class_2960("bonfie", "firework_bundle"),
      FabricBlockEntityTypeBuilder.create(bM::new, new class_2248[]{bs.FIREWORK_BUNDLE}).build()
   );
   public static final class_2591<bL> FACTORY_EMITTER = (class_2591<bL>)class_2378.method_10230(
      class_7923.field_41181, new class_2960("bonfie", "factory_emitter"), FabricBlockEntityTypeBuilder.create(bL::new, bk.emitters()).build()
   );
   public static final class_2591<bN> GIRL_PLUSH = (class_2591<bN>)class_2378.method_10230(
      class_7923.field_41181, new class_2960("bonfie", "girl_plush"), FabricBlockEntityTypeBuilder.create(bN::new, bs.GIRL_PLUSHES).build()
   );
   public static final class_2591<bO> HOLOGRAM = (class_2591<bO>)class_2378.method_10230(
      class_7923.field_41181,
      new class_2960("bonfie", "girl_hologram"),
      FabricBlockEntityTypeBuilder.create(bO::new, new class_2248[]{bs.GIRL_HOLOGRAM}).build()
   );

   public static void init() {
   }

   private bP() {
   }
}
