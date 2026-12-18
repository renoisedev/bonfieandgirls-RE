package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;
import ru.bonfiemod.mood.MoodReason;
import ru.bonfiemod.profile.PlayerAction;

public final class Dw {
   private int[] lastAfterPlayer;
   private final UUID girlId;
   private boolean tetrisRecordRewarded;
   private long clientSessionId;
   private final GameDifficulty difficulty;
   private boolean settled;
   private boolean runnerRecordRewarded;
   private int realtimeTicks;
   private final Dv rules;
   private boolean realtimeSettled;
   private final MiniGame game;
   private Dx stake;
   private int realtimeChatCooldown;
   private static final Map<UUID, Dw> ACTIVE = new HashMap<>();
   private boolean rewarded;
   private List<class_2561> lastLines = new ArrayList<>();

   private static GirlEntity findSessionGirl(MinecraftServer server, UUID girlId) {
      for (class_3218 var3 : server.method_3738()) {
         if (var3.method_14190(girlIdx) instanceof GirlEntity var4) {
            return var4;
         }
      }

      return null;
   }

   public static void end(class_3222 player, GirlEntity girl, long clientSessionId) {
      Dw var4 = of(player);
      if (var4 != null && var4.clientSessionId == clientSessionIdx) {
         end(player, girl);
      }
   }

   private void reward(GirlEntity girl) {
      if (!this.rewarded) {
         this.rewarded = true;
         Ed.onPositiveInteraction(girl, this.rules.outcome() == 2 ? 8.0F : 5.0F);
         girl.setMoodReason(MoodReason.TOGETHER);
         girl.markInteraction();
      }
   }

   private Dw(UUID girlId, MiniGame game, GameDifficulty difficulty, Dv rules) {
      this.girlId = girlIdx;
      this.game = gamex;
      this.difficulty = difficultyx;
      this.rules = rulesx;
   }

   private void bindStake(class_3222 player, GirlEntity girl, List<class_2561> lines) {
      StakeItem var4 = DB.get(player);
      if (var4 != null) {
         if (!this.game.allowsStake()) {
            lines.add(Du.pick(girl, this.game, "stake_refused"));
         } else if (this.difficulty.ordinal() < this.game.minStakeDifficulty().ordinal()) {
            lines.add(Du.pick(girl, this.game, "stake_easy"));
         } else {
            Dx var5 = new Dx(var4, this.difficulty.stakeAmount(), Math.max(1, this.difficulty.stakeAmount() * this.game.stakePercent() / 100));
            if (!var5.covered(player)) {
               lines.add(Du.pick(girl, this.game, "stake_none"));
               lines.add(class_2561.method_43469("bonfie.game.stake_missing", new Object[]{var5.amount(), var4.displayName()}));
            } else {
               DB.claim(player);
               Ev.sendStakeState(player);
               this.stake = var5;
               lines.add(Du.pickStakeItem(girl, var4));
               lines.add(Du.pickStakeLevel(girl, this.difficulty));
               lines.add(class_2561.method_43469("bonfie.game.stake_on", new Object[]{var5.amount(), var4.displayName(), var5.winnings()}));
            }
         }
      }
   }

   private void forfeitStake(class_3222 player, GirlEntity girl) {
      if (this.stake != null && !this.settled) {
         this.settled = true;
         DB.take(player, this.stake.item(), this.stake.amount());
         girl.sayTo(player, Du.pick(girl, this.game, "stake_quit"));
         player.method_7353(
            class_2561.method_43469("bonfie.game.stake_taken", new Object[]{this.stake.amount(), this.stake.item().displayName()})
               .method_27692(class_124.field_1080),
            false
         );
      }
   }

   public long getClientSessionId() {
      return this.clientSessionId;
   }

   public static Dw of(class_3222 player) {
      return ACTIVE.get(player.method_5667());
   }

