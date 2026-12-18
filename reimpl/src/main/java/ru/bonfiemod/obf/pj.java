package ru.bonfiemod.obf;

import net.minecraft.class_2960;

enum pj {
   MENU(new class_2960("bonfie", "sounds/game/runner_main_music.ogg")),
   RUN_LOOP(new class_2960("bonfie", "sounds/game/runner_continue_music.ogg")),
   RUN_OPENING(new class_2960("bonfie", "sounds/game/runner_run_music.ogg"));
   final class_2960 id;

   pj(class_2960 var3) {
      this.id = var3;
   }
}
