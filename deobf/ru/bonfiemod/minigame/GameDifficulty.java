package ru.bonfiemod.minigame;

public enum GameDifficulty {
   EASY("easy", 0.55F, 1),
   NORMAL("normal", 0.25F, 3),
   HARD("hard", 0.07F, 12);

   private final String id;
   private final float mistakeChance;
   private final int stakeAmount;

   private GameDifficulty(String var3, float var4, int var5) {
      this.id = var3;
      this.mistakeChance = var4;
      this.stakeAmount = var5;
   }

   public String getId() {
      return this.id;
   }

   public float mistakeChance() {
      return this.mistakeChance;
   }

   public int stakeAmount() {
      return this.stakeAmount;
   }

   public String getNameKey() {
      return "bonfie.game.difficulty." + this.id;
   }

   public GameDifficulty next() {
      return values()[(this.ordinal() + 1) % values().length];
   }

   public static GameDifficulty byId(String raw) {
      if (raw == null) {
         return NORMAL;
      } else {
         for (GameDifficulty var4 : values()) {
            if (var4.id.equals(raw)) {
               return var4;
            }
         }

         return NORMAL;
      }
   }
}