   private static void tick(MinecraftServer server) {
      for (Entry var2 : ACTIVE.entrySet()) {
         Dw var3 = (Dw)var2.getValue();
         if (var3.isRealtime() && (!var3.rules.isOver() || !var3.realtimeSettled)) {
            class_3222 var4 = server.method_3760().method_14602((UUID)var2.getKey());
            GirlEntity var5 = findSessionGirl(server, var3.girlId);
            if (var4 != null && var5 != null) {
               var3.tickRealtime(var4, var5);
            }
         }
      }
   }

   public int[] openingReply(GirlEntity girl, List<class_2561> lines) {
      if (!this.rules.girlToMove()) {
         return null;
      } else {
         this.rules.girlMove(this.difficulty, girl.method_6051());
         lines.add(Du.pick(girl, this.game, this.rules.lastGirlMove()));
         this.addRoundLine(girl, lines);
         if (this.rules.isOver()) {
            lines.add(this.endLine(girl));
         }

         return (int[])this.rules.board().clone();
      }
   }

   public boolean hasTurnToShow() {
      return this.lastAfterPlayer != null;
   }

   public int[] getBoard() {
      return this.rules.board();
   }

   public int[] step(GirlEntity girl, int code) {
      this.lastLines = new ArrayList<>();
      if (!this.rules.isOver() && this.rules.playerMove(code)) {
         this.lastAfterPlayer = (int[])this.rules.board().clone();
         if (this.rules.isOver()) {
            this.lastLines.add(this.endLine(girl));
            return null;
         } else {
            Dt var3 = this.rules.afterPlayerMove();
            if (var3 != null) {
               this.lastLines.add(Du.pick(girl, this.game, var3));
            } else if (this.rules.wasSmart(code)) {
               this.lastLines.add(Du.pick(girl, this.game, "smart"));
            }

            if (!this.rules.girlToMove()) {
               return null;
            } else {
               this.rules.girlMove(this.difficulty, girl.method_6051());
               this.lastLines.add(Du.pick(girl, this.game, this.rules.lastGirlMove()));
               this.addRoundLine(girl, this.lastLines);
               if (this.rules.isOver()) {
                  this.lastLines.add(this.endLine(girl));
               }

               return (int[])this.rules.board().clone();
            }
         }
      } else {
         this.lastAfterPlayer = null;
         return null;
      }
   }

   public static Dw start(class_3222 player, GirlEntity girl, MiniGame game, GameDifficulty difficulty) {
      return start(player, girl, gamex, difficultyx, 0L);
   }

   public Dx getStake() {
      return this.stake;
   }

   public static void react(GirlEntity girl, int code) {
      if (girl != null) {
         String var2 = switch (code) {
            case 1 -> girl.method_6051().method_43056() ? "wink" : "nod_smile";
            case 2 -> "laugh";
            default -> {
               switch (girl.method_6051().method_43048(3)) {
                  case 0:
                     yield "look_around";
                     break;
                  case 1:
                     yield "head_tilt_left";
                     break;
                  default:
                     yield "head_tilt_right";
               }
            }
         };
         girl.requestActionForced(var2);
      }
   }

   public Dv getRules() {
      return this.rules;
   }

   private void settleStake(class_3222 player, GirlEntity girl, List<class_2561> lines) {
      if (this.stake != null && !this.settled) {
         this.settled = true;
         int var4 = this.rules.outcome();
         if (var4 == 1) {
            DB.give(player, this.stake.item(), this.stake.winnings());
            lines.add(Du.pick(girl, this.game, "stake_win"));
            lines.add(class_2561.method_43469("bonfie.game.stake_paid", new Object[]{this.stake.winnings(), this.stake.item().displayName()}));
         } else if (var4 == 2) {
            DB.take(player, this.stake.item(), this.stake.amount());
            lines.add(Du.pick(girl, this.game, "stake_lose"));
            lines.add(class_2561.method_43469("bonfie.game.stake_taken", new Object[]{this.stake.amount(), this.stake.item().displayName()}));
         } else {
            lines.add(Du.pick(girl, this.game, "stake_draw"));
            lines.add(class_2561.method_43469("bonfie.game.stake_kept", new Object[]{this.stake.amount(), this.stake.item().displayName()}));
         }
      }
   }

