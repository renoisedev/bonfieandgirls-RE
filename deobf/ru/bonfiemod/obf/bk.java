package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2465;
import net.minecraft.class_2498;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_4970.class_2251;
import ru.bonfiemod.world.BodyFactory;

public final class bk {
   private static final bj[] SPECS = new bj[]{
      spec("gear_large", bi.CUBE, 0),
      spec("gear_small", bi.CUBE, 0),
      spec("gearbox", bi.CUBE, 4),
      spec("pipe_steel", bi.PILLAR, 0),
      spec("pipe_brass", bi.PILLAR, 0),
      spec("pipe_coolant", bi.PILLAR, 5),
      spec("pipe_steam", bi.STEAM_PILLAR, 0),
      spec("pipe_exhaust", bi.SMOKE_PILLAR, 0),
      spec("pipe_energy", bi.PILLAR, 10),
      spec("pipe_glass", bi.GLASS_PILLAR, 6),
      spec("steam_vent", bi.VENT, 0),
      spec("steam_grate", bi.STEAM, 0),
      spec("exhaust_stack", bi.SMOKE_PILLAR, 0),
      spec("spark_node_cyan", bi.SPARK, 12),
      spec("spark_node_amber", bi.SPARK, 12),
      spec("spark_node_violet", bi.SPARK, 12),
      spec("spark_node_white", bi.SPARK, 12),
      spec("cable_red", bi.CABLE, 0),
      spec("cable_orange", bi.CABLE, 0),
      spec("cable_yellow", bi.CABLE, 0),
      spec("cable_green", bi.CABLE, 0),
      spec("cable_cyan", bi.CABLE, 0),
      spec("cable_blue", bi.CABLE, 0),
      spec("cable_violet", bi.CABLE, 0),
      spec("cable_white", bi.CABLE, 0),
      spec("cable_live_red", bi.CABLE, 9),
      spec("cable_live_blue", bi.CABLE, 9),
      spec("cable_live_cyan", bi.CABLE, 9),
      spec("cable_live_amber", bi.CABLE, 9),
      spec("factory_floor", bi.CUBE, 0),
      spec("factory_hazard", bi.CUBE, 0),
      spec("factory_grate", bi.CUBE, 0),
      spec("factory_diamond", bi.CUBE, 0),
      spec("factory_warn", bi.CUBE, 0),
      spec("factory_light", bi.CUBE, 15),
      spec("floor_hatch", bi.CUBE, 0),
      spec("floor_drain", bi.STEAM, 0),
      spec("factory_arrow", bi.MARKER, 0),
      spec("gpu_shroud", bi.CUBE, 0),
      spec("gpu_backplate", bi.CUBE, 0),
      spec("gpu_pcb", bi.CUBE, 0),
      spec("gpu_badge_rtx", bi.FACING, 6),
      spec("gpu_radiator", bi.CUBE, 0),
      spec("gpu_cooler", bi.COOLER, 6),
      spec("gpu_blower", bi.COOLER, 4),
      spec("gpu_cooler_ring", bi.CUBE, 0),
      spec("gpu_waterblock", bi.RESERVOIR, 7),
      spec("gpu_coldplate", bi.CUBE, 0),
      spec("gpu_power", bi.FACING, 4),
      spec("gpu_vram", bi.CUBE, 3),
      spec("gpu_io", bi.FACING, 2),
      spec("coolant_reservoir", bi.RESERVOIR, 6),
      spec("coolant_reservoir_hot", bi.RESERVOIR, 9),
      spec("coolant_glass", bi.RESERVOIR, 3),
      spec("reactor_casing", bi.CUBE, 0),
      spec("reactor_glass", bi.GLASS_CUBE, 11),
      spec("reactor_vent", bi.CUBE, 0),
      spec("reactor_rod", bi.PILLAR, 3),
      spec("reactor_conduit", bi.PILLAR, 8),
      spec("reactor_warning", bi.CUBE, 0),
      spec("heart_casing", bi.CUBE, 0),
      spec("heart_chamber", bi.RESERVOIR, 8),
      spec("heart_valve", bi.FACING, 4),
      spec("heart_aorta", bi.PILLAR, 0),
      spec("heart_ring", bi.CUBE, 4),
      spec("heart_vein", bi.PILLAR, 7),
      spec("factory_beam", bi.PILLAR, 0),
      spec("factory_girder", bi.CUBE, 0),
      spec("factory_piston", bi.FACING, 0),
      spec("factory_conveyor", bi.CONVEYOR, 0),
      spec("factory_drum", bi.CUBE, 0),
      spec("factory_rivet", bi.CUBE, 0),
      spec("factory_louver", bi.CUBE, 0),
      spec("factory_screen", bi.FACING, 9),
      spec("factory_lamp", bi.CUBE, 15),
      spec("belt_gold", bi.BELT, 0),
      spec("belt_emerald", bi.BELT, 0),
      spec("belt_diamond", bi.BELT, 4),
      spec("belt_coal", bi.BELT, 0),
      spec("spark_stream", bi.STREAM, 10),
      spec("rtx_r", bi.FACING, 8),
      spec("rtx_t", bi.FACING, 8),
      spec("rtx_x", bi.FACING, 8),
      spec("terminal_iron", bi.TERMINAL, 8),
      spec("terminal_gold", bi.TERMINAL, 8),
      spec("terminal_diamond", bi.TERMINAL, 8),
      spec("terminal_coal", bi.TERMINAL, 8),
      spec("terminal_crypto", bi.TERMINAL, 8),
      spec("hazard_lamp_red", bi.FACING, 12),
      spec("hazard_lamp_green", bi.FACING, 12),
      spec("cyber_bed", bi.BED, 4),
      spec("cyber_sofa", bi.REST, 0),
      spec("cyber_table", bi.REST, 0),
      spec("cyber_chair", bi.REST, 0),
      spec("cyber_shelf", bi.REST, 2),
      spec("cyber_rug", bi.REST, 0),
      spec("cyber_nightlamp", bi.REST, 12),
      spec("cyber_floor", bi.CYBER_FLOOR, 6),
      spec("wall_cable_red", bi.WALL_CABLE, 0),
      spec("wall_cable_orange", bi.WALL_CABLE, 0),
      spec("wall_cable_yellow", bi.WALL_CABLE, 0),
      spec("wall_cable_green", bi.WALL_CABLE, 0),
      spec("wall_cable_cyan", bi.WALL_CABLE, 0),
      spec("wall_cable_blue", bi.WALL_CABLE, 0),
      spec("wall_cable_violet", bi.WALL_CABLE, 0),
      spec("wall_cable_white", bi.WALL_CABLE, 0),
      spec("wall_cable_live_red", bi.WALL_CABLE, 9),
      spec("wall_cable_live_blue", bi.WALL_CABLE, 9),
      spec("wall_cable_live_cyan", bi.WALL_CABLE, 9),
      spec("wall_cable_live_amber", bi.WALL_CABLE, 9)
   };
   public static final List<class_2248> TRANSLUCENT;
   private static final List<class_2248> EMITTERS = new ArrayList<>();
   public static final List<class_2248> ALL;

