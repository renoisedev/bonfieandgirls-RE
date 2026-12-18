package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import ru.bonfiemod.obf.GA;
import ru.bonfiemod.obf.GE;

public class GF {
   public final byte girl;
   public final int scene;
   public final String girlId;
   public final int accent;
   public final double stand;
   public final List<GA> acts;
   public GF(byte girl, int scene, String girlId, int accent, double stand, List<GA> acts) { this.girl = girl; this.scene = scene; this.girlId = girlId; this.accent = accent; this.stand = stand; this.acts = acts; }
   public byte girl() { return this.girl; }
   public int scene() { return this.scene; }
   public String girlId() { return this.girlId; }
   public int accent() { return this.accent; }
   public double stand() { return this.stand; }
   public List<GA> acts() { return this.acts; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof GF)) return false; GF o = (GF) other; return girl == o.girl && scene == o.scene && java.util.Objects.equals(girlId, o.girlId) && accent == o.accent && stand == o.stand && java.util.Objects.equals(acts, o.acts); }
   @Override public int hashCode() { return java.util.Objects.hash(girl, scene, girlId, accent, stand, acts); }
   @Override public String toString() { return "GF[" + "girl=" + girl + ", " + "scene=" + scene + ", " + "girlId=" + girlId + ", " + "accent=" + accent + ", " + "stand=" + stand + ", " + "acts=" + acts + "]"; }

   public String captionKey() {
        return ("bonfie.prelude." + ((String)this.girlId) + "." + ((int)this.scene) + ".caption");
    }

   public String titleKey() {
        return ("bonfie.prelude." + ((String)this.girlId) + "." + ((int)this.scene) + ".title");
    }

   public GE reel() {
      ArrayList<java.lang.String> var1 = new ArrayList();
      ArrayList<java.lang.Boolean> var2 = new ArrayList();

      for (int var3 = 1; var3 <= this.acts.size(); var3++) {
         var1.add(this.lineKey(var3));
         var2.add(false);
      }

      return new GE(this.acts, var1, this.titleKey(), this.captionKey(), this.accent, this.stand, var2, false);
   }

   public String lineKey(int n) {
        return ("bonfie.prelude." + ((String)this.girlId) + "." + ((int)this.scene) + "." + (n));
    }

   public int bit() {
      return 1 << this.scene - 1;
   }
}