   public GameDifficulty getDifficulty() {
      return this.difficulty;
   }

   public static Dw start(class_3222 player, GirlEntity girl, MiniGame game, GameDifficulty difficulty, long clientSessionId) {
      if (gamex != null && gamex.isReady()) {
         GameDifficulty var6 = difficultyx == null ? GameDifficulty.NORMAL : difficultyx;
         Dv var7 = gamex.newRules(girl.method_6051(), var6);
         if (var7 instanceof DH var8) {
            var8.setRecord(Ds.get(player.method_5682()).record(player.method_5667()));
         } else if (var7 instanceof Ea var9) {
            var9.setRecord(DC.get(player.method_5682()).record(player.method_5667()));
         } else if (var7 instanceof DL var10) {
            var10.setRecord(Dy.get(player.method_5682()).record(player.method_5667()));
         }

         Dw var12 = new Dw(girl.method_5667(), gamex, var6, var7);
         var12.clientSessionId = clientSessionIdx;
         ACTIVE.put(player.method_5667(), var12);
         Fo.recordFor(girl, player, PlayerAction.GAME);
         ArrayList var13 = new ArrayList();
         var13.add(Du.pick(girl, gamex, "start"));
         var12.bindStake(player, girl, var13);
         int[] var14 = (int[])var12.rules.board().clone();
         int[] var11 = var12.openingReply(girl, var13);
         if (var11 != null && var12.rules.isOver()) {
            var12.settleStake(player, girl, var13);
            var12.reward(girl);
            f.onMiniGameOver(player, var12);
         }

         Ev.sendMiniGameTurn(player, var12, var14, var11, var13);
         return var12;
      } else {
         return null;
      }
   }

   public static void forgetPlayer(UUID playerId) {
      ACTIVE.remove(playerId);
   }

   public static void end(class_3222 player, GirlEntity girl) {
      Dw var2 = ACTIVE.remove(player.method_5667());
      if (var2 != null) {
         if (var2.rules instanceof Ea var3) {
            var3.setRecord(DC.get(player.method_5682()).submit(player.method_5667(), var3.score()));
         } else if (var2.rules instanceof DL var4) {
            var4.setRecord(Dy.get(player.method_5682()).submit(player.method_5667(), var4.score()));
         }

         if (girl != null) {
            if (!var2.rules.isOver()) {
               girl.sayTo(player, Du.pick(girl, var2.game, "quit"));
               var2.forfeitStake(player, girl);
            }
         }
      }
   }

   private void rewardRunnerRecord(class_3222 player, GirlEntity girl, List<class_2561> lines) {
      if (!this.runnerRecordRewarded && this.rules instanceof DL var4) {
         this.runnerRecordRewarded = true;
         Dz var6 = DA.giveFor(var4.recordImprovement(), this.difficulty, player);
         if (var6 != null) {
            lines.add(Du.pick(girl, this.game, DL.RECORD_EVENT));
            lines.add(class_2561.method_43469("bonfie.game.bonfie_runner.reward", new Object[]{var6.count(), new class_1799(var6.item()).method_7964()}));
         }
      }
   }

   private class_2561 endLine(GirlEntity girl) {
      int var2 = this.rules.outcome();
      String var3 = this.rules.endEvent(var2);
      return var3 != null ? Du.pick(girl, this.game, var3) : Du.pick(girl, this.game, var2 == 1 ? "lose" : (var2 == 2 ? "win" : "draw"));
   }

   private void addRoundLine(GirlEntity girl, List<class_2561> lines) {
      Dt var3 = this.rules.lastRound();
      if (var3 != null) {
         lines.add(Du.pick(girl, this.game, var3));
      }
   }

