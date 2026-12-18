package ru.bonfiemod.obf;

public enum CQ {
   VALID,
   OTHER_MACHINE,
   OTHER_VERSION,
   NEEDS_KEY,
   MISSING,
   DAMAGED,
   DEV;
   // $VF: synthetic field
   private static final CQ[] $VALUES = $values();

   public boolean active() {
      return this == DEV || this == VALID;
   }
}
