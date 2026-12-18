package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;

public final class y {
   private static final Map<v, w> TALKS = new HashMap<>();
   private static final int MAX_PAIRS = 64;
   private static final Map<UUID, UUID> FOCUS_GIRL = new HashMap<>();
   private static final Map<UUID, Long> FOCUS_TICK = new HashMap<>();

   public static void forgetPlayer(UUID player) {
      TALKS.keySet().removeIf(pair -> pair.player().equals(player));
      FOCUS_GIRL.remove(player);
      FOCUS_TICK.remove(player);
   }

   private static void evictIfCrowded() {
      if (TALKS.size() >= 64) {
         v var0 = null;
         long var1 = Long.MAX_VALUE;

         for (Entry var4 : TALKS.entrySet()) {
            if (((w)var4.getValue()).touchedAtMillis < var1) {
               var1 = ((w)var4.getValue()).touchedAtMillis;
               var0 = (v)var4.getKey();
            }
         }

         if (var0 != null) {
            TALKS.remove(var0);
         }
      }
   }

   public static void forgetLast(UUID player, UUID girl) {
      w var2 = TALKS.get(new v(player, girl));
      if (var2 != null) {
         var2.turns.pollLast();
      }
   }

   public static void focus(UUID player, UUID girl, long serverTick) {
      FOCUS_GIRL.put(player, girl);
      FOCUS_TICK.put(player, serverTick);
   }

   public static void rememberGirlLine(UUID player, UUID girl, String text, boolean openForReply, long serverTick) {
      if (text != null && !text.isBlank()) {
         if (u.get().isEnabled()) {
            remember(player, girl, false, text);
            if (openForReply) {
               focus(player, girl, serverTick);
            }
         }
      }
   }

   public static List<x> history(UUID player, UUID girl) {
      w var2 = TALKS.get(new v(player, girl));
      return (List<x>)(var2 == null ? List.of() : new ArrayList<>(var2.turns));
   }

   public static UUID focused(UUID player, long serverTick) {
      int var3 = u.get().getFocusSeconds();
      if (var3 <= 0) {
         return null;
      } else {
         Long var4 = FOCUS_TICK.get(player);
         return var4 != null && serverTick - var4 <= var3 * 20L ? FOCUS_GIRL.get(player) : null;
      }
   }

   private y() {
   }

   public static void remember(UUID player, UUID girl, boolean fromPlayer, String text) {
      int var4 = u.get().getHistorySize();
      if (var4 > 0) {
         v var5 = new v(player, girl);
         w var6 = TALKS.get(var5);
         if (var6 == null) {
            evictIfCrowded();
            var6 = new w();
            TALKS.put(var5, var6);
         }

         var6.touchedAtMillis = System.currentTimeMillis();
         var6.turns.addLast(new x(fromPlayer, text));

         while (var6.turns.size() > var4) {
            var6.turns.pollFirst();
         }
      }
   }
}
