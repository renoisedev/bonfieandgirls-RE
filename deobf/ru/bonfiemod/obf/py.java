package ru.bonfiemod.obf;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.slf4j.LoggerFactory;

public final class py {
   private static Path pending;
   public static final String MARKER_KEY = "fullscreen_3_3_applied";
   private static boolean applied;
   public static final String MARKER_NAME = "bonfie_startup_defaults.json";

   public static void prepare(Path gameDirectory, Runnable setFullscreen) {
      Path var2 = markerPath(gameDirectory);
      if (shouldApply(var2)) {
         setFullscreen.run();
         applied = true;
         pending = var2;
      }
   }

   static boolean shouldApply(Path marker) {
      if (!Files.exists(marker)) {
         return true;
      } else {
         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(marker, StandardCharsets.UTF_8)).getAsJsonObject();
            return var1.has("fullscreen_3_3_applied")
               && var1.get("fullscreen_3_3_applied").isJsonPrimitive()
               && var1.get("fullscreen_3_3_applied").getAsJsonPrimitive().isBoolean()
               && !var1.get("fullscreen_3_3_applied").getAsBoolean();
         } catch (RuntimeException | IOException var2) {
            LoggerFactory.getLogger("bonfie/startup").warn("Не удалось прочитать отметку полноэкранного default; выбор игрока сохранён", var2);
            return false;
         }
      }
   }

   public static void windowCreated(Runnable writeOptions) {
      Path var1 = pending;
      if (var1 != null) {
         pending = null;
         writeOptions.run();
         Path var2 = null;

         try {
            Files.createDirectories(var1.getParent());
            var2 = Files.createTempFile(var1.getParent(), "bonfie_startup_", ".tmp");
            JsonObject var3 = new JsonObject();
            var3.addProperty("fullscreen_3_3_applied", true);
            Files.writeString(var2, var3 + "", StandardCharsets.UTF_8);

            try {
               Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var14) {
               Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException var15) {
            LoggerFactory.getLogger("bonfie/startup").warn("Не удалось сохранить одноразовый fullscreen default", var15);
         } finally {
            if (var2 != null) {
               try {
                  Files.deleteIfExists(var2);
               } catch (IOException var13) {
               }
            }
         }
      }
   }

   public static Path markerPath(Path gameDirectory) {
      return gameDirectory.resolve("config").resolve("bonfie_startup_defaults.json");
   }

   private py() {
   }

   public static boolean wasAppliedThisLaunch() {
      return applied;
   }
}
