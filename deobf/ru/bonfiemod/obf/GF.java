package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

public record GF(byte girl, int scene, String girlId, int accent, double stand, List<GA> acts) {
   public String captionKey() {
      return this.girlId + this.scene;
   }

   public String titleKey() {
      return this.girlId + this.scene;
   }

   public GE reel() {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for (int var3 = 1; var3 <= this.acts.size(); var3++) {
         var1.add(this.lineKey(var3));
         var2.add(false);
      }

      return new GE(this.acts, var1, this.titleKey(), this.captionKey(), this.accent, this.stand, var2, false);
   }

   public String lineKey(int act) {
      return this.girlId + this.scene + act;
   }

   public int bit() {
      return 1 << this.scene - 1;
   }
}
