package ru.bonfiemod.minigame;

import net.minecraft.class_5819;
import ru.bonfiemod.obf.DH;
import ru.bonfiemod.obf.DJ;
import ru.bonfiemod.obf.DL;
import ru.bonfiemod.obf.DN;
import ru.bonfiemod.obf.DR;
import ru.bonfiemod.obf.DS;
import ru.bonfiemod.obf.DU;
import ru.bonfiemod.obf.DW;
import ru.bonfiemod.obf.DX;
import ru.bonfiemod.obf.DZ;
import ru.bonfiemod.obf.Dv;
import ru.bonfiemod.obf.Ea;
import ru.bonfiemod.obf.Eb;
import ru.bonfiemod.obf.Ec;

public enum MiniGame {
   TICTACTOE("tictactoe", true, 0, GameDifficulty.EASY, 70),
   CHECKERS("checkers", true, 100, GameDifficulty.EASY, 70),
   CHESS("chess", true, 200, GameDifficulty.EASY, 70),
   SEABATTLE("seabattle", true, 100, GameDifficulty.EASY, 70),
   CARDS("cards", true, 100, GameDifficulty.EASY, 70),
   SHELLS("shells", true, 100, GameDifficulty.EASY, 40),
   MEMORY("memory", true, 100, GameDifficulty.EASY, 50),
   RPS("rps", true, 50, GameDifficulty.NORMAL, 25),
   TRIVIA("trivia", true, 0, GameDifficulty.EASY, 30),
   BATTLE_CITY("battle_city", true, 100, GameDifficulty.EASY, 0),
   DOOMCRAFT("doomcraft", true, 0, GameDifficulty.EASY, 0),
   TETRIS("tetris", true, 0, GameDifficulty.EASY, 0),
   BONFIE_RUNNER("bonfie_runner", true, 0, GameDifficulty.EASY, 0);

   private final String id;
   private final boolean ready;
   private final int stakePercent;
   private final GameDifficulty minStake;
   private final int thinkTicks;

   private MiniGame(String var3, boolean var4, int var5, GameDifficulty var6, int var7) {
      this.id = var3;
      this.ready = var4;
      this.stakePercent = var5;
      this.minStake = var6;
      this.thinkTicks = var7;
   }

   public String getId() {
      return this.id;
   }

   public boolean isReady() {
      return this.ready;
   }

   public int stakePercent() {
      return this.stakePercent;
   }

   public boolean allowsStake() {
      return this.stakePercent > 0;
   }

   public GameDifficulty minStakeDifficulty() {
      return this.minStake;
   }

   public int thinkTicks() {
      return this.thinkTicks;
   }

   public String getNameKey() {
      return "bonfie.game." + this.id + ".name";
   }

   public String getHintKey() {
      return "bonfie.game." + this.id + ".hint";
   }

   public Dv newRules(class_5819 random, GameDifficulty difficulty) {
      return (Dv)(switch (this) {
         case TICTACTOE -> new Eb();
         case CHECKERS -> new DN();
         case SEABATTLE -> new DX(random);
         case CARDS -> new DJ(random);
         case CHESS -> new DR();
         case SHELLS -> new DZ(random, difficulty);
         case MEMORY -> new DU(random);
         case RPS -> new DW();
         case TRIVIA -> new Ec(random);
         case BATTLE_CITY -> new DH(random);
         case DOOMCRAFT -> new DS(random);
         case TETRIS -> new Ea(random);
         case BONFIE_RUNNER -> new DL(random);
      });
   }

   public static MiniGame byId(String raw) {
      if (raw == null) {
         return null;
      } else {
         for (MiniGame var4 : values()) {
            if (var4.id.equals(raw)) {
               return var4;
            }
         }

         return null;
      }
   }
}
