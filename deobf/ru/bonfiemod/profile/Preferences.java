package ru.bonfiemod.profile;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.class_2487;
import ru.bonfiemod.obf.Fl;

public final class Preferences {
   public static final int RECALC_EVERY = 10;
   public static final int RECALC_WINDOW = 50;
   private static final float RECALC_BLEND = 0.3F;
   private static final float IGNORE_DROP = 0.01F;
   private final Map<Preference, Float> weights = new EnumMap<>(Preference.class);
   private int sinceRecalc;
   private static final String TAG = "Weights";

   public Preferences() {
      for (Preference var4 : Preference.values()) {
         this.weights.put(var4, 0.5F);
      }
   }

   public float get(Preference p) {
      return this.weights.getOrDefault(p, 0.5F);
   }

   public void onAction(PlayerAction action, Fl log) {
      if (action != PlayerAction.IGNORE) {
         Preference var7 = action.preference();
         if (var7 != null) {
            this.set(var7, this.get(var7) + action.gain());
         }

         if (++this.sinceRecalc >= 10) {
            this.sinceRecalc = 0;
            this.recalculate(log);
         }
      } else {
         for (Preference var6 : Preference.values()) {
            this.set(var6, this.get(var6) - 0.01F);
         }
      }
   }

   public void recalculate(Fl log) {
      Map var2 = log.frequencies(50);
      int var3 = 0;

      for (PlayerAction var7 : PlayerAction.values()) {
         if (var7.preference() != null) {
            var3 = Math.max(var3, (Integer)var2.get(var7));
         }
      }

      if (var3 != 0) {
         for (PlayerAction var13 : PlayerAction.values()) {
            Preference var8 = var13.preference();
            if (var8 != null) {
               float var9 = (float)((Integer)var2.get(var13)).intValue() / var3;
               this.set(var8, this.get(var8) + (var9 - this.get(var8)) * 0.3F);
            }
         }
      }
   }

   private void set(Preference p, float value) {
      this.weights.put(p, Math.max(0.05F, Math.min(1.0F, value)));
   }

   public void put(Preference p, float value) {
      this.set(p, value);
   }

   public String asPromptBlock() {
      Preference var1 = null;
      Preference var2 = null;

      for (Preference var6 : Preference.values()) {
         if (var1 == null || this.get(var6) > this.get(var1)) {
            var1 = var6;
         }

         if (var2 == null || this.get(var6) < this.get(var2)) {
            var2 = var6;
         }
      }

      if (var1 == null || var2 == null) {
         return "";
      } else if (this.get(var1) - this.get(var2) < 0.15F) {
         return "";
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("What the two of you actually spend your life on, as you have noticed it").append(" (background, never recite it):\n");
         var7.append("- most of all: ").append(var1.getId()).append(" (").append(round(this.get(var1))).append(")\n");
         var7.append("- almost never: ").append(var2.getId()).append(" (").append(round(this.get(var2))).append(")\n");
         var7.append("Let this colour what you suggest and what you notice. Do not list it.");
         return var7.toString();
      }
   }

   private static String round(float v) {
      return String.valueOf(Math.round(v * 100.0F) / 100.0F);
   }

   public void writeNbt(class_2487 nbt) {
      class_2487 var2 = new class_2487();

      for (Preference var6 : Preference.values()) {
         var2.method_10548(var6.getId(), this.get(var6));
      }

      var2.method_10569("SinceRecalc", this.sinceRecalc);
      nbt.method_10566("Weights", var2);
   }

   public void readNbt(class_2487 nbt) {
      if (nbt.method_10545("Weights")) {
         class_2487 var2 = nbt.method_10562("Weights");

         for (Preference var6 : Preference.values()) {
            if (var2.method_10545(var6.getId())) {
               this.set(var6, var2.method_10583(var6.getId()));
            }
         }

         this.sinceRecalc = var2.method_10550("SinceRecalc");
      }
   }
}
