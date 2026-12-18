package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicLong;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopping;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.loader.api.FabricLoader;
import com.google.gson.JsonElement;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import ru.bonfiemod.obf.W;
import ru.bonfiemod.obf.u;

public final class X {
   static final int FLUSH_TICKS = 600;
   static final AtomicLong inputTokens = new AtomicLong();
   static final AtomicLong requests = new AtomicLong();
   static final String FILE_NAME = "bonfie_ai_spend.json";
   static volatile boolean dirty;
   static volatile boolean incomplete;
   static final AtomicLong costMicros = new AtomicLong();
   static final long MICROS = 1000000L;
   static final AtomicLong outputTokens = new AtomicLong();

   public static long countedRequests() {
      return requests.get();
   }

   public static void flush() {
      if (dirty) {
         dirty = false;
         save();
      }
   }

   static long microsOf(W usage) {
      u var1 = u.get();
      return microsFor(usage, var1.getPriceInputPerMillion(), var1.getPriceOutputPerMillion());
   }

   public static double dollars() {
      long var0 = micros();
      return var0 < 0L ? -1.0 : var0 / 1000000.0;
   }

   X() {
   }

   public static long inputTokens() {
      return inputTokens.get();
   }

   public static void register() {
      load();
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (server.method_3780() % 600 == 0) {
            flush();
         }
      });
      ServerLifecycleEvents.SERVER_STOPPING.register((ServerStopping)server -> flush());
   }

   public static void recordUnknownCost() {
      requests.incrementAndGet();
      incomplete = true;
      dirty = true;
   }

   public static boolean isIncomplete() {
      return incomplete;
   }

   public static void load() {
        Path path = X.path();
        if (!Files.exists(path, new LinkOption[0])) {
            return;
        }
        try {
            JsonObject jsonObject = JsonParser.parseString((String)Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject();
            if (jsonObject.has("cost_micro_usd")) {
                costMicros.set(jsonObject.get("cost_micro_usd").getAsLong());
            }
            if (jsonObject.has("input_tokens")) {
                inputTokens.set(jsonObject.get("input_tokens").getAsLong());
            }
            if (jsonObject.has("output_tokens")) {
                outputTokens.set(jsonObject.get("output_tokens").getAsLong());
            }
            if (jsonObject.has("requests")) {
                requests.set(jsonObject.get("requests").getAsLong());
            }
            if (jsonObject.has("incomplete")) {
                incomplete = jsonObject.get("incomplete").getAsBoolean();
            }
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось прочитать " + ((Path)path) + ": " + ((Exception)exception) + " — счётчик расхода начат заново.")));
        }
    }

   public static long micros() {
      long var0 = costMicros.get();
      return var0 == 0L && incomplete ? -1L : var0;
   }

   public static long microsFor(W usage, double priceIn, double priceOut) {
      if (usage.reportedCost() > 0.0) {
         return Math.round(usage.reportedCost() * 1000000.0);
      } else {
         return priceIn <= 0.0 && priceOut <= 0.0 ? -1L : Math.round(usage.inputTokens() * priceIn + usage.outputTokens() * priceOut);
      }
   }

   static void save() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("_comment", "\u0420\u0430\u0441\u0445\u043e\u0434 \u043d\u0430 \u0441\u0432\u043e\u0431\u043e\u0434\u043d\u044b\u0439 \u0434\u0438\u0430\u043b\u043e\u0433. \u0424\u0430\u0439\u043b \u043c\u043e\u0436\u043d\u043e \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u2014 \u044d\u0442\u043e \u0438 \u0435\u0441\u0442\u044c \u00ab\u043e\u0431\u043d\u0443\u043b\u0438\u0442\u044c \u0441\u0447\u0451\u0442\u0447\u0438\u043a\u00bb. \u0421\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c \u0445\u0440\u0430\u043d\u0438\u0442\u0441\u044f \u0432 \u041c\u0418\u041a\u0420\u041e\u0434\u043e\u043b\u043b\u0430\u0440\u0430\u0445 \u0446\u0435\u043b\u044b\u043c \u0447\u0438\u0441\u043b\u043e\u043c: \u0441\u043b\u0430\u0433\u0430\u0435\u043c\u044b\u0435 \u043a\u0440\u043e\u0448\u0435\u0447\u043d\u044b\u0435, \u0438 double \u043d\u0430\u043a\u043e\u043f\u0438\u043b \u0431\u044b \u043e\u0448\u0438\u0431\u043a\u0443 \u043e\u043a\u0440\u0443\u0433\u043b\u0435\u043d\u0438\u044f.");
        jsonObject.addProperty("cost_micro_usd", (Number)costMicros.get());
        jsonObject.addProperty("input_tokens", (Number)inputTokens.get());
        jsonObject.addProperty("output_tokens", (Number)outputTokens.get());
        jsonObject.addProperty("requests", (Number)requests.get());
        jsonObject.addProperty("incomplete", Boolean.valueOf(incomplete));
        try {
            Path path = X.path();
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Files.writeString(path, (CharSequence)new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject), StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException iOException) {
            System.err.println((String)((Object)("[Bonfie] Не удалось записать счётчик расхода: " + ((IOException)iOException))));
        }
    }

   static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_ai_spend.json");
   }

   public static long totalTokens() {
      return inputTokens.get() + outputTokens.get();
   }

   public static long outputTokens() {
      return outputTokens.get();
   }

   public static void record(W usage) {
      if (usage != null && !usage.isEmpty()) {
         requests.incrementAndGet();
         inputTokens.addAndGet(Math.max(0L, usage.inputTokens()));
         outputTokens.addAndGet(Math.max(0L, usage.outputTokens()));
         long var1 = microsOf(usage);
         if (var1 < 0L) {
            incomplete = true;
         } else {
            costMicros.addAndGet(var1);
         }

         dirty = true;
      }
   }
}
