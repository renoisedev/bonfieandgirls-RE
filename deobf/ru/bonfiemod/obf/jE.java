package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.MiniGame;

final class jE extends iX {
   private final jD game;

   private void start() {
      switch (this.game) {
         case RUNNER:
            iu.send(this.entityId, MiniGame.BONFIE_RUNNER, jF.runnerDifficulty);
            break;
         case PATTY:
            this.send(Ev.PATTY_START, jF.pattyDifficulty);
            break;
         case RPS:
            this.send(Ev.HAND_RPS_START, jF.rpsDifficulty);
      }
   }

   protected void method_25426() {
      this.beginPanel(3, 224);
      this.row(class_2561.method_43471("bonfie.special_games.start"), new class_1799(this.game.icon), b -> this.start());
      this.row(
         class_2561.method_43469(
            this.game.levelKey,
            new Object[]{class_2561.method_43471(this.game.level().getNameKey()), class_2561.method_43471(this.game.level().next().getNameKey())}
         ),
         new class_1799(this.game.levelIcon),
         b -> {
            this.game.cycle();
            this.method_41843();
         }
      );
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jF(this.entityId)));
   }

   private void send(class_2960 channel, GameDifficulty level) {
      class_2540 var3 = new class_2540(Unpooled.buffer());
      var3.writeInt(this.entityId);
      var3.writeByte(level.ordinal());
      ClientPlayNetworking.send(channel, var3);
      this.field_22787.method_1507(null);
   }

   jE(int entityId, jD game) {
      super(gamex.nameKey, speakerName(entityId), "bonfie.special_games.game_sub", entityId);
      this.game = gamex;
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jF(this.entityId));
      }
   }
}
