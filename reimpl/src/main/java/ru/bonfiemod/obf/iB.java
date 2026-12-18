package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public class iB extends iX {
   public iB(int entityId) {
      super("bonfie.ui.tab_music", speakerName(entityId), "bonfie.ui.tab_music_sub", entityId);
   }

   protected void method_25426() {
      this.beginPanel(5, 224);
      this.row("bonfie.ui.music_next", new class_1799(class_1802.field_8075), b -> this.sendByte(Ev.MUSIC_ACTION, 0));
      this.row("bonfie.ui.music_prev", new class_1799(class_1802.field_8425), b -> this.sendByte(Ev.MUSIC_ACTION, 1));
      boolean var1 = dd.isMusicOn();
      this.row(
         class_2561.method_43471(var1 ? "bonfie.ui.music_stop" : "bonfie.ui.music_silent"),
         new class_1799(class_1802.field_8077),
         b -> this.sendByte(Ev.MUSIC_ACTION, 2)
      );
      this.sliderRow(
         new class_1799(class_1802.field_8643),
         cI.getGirlMusicVolume() / 100.0,
         v -> class_2561.method_43469("bonfie.ui.music_volume", new Object[]{percent(v)}),
         v -> cI.setGirlMusicVolume(percent(v))
      );
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new kd(this.entityId)));
   }
}
