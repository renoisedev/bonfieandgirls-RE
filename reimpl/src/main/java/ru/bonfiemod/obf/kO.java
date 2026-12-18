package ru.bonfiemod.obf;

import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_2960;
import net.minecraft.class_3414;

final class kO {
   static final class_3414 LOADING = sound("ui.console.loading");
   static final class_3414 BOOT = sound("ui.console.boot");
   static final class_3414 LINE = sound("ui.console.line");
   static final class_3414 SUCCESS = sound("ui.console.success");

   static void boot(class_1144 manager) {
      play(manager, BOOT, 1.0F, 0.36F);
   }

   static void line(class_1144 manager, int line) {
      play(manager, LINE, 0.94F + line % 4 * 0.025F, 0.2F);
   }

   static class_3414 sound(String path) {
      return class_3414.method_47908(new class_2960("bonfie", path));
   }

   static void play(class_1144 manager, class_3414 sound, float pitch, float volume) {
      manager.method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   static void success(class_1144 manager) {
      play(manager, SUCCESS, 1.0F, 0.42F);
   }

   kO() {
   }

   static void loading(class_1144 manager, int step) {
      play(manager, LOADING, 0.9F + step * 0.018F, 0.26F);
   }
}
