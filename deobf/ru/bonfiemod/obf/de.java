package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class de {
   private static long sessionId;
   private static int lastGirl = -1;
   private static StakeItem stake;
   private static MiniGame expectedGame;

   public static void end(long id) {
      if (expectedGame != null && sessionId == id) {
         expectedGame = null;
         class_2540 var2 = PacketByteBufs.create();
         var2.writeLong(id);
         ClientPlayNetworking.send(Ev.END_MINIGAME, var2);
      }
   }

   public static void setStake(StakeItem item) {
      stake = item;
   }

   public static boolean accepts(MiniGame game, long id) {
      return expectedGame == game && sessionId == id;
   }

   private de() {
   }

   public static long sessionId() {
      return sessionId;
   }

   public static long begin(int entityId, MiniGame game) {
      lastGirl = entityId;
      expectedGame = game;
      return ++sessionId;
   }

   public static int lastGirl() {
      return lastGirl;
   }

   public static StakeItem stake() {
      return stake;
   }
}
