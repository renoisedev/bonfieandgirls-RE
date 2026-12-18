package ru.bonfiemod.obf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2477;
import net.minecraft.class_2561;
import net.minecraft.class_2588;

public final class cp {
   static Map<String, Integer> ownLengths;
   static final String LANG_RESOURCE = "/assets/bonfie/lang/ru_ru.json";
   static final int UNKNOWN_KEY = 43;

   static int keyLength(String key) {
      String var1 = class_2477.method_10517().method_48307(key);
      if (!var1.equals(key)) {
         return var1.length();
      } else {
         Integer var2 = ownLengths().get(key);
         return var2 != null ? var2 : 43;
      }
   }

   cp() {
   }

   static synchronized Map<String, Integer> ownLengths() {
      if (ownLengths != null) {
         return ownLengths;
      } else {
         HashMap<java.lang.String, java.lang.Integer> var0 = new HashMap();

         try (InputStream var1 = cp.class.getResourceAsStream("/assets/bonfie/lang/ru_ru.json")) {
            if (var1 != null) {
               JsonObject var2 = JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonObject();

               for (Entry var4 : var2.entrySet()) {
                  JsonElement var5 = (JsonElement)var4.getValue();
                  if (var5.isJsonPrimitive()) {
                     var0.put((String)var4.getKey(), var5.getAsString().length());
                  }
               }
            }

            for (sE var13 : DlcManager.enabledPacks()) {
               String var14 = var13.readText("assets/bonfie/lang/ru_ru.json");
               if (var14 != null) {
                  JsonObject var15 = JsonParser.parseString(var14).getAsJsonObject();

                  for (Entry<java.lang.String, com.google.gson.JsonElement> var7 : var15.entrySet()) {
                     JsonElement var8 = (JsonElement)var7.getValue();
                     if (var8.isJsonPrimitive()) {
                        var0.put((String)var7.getKey(), var8.getAsString().length());
                     }
                  }
               }
            }
         } catch (Exception var11) {
            System.err.println("[Bonfie] Не удалось прочитать /assets/bonfie/lang/ru_ru.json для длины реплик: " + var11);
         }

         ownLengths = var0;
         return ownLengths;
      }
   }

   public static int of(class_2561 text) {
      return text == null ? 0 : measure(text);
   }

   static int measure(class_2561 text) {
      int var1;
      if (text.method_10851() instanceof class_2588 var2) {
         var1 = keyLength(var2.method_11022());

         for (Object var6 : var2.method_11023()) {
            var1 += var6 instanceof class_2561 var7 ? measure(var7) : String.valueOf(var6).length();
         }
      } else {
         var1 = text.method_27662().getString().length();
      }

      for (class_2561 var10 : text.method_10855()) {
         var1 += measure(var10);
      }

      return var1;
   }
}
