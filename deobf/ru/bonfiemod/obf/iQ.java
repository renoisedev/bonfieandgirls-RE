package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;

public final class iQ extends iX {
   private boolean requested;

   private void set(int setting, int value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(setting);
      var3.writeByte(value);
      ClientPlayNetworking.send(Ev.SET_NOVEL_SETTING, var3);
   }

   public void updateSettings() {
      this.rebuild();
   }

   protected void method_25426() {
      this.beginPanel(11, 258);
      di var1 = dj.get(this.entityId);
      this.infoRow(class_2561.method_43469("bonfie.novel.love", new Object[]{Math.round(var1.love())}), new class_1799(class_1802.field_8330));
      this.infoRow(class_2561.method_43469("bonfie.novel.trust", new Object[]{var1.trust()}), new class_1799(class_1802.field_27063));
      this.row("bonfie.novel.statistics", new class_1799(class_1802.field_8557), b -> this.field_22787.method_1507(new iR(this.entityId)));
      this.row(
         class_2561.method_43469("bonfie.novel.tone", new Object[]{class_2561.method_43471(var1.style() + "")}),
         new class_1799(class_1802.field_17529),
         b -> this.set(0, (var1.style() + 1) % 4)
      );
      this.row(
         class_2561.method_43469("bonfie.novel.depth", new Object[]{class_2561.method_43471(var1.depth() + "")}),
         new class_1799(class_1802.field_8529),
         b -> this.set(1, (var1.depth() + 1) % 3)
      );
      this.row(
         class_2561.method_43469("bonfie.novel.reply_length", new Object[]{class_2561.method_43471(var1.replyLength() + "")}),
         new class_1799(class_1802.field_8153),
         b -> this.set(2, (var1.replyLength() + 1) % 3)
      );
      this.row(
         class_2561.method_43469("bonfie.novel.initiative", new Object[]{class_2561.method_43471(var1.initiative() + "")}),
         new class_1799(class_1802.field_8530),
         b -> this.set(3, (var1.initiative() + 1) % 3)
      );
      this.row(
         class_2561.method_43469(
            "bonfie.novel.music", new Object[]{class_2561.method_43471(cI.isNovelMusic() ? "bonfie.novel.music.on" : "bonfie.novel.music.off")}
         ),
         new class_1799(class_1802.field_8565),
         b -> {
            cI.setNovelMusic(!cI.isNovelMusic());
            this.rebuild();
         }
      );
      this.sliderRow(
         new class_1799(class_1802.field_8643),
         cI.getNovelMusicVolume() / 100.0,
         value1 -> class_2561.method_43469("bonfie.novel.music_volume", new Object[]{percent(value1)}),
         value1 -> cI.setNovelMusicVolume(percent(value1))
      );
      this.row(
         "bonfie.novel.clear_history",
         new class_1799(class_1802.field_8077),
         b -> this.field_22787
            .method_1507(
               new ho(
                  class_2561.method_43471("bonfie.novel.clear_history"), this, List.of(class_2561.method_43471("bonfie.novel.clear_history_confirm")), () -> {
                     this.set(4, 0);
                     this.field_22787.method_1507(new iQ(this.entityId));
                  }
               )
            )
      );
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jG(this.entityId)));
      if (!this.requested) {
         this.requested = true;
         this.sendEmpty(Ev.REQUEST_NOVEL_SETTINGS);
      }
   }

   public iQ(int entityId) {
      super("bonfie.novel.settings", speakerName(entityId), "bonfie.novel.settings_sub", entityId);
   }
}
