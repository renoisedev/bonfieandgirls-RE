package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class af {
   private final int timeoutTicks;
   private final int maxBytes;
   private final int maxChunks;
   private final Map<UUID, ae> inbox = new HashMap<>();

   public void sweep(long now) {
      this.inbox.entrySet().removeIf(e -> now > e.getValue().deadline);
   }

   public af(int maxBytes, int maxChunks, int timeoutTicks) {
      this.maxBytes = maxBytesx;
      this.maxChunks = maxChunksx;
      this.timeoutTicks = timeoutTicksx;
   }

   public byte[] accept(UUID id, int token, int index, int total, byte[] data, long now) {
      if (total <= 0 || total > this.maxChunks) {
         return null;
      } else if (index < 0 || index >= total) {
         return null;
      } else if (data != null && data.length != 0) {
         ae var8 = this.inbox.get(id);
         if (var8 == null || var8.parts.length != total || var8.token != token || now > var8.deadline) {
            var8 = new ae(token, total, now + this.timeoutTicks);
            this.inbox.put(id, var8);
         }

         if (var8.parts[index] != null) {
            return null;
         } else if (var8.bytes + data.length > this.maxBytes) {
            this.inbox.remove(id);
            return null;
         } else {
            var8.parts[index] = data;
            var8.bytes += data.length;
            if (++var8.received < total) {
               return null;
            } else {
               this.inbox.remove(id);
               byte[] var9 = new byte[var8.bytes];
               int var10 = 0;

               for (byte[] var14 : var8.parts) {
                  System.arraycopy(var14, 0, var9, var10, var14.length);
                  var10 += var14.length;
               }

               return var9;
            }
         }
      } else {
         return null;
      }
   }

   public void forgetPlayer(UUID player) {
      this.inbox.remove(player);
   }
}
