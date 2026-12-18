package ru.bonfiemod.obf;

import java.util.Arrays;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public class iu extends iX {
   private static GameDifficulty difficulty = GameDifficulty.NORMAL;
   private static final class_1799[] ICONS = new class_1799[]{
      new class_1799(class_1802.field_8407),
      new class_1799(class_1802.field_8611),
      new class_1799(class_1802.field_8694),
      new class_1799(class_1802.field_8533),
      new class_1799(class_1802.field_8895),
      new class_1799(class_1802.field_8106),
      new class_1799(class_1802.field_8536),
      new class_1799(class_1802.field_8868),
      new class_1799(class_1802.field_8361),
      new class_1799(class_1802.field_8626),
      new class_1799(class_1802.field_8802),
      new class_1799(class_1802.field_8725),
      new class_1799(class_1802.field_8073)
   };

   public iu(int entityId) {
      super("bonfie.game.title", speakerName(entityId), "bonfie.game.subtitle", entityId);
      jK.refresh();
   }

   protected void method_25426() {
      MiniGame[] var1 = Arrays.stream(MiniGame.values()).filter(game -> game != MiniGame.BONFIE_RUNNER).toArray(MiniGame[]::new);
      this.beginPanel(var1.length + 3, 224);
      this.row(
         class_2561.method_43469(
            "bonfie.game.row_difficulty",
            new Object[]{class_2561.method_43471(difficulty.getNameKey()), class_2561.method_43471(difficulty.next().getNameKey())}
         ),
         new class_1799(class_1802.field_8287),
         b -> {
            difficulty = difficulty.next();
            this.method_41843();
         }
      );
      StakeItem var2 = de.stake();
      this.row(
         var2 == null
            ? class_2561.method_43471("bonfie.game.stake_tab")
            : class_2561.method_43469("bonfie.game.stake_tab_on", new Object[]{difficulty.stakeAmount(), var2.displayName()})
               .method_27692(class_124.field_1060),
         new class_1799(var2 == null ? class_1802.field_8695 : var2.getItem()),
         b -> this.field_22787.method_1507(new jK(this.entityId))
      );

      for (int var3 = 0; var3 < var1.length; var3++) {
         MiniGame var4 = var1[var3];
         class_1799 var5 = var3 < ICONS.length ? ICONS[var3] : class_1799.field_8037;
         if (var4.isReady()) {
            this.row(class_2561.method_43471(var4.getNameKey()), var5, b -> this.start(var4));
         } else {
            this.row(
               class_2561.method_43471(var4.getNameKey())
                  .method_27661()
                  .method_27693(" ")
                  .method_10852(class_2561.method_43471("bonfie.game.soon"))
                  .method_27692(class_124.field_1063),
               var5,
               b -> {}
            );
         }
      }

      this.row("bonfie.game.close", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new kd(this.entityId)));
   }

   public static void send(int entityId, MiniGame game, GameDifficulty difficulty) {
      long var3 = de.begin(entityId, game);
      class_2540 var5 = PacketByteBufs.create();
      var5.writeInt(entityId);
      var5.method_10788(game.getId(), 32);
      var5.method_10788(difficultyx.getId(), 16);
      var5.writeLong(var3);
      ClientPlayNetworking.send(Ev.START_MINIGAME, var5);
   }

   public static GameDifficulty difficulty() {
      return difficulty;
   }

   private void start(MiniGame game) {
      send(this.entityId, game, difficulty);
   }
}
