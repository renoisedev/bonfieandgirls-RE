package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2487;
import ru.bonfiemod.profile.PlayerAction;

public final class Fs {
   private static final String TAG = "Traits";
   private static final int WINDOW = 100;
   public static final int RECALC_DAYS = 10;
   private long lastRecalcDay;
   public static final int RECALC_ACTIONS = 100;
   private static final float NOTABLE_CHANGE = 0.12F;
   private static final float BLEND = 0.3F;
   private final Map<Fr, Float> traits = new EnumMap<>(Fr.class);
   private int stage;
   private int sinceRecalc;

   public void readNbt(class_2487 nbt) {
      if (nbt.method_10545("Traits")) {
         class_2487 var2 = nbt.method_10562("Traits");

         for (Fr var6 : Fr.values()) {
            if (var2.method_10545(var6.getId())) {
               this.traits.put(var6, clamp(var2.method_10583(var6.getId())));
            }
         }

         this.sinceRecalc = var2.method_10550("SinceRecalc");
         this.lastRecalcDay = var2.method_10545("LastDay") ? var2.method_10537("LastDay") : Long.MIN_VALUE;
         this.stage = var2.method_10550("Stage");
      }
   }

   public Fq recalculate(Fl log, long day) {
      this.sinceRecalc = 0;
      this.lastRecalcDay = day;
      List var4 = log.recent(100);
      if (var4.size() < 10) {
         return null;
      } else {
         this.stage++;
         Map var5 = log.frequencies(100);
         int var6 = var4.size();
         EnumMap var7 = new EnumMap<>(Fr.class);
         var7.put(Fr.TALKATIVENESS, share(var5, var6, PlayerAction.TALK, PlayerAction.COMPLIMENT) - share(var5, var6, PlayerAction.IGNORE));
         var7.put(Fr.TENDERNESS, share(var5, var6, PlayerAction.COMPLIMENT, PlayerAction.GIFT, PlayerAction.CONTACT));
         var7.put(Fr.PLAYFULNESS, share(var5, var6, PlayerAction.GAME, PlayerAction.CONTACT, PlayerAction.ADVENTURE));
         var7.put(Fr.SERIOUSNESS, share(var5, var6, PlayerAction.COMBAT, PlayerAction.MINE, PlayerAction.BUILD, PlayerAction.FARM));
         var7.put(Fr.INDEPENDENCE, share(var5, var6, PlayerAction.IGNORE, PlayerAction.ADVENTURE, PlayerAction.EXPLORE));
         Fr var8 = null;
         float var9 = 0.0F;
         boolean var10 = false;

         for (Fr var14 : Fr.values()) {
            float var15 = this.get(var14);
            float var16 = clamp(var15 + (clamp((Float)var7.get(var14)) - var15) * 0.3F);
            this.traits.put(var14, var16);
            float var17 = Math.abs(var16 - var15);
            if (var17 > var9) {
               var9 = var17;
               var8 = var14;
               var10 = var16 > var15;
            }
         }

         return var9 >= 0.12F ? new Fq(var8, var10) : null;
      }
   }

   public float get(Fr t) {
      return this.traits.getOrDefault(t, 0.5F);
   }

   public void onAction() {
      this.sinceRecalc++;
   }

   public int getStage() {
      return this.stage;
   }

   private static float clamp(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   public Fs() {
      this.lastRecalcDay = Long.MIN_VALUE;

      for (Fr var4 : Fr.values()) {
         this.traits.put(var4, 0.5F);
      }
   }

   private static float share(Map<PlayerAction, Integer> freq, int total, PlayerAction... kinds) {
      int var3 = 0;

      for (PlayerAction var7 : kinds) {
         var3 += freq.get(var7);
      }

      return total == 0 ? 0.0F : (float)var3 / total;
   }

   public void writeNbt(class_2487 nbt) {
      class_2487 var2 = new class_2487();

      for (Fr var6 : Fr.values()) {
         var2.method_10548(var6.getId(), this.get(var6));
      }

      var2.method_10569("SinceRecalc", this.sinceRecalc);
      var2.method_10544("LastDay", this.lastRecalcDay);
      var2.method_10569("Stage", this.stage);
      nbt.method_10566("Traits", var2);
   }

   public boolean due(long day) {
      if (this.sinceRecalc >= 100) {
         return true;
      } else if (this.lastRecalcDay == Long.MIN_VALUE) {
         this.lastRecalcDay = day;
         return false;
      } else {
         return day - this.lastRecalcDay >= 10L;
      }
   }

   public String asPromptBlock() {
      StringBuilder var1 = new StringBuilder();

      for (Fr var5 : Fr.values()) {
         float var6 = this.get(var5);
         if (!(Math.abs(var6 - 0.5F) < 0.15F)) {
            if (var1.length() == 0) {
               var1.append("How you have grown, living beside him (this shades HOW you speak,").append(" it does not replace who you are):\n");
            }

            var1.append("- ")
               .append(var5.getId())
               .append(": ")
               .append(Math.round(var6 * 100.0F) / 100.0F)
               .append(var6 > 0.5F ? " (noticeably high)" : " (noticeably low)")
               .append('\n');
         }
      }

      return var1.toString().trim();
   }
}
