package ru.bonfiemod.obf;

public enum Ef {
   SAD,
   LOVING,
   NEUTRAL,
   UPSET,
   HAPPY,
   CRITICAL;

   public boolean refusesToTalk() {
      return this == CRITICAL;
   }
}
