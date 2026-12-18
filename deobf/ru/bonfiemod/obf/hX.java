package ru.bonfiemod.obf;

import java.util.Arrays;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.minigame.GameDifficulty;

public final class hX extends iX {
   private static GameDifficulty difficulty = GameDifficulty.NORMAL;
   private static GuitarSong song = GuitarSong.GASMIC;

   static GuitarSong selectedSong() {
      return song;
   }

   static void selectSong(GuitarSong selected) {
      song = selected;
   }

   static GuitarSong[] songsFor(int entityId) {
      class_310 var1 = class_310.method_1551();
      String var2 = var1.field_1687 != null && var1.field_1687.method_8469(entityId) instanceof GirlEntity var3 ? var3.girlAssetId() : "bonfie";
      return GuitarSong.forArtist(var2);
   }

   public hX(int entityId) {
      super("bonfie.guitar.tab", speakerName(entityId), "bonfie.guitar.tab_sub", entityId);
   }

   protected void method_25426() {
      GuitarSong[] var1 = songsFor(this.entityId);
      if (var1.length > 0 && !Arrays.asList(var1).contains(song)) {
         song = var1[0];
      }

      this.beginPanel(5, 224);
      this.row(
         class_2561.method_43469("bonfie.guitar.row_song", new Object[]{class_2561.method_43471(song.titleKey())}),
         new class_1799(class_1802.field_8144),
         b -> this.field_22787.method_1507(new hY(this.entityId))
      );
      this.row(
         class_2561.method_43469(
            "bonfie.guitar.row_speed", new Object[]{class_2561.method_43471(difficulty.getNameKey()), class_2561.method_43471(difficulty.next().getNameKey())}
         ),
         new class_1799(class_1802.field_8557),
         b -> {
            difficulty = difficulty.next();
            this.method_41843();
         }
      );
      this.row("bonfie.guitar.controls", new class_1799(class_1802.field_8619), b -> this.field_22787.method_1507(new hW(this.entityId)));
      this.row(class_2561.method_43471("bonfie.guitar.row_play"), new class_1799(class_1802.field_8565), b -> {
         class_2540 var2 = PacketByteBufs.create();
         var2.writeInt(this.entityId);
         var2.method_10804(difficulty.ordinal());
         var2.method_10804(song.ordinal());
         ClientPlayNetworking.send(Ev.GUITAR_START, var2);
         this.field_22787.method_1507(null);
      });
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jH(this.entityId)));
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jH(this.entityId));
      }
   }
}
