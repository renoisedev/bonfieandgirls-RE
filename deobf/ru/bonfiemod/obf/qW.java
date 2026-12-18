package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1921;
import net.minecraft.class_1935;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_326;
import net.minecraft.class_3532;
import net.minecraft.class_4066;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;

public final class qW {
   private static final class_5819 RANDOM = class_5819.method_43047();
   private static final Map<String, qU> STATES = new HashMap<>();
   private static int lastColorKey;
   private static final int[][] SLIME_EGG = new int[][]{{5693130, 2528908}, {15490144, 10495024}, {11038436, 6698144}};

   public static Integer foliageColor() {
      HX var0 = here();
      if (var0 == null) {
         return null;
      } else {
         int var1 = Ic.GRASS[var0.settings.get(Ib.FOLIAGE)][1];
         return var0.settings.winter() ? Ic.mix(var1, 14477550, 0.5F) : var1;
      }
   }

   public static void sendAction(String girl, int entityId, byte action) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10814(girl);
      var3.writeInt(entityId);
      var3.writeByte(action);
      ClientPlayNetworking.send(HZ.ACTION, var3);
   }

   public static HX here() {
      class_638 var0 = class_310.method_1551().field_1687;
      return var0 == null ? null : HY.of(var0);
   }

   private static int count(float density) {
      int var1 = (int)density;
      if (RANDOM.method_43057() < density - var1) {
         var1++;
      }

      return var1;
   }

   public static void tick(class_310 client) {
      class_638 var1 = client.field_1687;
      HX var2 = var1 == null ? null : HY.of(var1);
      if (var2 != null && client.field_1724 != null) {
         int var3 = var2.settings.get(Ib.FOLIAGE) * 2 + (var2.settings.winter() ? 1 : 0);
         if (var3 != lastColorKey) {
            lastColorKey = var3;
            client.field_1769.method_3279();
         }

         if (!client.method_1493()) {
            qZ.tick(var1, var2);
            spawnMotes(client, var1, var2);
            qU var4 = STATES.get(In.girlOf(var1));
            if (var4 != null && var4.crater != null) {
               oi.tick(client, var1, var4.crater);
            }
         }
      } else {
         lastColorKey = 0;
      }
   }

   private static boolean open(class_638 world, double x, double y, double z) {
      class_2338 var7 = class_2338.method_49637(x, y, z);
      class_2680 var8 = world.method_8320(var7);
      return var8.method_26215() && world.method_8311(var7);
   }

   private static void spawnFalling(class_638 world, class_243 eye, float density, int kind, double speed) {
      for (int var6 = count(density); var6 > 0; var6--) {
         double var7 = eye.field_1352 + (RANDOM.method_43058() - 0.5) * 32.0;
         double var9 = eye.field_1350 + (RANDOM.method_43058() - 0.5) * 32.0;
         int var11 = world.method_8624(class_2903.field_13197, class_3532.method_15357(var7), class_3532.method_15357(var9));
         double var12 = Math.max(eye.field_1351 + 8.0 + RANDOM.method_43058() * 6.0, (double)(var11 + 2));
         if (!(var11 > eye.field_1351 + 1.0) || !(Math.abs(var7 - eye.field_1352) < 6.0) || !(Math.abs(var9 - eye.field_1350) < 6.0)) {
            oh.spawn(
               world,
               var7,
               var12,
               var9,
               (RANDOM.method_43058() - 0.5) * 0.02,
               -speed * (0.8 + RANDOM.method_43058() * 0.4),
               (RANDOM.method_43058() - 0.5) * 0.02,
               kind,
               true
            );
         }
      }
   }

   public static void sendSet(String girl, int entityId, Ib option, int value) {
      class_2540 var4 = PacketByteBufs.create();
      var4.method_10814(girl);
      var4.writeInt(entityId);
      var4.method_10804(option.ordinal());
      var4.method_10804(value);
      ClientPlayNetworking.send(HZ.SET, var4);
   }

   public static void register() {
      DimensionRenderingRegistry.registerDimensionEffects(new class_2960("bonfie", "virtual"), new qX());
      BlockRenderLayerMap.INSTANCE.putBlock(HS.PORTAL, class_1921.method_23583());
      BlockRenderLayerMap.INSTANCE.putBlock(HS.TERMINAL, class_1921.method_23581());
      oh.register();
      oi.register();
      EntityRendererRegistry.register(Im.TYPE, ra::new);
      ColorProviderRegistry.ITEM.register((class_326)(stack, tint) -> {
         class_2487 var2 = stack.method_7941("EntityTag");
         int var3 = var2 == null ? 0 : Math.max(0, Math.min(2, var2.method_10550("SlimeColor")));
         return SLIME_EGG[var3][tint == 0 ? 0 : 1];
      }, new class_1935[]{Im.EGG});
      qZ.register();
      ClientPlayNetworking.registerGlobalReceiver(HZ.STATE, (client, handler, buf, sender) -> {
         String var4 = buf.method_10800(32);
         byte var5 = buf.readByte();
         Ik var6 = Ik.read(buf);
         Iz var7 = Iz.byIndex(buf.method_10816());
         long var8 = buf.readLong();
         float[] var10 = buf.readBoolean() ? new float[]{buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat()} : null;
         client.execute(() -> {
            STATES.put(var4, new qU(var4, var5, var6, var7, var10));
            HY.put(var4, var6, var7, var8);
            if ((var5 & 1) != 0 && !(client.field_1755 instanceof qV)) {
               client.method_1507(new kz(-1, var4));
            } else if (client.field_1755 instanceof qV var8x && var4.equals(var8x.virtualGirl())) {
               var8x.rebuild();
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(HZ.LEFT, (client, handler, buf, sender) -> client.execute(() -> {
         if (client.field_1755 instanceof qV) {
            client.method_1507(null);
         }
      }));
   }

   public static void sendForce(String girl, int entityId, Iz weather) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10814(girl);
      var3.writeInt(entityId);
      var3.method_10804(weather.ordinal());
      ClientPlayNetworking.send(HZ.FORCE, var3);
   }

   private static void spawnMotes(class_310 client, class_638 world, HX s) {
      class_4066 var3 = (class_4066)client.field_1690.method_42475().method_41753();
      if (var3 != class_4066.field_18199) {
         float var4 = var3 == class_4066.field_18198 ? 0.5F : 1.0F;
         class_243 var5 = client.field_1773.method_19418().method_19326();
         boolean var6 = world.method_30274(1.0F) > 0.27F && world.method_30274(1.0F) < 0.73F;
         int var7 = s.settings.get(Ib.AIR);
         if (var7 != 0) {
            float var8 = new float[]{0.35F, 0.9F, 2.0F}[s.settings.get(Ib.AIR_DENSITY)] * var4;

            byte var9 = switch (var7) {
               case 1 -> 0;
               default -> 2;
               case 3 -> 1;
               case 4 -> 5;
               case 5 -> 4;
            };
            if (var9 == 4 && !var6) {
               var8 *= 0.2F;
            }

            spawnAround(world, var5, var8, var9, false);
         }

         if (!(s.blend(world.method_8510()) < 0.5F)) {
            switch (s.weather.motes) {
               case HEARTS_FALL:
                  spawnFalling(world, var5, 6.0F * var4, 0, 0.12);
                  break;
               case HEARTS_SOFT:
                  spawnAround(world, var5, 1.2F * var4, 0, false);
                  break;
               case GLINTS_FALL:
                  spawnFalling(world, var5, 2.5F * var4, 1, 0.18);
                  break;
               case PETALS:
                  spawnFalling(world, var5, 4.0F * var4, 5, 0.04);
                  break;
               case FIREFLIES:
                  spawnAround(world, var5, (var6 ? 3.0F : 0.8F) * var4, 4, false);
            }
         }
      }
   }

   public static boolean snowing() {
      HX var0 = here();
      return var0 != null && var0.snows();
   }

   public static qU state(String girl) {
      return STATES.get(girl);
   }

   private static void spawnAround(class_638 world, class_243 eye, float density, int kind, boolean falling) {
      for (int var5 = count(density); var5 > 0; var5--) {
         double var6 = eye.field_1352 + (RANDOM.method_43058() - 0.5) * 28.0;
         double var8 = eye.field_1351 - 2.0 + RANDOM.method_43058() * 9.0;
         double var10 = eye.field_1350 + (RANDOM.method_43058() - 0.5) * 28.0;
         if (open(world, var6, var8, var10)) {
            double var12 = kind != 3 && kind != 0 ? 0.0 : 0.008;
            oh.spawn(world, var6, var8, var10, (RANDOM.method_43058() - 0.5) * 0.02, var12, (RANDOM.method_43058() - 0.5) * 0.02, kind, falling);
         }
      }
   }

   public static void sendCycle(String girl, int entityId, Iz weather) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10814(girl);
      var3.writeInt(entityId);
      var3.method_10804(weather.ordinal());
      ClientPlayNetworking.send(HZ.CYCLE, var3);
   }

   private qW() {
   }

   public static boolean inside(String girl) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && girl.equals(In.girlOf(var1.field_1687));
   }

   public static Integer grassColor() {
      HX var0 = here();
      if (var0 == null) {
         return null;
      } else {
         int var1 = Ic.GRASS[var0.settings.get(Ib.FOLIAGE)][0];
         return var0.settings.winter() ? Ic.mix(var1, 14477550, 0.62F) : var1;
      }
   }
}
