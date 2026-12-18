package ru.bonfiemod.obf;

import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_4011;
import net.minecraft.class_757;

final class pG {
   private long readyAt = -1L;

   boolean update(CompletableFuture<?> resources, boolean pipelineReady, long now) {
      if (resources != null && resources.isDone() && !resources.isCompletedExceptionally() && !resources.isCancelled() && pipelineReady) {
         if (this.readyAt < 0L) {
            this.readyAt = now;
         }

         return true;
      } else {
         this.readyAt = -1L;
         return false;
      }
   }

   long readyAt() {
      return this.readyAt;
   }

   boolean ready() {
      return this.readyAt >= 0L;
   }

   float alpha(long now) {
      if (!this.ready()) {
         return 0.0F;
      } else {
         float var3 = Math.max(0.0F, Math.min(1.0F, (float)(now - this.readyAt) / 160.0F));
         return var3 * var3 * (3.0F - 2.0F * var3);
      }
   }

   boolean prepare(class_310 client, class_4011 reload, long now) {
      return this.update(reload.method_18364(), client.field_1772 != null && class_757.method_34529() != null && class_757.method_36432() != null, now);
   }
}
