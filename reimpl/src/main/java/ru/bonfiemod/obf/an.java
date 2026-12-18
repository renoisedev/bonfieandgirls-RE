package ru.bonfiemod.obf;

import java.util.UUID;

public final class an {
   static final int TIMEOUT_TICKS = 400;
   static final int MAX_CHUNKS = 64;
   static final af INBOX = new af(524288, 64, 400);
   static final int MAX_BYTES = 524288;

   public static void sweep(long now) {
      INBOX.sweep(now);
   }

   an() {
   }

   public static void forgetPlayer(UUID player) {
      INBOX.forgetPlayer(player);
   }

   public static byte[] accept(UUID id, int girlEntityId, int index, int total, byte[] data, long now) {
      return INBOX.accept(id, girlEntityId, index, total, data, now);
   }
}
