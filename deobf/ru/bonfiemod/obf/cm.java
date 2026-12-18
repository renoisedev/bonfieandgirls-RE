package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

final class cm {
   long lastTouchTick;
   final Map<String, ArrayDeque<Integer>> recent;
   long lastSpokenTick = -2305843009213693952L;

   private cm() {
      this.recent = new HashMap<>();
   }
}
