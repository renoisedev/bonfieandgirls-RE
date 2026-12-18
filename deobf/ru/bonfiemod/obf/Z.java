package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletionException;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class Z {
   private static final Map<UUID, Boolean> IN_FLIGHT = new HashMap<>();
   private static final String SYSTEM = "You are a connectivity test. Answer in one word.";
   private static final String PROMPT = "Reply with exactly one word: ok";

   private Z() {
   }

   private static void say(class_3222 player, class_2561 text) {
      player.method_7353(text, false);
   }

   public static void run(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null) {
         UUID var2 = player.method_5667();
         if (!IN_FLIGHT.containsKey(var2)) {
            u var3 = u.get();
            A var4 = var3.resolveFor(var2);
            if (!var4.isUsable()) {
               say(player, class_2561.method_43471("bonfie.ui.ai_test_nosource").method_27692(class_124.field_1061));
            } else {
               IN_FLIGHT.put(var2, Boolean.TRUE);
               say(player, class_2561.method_43471("bonfie.ui.ai_test_running").method_27692(class_124.field_1080));
               s.ask(var4, var3, "You are a connectivity test. Answer in one word.", List.of(), "Reply with exactly one word: ok", C.CHAT)
                  .whenComplete((reply, error) -> var1.execute(() -> finish(player, var2, reply, error)));
            }
         }
      }
   }

   private static void finish(class_3222 player, UUID id, String reply, Throwable error) {
      IN_FLIGHT.remove(id);
      if (!player.method_31481()) {
         if (error == null) {
            say(player, class_2561.method_43471("bonfie.ui.ai_test_ok").method_27692(class_124.field_1060));
         } else {
            Throwable var4 = error instanceof CompletionException && error.getCause() != null ? error.getCause() : error;
            String var5 = var4 instanceof r var6 ? var6.code() + shorten(var6.getMessage()) : var4.getClass().getSimpleName() + shorten(var4.getMessage());
            say(player, class_2561.method_43469("bonfie.ui.ai_test_failed", new Object[]{var5}).method_27692(class_124.field_1061));
         }
      }
   }

   private static String shorten(String raw) {
      if (raw == null) {
         return "";
      } else {
         String var1 = raw.replaceAll("\\s+", " ").trim();
         return var1.length() <= 160 ? var1 : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(var1.substring(0, 160));
      }
   }
}
