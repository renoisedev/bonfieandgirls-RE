package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_243;

final class ED {
   final Deque<x> history = new ArrayDeque<>();
   long nextInitiativeAt;
   boolean waiting;
   long nextMemoryMomentAt;
   final class_243 playerAnchor;
   final UUID girlId;
   final float girlYaw;
   final List<String> choices;
   boolean countCurrentPair;
   int historyChars;
   final class_243 girlAnchor;
   long requestId;

   ED(UUID girlId, class_243 playerAnchor, class_243 girlAnchor, float girlYaw) {
      this.girlId = girlIdx;
      this.playerAnchor = playerAnchorx;
      this.girlAnchor = girlAnchorx;
      this.girlYaw = girlYawx;
      this.choices = new ArrayList<>();
   }

   void remember(boolean fromPlayer, String text) {
      String var3 = text == null ? "" : text;
      this.history.addLast(new x(fromPlayer, var3));
      this.historyChars = this.historyChars + var3.length();

      while (this.historyChars > 16384 && !this.history.isEmpty()) {
         this.historyChars = this.historyChars - this.history.removeFirst().text().length();
      }
   }

   List<x> history() {
      return new ArrayList<>(this.history);
   }
}
