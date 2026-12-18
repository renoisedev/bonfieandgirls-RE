package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.Deque;

final class w {
   long touchedAtMillis;
   final Deque<x> turns = new ArrayDeque<>();

   private w() {
      this.touchedAtMillis = System.currentTimeMillis();
   }
}
