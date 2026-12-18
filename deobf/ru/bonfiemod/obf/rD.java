package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import ru.bonfiemod.config.ChatVerbosity;

public final class rD {
   private static final String FILE_NAME = "bonfie.json";
   private static rD instance;
   private int joinQuietSeconds;
   private ChatVerbosity chatVerbosity = ChatVerbosity.NORMAL;

   public static rD get() {
      if (instance == null) {
         load();
      }

      return instance;
   }

   public ChatVerbosity getChatVerbosity() {
      return this.chatVerbosity;
   }

   private static ChatVerbosity parseVerbosity(String raw) {
      if (raw == null) {
         return ChatVerbosity.NORMAL;
      } else {
         for (ChatVerbosity var4 : ChatVerbosity.values()) {
            if (var4.name().equalsIgnoreCase(raw.trim())) {
               return var4;
            }
         }

         return ChatVerbosity.NORMAL;
      }
   }

   private rD() {
      this.joinQuietSeconds = 15;
   }

   public void setChatVerbosity(ChatVerbosity value) {
      this.chatVerbosity = value == null ? ChatVerbosity.NORMAL : value;
   }

   public void save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("_comment", "Настройки мода Bonfie. chatVerbosity: silent | rare | normal | often | chatty");
      var1.addProperty("chatVerbosity", this.chatVerbosity.name().toLowerCase(Locale.ROOT));
      var1.addProperty("joinQuietSeconds", this.joinQuietSeconds);

      try {
         Path var2 = path();
         Files.createDirectories(var2.getParent());
         Files.writeString(var2, new GsonBuilder().setPrettyPrinting().create().toJson(var1), StandardCharsets.UTF_8);
      } catch (IOException var3) {
         System.err.println(var3 + "");
      }
   }

   public int getJoinQuietSeconds() {
      return this.joinQuietSeconds;
   }

   public static void load() {
      rD var0 = new rD();
      Path var1 = path();
      if (Files.exists(var1)) {
         try {
            String var2 = Files.readString(var1, StandardCharsets.UTF_8);
            JsonObject var3 = JsonParser.parseString(var2).getAsJsonObject();
            if (var3.has("chatVerbosity")) {
               var0.chatVerbosity = parseVerbosity(var3.get("chatVerbosity").getAsString());
            }

            if (var3.has("joinQuietSeconds")) {
               var0.joinQuietSeconds = Math.max(0, Math.min(300, var3.get("joinQuietSeconds").getAsInt()));
            }
         } catch (Exception var4) {
            System.err.println("" + var1 + var4);
            var0 = new rD();
         }
      }

      instance = var0;
      var0.save();
   }

   private static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie.json");
   }
}
