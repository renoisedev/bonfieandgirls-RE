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
import com.google.gson.JsonElement;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;

public final class rD {
   static final String FILE_NAME = "bonfie.json";
   static rD instance;
   int joinQuietSeconds;
   ChatVerbosity chatVerbosity = ChatVerbosity.NORMAL;

   public static rD get() {
      if (instance == null) {
         load();
      }

      return instance;
   }

   public ChatVerbosity getChatVerbosity() {
      return this.chatVerbosity;
   }

   static ChatVerbosity parseVerbosity(String raw) {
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

   rD() {
      this.joinQuietSeconds = 15;
   }

   public void setChatVerbosity(ChatVerbosity value) {
      this.chatVerbosity = value == null ? ChatVerbosity.NORMAL : value;
   }

   public void save() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("_comment", "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u043c\u043e\u0434\u0430 Bonfie. chatVerbosity: silent | rare | normal | often | chatty");
        jsonObject.addProperty("chatVerbosity", this.chatVerbosity.name().toLowerCase(Locale.ROOT));
        jsonObject.addProperty("joinQuietSeconds", (Number)this.joinQuietSeconds);
        try {
            Path path = rD.path();
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Files.writeString(path, (CharSequence)new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject), StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException iOException) {
            System.err.println((String)((Object)("[Bonfie] Не удалось записать конфиг: " + ((IOException)iOException))));
        }
    }

   public int getJoinQuietSeconds() {
      return this.joinQuietSeconds;
   }

   public static void load() {
        rD rD2 = new rD();
        Path path = rD.path();
        if (Files.exists(path, new LinkOption[0])) {
            try {
                String string = Files.readString(path, StandardCharsets.UTF_8);
                JsonObject jsonObject = JsonParser.parseString((String)string).getAsJsonObject();
                if (jsonObject.has("chatVerbosity")) {
                    rD2.chatVerbosity = rD.parseVerbosity(jsonObject.get("chatVerbosity").getAsString());
                }
                if (jsonObject.has("joinQuietSeconds")) {
                    rD2.joinQuietSeconds = Math.max(0, Math.min(300, jsonObject.get("joinQuietSeconds").getAsInt()));
                }
            }
            catch (Exception exception) {
                System.err.println((String)((Object)("[Bonfie] Не удалось прочитать " + ((Path)path) + ": " + ((Exception)exception) + " — беру настройки по умолчанию.")));
                rD2 = new rD();
            }
        }
        instance = rD2;
        rD2.save();
    }

   static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie.json");
   }
}
