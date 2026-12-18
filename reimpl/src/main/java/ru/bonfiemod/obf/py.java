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
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;

public final class py {
   static Path pending;
   public static final String MARKER_KEY = "fullscreen_3_3_applied";
   static boolean applied;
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

   public static void windowCreated(Runnable runnable) {
        Path path = pending;
        if (path == null) {
            return;
        }
        pending = null;
        runnable.run();
        Path path2 = null;
        try {
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            path2 = Files.createTempFile(path.getParent(), "bonfie_startup_", ".tmp", new FileAttribute[0]);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(MARKER_KEY, Boolean.valueOf(true));
            Files.writeString(path2, (CharSequence)((Object)(((JsonObject)jsonObject) + "\n")), StandardCharsets.UTF_8, new OpenOption[0]);
            try {
                Files.move(path2, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                Files.move(path2, path, StandardCopyOption.REPLACE_EXISTING);
            }
            if (path2 == null) return;
        }
        catch (IOException iOException) {
            LoggerFactory.getLogger((String)"bonfie/startup").warn("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c \u043e\u0434\u043d\u043e\u0440\u0430\u0437\u043e\u0432\u044b\u0439 fullscreen default", (Throwable)iOException);
            return;
        }
        try {
            Files.deleteIfExists(path2);
            return;
        }
        catch (IOException iOException) {
            return;
        }
        finally {
            if (path2 != null) {
                try {
                    Files.deleteIfExists(path2);
                }
                catch (IOException iOException) {}
            }
        }
    }

   public static Path markerPath(Path gameDirectory) {
      return gameDirectory.resolve("config").resolve("bonfie_startup_defaults.json");
   }

   py() {
   }

   public static boolean wasAppliedThisLaunch() {
      return applied;
   }
}
