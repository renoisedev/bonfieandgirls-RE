package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_4068;
import net.minecraft.class_7919;
import ru.bonfiemod.minigame.GameDifficulty;

public final class hx extends iX {
   private static boolean auto;
   private static GameDifficulty difficulty = GameDifficulty.NORMAL;
   private static rW song = rW.BLUE;
   private final long opened = System.nanoTime();

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jH(this.entityId));
      }
   }

   private void play() {
      if (!song.availableTo(companionVariant(this.entityId))) {
         song = rW.BLUE;
         this.method_41843();
      } else {
         class_2540 var1 = PacketByteBufs.create();
         var1.writeInt(this.entityId);
         var1.method_10804(difficulty.ordinal());
         var1.method_10804(song.ordinal());
         var1.writeBoolean(auto);
         ClientPlayNetworking.send(Ev.DANCE_START, var1);
         this.field_22787.method_1507(null);
      }
   }

   @Override
   protected void renderScaled(class_332 ctx, int mouseX, int mouseY, float delta) {
      int var5 = this.panelLeft;
      int var6 = this.panelTop;
      int var7 = ez.accent(song);
      kS.panel(
         ctx,
         this.field_22793,
         var5,
         var6,
         this.panelW,
         this.panelH,
         class_2561.method_43471("bonfie.ddr.design.lobby"),
         class_2561.method_43471(speakerName(this.entityId)),
         song,
         this.pal().accent()
      );
      ez.cover(ctx, song, var5 + 14, var6 + 64, 204);
      ez.outline(ctx, var5 + 14, var6 + 64, 204, 204, ez.alpha(var7, 0.5F));
      double var8 = (System.nanoTime() - this.opened) / 1000000.0;
      ez.equalizer(ctx, var5 + 23, var6 + 234, 186, 25, song, var8);
      ez.text(ctx, this.field_22793, class_2561.method_43471("bonfie.ddr.design.tagline"), var5 + 14, var6 + 280, 204.0F, 0.85F, -5458482);
      int var10 = var5 + 236;
      int var11 = this.panelW - 252;
      ez.text(ctx, this.field_22793, ez.genre(song), var10, var6 + 67, var11, 0.8F, var7);
      ez.text(ctx, this.field_22793, class_2561.method_43471(song.titleKey()), var10, var6 + 84, var11, 1.65F, -788993);
      ez.text(ctx, this.field_22793, class_2561.method_43471(song.artistKey()), var10, var6 + 107, var11, 0.9F, -5458482);
      ez.pill(ctx, this.field_22793, class_2561.method_43469("bonfie.ddr.design.bpm", new Object[]{song.bpm()}), var10, var6 + 122, 76, var7);
      ez.pill(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.ddr.design.duration", new Object[]{ez.duration(song.songMs)}),
         var10 + 82,
         var6 + 122,
         58,
         -5458482
      );
      ez.text(ctx, this.field_22793, class_2561.method_43471("bonfie.ddr.design.difficulty"), var10, var6 + 144, var11, 0.75F, -5458482);
      ez.text(ctx, this.field_22793, class_2561.method_43471("bonfie.ddr.design.keys"), var5 + 108, var6 + 307, 98.0F, 0.65F, -5458482);

      for (int var12 = 0; var12 < 4; var12++) {
         ez.pill(ctx, this.field_22793, cI.guitarKeyName(var12), var10 + var12 * 35, var6 + 305, 29, ez.LANES[var12]);
      }

      for (class_364 var13 : this.method_25396()) {
         if (var13 instanceof class_4068 var14) {
            var14.method_25394(ctx, mouseX, mouseY, delta);
         }
      }
   }

   protected void method_25426() {
      if (!song.availableTo(companionVariant(this.entityId))) {
         song = rW.BLUE;
      }

      this.uiScale = this.fitScale(576, 340);
      this.panelW = Math.min(568, this.viewWidth() - 8);
      this.panelH = Math.min(332, this.viewHeight() - 8);
      this.panelLeft = (this.viewWidth() - this.panelW) / 2;
      this.panelTop = (this.viewHeight() - this.panelH) / 2;
      int var1 = this.panelLeft + 236;
      int var2 = this.panelTop;
      int var3 = this.panelW - 252;
      int var4 = ez.accent(song);

      for (GameDifficulty var8 : GameDifficulty.values()) {
         int var9 = var8.ordinal();
         int var10 = var1 + var9 * (var3 + 6) / 3;
         int var11 = var1 + (var9 + 1) * (var3 + 6) / 3 - 6;
         this.method_37063(new kR(this.field_22793, var10, var2 + 155, var11 - var10, 26, class_2561.method_43471(var8.getNameKey()), b -> {
            difficulty = var8;
            this.method_41843();
         }, var4, false, var8 == difficulty));
      }

      kR var12 = (kR)this.method_37063(
         new kR(
            this.field_22793,
            var1,
            var2 + 195,
            var3,
            25,
            class_2561.method_43471("bonfie.ddr.design.choose"),
            b -> this.field_22787.method_1507(new hy(this.entityId)),
            var4,
            false,
            false
         )
      );
      var12.method_47400(class_7919.method_47407(class_2561.method_43469("bonfie.ddr.row_song", new Object[]{class_2561.method_43471(song.titleKey())})));
      int var13 = (var3 - 6) / 2;
      kR var14 = (kR)this.method_37063(
         new kR(
            this.field_22793, var1 + var3 - var13, var2 + 226, var13, 25, class_2561.method_43471(auto ? "bonfie.ddr.auto_on" : "bonfie.ddr.auto_off"), b -> {
               auto = !auto;
               this.method_41843();
            }, var4, false, auto
         )
      );
      var14.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.ddr.auto_hint")));
      kR var15 = (kR)this.method_37063(
         new kR(
            this.field_22793,
            var1,
            var2 + 226,
            var3 - var13 - 6,
            25,
            class_2561.method_43471("bonfie.ddr.controls"),
            b -> this.field_22787.method_1507(new hW(this.entityId, true)),
            var4,
            false,
            false
         )
      );
      var15.method_47400(
         class_7919.method_47407(
            class_2561.method_43469("bonfie.ddr.hint", new Object[]{cI.guitarKeyName(0), cI.guitarKeyName(1), cI.guitarKeyName(2), cI.guitarKeyName(3)})
         )
      );
      this.method_37063(
         new kR(this.field_22793, var1, var2 + 266, var3, 34, class_2561.method_43471("bonfie.ddr.row_play"), b -> this.play(), var4, true, false)
      );
      this.method_37063(
         new kR(
            this.field_22793,
            this.panelLeft + 14,
            var2 + 301,
            82,
            20,
            class_2561.method_43471("bonfie.ddr.design.back"),
            b -> this.method_25419(),
            var4,
            false,
            false
         )
      );
   }

   public hx(int entityId) {
      super("bonfie.ddr.tab", speakerName(entityId), "bonfie.ddr.tab_sub", entityId);
   }

   static void selectSong(rW selected) {
      song = selected;
   }

   static rW selectedSong() {
      return song;
   }
}
