package ru.bonfiemod.obf;

public enum Ef {
   SAD,
   LOVING,
   NEUTRAL,
   UPSET,
   HAPPY,
   CRITICAL;
   // $VF: synthetic field
   private static final Ef[] $VALUES = $values();

   public boolean refusesToTalk() {
      return this == CRITICAL;
   }
}
