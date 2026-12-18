package ru.bonfiemod.client.render;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.loader.api.FabricLoader;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;

public final class DebugHide {
   private static final boolean DEV = FabricLoader.getInstance().isDevelopmentEnvironment();
   private static List<String> names = List.of();
   private static long readAt;
   private static long printedAt;
   private static final Set<String> RELEASED = new HashSet<>();
   private static int generation;
   private static final Map<BakedGeoModel, Integer> RESTORED = new WeakHashMap<>();
   private static long dumpedAt;
   private static final Set<String> DUMPED = new HashSet<>();

   private DebugHide() {
   }

   public static void apply(BakedGeoModel model) {
      if (DEV) {
         long var1 = System.currentTimeMillis();
         if (var1 - readAt > 1000L) {
            readAt = var1;
            Path var3 = FabricLoader.getInstance().getConfigDir().resolve("bonfie_hide_bones.txt");
            ArrayList var4 = new ArrayList();

            try {
               if (Files.exists(var3)) {
                  for (String var6 : Files.readAllLines(var3, StandardCharsets.UTF_8)) {
                     if (!var6.isBlank()) {
                        var4.add(var6.trim());
                     }
                  }
               }
            } catch (Exception var7) {
            }

            for (String var14 : names) {
               if (!var4.contains(var14) && !var14.startsWith("?") && !var14.startsWith("!")) {
                  RELEASED.add(var14);
               }
            }

            RELEASED.removeAll(var4);
            if (!var4.equals(names)) {
               generation++;
            }

            names = var4;
         }

         Integer var8 = RESTORED.get(model);
         if (var8 == null || var8 != generation) {
            RESTORED.put(model, generation);

            for (String var12 : RELEASED) {
               model.getBone(var12).ifPresent(b -> b.setHidden(false));
            }
         }

         for (String var13 : names) {
            if (var13.startsWith("?")) {
               if (var1 - printedAt > 1000L) {
                  model.getBone(var13.substring(1))
                     .ifPresent(
                        b -> System.out
                           .println(
                              String.format(
                                 "[DebugHide] %s rot=(%.1f, %.1f, %.1f) pos=(%.2f, %.2f, %.2f) scale=(%.2f, %.2f, %.2f)",
                                 b.getName(),
                                 Math.toDegrees(b.getRotX()),
                                 Math.toDegrees(b.getRotY()),
                                 Math.toDegrees(b.getRotZ()),
                                 b.getPosX(),
                                 b.getPosY(),
                                 b.getPosZ(),
                                 b.getScaleX(),
                                 b.getScaleY(),
                                 b.getScaleZ()
                              )
                           )
                     );
               }

               if (var1 - printedAt > 1000L) {
                  model.getBone(var13.substring(1))
                     .ifPresent(
                        b -> b.getCubes()
                           .forEach(
                              c -> System.out
                                 .println(
                                    String.format(
                                       "[DebugHide]    cube rot=(%.1f, %.1f, %.1f) pivot=(%.2f, %.2f, %.2f) size=(%.2f, %.2f, %.2f)",
                                       Math.toDegrees(c.rotation().field_1352),
                                       Math.toDegrees(c.rotation().field_1351),
                                       Math.toDegrees(c.rotation().field_1350),
                                       c.pivot().field_1352,
                                       c.pivot().field_1351,
                                       c.pivot().field_1350,
                                       c.size().field_1352,
                                       c.size().field_1351,
                                       c.size().field_1350
                                    )
                                 )
                           )
                     );
               }
            } else {
               model.getBone(var13).ifPresent(b -> b.setHidden(true));
            }
         }

         if (var1 - printedAt > 1000L) {
            printedAt = var1;
         }
      }
   }

   public static boolean dumping(String bone) {
      return DEV && bone != null && names.contains("!" + bone);
   }

   public static void dump(Matrix4f toModel, GeoCube cube, String bone, float texW, float texH) {
      long var5 = System.currentTimeMillis();
      if (var5 - dumpedAt > 2000L) {
         dumpedAt = var5;
         DUMPED.clear();
      }

      String var7 = bone + "#" + System.identityHashCode(cube);
      if (DUMPED.add(var7)) {
         StringBuilder var8 = new StringBuilder("[DebugDump] ").append(bone).append(" size=").append(cube.size());

         for (GeoQuad var12 : cube.quads()) {
            if (var12 != null) {
               var8.append(" | ").append(var12.direction());

               for (GeoVertex var16 : var12.vertices()) {
                  Vector4f var17 = toModel.transform(new Vector4f(var16.position().x(), var16.position().y(), var16.position().z(), 1.0F));
                  var8.append(
                     String.format(
                        " (%.2f,%.2f,%.2f|%.1f,%.1f)", var17.x() * 16.0F, var17.y() * 16.0F, var17.z() * 16.0F, var16.texU() * texW, var16.texV() * texH
                     )
                  );
               }
            }
         }

         System.out.println(var8);
      }
   }
}
