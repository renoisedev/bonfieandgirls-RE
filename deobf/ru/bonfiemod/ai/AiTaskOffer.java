package ru.bonfiemod.ai;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ru.bonfiemod.obf.GirlEntity;

public final class AiTaskOffer {
   private static final int LIFETIME_TICKS = 600;
   private static final Pattern MARKER = Pattern.compile("\\[\\s*task\\s*:\\s*([a-z_]+)\\s*\\]", 2);
   private static final Map<UUID, AiTaskOffer.Pending> OFFERS = new HashMap<>();

   private AiTaskOffer() {
   }

   public static AiTaskOffer.Parsed parse(String reply, GirlEntity girl) {
      if (reply == null) {
         return new AiTaskOffer.Parsed(null, null);
      } else {
         Matcher var2 = MARKER.matcher(reply);
         if (!var2.find()) {
            return new AiTaskOffer.Parsed(reply, null);
         } else {
            AiTask var3 = AiTask.byId(var2.group(1));
            String var4 = var2.replaceAll(" ").replaceAll("\\s+", " ").trim();
            if (var3 != null && !var3.availableFor(girl)) {
               var3 = null;
            }

            return new AiTaskOffer.Parsed(var4, var3);
         }
      }
   }

   public static void offer(UUID player, UUID girl, AiTask task, long now) {
      OFFERS.put(player, new AiTaskOffer.Pending(girl, task, now + 600L));
   }

   public static AiTask take(UUID player, UUID girl, long now) {
      AiTaskOffer.Pending var4 = OFFERS.remove(player);
      if (var4 == null) {
         return null;
      } else if (now > var4.expiresAt()) {
         return null;
      } else {
         return !var4.girl().equals(girl) ? null : var4.task();
      }
   }

   public static void forgetPlayer(UUID player) {
      OFFERS.remove(player);
   }

   public record Parsed(String text, AiTask task) {
   }

   private record Pending(UUID girl, AiTask task, long expiresAt) {
   }
}
