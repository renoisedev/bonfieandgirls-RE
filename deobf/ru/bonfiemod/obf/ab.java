package ru.bonfiemod.obf;

import java.util.Arrays;
import java.util.UUID;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

final class ab {
   final String text;
   final boolean[] ready;
   final int girlId;
   boolean cancelled;
   final byte[][] pieces;
   boolean anySound;
   int sent;
   final UUID player;

   private void mouth(class_3222 target, int id, int ticks) {
      this.anySound = true;
      GirlEntity var4 = ac.girlOf(target, id);
      if (var4 != null) {
         var4.extendTalking(ticks);
      }
   }

   void fail(int index) {
      if (!this.cancelled) {
         this.pieces[index] = null;
         this.ready[index] = true;
      }
   }

   void flush(MinecraftServer server) {
      if (!this.cancelled) {
         class_3222 var2 = server.method_3760().method_14602(this.player);
         GirlEntity var3 = var2 == null ? null : ac.girlOf(var2, this.girlId);
         if (var3 != null && var3.sceneHushed()) {
            this.cancelled = true;
            Arrays.fill(this.pieces, null);
         } else {
            while (this.sent < this.pieces.length && this.ready[this.sent]) {
               byte[] var4 = this.pieces[this.sent];
               boolean var5 = this.sent == this.pieces.length - 1;
               if (var2 != null && var4 != null && var4.length > 0) {
                  ac.send(var2, this.girlId, var4, this.sent == 0, var5);
                  this.mouth(var2, this.girlId, ac.ticksOf(var4.length));
               }

               this.pieces[this.sent] = null;
               this.sent++;
            }

            if (this.sent >= this.pieces.length) {
               if (!this.anySound && var2 != null) {
                  GirlEntity var6 = ac.girlOf(var2, this.girlId);
                  if (var6 != null) {
                     var6.startTalking(class_2561.method_43470(this.text));
                  }
               }
            }
         }
      }
   }

   void done(int index, byte[] pcm) {
      if (!this.cancelled) {
         this.pieces[index] = pcm;
         this.ready[index] = true;
      }
   }

   ab(UUID player, int girlId, int total, String text) {
      this.player = playerx;
      this.girlId = girlIdx;
      this.pieces = new byte[total][];
      this.ready = new boolean[total];
      this.text = textx;
   }
}
