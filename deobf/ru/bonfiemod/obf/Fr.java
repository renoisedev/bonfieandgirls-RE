package ru.bonfiemod.obf;

import java.util.Locale;

public enum Fr {
   PLAYFULNESS,
   SERIOUSNESS,
   TALKATIVENESS,
   INDEPENDENCE,
   TENDERNESS;
   // $VF: synthetic field
   private static final Fr[] $VALUES = $values();

   public String changeKey(boolean up) {
      return this.getId() + (up ? ".up" : ".down");
   }

   public String getId() {
      return this.name().toLowerCase(Locale.ROOT);
   }
}
