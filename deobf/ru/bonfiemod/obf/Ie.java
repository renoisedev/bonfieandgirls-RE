package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_3218;

final class Ie {
   final Map<Long, List<class_2338>> flowing;
   final class_3218 world;
   final List<class_1923> order = new ArrayList<>();
   final Map<Long, CompletableFuture<?>> lightReset;
   final Deque<class_1923> filled = new ArrayDeque<>();
   int lastPercent;
   final String girl;
   final UUID asker;
   int fillIndex;
   int width;
   final Deque<class_1923> ticketed = new ArrayDeque<>();
   final Kd terrain;
   boolean waiting;

   Ie(String girl, class_3218 world, Kd terrain, UUID asker) {
      this.lightReset = new HashMap<>();
      this.flowing = new HashMap<>();
      this.lastPercent = -1;
      this.girl = girlx;
      this.world = worldx;
      this.terrain = terrainx;
      this.asker = askerx;
   }
}
