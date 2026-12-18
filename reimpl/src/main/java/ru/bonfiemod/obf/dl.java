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
import com.google.gson.JsonElement;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import ru.bonfiemod.obf.dk;

public final class dl {
   static int modelDistance = 64;
   static final EnumSet<dk> enabled = EnumSet.allOf(dk.class);
   static boolean dirty;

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
        if (!dirty) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        for (dk dk2 : dk.values()) {
            jsonObject.addProperty(dk2.id(), Boolean.valueOf(dl.enabled(dk2)));
        }
        jsonObject.addProperty("model_distance", (Number)modelDistance);
        try {
            Files.createDirectories(dl.path().getParent(), new FileAttribute[0]);
            Files.writeString(dl.path(), (CharSequence)new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject), StandardCharsets.UTF_8, new OpenOption[0]);
            dirty = false;
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось сохранить настройки производительности: " + ((Exception)exception))));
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

   dl() {
   }

   static void load() {
        if (!Files.exists(dl.path(), new LinkOption[0])) {
            return;
        }
        try {
            JsonObject jsonObject = JsonParser.parseString((String)Files.readString(dl.path(), StandardCharsets.UTF_8)).getAsJsonObject();
            for (dk dk2 : dk.values()) {
                if (!jsonObject.has(dk2.id()) || jsonObject.get(dk2.id()).getAsBoolean()) continue;
                enabled.remove((Object)dk2);
            }
            if (jsonObject.has("model_distance")) {
                modelDistance = Math.max(12, Math.min(128, jsonObject.get("model_distance").getAsInt()));
            }
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось прочитать настройки производительности: " + ((Exception)exception))));
        }
    }

   static Path path() {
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
