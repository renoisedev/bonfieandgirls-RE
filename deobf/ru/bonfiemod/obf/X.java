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

public final class X {
   private static final int FLUSH_TICKS = 600;
   private static final AtomicLong inputTokens = new AtomicLong();
   private static final AtomicLong requests = new AtomicLong();
   private static final String FILE_NAME = "bonfie_ai_spend.json";
   private static volatile boolean dirty;
   private static volatile boolean incomplete;
   private static final AtomicLong costMicros = new AtomicLong();
   private static final long MICROS = 1000000L;
   private static final AtomicLong outputTokens = new AtomicLong();

   public static long countedRequests() {
      return requests.get();
   }

   public static void flush() {
      if (dirty) {
         dirty = false;
         save();
      }
   }

   private static long microsOf(W usage) {
      u var1 = u.get();
      return microsFor(usage, var1.getPriceInputPerMillion(), var1.getPriceOutputPerMillion());
   }

   public static double dollars() {
      long var0 = micros();
      return var0 < 0L ? -1.0 : var0 / 1000000.0;
   }

   private X() {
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
      Path var0 = path();
      if (Files.exists(var0)) {
         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.has("cost_micro_usd")) {
               costMicros.set(var1.get("cost_micro_usd").getAsLong());
            }

            if (var1.has("input_tokens")) {
               inputTokens.set(var1.get("input_tokens").getAsLong());
            }

            if (var1.has("output_tokens")) {
               outputTokens.set(var1.get("output_tokens").getAsLong());
            }

            if (var1.has("requests")) {
               requests.set(var1.get("requests").getAsLong());
            }

            if (var1.has("incomplete")) {
               incomplete = var1.get("incomplete").getAsBoolean();
            }
         } catch (Exception var2) {
            System.err.println("" + var0 + var2);
         }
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

   private static void save() {
      JsonObject var0 = new JsonObject();
      var0.addProperty(
         "_comment",
         "Расход на свободный диалог. Файл можно удалить — это и есть «обнулить счётчик». Стоимость хранится в МИКРОдолларах целым числом: слагаемые крошечные, и double накопил бы ошибку округления."
      );
      var0.addProperty("cost_micro_usd", costMicros.get());
      var0.addProperty("input_tokens", inputTokens.get());
      var0.addProperty("output_tokens", outputTokens.get());
      var0.addProperty("requests", requests.get());
      var0.addProperty("incomplete", incomplete);

      try {
         Path var1 = path();
         Files.createDirectories(var1.getParent());
         Files.writeString(var1, new GsonBuilder().setPrettyPrinting().create().toJson(var0), StandardCharsets.UTF_8);
      } catch (IOException var2) {
         System.err.println(var2 + "");
      }
   }

   private static Path path() {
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
