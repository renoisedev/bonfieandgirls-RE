package ru.bonfiemod.ai;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ru.bonfiemod.obf.GirlEntity;

public final class AiTaskOffer {
   static final int LIFETIME_TICKS = 600;
   static final Pattern MARKER = Pattern.compile("\\[\\s*task\\s*:\\s*([a-z_]+)\\s*\\]", 2);
   static final Map<UUID, AiTaskOffer.Pending> OFFERS = new HashMap<>();

   AiTaskOffer() {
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

   public static class Parsed {
      public final String text;
      public final AiTask task;
      public Parsed(String text, AiTask task) { this.text = text; this.task = task; }
      public String text() { return this.text; }
      public AiTask task() { return this.task; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Parsed)) return false; Parsed o = (Parsed) other; return java.util.Objects.equals(text, o.text) && java.util.Objects.equals(task, o.task); }
      @Override public int hashCode() { return java.util.Objects.hash(text, task); }
      @Override public String toString() { return "Parsed[" + "text=" + text + ", " + "task=" + task + "]"; }

   }

   static class Pending {
      public final UUID girl;
      public final AiTask task;
      public final long expiresAt;
      public Pending(UUID girl, AiTask task, long expiresAt) { this.girl = girl; this.task = task; this.expiresAt = expiresAt; }
      public UUID girl() { return this.girl; }
      public AiTask task() { return this.task; }
      public long expiresAt() { return this.expiresAt; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Pending)) return false; Pending o = (Pending) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(task, o.task) && expiresAt == o.expiresAt; }
      @Override public int hashCode() { return java.util.Objects.hash(girl, task, expiresAt); }
      @Override public String toString() { return "Pending[" + "girl=" + girl + ", " + "task=" + task + ", " + "expiresAt=" + expiresAt + "]"; }

   }
}