   public void play(class_3222 player, GirlEntity girl, int code) {
      int[] var4 = this.step(girl, code);
      if (this.hasTurnToShow()) {
         if (this.rules.isOver()) {
            this.settleStake(player, girl, this.lastLines);
         }

         Ev.sendMiniGameTurn(player, this, this.lastAfterPlayer, var4, this.lastLines);
         if (this.rules.isOver()) {
            this.reward(girl);
            f.onMiniGameOver(player, this);
         }

         if (var4 != null) {
            girl.requestActionForced("think_pose");
         }
      }
   }

   public MiniGame getGame() {
      return this.game;
   }

   private void tickRealtime(class_3222 player, GirlEntity girl) {
      this.realtimeTicks++;
      if (this.realtimeChatCooldown > 0) {
         this.realtimeChatCooldown--;
      }

      ArrayList var3 = new ArrayList();
      Dt var4;
      if (this.rules instanceof DH var6) {
         var4 = var6.tick(this.difficulty, girl.method_6051());
         var6.setRecord(Ds.get(player.method_5682()).submit(player.method_5667(), var6.score()));
      } else if (this.rules instanceof DS var7) {
         var4 = var7.tick(this.difficulty, girl.method_6051());
      } else if (this.rules instanceof Ea var8) {
         var4 = var8.tick(this.difficulty, girl.method_6051());
         var8.setRecord(DC.get(player.method_5682()).submit(player.method_5667(), var8.score()));
      } else {
         if (!(this.rules instanceof DL var5)) {
            return;
         }

         var4 = var5.tick(this.difficulty, girl.method_6051());
         var5.setRecord(Dy.get(player.method_5682()).submit(player.method_5667(), var5.score()));
      }

      if (var4 != null && this.realtimeChatCooldown == 0 && !this.rules.isOver()) {
         var3.add(Du.pick(girl, this.game, var4));
         this.realtimeChatCooldown = 70;
      }

      if (this.rules.isOver() && !this.realtimeSettled) {
         this.realtimeSettled = true;
         var3.add(this.endLine(girl));
         this.settleStake(player, girl, var3);
         this.rewardTetrisRecord(player, girl, var3);
         this.rewardRunnerRecord(player, girl, var3);
         this.reward(girl);
         f.onMiniGameOver(player, this);
      }

      if (this.realtimeTicks % 2 == 0 || !var3.isEmpty() || this.rules.isOver()) {
         Ev.sendMiniGameTurn(player, this, this.rules.board(), null, var3);
      }
   }

   public int outcome() {
      return this.rules.outcome();
   }

   public static Dw forTest(GirlEntity girl, MiniGame game, GameDifficulty level) {
      return new Dw(girl.method_5667(), gamex, level, gamex.newRules(girl.method_6051(), level));
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Dw::tick);
   }

   public UUID getGirlId() {
      return this.girlId;
   }

   public boolean isRealtime() {
      return this.game == MiniGame.BATTLE_CITY || this.game == MiniGame.DOOMCRAFT || this.game == MiniGame.TETRIS || this.game == MiniGame.BONFIE_RUNNER;
   }

   public boolean isOver() {
      return this.rules.isOver();
   }

   public void realtimeInput(int code) {
      if (this.rules instanceof DH var2) {
         var2.playerInput(code);
      } else if (this.rules instanceof DS var3) {
         var3.playerInput(code);
      } else if (this.rules instanceof Ea var4) {
         var4.playerInput(code);
      } else if (this.rules instanceof DL var5) {
         var5.playerInput(code);
      }
   }

   private void rewardTetrisRecord(class_3222 player, GirlEntity girl, List<class_2561> lines) {
      if (!this.tetrisRecordRewarded && this.rules instanceof Ea var4) {
         this.tetrisRecordRewarded = true;
         DD var6 = DE.giveFor(var4.recordImprovement(), player);
         if (var6 != null) {
            lines.add(Du.pick(girl, this.game, Ea.RECORD_EVENT));
            lines.add(class_2561.method_43469("bonfie.game.tetris.reward", new Object[]{var6.count(), new class_1799(var6.item()).method_7964()}));
         }
      }
   }
}