   private static float[] fluid(String name) {
      return switch (name) {
         case "spark_node_amber", "cable_live_amber" -> new float[]{1.0F, 0.62F, 0.18F};
         case "spark_node_violet" -> new float[]{0.72F, 0.38F, 1.0F};
         case "spark_node_white" -> new float[]{0.92F, 0.96F, 1.0F};
         case "spark_node_cyan" -> new float[]{0.35F, 0.86F, 1.0F};
         case "coolant_reservoir_hot" -> new float[]{1.0F, 0.34F, 0.12F};
         case "heart_chamber" -> new float[]{0.95F, 0.16F, 0.22F};
         case "gpu_waterblock" -> new float[]{0.15F, 0.86F, 0.7F};
         case "pipe_glass" -> new float[]{0.3F, 0.8F, 0.95F};
         default -> new float[]{0.25F, 0.78F, 1.0F};
      };
   }

   private static BodyFactory terminal(String name) {
      return switch (name) {
         case "terminal_gold" -> BodyFactory.GOLD;
         case "terminal_diamond" -> BodyFactory.DIAMOND;
         case "terminal_coal" -> BodyFactory.COAL;
         case "terminal_crypto" -> BodyFactory.CRYPTO;
         default -> BodyFactory.IRON;
      };
   }

   private static class_2251 settings(bj spec) {
      class_2251 var1 = isGlass(spec.kind)
         ? class_2251.method_9630(class_2246.field_10033).method_9629(1.8F, 6.0F).method_9626(class_2498.field_11537).method_22488()
         : class_2251.method_9630(class_2246.field_10085).method_9626(sound(spec.name));
      if (spec.kind == bi.CABLE) {
         var1.method_22488().method_26236((state, world, pos) -> false).method_26243((state, world, pos) -> false).method_26245((state, world, pos) -> false);
      }

      if (spec.kind == bi.REST || spec.kind == bi.BED) {
         var1.method_22488();
      }

      if (spec.light > 0) {
         var1.method_9631(state -> spec.light);
      }

      return var1;
   }

