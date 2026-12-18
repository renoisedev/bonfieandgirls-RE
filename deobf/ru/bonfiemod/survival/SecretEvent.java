package ru.bonfiemod.survival;

import net.minecraft.class_5819;
import ru.bonfiemod.obf.HH;

public enum SecretEvent {
   NIGHT_THOUGHT("night_thought", 4, 0, 2.0F, 4.0F),
   SMALL_GIFT("small_gift", 4, 0, 2.0F, 5.0F),
   WORRY("worry", 4, 1, 3.0F, 3.0F),
   WONDER("wonder", 4, 0, 2.0F, 4.0F),
   QUESTION("secret_question", 5, 0, 3.0F, 3.0F);

   public static final double DAILY_CHANCE = 0.02;
   public static final int COOLDOWN_DAYS = 20;
   public static final int QUIET_AROUND_MILESTONE = 3;
   private final String script;
   private final int lines;
   private final int recalls;
   private final float affection;
   private final float mood;

   private SecretEvent(String var3, int var4, int var5, float var6, float var7) {
      this.script = var3;
      this.lines = var4;
      this.recalls = var5;
      this.affection = var6;
      this.mood = var7;
   }

   public String scriptId() {
      return this.script;
   }

   public int lines() {
      return this.lines;
   }

   public int recalls() {
      return this.recalls;
   }

   public float affection() {
      return this.affection;
   }

   public float mood() {
      return this.mood;
   }

   public HH script(int days) {
      return new HH(this.script, days, this.lines, this.recalls, false);
   }

   public static SecretEvent byId(String id) {
      for (SecretEvent var4 : values()) {
         if (var4.script.equals(id)) {
            return var4;
         }
      }

      return null;
   }

   public static SecretEvent pick(class_5819 random) {
      return values()[random.method_43048(values().length)];
   }
}
