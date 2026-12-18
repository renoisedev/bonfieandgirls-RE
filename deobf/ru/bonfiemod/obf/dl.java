package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import ru.bonfiemod.client.render.GirlPortrait;

public final class dl {
   private static int modelDistance = 64;
   private static final EnumSet<dk> enabled = EnumSet.allOf(dk.class);
   private static boolean dirty;

   public static void cycleDistance() {
      modelDistance = switch (modelDistance) {
         case 24 -> 48;
         case 48 -> 64;
         case 64 -> 96;
         case 96 -> 128;
         default -> 24;
      };
      dirty = true;
   }

   public static int modelDistance() {
      return modelDistance;
   }

   public static void preset(boolean full) {
      enabled.clear();
      if (full) {
         enabled.addAll(EnumSet.allOf(dk.class));
      } else {
         enabled.add(dk.FACE_DETAILS);
      }

      modelDistance = full ? 64 : 24;
      dirty = true;
   }

   static {
      load();
   }

   public static void flush() {
      if (dirty) {
         JsonObject var0 = new JsonObject();

         for (dk var4 : dk.values()) {
            var0.addProperty(var4.id(), enabled(var4));
         }

         var0.addProperty("model_distance", modelDistance);

         try {
            Files.createDirectories(path().getParent());
            Files.writeString(path(), new GsonBuilder().setPrettyPrinting().create().toJson(var0), StandardCharsets.UTF_8);
            dirty = false;
         } catch (Exception var5) {
            System.err.println(var5 + "");
         }
      }
   }

   public static boolean detail(class_1297 entity, dk feature) {
      if (!enabled(feature)) {
         return false;
      } else {
         class_1297 var2 = class_310.method_1551().method_1560();
         return var2 == null || GirlPortrait.active() || entity.method_5858(var2) <= (double)modelDistance * modelDistance;
      }
   }

   private dl() {
   }

   private static void load() {
      if (Files.exists(path())) {
         try {
            JsonObject var0 = JsonParser.parseString(Files.readString(path(), StandardCharsets.UTF_8)).getAsJsonObject();

            for (dk var4 : dk.values()) {
               if (var0.has(var4.id()) && !var0.get(var4.id()).getAsBoolean()) {
                  enabled.remove(var4);
               }
            }

            if (var0.has("model_distance")) {
               modelDistance = Math.max(12, Math.min(128, var0.get("model_distance").getAsInt()));
            }
         } catch (Exception var5) {
            System.err.println(var5 + "");
         }
      }
   }

   private static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_performance.json");
   }

   public static boolean enabled(dk feature) {
      return enabled.contains(feature);
   }

   public static void toggle(dk feature) {
      if (!enabled.remove(feature)) {
         enabled.add(feature);
      }

      dirty = true;
   }
}