   private static class_2498 sound(String name) {
      return !name.contains("brass") && !name.contains("coldplate") && !name.contains("aorta") ? class_2498.field_11533 : class_2498.field_27204;
   }

   private static class_2248 register(bj spec) {
      class_2960 var1 = new class_2960("bonfie", spec.name);
      class_2248 var2 = (class_2248)class_2378.method_10230(class_7923.field_41175, var1, create(spec));
      class_2378.method_10230(class_7923.field_41178, var1, new CB(var2, new class_1793()));
      if (var2 instanceof bf) {
         EMITTERS.add(var2);
      }

      return var2;
   }

   private bk() {
   }

   private static bC rest(String name) {
      return switch (name) {
         case "cyber_table" -> bC.TABLE;
         case "cyber_chair" -> bC.CHAIR;
         case "cyber_shelf" -> bC.SHELF;
         case "cyber_rug" -> bC.RUG;
         case "cyber_nightlamp" -> bC.LAMP;
         default -> bC.SOFA;
      };
   }

   private static bj spec(String name, bi kind, int light) {
      return new bj(name, kind, light);
   }

   private static class_2248 create(bj spec) {
      class_2251 var1 = settings(spec);
      float[] var2 = fluid(spec.name);

      return (class_2248)(switch (spec.kind) {
         case PILLAR, WALL_CABLE -> new class_2465(var1);
         case CABLE -> new aS(var1);
         case FACING, CONVEYOR, MARKER, BELT -> new be(var1);
         case TERMINAL -> new bl(var1, terminal(spec.name));
         case VENT -> new bG(var1);
         case STEAM -> new bK(var1, false);
         case SMOKE -> new bK(var1, true);
         case STEAM_PILLAR -> new bI(var1, false);
         case SMOKE_PILLAR -> new bJ(var1);
         case SPARK -> new bE(var1, var2[0], var2[1], var2[2]);
         case STREAM -> new bF(var1);
         case COOLER -> new aX(var1);
         case CYBER_FLOOR -> new bc(var1);
         case BED -> new aZ(partial(var1));
         case REST -> new bD(partial(var1), rest(spec.name));
         case RESERVOIR -> new bA(var1, var2[0], var2[1], var2[2]);
         case GLASS_PILLAR -> new bz(var1, var2[0], var2[1], var2[2]);
         case CUBE, GLASS_CUBE -> new class_2248(var1);
      });
   }

   public static void init() {
   }

   private static class_2251 partial(class_2251 settings) {
      return settings.method_22488()
         .method_26236((state, world, pos) -> false)
         .method_26243((state, world, pos) -> false)
         .method_26245((state, world, pos) -> false);
   }

   static {
      ArrayList var0 = new ArrayList();
      ArrayList var1 = new ArrayList();

      for (bj var5 : SPECS) {
         class_2248 var6 = register(var5);
         var0.add(var6);
         if (isGlass(var5.kind)) {
            var1.add(var6);
         }
      }

      ALL = List.copyOf(var0);
      TRANSLUCENT = List.copyOf(var1);
   }

   public static class_2248[] emitters() {
      return EMITTERS.toArray(class_2248[]::new);
   }

   private static boolean isGlass(bi kind) {
      return kind == bi.RESERVOIR || kind == bi.GLASS_CUBE || kind == bi.GLASS_PILLAR;
   }
}
