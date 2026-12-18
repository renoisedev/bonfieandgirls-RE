package ru.bonfiemod.obf;

import java.util.Locale;

public enum Fr {
   PLAYFULNESS,
   SERIOUSNESS,
   TALKATIVENESS,
   INDEPENDENCE,
   TENDERNESS;

   public String changeKey(boolean bl) {
        return ("bonfie.trait." + ((String)this.getId()) + (bl ? ".up" : ".down"));
    }

   public String getId() {
      return this.name().toLowerCase(Locale.ROOT);
   }
}
