package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_437;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.di;
import ru.bonfiemod.obf.dj;
import ru.bonfiemod.obf.ho;
import ru.bonfiemod.obf.iR;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.jG;

public final class iQ extends iX {
   boolean requested;

   void set(int setting, int value) {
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
        di di2 = dj.get(this.entityId);
        this.infoRow((class_2561)class_2561.method_43469((String)"bonfie.novel.love", (Object[])new Object[]{Math.round(di2.love())}), new class_1799((class_1935)class_1802.field_8330));
        this.infoRow((class_2561)class_2561.method_43469((String)"bonfie.novel.trust", (Object[])new Object[]{di2.trust()}), new class_1799((class_1935)class_1802.field_27063));
        this.row("bonfie.novel.statistics", new class_1799((class_1935)class_1802.field_8557), class_41852 -> this.field_22787.method_1507((class_437)new iR(this.entityId)));
        this.row((class_2561)class_2561.method_43469((String)"bonfie.novel.tone", (Object[])new Object[]{class_2561.method_43471((String)((Object)("bonfie.novel.tone." + ((int)di2.style()))))}), new class_1799((class_1935)class_1802.field_17529), class_41852 -> this.set(0, (di2.style() + 1) % 4));
        this.row((class_2561)class_2561.method_43469((String)"bonfie.novel.depth", (Object[])new Object[]{class_2561.method_43471((String)((Object)("bonfie.novel.depth." + ((int)di2.depth()))))}), new class_1799((class_1935)class_1802.field_8529), class_41852 -> this.set(1, (di2.depth() + 1) % 3));
        this.row((class_2561)class_2561.method_43469((String)"bonfie.novel.reply_length", (Object[])new Object[]{class_2561.method_43471((String)((Object)("bonfie.novel.reply_length." + ((int)di2.replyLength()))))}), new class_1799((class_1935)class_1802.field_8153), class_41852 -> this.set(2, (di2.replyLength() + 1) % 3));
        this.row((class_2561)class_2561.method_43469((String)"bonfie.novel.initiative", (Object[])new Object[]{class_2561.method_43471((String)((Object)("bonfie.novel.initiative." + ((int)di2.initiative()))))}), new class_1799((class_1935)class_1802.field_8530), class_41852 -> this.set(3, (di2.initiative() + 1) % 3));
        this.row((class_2561)class_2561.method_43469((String)"bonfie.novel.music", (Object[])new Object[]{class_2561.method_43471((String)(cI.isNovelMusic() ? "bonfie.novel.music.on" : "bonfie.novel.music.off"))}), new class_1799((class_1935)class_1802.field_8565), class_41852 -> {
            cI.setNovelMusic(!cI.isNovelMusic());
            this.rebuild();
        });
        this.sliderRow(new class_1799((class_1935)class_1802.field_8643), (double)cI.getNovelMusicVolume() / 100.0, d -> class_2561.method_43469((String)"bonfie.novel.music_volume", (Object[])new Object[]{iQ.percent(d)}), d -> cI.setNovelMusicVolume(iQ.percent(d)));
        this.row("bonfie.novel.clear_history", new class_1799((class_1935)class_1802.field_8077), class_41852 -> this.field_22787.method_1507((class_437)new ho((class_2561)class_2561.method_43471((String)"bonfie.novel.clear_history"), this, List.of(class_2561.method_43471((String)"bonfie.novel.clear_history_confirm")), () -> {
            this.set(4, 0);
            this.field_22787.method_1507((class_437)new iQ(this.entityId));
        })));
        this.row("bonfie.settings_screen.14", new class_1799((class_1935)class_1802.field_8449), class_41852 -> this.field_22787.method_1507((class_437)new jG(this.entityId)));
        if (!this.requested) {
            this.requested = true;
            this.sendEmpty(Ev.REQUEST_NOVEL_SETTINGS);
        }
    }

   public iQ(int entityId) {
      super("bonfie.novel.settings", speakerName(entityId), "bonfie.novel.settings_sub", entityId);
   }
}
