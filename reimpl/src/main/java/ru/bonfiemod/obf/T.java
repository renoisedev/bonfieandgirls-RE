package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class T {
   public final String dialogue;
   public final String heard;
   public final String thought;
   public final String remember;
   public final String reply;
   public final List<S> actions;
   public T(String dialogue, String heard, String thought, String remember, String reply, List<S> actions) { this.dialogue = dialogue; this.heard = heard; this.thought = thought; this.remember = remember; this.reply = reply; this.actions = actions; }
   public String dialogue() { return this.dialogue; }
   public String heard() { return this.heard; }
   public String thought() { return this.thought; }
   public String remember() { return this.remember; }
   public String reply() { return this.reply; }
   public List<S> actions() { return this.actions; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof T)) return false; T o = (T) other; return java.util.Objects.equals(dialogue, o.dialogue) && java.util.Objects.equals(heard, o.heard) && java.util.Objects.equals(thought, o.thought) && java.util.Objects.equals(remember, o.remember) && java.util.Objects.equals(reply, o.reply) && java.util.Objects.equals(actions, o.actions); }
   @Override public int hashCode() { return java.util.Objects.hash(dialogue, heard, thought, remember, reply, actions); }
   @Override public String toString() { return "T[" + "dialogue=" + dialogue + ", " + "heard=" + heard + ", " + "thought=" + thought + ", " + "remember=" + remember + ", " + "reply=" + reply + ", " + "actions=" + actions + "]"; }

   public static final int MAX_ACTIONS = 3;

   public static T parse(String raw) {
      if (raw == null) {
         return plain("");
      } else {
         raw = raw.replaceAll("(?is)<think>.*?(?:</think>|\\z)", "").trim();
         JsonObject var1 = objectIn(raw);
         boolean var2 = var1 != null && (var1.has("dialogue") || var1.has("actions") || var1.has("thought"));
         if (!var2) {
            return Pattern.compile("\"(?:dialogue|actions|thought|heard|remember)\"\\s*:").matcher(raw).find() ? plain("") : plain(raw);
         } else {
            String var3 = string(var1, "dialogue");
            return var3.isBlank()
               ? new T("", null, emptyToNull(string(var1, "thought")), emptyToNull(string(var1, "remember")), null, List.of())
               : new T(
                  var3,
                  emptyToNull(string(var1, "heard")),
                  emptyToNull(string(var1, "thought")),
                  emptyToNull(string(var1, "remember")),
                  emptyToNull(string(var1, "reply")),
                  actionsIn(var1)
               );
         }
      }
   }

   public boolean hasActions() {
      return !this.actions.isEmpty();
   }

   public static T plain(String dialogue) {
      return new T(dialogue == null ? "" : dialogue, null, null, null, null, List.of());
   }

   static String emptyToNull(String value) {
      return value != null && !value.isBlank() ? value : null;
   }

   static List<S> actionsIn(JsonObject root) {
      JsonElement var1 = root.get("actions");
      if (var1 != null && var1.isJsonArray()) {
         JsonArray var2 = var1.getAsJsonArray();
         ArrayList<S> var3 = new ArrayList(Math.min(var2.size(), 3));

         for (JsonElement var5 : var2) {
            if (var3.size() >= 3) {
               break;
            }

            if (var5.isJsonObject()) {
               JsonObject var6 = var5.getAsJsonObject();
               R var7 = R.byName(string(var6, "type"));
               if (var7 != null) {
                  String var8 = string(var6, "action_id");
                  if (var8.isBlank()) {
                     var8 = string(var6, "id");
                  }

                  if (var8.isBlank()) {
                     var8 = string(var6, "direction");
                  }

                  if (var8.isBlank()) {
                     var8 = string(var6, "task_type");
                  }

                  if (var8.isBlank()) {
                     var8 = string(var6, "command");
                  }

                  if (var8.isBlank()) {
                     var8 = string(var6, "track");
                  }

                  if (!var8.isBlank() || var7 == R.PLAY_GAME || var7 == R.CONTROL_MUSIC || var7 == R.ATTACK_TARGET) {
                     var3.add(new S(var7, var8));
                  }
               }
            }
         }

         return List.copyOf(var3);
      } else {
         return List.of();
      }
   }

   static JsonObject objectIn(String raw) {
      int var1 = -1;
      int var2 = 0;
      boolean var3 = false;
      boolean var4 = false;

      for (int var5 = 0; var5 < raw.length(); var5++) {
         char var6 = raw.charAt(var5);
         if (var1 < 0) {
            if (var6 == '{') {
               var1 = var5;
               var2 = 1;
            }
         } else if (var3) {
            if (var4) {
               var4 = false;
            } else if (var6 == '\\') {
               var4 = true;
            } else if (var6 == '"') {
               var3 = false;
            }
         } else if (var6 == '"') {
            var3 = true;
         } else if (var6 == '{') {
            var2++;
         } else if (var6 == '}') {
            if (--var2 == 0) {
               try {
                  JsonElement var7 = JsonParser.parseString(raw.substring(var1, var5 + 1));
                  if (var7.isJsonObject()) {
                     JsonObject var8 = var7.getAsJsonObject();
                     if (var8.has("dialogue") || var8.has("actions") || var8.has("thought")) {
                        return var8;
                     }
                  }
               } catch (Exception var9) {
               }

               var1 = -1;
            }
         }
      }

      return null;
   }

   static String string(JsonObject holder, String key) {
      JsonElement var2 = holder.get(key);
      return var2 != null && !var2.isJsonNull() && var2.isJsonPrimitive() ? var2.getAsString().trim() : "";
   }
}
